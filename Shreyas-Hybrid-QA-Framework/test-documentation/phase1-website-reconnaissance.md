# Phase 1: Environment Audit & Website Reconnaissance Report

**Project:** ZigWheels Hybrid QA Automation Framework

**Target Application:** <https://www.zigwheels.com/>

**Date:** December 11, 2026

**Scope:** Read-only live inspection of ZigWheels and local sandbox environment audit (no code written yet).

## 1. Execution Environment Audit

| Component | Required Stack | Current Sandbox Status | Impact & Action Plan | 
| ----- | ----- | ----- | ----- | 
| **OS / Architecture** | Linux / Cross-platform | Linux Debian 12 (bookworm), `x86_64` | Ready | 
| **Java** | Java 21 (JDK) | OpenJDK **17.0.21.1** JRE only (`javac` not found) | **GAP:** Needs JDK 21 installed (or internet access enabled to install JDK 21) before Phase 3 compilation. | 
| **Build Tool** | Apache Maven | `mvn` not installed; `~/.m2/repository` absent | **GAP:** Needs Maven + outbound network access to download Maven Central dependencies (Selenium, TestNG, Apache POI, Extent Reports, Log4j2). | 
| **Browser (Chrome)** | Google Chrome | `/usr/bin/google-chrome` & `/usr/bin/chromium` (`156.0.8078.114`) | Ready for headless Chrome/Chromium execution. | 
| **ChromeDriver** | Matching ChromeDriver | `/usr/bin/chromedriver` (`156.0.8078.114`) | Exact version match with Chromium! | 
| **Firefox / Edge** | Firefox & Edge | `firefox`, `geckodriver`, `microsoft-edge`, `msedgedriver` not installed | Framework will support Chrome, Firefox, and Edge via `WebDriverFactory` + GitHub Actions CI, while local sandbox runs verify Chrome/Chromium. | 
| **Version Control** | Git | `git version 2.39.5` | Ready | 
| **DB / API / Perf CLI** | MySQL, JMeter, Newman | `mysql`, `sqlite3`, `jmeter`, `newman` not installed | Artifacts (SQL scripts, JDBC utility, Postman collections, JMeter `.jmx`) will be authored and documented; local execution requires those tools or CI/local machine execution. | 
| **Sandbox Network** | Outbound access for Maven & live tests | Currently disabled in VM sandbox | Will request VM internet access (`request_internet_access`) when entering Phase 3 so Maven can resolve dependencies and Selenium can test live pages. | 

## 2. Website Functionality Inventory (Verified Live)

All features below were directly observed on `https://www.zigwheels.com/` during read-only inspection on December 11, 2026.

### Module 1: Homepage & Global Header (`https://www.zigwheels.com/`)

* **Top Navigation Bar:** ZigWheels brand logo, 5 primary menu items (`NEWS & REVIEWS`, `NEW CARS`, `NEW BIKES`, `SCOOTERS`, `MORE`), global search input (`Search car or bike`), and top-right Profile/Login icon.

* **Navigation Dropdowns:**

  * `NEWS & REVIEWS`: Auto News, Expert Reviews, User Reviews (verified via site navigation structure; partially covered by browser notification prompt during live homepage load).

  * `NEW CARS`: Search New Cars, Latest Cars, Popular Cars, Upcoming Cars, Electric Cars, Car Comparisons, Car Dealers, Car Offers & Discounts.

  * `NEW BIKES`: Search New Bikes, Latest Bikes, Popular Bikes, Upcoming Bikes, Electric Bikes, Bike Comparisons, Bike Dealers, Bike Offers & Discounts.

  * `SCOOTERS`: Search New Scooters, Popular Scooters, Upcoming Scooters, Electric Scooters.

  * `MORE`: Used Cars, Forum.

* **Hero Section:** Promotional carousel banner with overlaid *"Find Your Dream Car or Bike"* search bar.

* **Discovery Widgets:**

  * *Browse Cars By*: Budget, Brand, Fuel Type, Transmission, Seating Capacity.

  * *Browse Bikes By*: Budget, Mileage, Displacement.

  * *Latest Auto Updates*: Latest, Reviews, Videos, Web Stories.

  * *New Cars in India*: Popular, Latest, Upcoming tabs.

  * *New Cars By Fuel Type*: Best Mileage, Electric, CNG, Hybrid.

  * *New Cars By Body Type*: SUV, Hatchback, Sedan, MUV, Luxury.

  * *Popular Cars Comparison* cards.

* **City Selection:** Not present in the homepage global header; triggered contextually on `/used-car` (modal) and vehicle detail pages (location pin / on-road price selector).

### Module 2: Global Search & Auto-Suggestions

* Clicking the header search bar reveals **Related & Popular Searches** (e.g., *Tata Punch*, *Mahindra XUV700*, *MG Astor*, *Ola S1 Pro*, *Kia Sonet*, *Maruti Baleno*).

* Typing a keyword (verified with `"Honda"`) dynamically populates live auto-suggestions across categories: `Honda Bikes`, `Honda Scooters`, `Honda Cars`, `Honda Activa`, `Honda ADV 160`, `Honda Alpha`, `Honda SP125`, with a scrollable suggestion list.

### Module 3: New Cars (`/newcars`)

* **Listing Tabs:** `Popular`, `Latest`, `Upcoming` (`Electric Cars` via dropdown).

* **Browse & Filter Controls:**

  * Budget brackets (under 4 Lakh up to above 40 Lakh)

  * Body Type (SUV, Hatchback, Sedan, MUV, Luxury, Safest, Fastest)

  * Fuel Type (Diesel, Petrol, CNG, Electric, Hybrid)

  * Seating Capacity (2–9 Seater)

  * Transmission (Automatic, Manual)

  * Top Car Brands grid & **Advanced Search** link.

### Module 4: New Bikes (`/newbikes`)

* **Listing Tabs:** `Popular`, `Latest`, `Upcoming` (`Electric Bikes` via `/newbikes/electric-bikes`, `Upcoming Bikes` by brand e.g. `/upcoming-royal-enfield-bikes`).

* **Browse & Filter Controls:**

  * Budget brackets (under 70,000 up to above 5 Lakh)

  * Mileage brackets (e.g., 30–50 kmpl, 50–70 kmpl)

  * Engine Displacement (up to 100cc through above 1800cc)

  * Body Style (Cruiser, Commuter, Sports, Electric, Super, Adventure, Cafe Racer, Sports Naked, Moped, Electric Cycles, Scooters, Fastest)

  * Top New Bike Brands, Make/Model search widget, and **Advanced Search** link.

### Module 5: Scooters (`/scooters`)

* **Listing Tabs:** `Popular`, `Latest`, `Upcoming` (top) plus `Electric` and `Mileage` tabs (lower section).

* **Browse & Filter Controls:** Budget (under 40,000, 70,000, 1 Lakh), Top Scooter Brands, Make/Model search widget, and **Advanced Search** link.

### Module 6: Used Cars (`/used-car`, `/used-car/<City>`)

* **City Selector Modal:** Automatically opens on `/used-car` with `All cities`, `Enter Your City` search box, and 20 `MOST POPULAR CITIES` (Mumbai, Delhi, Bangalore, Pune, etc.).

* **Sorting:** `Sort By` dropdown (`Relevancy`, `Recency`, `Kms Driven: Low to High / High to Low`, `Model year: Old to New / New to Old`, `Price: Low to High / High to Low`).

* **Sidebar Filters:** `City Name`, `Price Range` (Min/Max dropdowns + preset ranges), `Brand and Model`, `Km Driven`, `Fuel Type`, `Model Year`, `Colour`, `Body Type`, `Transmission`, and `Clear All`.

* **Listing Cards:** Display photo count, title, price, savings badge, fuel type, Kms driven, model year, transmission, body type, and `View Seller Details` CTA (OTP-gated).

### Module 7: Vehicle Detail Page (Verified on `/tata-cars/punch/`)

* **Sticky Section Tabs:** `Overview`, `Price & Variants`, `Specs`, `Colours`, `Images`, `Compare`, `Videos`, `Reviews`, `FAQs`, `Q&A`, `Offers`, `More` (`Dealers`, `News`, `Services`, `Brochures`).

* **Overview & Pricing:** City-aware on-road price range (e.g., Pune: Rs. 7.04 Lakh – Rs. 12.75 Lakh), `View December Offers` CTA, User Rating & review count + `Write a Review`, monthly EMI summary.

* **Media Gallery:** Image carousel with quick toggles for `Colours`, `Images`, `360° view`, and `Videos`.

* **Key Highlights & Specifications:** *"At a glance"* summary (Safety Rating, Engine, Power/Torque, Fuel Type, Transmission), On-Road Price city comparison table, `Top Specs & Features`.

* **Variants Table & Filters:** Filterable by Fuel (`Petrol`, `CNG`), Gearbox (`Manual`, `Automatic`), and Ex-Showroom Budget slider; each variant row offers `Get Offers` and `Compare` checkboxes.

* **Interactive Tools:** Sidebar `EMI calculator` widget and `Brochure` PDF download link.

### Module 8: Vehicle Comparison (`/bikes/comparison/` & `/bike-comparison/<model1>-vs-<model2>`)

* **Selection Flow:** Supports comparing up to **3 vehicles** (`Add Bike 1`, `Add Bike 2`, optional `+ Add more Bike to compare`). Clicking a slot opens a **Select Brand/Model** modal with a `Search Brand/Model` input.

* **Comparison Result View:** Editorial summary, side-by-side vehicle cards with swap/edit icons, variant selector dropdowns, prices, EMI links, `View Offers` buttons, `Hide Common Features` checkbox toggle, and structured **Key Highlights** & detailed specification tables.

* **Note on Compare Cars (`/compare-cars`):** Exists and is indexed (`Pick up to 3 cars`), but navigating to it from `/tata-cars/punch/` stayed on the detail page during live inspection; will be verified via direct navigation during automation.

### Module 9: Authentication Modal (Login / Register)

* Triggered by the top-right Profile icon (`Login/Register to ZigWheels`).

* Displays **OAuth-only** sign-in buttons: `Facebook`, `Apple`, `Google`.

* No native username/email + password form fields exist in the modal.

## 3. Core End-to-End User Journeys

1. **UJ-01 — Search-to-Detail Discovery:** Homepage -> Click global search -> Type `"Honda"` -> Verify live auto-suggestions -> Select a vehicle/brand -> Verify listing or vehicle detail page loads with title, price, and images.

2. **UJ-02 — New Bikes Discovery & Filtering:** Homepage -> Hover/click `NEW BIKES` -> Open `Upcoming Bikes` or `New Bikes` -> Switch tabs (`Popular` / `Latest` / `Upcoming`) or filter by Brand/Budget -> Open a bike detail page -> Verify price and specifications.

3. **UJ-03 — Vehicle Detail Deep-Dive:** Open a car detail page (e.g., Tata Punch) -> Verify Overview price, media gallery, sticky tabs (`Specs`, `Colours`, `Images`, `Price & Variants`) -> Apply Variant filter (Fuel/Gearbox) -> Verify filtered variants update.

4. **UJ-04 — Used Cars City & Attribute Filtering:** Open `MORE` -> `Used Cars` -> Select a popular city (e.g., `Pune` or `Mumbai`) from modal -> Verify city URL and listing count -> Apply Fuel/Price/Transmission filters and `Sort By` -> Verify listings update and `Clear All` resets filters.

5. **UJ-05 — Side-by-Side Bike Comparison:** Navigate to `NEW BIKES` -> `Bike Comparisons` -> Select 2 bikes via modal search -> Click `Compare Bikes` -> Verify side-by-side cards, prices, specification table, and `Hide Common Features` toggle.

6. **UJ-06 — Authentication Modal Smoke Check (Non-Destructive):** Homepage -> Click Profile/Login icon -> Verify `Login/Register to ZigWheels` modal opens with `Google`, `Facebook`, and `Apple` buttons -> Close modal cleanly.

## 4. Testable vs. Out-of-Scope / Restricted Functionality

| Category | In Scope (Automatable Safely) | Out of Scope / Restricted (Do Not Automate) | 
| ----- | ----- | ----- | 
| **Navigation & Homepage** | Header menus, dropdown links, logo home link, homepage tabs, footer links | Third-party display ads and external affiliate links | 
| **Search & Filters** | Global search auto-suggestions, invalid/gibberish search handling, New Cars/Bikes/Scooters category filters, Used Cars city/fuel/price/sort filters | Rate-intensive scraping or high-concurrency requests | 
| **Vehicle Details & Compare** | Title, price display, sticky tab navigation, variant filters, image load verification (`naturalWidth > 0`), EMI calculator UI, Bike/Car comparison & `Hide Common Features` toggle | Submitting real dealer lead forms (`View Offers` / `Get Offers` lead capture) | 
| **Authentication & OTP** | Opening Login/Register modal, verifying OAuth buttons (`Google`, `Facebook`, `Apple`), closing modal | Full OAuth login (blocked by Google/Facebook/Apple automation policies & 2FA), Mobile OTP verification on `View Seller Details` | 
| **API / DB / Performance** | Public/authorized mock endpoints (Postman), local mock MySQL/JDBC schema validation, JMeter plan targeting local/authorized endpoints | Unauthorized private ZigWheels APIs, production DB access, load-testing live `zigwheels.com` | 

## 5. Limitations, Risks & Automation Engineering Observations

1. **Popups & Overlays:**

   * Browser notification prompt (`Show notifications`) overlays the top navigation dropdowns — **Mitigation:** Configure `--disable-notifications` in ChromeOptions / EdgeOptions and disable web notifications in FirefoxProfile.

   * Automatic city modal on `/used-car` blocks page interaction until dismissed or selected — **Mitigation:** Dedicated `selectCity()` / `dismissCityModal()` method in `UsedCarsPage`.

   * Google One Tap sign-in iframe appears on vehicle detail pages — **Mitigation:** Avoid top-right overlapping clicks; use explicit waits and JS fallback click if intercepted.

2. **Dynamic Content & Ad Shifts:**

   * Vehicle prices, launch dates, and popular listings change frequently; ad banners can shift layout height — **Mitigation:** Assert structural validity (non-empty price format matching `Rs.`/`₹`, non-zero listing counts, loaded images) rather than hardcoding fragile daily prices.

3. **Environment Constraints:**

   * Local sandbox currently has OpenJDK 17 JRE (no `javac`, no Java 21, no Maven) and offline VM execution. Before Phase 3 code compilation and execution, we will need VM internet access (or local JDK 21 + Maven setup) to compile and run `mvn clean test` directly.

4. **Compliance & Ethics:**

   * No CAPTCHA or bot-block was encountered during read-only inspection. All tests will remain read-only, respect reasonable pacing, and avoid submitting spam lead forms or bypassing authentication.