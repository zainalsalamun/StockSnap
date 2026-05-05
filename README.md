# StockSnap

Native Android Jetpack Compose MVP design for fast warehouse inventory scanning.

## Brand

- Tagline: Scan. Simpan. Selesai.
- Primary: `#2563EB`
- Secondary: `#10B981`
- Background: `#F9FAFB`
- Text: `#111827`

## Current Scope

- Home screen with primary navigation and inventory metrics.
- Scan screen mockup with camera area, detected barcode state, bottom sheet form, and quantity stepper.
- Inventory screen with search, filter chips, product rows, and export entry point.
- Detail screen with editable product fields and scan history.
- Export screen for CSV/share flow.
- Local Room database with Product and Scan History tables.
- MVVM + Repository pattern for local insert, update, delete, search, sort, and duplicate barcode quantity merge.

The next implementation step is replacing the mock scan barcode with CameraX/ML Kit barcode scanning, vibration, sound, and real CSV file sharing.
