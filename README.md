<p align="center">
  <img src="docs/logo.png" width="96" height="96" alt="Phosphor logo">
</p>

<h1 align="center">phosphor-compose</h1>

<p align="center">
  1,512 Phosphor icons in six weights for Compose Multiplatform: Android, iOS, desktop and web.
</p>

Unofficial [Phosphor Icons](https://phosphoricons.com) for Compose Multiplatform: every icon of
[`@phosphor-icons/core`](https://github.com/phosphor-icons/core) in its six weights (thin, light, regular, bold, fill,
duotone), as Compose `ImageVector`s, for Android, iOS, desktop (JVM) and web (wasmJs).

This project is not affiliated with Phosphor Icons. The icon designs are © Phosphor Icons, under the MIT licence.

## Use

```kotlin
import com.jamybailly.phosphor.PhosphorIcons
import com.jamybailly.phosphor.regular.Star

Icon(PhosphorIcons.Regular.Star, contentDescription = "Add to watchlist")
```

Each weight is an object (`PhosphorIcons.Thin`, `Light`, `Regular`, `Bold`, `Fill`, `Duotone`) and each icon an extension
property on it, in the package of its weight (`com.jamybailly.phosphor.regular.Star`). Icons are built on first use and
cached; an app that ships with code shrinking keeps only the icons it references.

The library is on Maven Central. In the module that uses it (`mavenCentral()` must be among the repositories):

```kotlin
// build.gradle.kts, in commonMain dependencies or a single-platform module
implementation("com.jamybailly:phosphor-compose:0.1.0")
```

## Showcase

The showcase app browses every icon: search by name, pick a weight and a size, switch between light and dark. Click an
icon to copy the code that uses it, such as `PhosphorIcons.Regular.Star`; your IDE then adds the two imports.

<p align="center"><img src="docs/showcase.png" width="720" alt="The showcase on desktop"></p>

- Desktop: `./gradlew :showcase:desktop:run`
- Android: `./gradlew :showcase:android:installDebug`
- iOS: open `showcase/ios/iosApp.xcodeproj` in Xcode and run on a simulator

## Versions

| Library | Phosphor | Kotlin | Compose Multiplatform |
|---|---|---|---|
| 0.1.0 | 2.1.1 | 2.5.0 | 1.13.0 |

## Repository

- `phosphor-compose/`: the published library. `src/commonMain/kotlin/generated/` is generated: never edit it by hand.
- `generator/`: turns the Phosphor SVGs into Kotlin. Update with `scripts/update-icons.sh <phosphor-version>`.
- `showcase/`: desktop, Android and iOS app to browse the icons (`shared` Compose UI, `ios` Xcode host). Not published.
- [PUBLISHING.md](PUBLISHING.md): how a release reaches Maven Central.
- `gradle/verification-metadata.xml`: SHA-256 of every dependency; refresh with `scripts/update-verification-metadata.sh`.

## Licence

MIT, see [LICENSE](LICENSE). It covers both this code and the Phosphor icon designs.

The logo above and the showcase app icons are the `phosphor-logo` icon of the set (© Phosphor Icons, MIT).

The Xcode project in `showcase/ios` is adapted from the Compose Multiplatform iOS template by JetBrains, under the
[Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0). It is not part of the published library.
