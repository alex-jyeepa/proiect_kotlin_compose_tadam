package ro.pub.cs.systems.eim.compassapp.ui.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ro.pub.cs.systems.eim.compassapp.data.firebase.AuthRepository
import ro.pub.cs.systems.eim.compassapp.data.local.SecureStorage
import javax.inject.Inject

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val mode: Mode = Mode.SignIn
) {
    enum class Mode { SignIn, Register }
}

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val auth: AuthRepository,
    private val secureStorage: SecureStorage
) : ViewModel() {

    private val _state = MutableStateFlow(LoginUiState(email = secureStorage.lastEmail.orEmpty()))
    val state: StateFlow<LoginUiState> = _state.asStateFlow()

    fun setEmail(value: String) = _state.update { it.copy(email = value, error = null) }
    fun setPassword(value: String) = _state.update { it.copy(password = value, error = null) }
    fun toggleMode() = _state.update {
        it.copy(
            mode = if (it.mode == LoginUiState.Mode.SignIn) LoginUiState.Mode.Register else LoginUiState.Mode.SignIn,
            error = null
        )
    }

    fun submit(onSuccess: () -> Unit) {
        val s = _state.value
        if (s.email.isBlank() || s.password.length < 6) {
            _state.update { it.copy(error = INVALID_INPUT) }
            return
        }
        _state.update { it.copy(isLoading = true, error = null) }
        viewModelScope.launch {
            val result = if (s.mode == LoginUiState.Mode.SignIn) {
                auth.signIn(s.email.trim(), s.password)
            } else {
                auth.register(s.email.trim(), s.password)
            }
            result.onSuccess {
                secureStorage.lastEmail = s.email.trim()
                _state.update { it.copy(isLoading = false) }
                onSuccess()
            }.onFailure { err ->
                _state.update { it.copy(isLoading = false, error = err.message ?: "Authentication failed") }
            }
        }
    }

    private companion object {
        const val INVALID_INPUT = "@invalid_input@"
    }
}
