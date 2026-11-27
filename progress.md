# Portfolio: progress

Snapshot of 2026-11-27. Live site: https://rcolejnr.github.io/Portfolio/ (GitHub Pages, served from the
`production` branch, which holds the built web files). Source on `develop`.

Legend: ✅ done · 🟡 done but not built or checked · ⬜ to do · ⚠️ problem

---

## 1. Status

| Part | State |
|---|---|
| Content matches the final CV (Nov 2026) | 🟡 written, not built |
| Visual update (navy + orange, like the CV) | 🟡 written, not built |
| Resume button opens the CV PDF | 🟡 written; works only after deploying |
| Translations (EN, PT, RU) | 🟡 all new text in 3 languages; same keys in every file (254) |
| Committed | ⬜ everything below is uncommitted on `develop` |
| Deployed | ⬜ the live site still shows the old version |

**Nothing has been compiled yet**: check with `./gradlew :composeApp:wasmJsBrowserDevelopmentRun` (web)
or `./gradlew :composeApp:run` (desktop) before committing.

---

## 2. What changed (uncommitted)

### Content
- **Headline**: "Software Engineer · Mobile, Backend & Data"; new summary with both degrees (EN/PT/RU).
- **Hero facts**: MSc in AI · ITMO, BSc in Mechanical Engineering, Android · iOS · Go · Python.
- **Projects** (in this order):
  - E-Catalogs: games area, 77 instrumented tests, background sync and notifications, Keystore
    encryption added; GitHub + Google Play buttons.
  - ProductiveSocial: rewritten from the code (4 services, 2 Streamlit dashboards, KMP app, offline sync,
    credit ledger, LLM analysis); unbuilt parts (journal backend, social, notes, focus rooms) listed as
    roadmap. Link: github.com/ProductiveSocial.
  - Jujutsu Kaisen API (Go, net/http, JWT, middleware chain, rate limiting). Link: GitHub.
  - Go command-line tools (Pomo TUI, pScan, todo, walk, wc). **No link yet** (not on GitHub).
  - Data & Machine Learning (Snakemake/Nextflow pipelines, ETL, XGBoost predictor, ML course). Links: ML
    course and score predictor.
  - Viper Todo List (kept). Blank Space stays commented out (it's someone else's repo).
- **Experience**: Patres (Junior iOS, promoted from intern, CV bullets) and Byndyusoft. Energomash removed.
- **Education & Certifications**: ITMO (AI, thesis), BSTU (mechanical engineering, thesis graded
  excellent, scholarships, second degree), Stepik Go, Udemy "Android 11 Test-Driven Development" (2021).
- **Skills**: SQL replaces "Hilt" in languages; added Docker, FastAPI, PostgreSQL, ML, data pipelines,
  testing, security. Russian shown as "Advanced".
- **Contacts**: Gmail (was mail.ru), LinkedIn and GitHub added.

### Code
- `data/Project.kt`: `links: List<ProjectLink>` (any number of buttons; empty hides them) replaces `link`.
- `data/Experience.kt` (new): `Experience` and `Education`; `AppConstants.getExperience()` / `getEducation()`.
- `WorkExpCard.kt`: lists every job and an `EducationCard`; `HomeScreen` shows both.
- `ProjectDetailsScreen.kt`: link buttons from `project.links` (no more `projectId == "1"` case).
- `AppConstants.resumeUrl(locale)`: PT CV when the site is in Portuguese, EN otherwise.
- CVs moved to `composeApp/src/webMain/resources/` so the web build publishes them next to `index.html`.

### Visuals
- `PortfolioTheme.kt`: custom light/dark colour schemes (navy primary, orange secondary, green tertiary),
  `BrandColors`, typography tweaks.
- `Components.kt` (new): `SectionTitle` (orange underline), `Pill`, `Accent` (replaces hard-coded
  Cyan/Magenta/Green).
- Hero: filled Resume button, outlined GitHub; photo in a navy→orange frame.
- Project cards: gradient header, short description, three technology pills.
- Shared outlined card style (`InfoCard`) for skills, languages, experience, education.
- Header divider; navy gradient contact banner.
- New vector logos: `go_api.xml`, `go_cli.xml`, `data_ml.xml`, `linkedin.xml`.
- `index.html`: page title "Ricardo Miambo Júnior · Software Engineer", description, theme colour,
  orange loading spinner.

---

## 3. To do

### Before deploying
- [ ] Build and look at it (web and desktop; light/dark; EN/PT/RU; phone and wide screen).
- [ ] Commit on `develop`.
- [ ] Deploy: `./gradlew :composeApp:wasmJsBrowserDistribution`, then copy
  `composeApp/build/dist/wasmJs/productionExecutable/` to the `production` branch and push.
- [ ] Check the Resume button on the live site opens the right PDF in each language.

### Content and links
- [ ] Push `~/Projects/powerful-cli-in-go` to GitHub (without the built binaries and `.db` files), then add
  its link in `AppConstants.kt` (comment marks the place).
- [ ] Udemy course: confirm the exact certificate title.
- [ ] Older Portuguese strings are Brazilian ("aplicativo", "usuário"); new ones are European, like the CV.
- [ ] Replace the CVs in `webMain/resources/` whenever the CV changes (same file names).

### Linked repositories (recruiters will open them)
- [ ] ⚠️ **ProductiveSocial**: `env.render` / `.env` with production database passwords, JWT secrets and the
  internal API key are committed in the 4 public service repos. Rotate them on Render, stop tracking the
  files, consider cleaning the history. The portfolio links to this account.
- [ ] `Jujutsu-Kaisen-API`: remove the committed binary `cmd/jjk_api/jjk_api` and `jjkapi.db`; add `.gitignore`.
- [ ] `DD_2024_DATA`: rewrite the README ("I know nothing of Python…") and drop raw outputs (207 MB) before
  linking it.
- [ ] `IUD_2025`: fix the notebook's first cells, add a README before linking it.
- [ ] The CV calls the Go API "standard library only"; it also uses golang-jwt, the SQLite driver, rs/cors
  and x/time (the portfolio says "net/http, no framework", which is accurate).

### Later
- [x] E-Catalogs project text updated (2026-11-27): in-app trailers, CI/CD to Google Play, 84 UI tests, new feature
  entries 10–11, short description covers every area.
- [ ] E-Catalogs tablet support: update the project text when done.
