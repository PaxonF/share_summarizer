# Google Play Release Automation Setup

This repository includes two GitHub Actions workflows:
- [`.github/workflows/android.yml`](workflows/android.yml) — runs debug builds and unit tests on PRs and pushes to `main`.
- [`.github/workflows/release.yml`](workflows/release.yml) — builds a signed Android App Bundle (`.aab`) and uploads it to Google Play Console for `com.paxonf.sharesummarizer`.

## One-Time Setup

> **Note:** Google Play requires the very first release of an app to be uploaded manually through the Play Console UI before API uploads will work.

### 1. Create a Google Play API Service Account
1. Open **Google Cloud Console** and enable the **Google Play Android Developer API**.
2. Go to **IAM & Admin → Service Accounts → Create Service Account**.
3. Open the new service account → **Keys → Add Key → Create new key → JSON** and save the downloaded file (e.g., `play-service-account.json` — do **not** commit it).
4. In **Google Play Console → Users and permissions → Invite new users**, invite the service account email and grant **Release** permissions for `sumifAI` (testing tracks and/or production).

### 2. Add GitHub Actions Secrets
Set these five repository secrets (either in **GitHub → Settings → Secrets and variables → Actions** or via the `gh` CLI):

```bash
# Base64-encode your Play Store upload keystore (macOS)
base64 -i /path/to/your-upload-key.jks | gh secret set KEYSTORE_BASE64

# Keystore credentials
gh secret set KEYSTORE_PASSWORD
gh secret set KEY_ALIAS
gh secret set KEY_PASSWORD

# Raw JSON key downloaded from Google Cloud Console
gh secret set PLAY_SERVICE_ACCOUNT_JSON < /path/to/play-service-account.json
```

## Cutting a Release

Remember that Google Play requires a **strictly increasing `versionCode`** for every upload. Bump `versionCode` (and `versionName`) in `app/build.gradle.kts`, or pass overrides when triggering manually.

### Option A: Push a version tag (publishes to `alpha` / Closed testing - Alpha)
```bash
git tag v1.9.0
git push origin v1.9.0
```
This builds a signed `.aab`, uploads it to the `alpha` (*Closed testing - Alpha*) track, and creates a GitHub Release with auto-generated notes.

### Option B: Manual trigger (choose track, status, or dry-run)
Run from the **GitHub → Actions → Release to Google Play → Run workflow** button or via CLI:

```bash
# Dry-run: verifies signing and attaches the AAB artifact without uploading to Play Console
gh workflow run release.yml -f dry_run=true

# Upload a draft release to production with release notes
gh workflow run release.yml \
  -f track=production \
  -f status=draft \
  -f version_code=9 \
  -f version_name=1.9.0 \
  -f release_notes="Updated to latest Gemini models."
```

### Option C: Promote / assign an existing `versionCode` to another track
Google Play does not allow re-uploading a `.aab` with an already-used `versionCode`. To publish the exact same build to another track (e.g. `alpha` → `internal` or `alpha` → `production`), use [`.github/workflows/promote.yml`](workflows/promote.yml):

```bash
gh workflow run promote.yml \
  -f version_code=9 \
  -f track=internal \
  -f status=completed \
  -f release_name=1.9-alpha \
  -f release_notes="Updated to latest Gemini 4 and Gemini 3.8 Flash models."
```
