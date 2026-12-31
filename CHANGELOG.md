# Changelog

## [Unreleased]

### Fixed
- Fixed empty xAL 2.0 `PostOffice` and `PostalCode` elements being written to xAL 3.0, which is not valid.
- Fixed the name of an xAL 2.0 `PostOffice` being lost if the address also has a `PostBox`.

## [3.0.1] - 2026-12-27

### Changed
- Updated xml-objects to 3.0.1.

## [3.0.0] - 2026-11-23

### Changed
- **Breaking:** Java 21 is now the minimum required version for using xal-objects.

### Fixed
- Fixed reading of the xAL 2.0 `ValidToDate` attribute of `AddressDetails`, which overwrote the valid-from date.
- The xAL 2.0 `Type` attribute of `DependentThoroughfare` is now written.

## [2.1.0] - 2026-08-23

### Changed
- **Breaking:** `XALConstants` now uses the official xAL 2.0 XML schema location from the OASIS schema repository.
- Updated xml-objects to 2.0.2.

## [2.0.1] - 2026-04-16

### Changed
- Updated xml-objects to 2.0.1.

## [2.0.0] - 2026-03-31

### Changed
- **Breaking:** Updated xml-objects to 2.0.0.
- Removed the `CopyBuilder` class and the entire `org.xmlobjects.util.copy` package in favor of the
  standalone [object-copier](https://github.com/xmlobjects/object-copier) library, which provides a more powerful and flexible copy framework.

## [1.3.0] - 2025-12-29

### Changed
- Replaced the external `Attributes` class with `GenericAttributes` for storing non-xAL attributes, resolving
  serialization issues with `Attributes`. [#4](https://github.com/xmlobjects/xal-objects/issues/4)
- Removed `Copyable` interface from `XALObject`.
- Updated xml-objects to 1.3.0.

## [1.2.0] - 2025-11-20

### Changed
- Updated xml-objects to 1.2.0.

## [1.1.6] - 2025-09-27

### Changed
- Updated xml-objects to 1.1.6.

## [1.1.5] - 2025-03-02

### Changed
- Updated xml-objects to 1.1.5.

## [1.1.4] - 2025-01-19

### Changed
- Updated xml-objects to 1.1.4.
- Updated Gradle to 8.12.

## [1.1.2] - 2024-12-01

### Changed
- Updated xml-objects to 1.1.2.

## [1.1.1] - 2024-07-15

### Changed
- Updated xml-objects to 1.1.1.

## [1.1.0] - 2024-01-29

### Changed
- **Breaking:** Java 17 is now the minimum required version for using xal-objects.

## [1.0.4] - 2023-11-03

### Fixed
- Deep-copying of `AddressObjects` using the `CopyBuilder` from xml-objects failed in case the
  `otherAttributes` field was used for the address object.
- Fixed `XALWalker` to visit `FreeTextAddress` objects.

## [1.0.3] - 2023-04-04

### Changed
- Updated xml-objects to 1.0.3.

## [1.0.2] - 2023-02-06

### Changed
- Updated xml-objects to 1.0.2.

## [1.0.1] - 2022-09-08

### Changed
- Updated xml-objects to 1.0.1.

## [1.0.0] - 2022-08-20

This is the initial release of xal-objects.

[Unreleased]: https://github.com/xmlobjects/xal-objects/compare/v3.0.1...HEAD
[3.0.1]: https://github.com/xmlobjects/xal-objects/releases/tag/v3.0.1
[3.0.0]: https://github.com/xmlobjects/xal-objects/releases/tag/v3.0.0
[2.1.0]: https://github.com/xmlobjects/xal-objects/releases/tag/v2.1.0
[2.0.1]: https://github.com/xmlobjects/xal-objects/releases/tag/v2.0.1
[2.0.0]: https://github.com/xmlobjects/xal-objects/releases/tag/v2.0.0
[1.3.0]: https://github.com/xmlobjects/xal-objects/releases/tag/v1.3.0
[1.2.0]: https://github.com/xmlobjects/xal-objects/releases/tag/v1.2.0
[1.1.6]: https://github.com/xmlobjects/xal-objects/releases/tag/v1.1.6
[1.1.5]: https://github.com/xmlobjects/xal-objects/releases/tag/v1.1.5
[1.1.4]: https://github.com/xmlobjects/xal-objects/releases/tag/v1.1.4
[1.1.2]: https://github.com/xmlobjects/xal-objects/releases/tag/v1.1.2
[1.1.1]: https://github.com/xmlobjects/xal-objects/releases/tag/v1.1.1
[1.1.0]: https://github.com/xmlobjects/xal-objects/releases/tag/v1.1.0
[1.0.4]: https://github.com/xmlobjects/xal-objects/releases/tag/v1.0.4
[1.0.3]: https://github.com/xmlobjects/xal-objects/releases/tag/v1.0.3
[1.0.2]: https://github.com/xmlobjects/xal-objects/releases/tag/v1.0.2
[1.0.1]: https://github.com/xmlobjects/xal-objects/releases/tag/v1.0.1
[1.0.0]: https://github.com/xmlobjects/xal-objects/releases/tag/v1.0.0