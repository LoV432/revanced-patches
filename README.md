# 👋🧩 LoV432 Morphe Patches

Morphe patches by LoV432.

## ❓ About

Patches for apps I like.


### How to use these patches

In Morphe Manager, add a patch source with this url:

```
https://raw.githubusercontent.com/LoV432/revanced-patches/morphe/patches-bundle.json
```

These patches live on the `morphe` branch of this repo, so the one-click "Add to Morphe" link
(which only works for `main` and `dev` branches) cannot be used.

## 🩹 Patches list

<!-- PATCHES_START -->
> **[v1.0.0-morphe.1](https://github.com/LoV432/revanced-patches/releases/tag/morphe-v1.0.0-morphe.1)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`morphe`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**1 patch** across **1 app**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**nzb360**](PATCHES.md#nzb360-comkevinforemannzb360) | 1 | — | [`com.kevinforeman.nzb360`](https://play.google.com/store/apps/details?id=com.kevinforeman.nzb360) |
<!-- PATCHES_END -->

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

LoV432 Morphe Patches are licensed under the [GNU General Public License v3.0](LICENSE)
