package com.jamybailly.phosphor

/**
 * Entry point of the Phosphor icons, one object per weight. Each icon is an extension property in the package of its
 * weight, for example `com.jamybailly.phosphor.regular.Star`:
 *
 * ```
 * Icon(PhosphorIcons.Regular.Star, contentDescription = null)
 * ```
 */
public object PhosphorIcons {
    /** 1 px stroke at 16 px. */
    public object Thin

    /** 1.5 px stroke at 16 px. */
    public object Light

    /** The default weight. */
    public object Regular

    /** Heavy stroke. */
    public object Bold

    /** Solid shapes. */
    public object Fill

    /** Regular outline over a 20 % opaque fill. */
    public object Duotone
}
