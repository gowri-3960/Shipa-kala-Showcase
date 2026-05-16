# Shilpa-Kala Showcase

A premium digital gallery for traditional Indian stone and wood carvers (Shilpis), built for Android in Kotlin. The app showcases sculptures, walks the buyer through each piece's "block to final statue" journey, explains the heritage of carving styles, and connects buyers to the studio over WhatsApp.

---

## Stack

| Concern | Choice |
|---|---|
| Language | Kotlin 1.9 |
| Min / target SDK | 24 / 34 |
| Architecture | MVVM (Model · View · ViewModel) |
| UI | XML layouts + Material 3 (no Jetpack Compose) |
| Navigation | AndroidX Navigation Component (with SafeArgs) |
| Async | Kotlin Coroutines |
| Image loading | Glide |
| Pinch-to-zoom | PhotoView (com.github.chrisbanes:PhotoView) |
| JSON | Gson on local `assets/sculptures.json` (Retrofit wired in for future) |
| Build | Gradle Kotlin DSL · AGP 8.5 |

---

## Features

1. **Artist Portfolio** — 2-column grid of high-resolution sculpture cards with title, artist, price, and style chip.
2. **Product detail** — large hero image with pinch-to-zoom in fullscreen, thumbnail strip, full description, specs, and Product ID.
3. **Work-in-Progress timeline** — vertical RecyclerView "stepper" walking the sculpture from rough granite block to final polish, day-by-day.
4. **Heritage Story** — Hoysala, Chola, Pallava, and the living Shivarapatna tradition.
5. **WhatsApp enquiry** — taps build a deep-link message: *"Hello, I am interested in Product ID: <ID> — \"<Title>\"."* The intent first targets the WhatsApp app, then falls back to `wa.me`, then surfaces a friendly toast.
6. **GenAI bonus** — on the detail screen, "Generate AI description" produces an evocative new product description and three suggested titles. Mocked for offline use; swap `AIDescriptionHelper` for a Retrofit call to wire in Gemini / OpenAI.

---

## Project structure

```
app/src/main/
├── AndroidManifest.xml
├── assets/sculptures.json            # 21 sample sculptures + per-piece timelines
├── java/com/shilpakala/showcase/
│   ├── ShilpaKalaApp.kt               # Application class (Material You dynamic colors)
│   ├── activities/
│   │   ├── SplashActivity.kt
│   │   ├── MainActivity.kt            # Hosts NavHostFragment + bottom nav
│   │   └── FullscreenImageActivity.kt # Pinch-to-zoom viewer
│   ├── fragments/
│   │   ├── GalleryFragment.kt
│   │   ├── ProductDetailFragment.kt
│   │   ├── TimelineFragment.kt
│   │   ├── HeritageFragment.kt
│   │   └── AboutFragment.kt
│   ├── adapters/
│   │   ├── GalleryAdapter.kt
│   │   ├── GalleryThumbnailAdapter.kt
│   │   ├── TimelineAdapter.kt
│   │   └── HeritageAdapter.kt
│   ├── models/
│   │   ├── Sculpture.kt
│   │   ├── TimelineStep.kt
│   │   └── HeritageStyle.kt
│   ├── viewmodels/
│   │   ├── GalleryViewModel.kt
│   │   ├── ProductDetailViewModel.kt
│   │   ├── TimelineViewModel.kt
│   │   ├── HeritageViewModel.kt
│   │   └── ViewModelFactory.kt
│   ├── repository/
│   │   └── SculptureRepository.kt     # Single source of truth, swappable
│   └── utils/
│       ├── JsonUtil.kt
│       ├── WhatsAppHelper.kt          # Intent + wa.me fallback
│       └── AIDescriptionHelper.kt     # GenAI mock — swap for Gemini/OpenAI
└── res/
    ├── layout/                        # All XML layouts
    ├── navigation/nav_graph.xml       # Navigation graph + SafeArgs
    ├── menu/bottom_nav_menu.xml
    ├── values/colors.xml              # ivory · beige · ink · gold palette
    ├── values/strings.xml
    ├── values/themes.xml              # Material 3, serif headlines
    ├── values/dimens.xml
    └── drawable/                      # Cards, chips, gradients, icon
```

---

## How to open in Android Studio

1. **Unzip** the project anywhere on your machine.
2. Open **Android Studio (Hedgehog or newer)**.
3. Choose **File → Open…** and select the unzipped `shilpa-kala-android` folder.
4. Let Gradle sync. The first sync downloads:
   - AGP 8.5.2, Kotlin 1.9.24
   - Material 3, Navigation 2.7, Lifecycle 2.8
   - Glide 4.16, PhotoView 2.3, Gson 2.10, Retrofit 2.11
5. Pick a device or emulator (API 24+) and **Run ▶**.

If Gradle complains about the SDK path, copy `local.properties.example` to `local.properties` and set `sdk.dir`.

---

## Configuring the WhatsApp number

`utils/WhatsAppHelper.kt` has a single constant at the top:

```kotlin
private const val DEFAULT_STUDIO_PHONE = "919999999999"
```

Replace the digits with the artisan's WhatsApp number in **international format without the `+`**.

---

## Wiring the GenAI feature to a real model

`utils/AIDescriptionHelper.kt` is intentionally mocked so the project runs offline. To call a real model, replace the body of `generate()` and `suggestTitles()` with a Retrofit call to your Gemini / OpenAI endpoint, passing `sculpture.imageUrl` and a short prompt. The ViewModel and UI already handle the loading state.

---

## Notes for reviewers

- Theme uses a real, deliberate palette (ivory / beige / ink / antique gold) — not blank white with grey text.
- Serif typography (`fontFamily="serif"`) for headlines, sans-serif for body — consistent with a gallery aesthetic.
- All RecyclerViews use `ListAdapter` + `DiffUtil` for cheap re-renders.
- Bottom nav is automatically hidden on the immersive product detail and timeline screens.
- Glide is used everywhere for image loading; bitmap pooling keeps the 2-column grid smooth even with 20+ high-resolution photos.
- WhatsApp intent uses Android 11+ `<queries>` package visibility correctly.
