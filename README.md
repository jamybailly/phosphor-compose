# phosphor-compose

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

The library is not on Maven Central yet. Until then, use it from a clone with a composite build:

```kotlin
// settings.gradle.kts of the app
includeBuild("../phosphor-compose")
// module build file
implementation("com.jamybailly:phosphor-compose")
```

## Versions

| Library | Phosphor | Kotlin | Compose Multiplatform |
|---|---|---|---|
| 0.1.0 | 2.1.1 | 2.5.0 | 1.13.0 |

## Repository

- `phosphor-compose/`: the published library. `src/commonMain/kotlin/generated/` is generated: never edit it by hand.
- `generator/`: turns the Phosphor SVGs into Kotlin. Update with `scripts/update-icons.sh <phosphor-version>`.
- `showcase/`: desktop, Android and iOS app to browse the icons (`shared` Compose UI, `ios` Xcode host). Not published.
- [PUBLISHING.md](PUBLISHING.md): how a release reaches Maven Central.

## Licence

MIT, see [LICENSE](LICENSE). It covers both this code and the Phosphor icon designs.

The Xcode project in `showcase/ios` is adapted from the Compose Multiplatform iOS template by JetBrains, under the
[Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0). It is not part of the published library.
