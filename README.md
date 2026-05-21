# Compass App

A point and discover compass app. Aim your phone at the horizon and it tells you which nearby major cities you're looking at, plus current weather for each. Cities can be added by users. Favorites and custom locations sync across devices via Firebase and Firestore.

## Features

Live compass with sensor based azimuth and a smooth animated dial.

Detects cities within an angular threshold of the current heading, sorted by distance.

Optional weather per detected city (Open-Meteo).

Email/password sign-in; Each user stores favorites and custom locations.

Settings: kilometers/miles, detection threshold (degrees for city detection), theme (light/dark/system + dynamic color on Android 12+), language switch (English / Romanian) with no restart required.

## Implementation details

### Overarching structure

The application architecture is decoupled. Screens with Composable elements receive state from ViewModels, which in turn receive data from Repository files. No file has more data than it needs.

Instantiation of most objects is handled by the Hilt automatic dependency injection mechanism, providing access to remote data throughout the app through different singletons.

### Accessing remote data

Data is grabbed asynchronously from remote sources using separate IO threads (via a coroutine thread dispatcher), to avoid blocking main execution. Data is received using Retrofit and OkHTTPS, with kotlinx-serialization for JSON parsing.

User preferences are stored in Firestore. The app subscribes to the Firestore Flow, which emits a snapshot whenever something changes server side, notifying all listeners in the app for data changes, triggering recomposition.

To avoid overwhelming the weather API, weather is cached locally for 10 minutes upon first access using Room. SQL queries are protected from injection with bind parameters. Queries are validated at compile time, and whatever values parameters get cannot modify the query. A validator system also sets bounds for what users can type in login and coordinate boxes.

### Miscelaneous

Various unit tests are provided to test functionalities such as correct bearing calculation and correct remote API access.

Last used email is encrypted to protect user data, using AES256 encryption on a successful login attempt in a secure_prefs file.

Pre-loaded citites are stored locally in a JSON file.

## How city detection works

Every compass update runs three calculations against each candidate city: bearing, angular distance from heading, and great-circle distance.

### Bearing — which way is the city from me?

Given the user's location $(\varphi_1, \lambda_1)$ and a city at $(\varphi_2, \lambda_2)$ (latitude, longitude in radians), the **initial bearing** along the great circle is:

$$\theta = \operatorname{atan2}\bigl(\sin(\Delta\lambda)\cos\varphi_2,\ \cos\varphi_1\sin\varphi_2 - \sin\varphi_1\cos\varphi_2\cos(\Delta\lambda)\bigr)$$

where $\Delta\lambda = \lambda_2 - \lambda_1$. The result is converted to degrees and normalized to $[0, 360)$, with $0°$ = north, $90°$ = east.
In code (`CompassSensorManager.kt`):

```kotlin
fun bearingBetween(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Float {
    val dLon = Math.toRadians(lon2 - lon1)
    val l1 = Math.toRadians(lat1)
    val l2 = Math.toRadians(lat2)
    val y = Math.sin(dLon) * Math.cos(l2)
    val x = Math.cos(l1) * Math.sin(l2) - Math.sin(l1) * Math.cos(l2) * Math.cos(dLon)
    return ((Math.toDegrees(Math.atan2(y, x)).toFloat() + 360f) % 360f)
}
```

### Angular distance — am I close enough to facing it?

Given the compass heading $\alpha$ and the bearing $\beta$, the smallest angle between them (handling the 360° wrap) is:

$$d(\alpha, \beta) = \min\bigl(|\alpha - \beta|,\ 360° - |\alpha - \beta|\bigr)$$

A city is "detected" when $d(\alpha, \beta) \le \tau$, where $\tau$ is the user-configurable threshold (default 15°, range 5°–30°).

### Compass heading — sensor fusion and smoothing

The azimuth $\alpha$ comes from the device's orientation sensors. Preferred path: `TYPE_ROTATION_VECTOR`, which is already computed by the OS.

In both paths the final azimuth is smoothed with an exponential moving average on the unit circle, not on the raw angle.

### Distance

Great-circle distance for the "X km away" label is computed via Android's built-in `Location.distanceBetween`, which uses the haversine formula internally.

Taken together, computed values of these functions are used to update the compass position, list of cities shown, and determine what queries are sent to the weather API.
