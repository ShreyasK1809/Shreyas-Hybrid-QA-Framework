# Phase 2: Manual Testing Strategy & Test Plan

**Project:** ZigWheels Hybrid QA Automation Framework

**Target Application:** https://www.zigwheels.com/

**Version:** 1.0

**Date:** December 11, 2026

**Companion Workbook:** `test-documentation/ZigWheels_Test_Documentation.xlsx`

## 1. Test Plan Overview

### 1.1 Objective

Validate the functional accuracy, user interface integrity, cross-browser compatibility, and end-to-end user journeys of the ZigWheels web platform (`https://www.zigwheels.com/`) based strictly on features verified during Phase 1 reconnaissance. This strategy establishes the manual testing baseline, test design techniques, and traceability that directly feed into Phase 3–4 Java/Selenium TestNG automation.

### 1.2 Scope of Testing

| Area | In Scope | Out of Scope | 
| ----- | ----- | ----- | 
| **Core Modules** | Homepage & Header Navigation, Global Search & Auto-Suggestions, New Cars (`/newcars`), New Bikes (`/newbikes`), Scooters (`/scooters`), Used Cars (`/used-car`), Vehicle Detail Page (e.g., `/tata-cars/punch/`), Vehicle Comparison (`/bikes/comparison/`, `/compare-cars`), Login/Register OAuth Modal | Third-party ad networks, external dealer/partner redirects, backend CMS/admin tools | 
| **Authentication & Lead Forms** | Opening/closing Login modal, verifying OAuth buttons (`Google`, `Facebook`, `Apple`), client-side form validation where publicly accessible | Completing OAuth login with real credentials/2FA, submitting mobile OTP on `View Seller Details`, submitting live dealer lead/offer forms | 
| **Non-Functional & Advanced** | Cross-browser UI verification (Chrome, Firefox, Edge), responsive viewport checks, Postman API tests (authorized/public endpoints), local mock MySQL/JDBC validation, JMeter plan on authorized/local endpoints | Load-testing live `zigwheels.com`, unauthorized private API probing, production database access | 

### 1.3 Test Environment & Tooling

* **Target URL:** `https://www.zigwheels.com/` (Production — read-only, non-destructive testing)

* **Desktop Browsers:** Google Chrome / Chromium (latest), Mozilla Firefox (latest), Microsoft Edge (latest)

* **Viewport / Mobile Note:** Desktop browser DevTools emulation checks responsive CSS layout only; it is **not** a substitute for real iOS/Android device testing (touch gestures, hardware keyboards, mobile network throttling).

* **Test Management Artifacts:** `ZigWheels_Test_Documentation.xlsx` (Test Scenarios, Detailed Test Cases, BVA/EP/Decision Tables, RTM).

## 2. Testing Methodologies & Techniques

| Testing Type | How It Is Applied to ZigWheels | 
| ----- | ----- | 
| **Smoke Testing** | Rapid build-verification suite (homepage load, header menus, global search suggestions, New Cars/Bikes/Used Cars page accessibility, Compare Bikes page load, Login modal open). | 
| **Sanity Testing** | Targeted checks after a localized UI/navigation change (e.g., Used Cars city modal or Vehicle Detail sticky tabs). | 
| **Functional Testing** | Verifying core business logic: tab switching (`Popular`, `Latest`, `Upcoming`), brand/budget/fuel/transmission filters, sorting, variant filtering, and side-by-side comparison. | 
| **Positive Testing** | Valid user inputs and expected paths (e.g., searching `"Honda"`, selecting `"Pune"` in Used Cars, comparing 2 valid bikes). | 
| **Negative Testing** | Invalid or unexpected inputs (e.g., gibberish search `"zzzzxxxx9999"`, empty search submission, comparing with 0 or 1 bike selected, invalid city name in Used Cars modal, selecting duplicate bike in comparison). | 
| **UI Testing** | Brand logo visibility, broken image detection (`naturalWidth > 0`), header/dropdown alignment, sticky tab visibility on scroll, currency format (`Rs.` / `₹`), modal dismissal, and notification/overlay handling. | 
| **Integration Testing** | Cross-module handoffs: Homepage search suggestion -> Vehicle Detail page; New Bikes listing card -> Bike Detail -> Compare tab; Used Cars City Modal -> URL slug (`/used-car/Pune`) & sidebar city filter sync. | 
| **End-to-End (E2E) Testing** | Complete user journeys from entry to decision: Search-to-Specs (UJ-01), New Bikes Discovery (UJ-02), Vehicle Detail Deep-Dive (UJ-03), Used Cars City + Multi-Filter + Reset (UJ-04), Bike Comparison + `Hide Common Features` (UJ-05), Auth Modal Smoke (UJ-06). | 
| **Regression Testing** | Full automated + manual suite covering all 9 verified modules to ensure new releases do not break existing flows. | 
| **Boundary Value Analysis (BVA)** | Testing exact edges: Compare Bikes vehicle count (`0`, `1`, `2`, `3`, `4` attempts), Global Search input length (`0`, `1`, `2`, `50`, `100+` chars), Used Cars budget boundaries (Min = Max, Min > Max), Variant budget slider extremes. | 
| **Equivalence Partitioning (EP)** | Partitioning inputs into valid/invalid classes: Search terms (valid brand, valid model, partial keyword, numeric-only, special characters, whitespace); Fuel types (`Petrol`, `Diesel`, `CNG`, `Electric`, `Hybrid`); Cities (popular city, tier-2 city, non-existent city). | 
| **Decision Table Testing** | Multi-condition rule matrices for: (a) Bike Comparison button enablement/validation (Bike 1 selected × Bike 2 selected × Duplicate check), and (b) Used Cars multi-filter combinations (City × Fuel × Transmission × Clear All). | 
| **Exploratory Testing** | Time-boxed 30-minute charters investigating edge behaviors: rapid tab switching, browser Back/Forward state preservation, Google One Tap / ad banner click interception, and viewport resizing. | 
| **Cross-Browser Testing** | Executing core smoke and UI checks across Chrome, Firefox, and Edge to verify CSS layout, dropdown hover behavior, modal rendering, and JS filter execution. | 

## 3. Exploratory Testing Charters

1. **Charter EXP-01 (Popup & Overlay Resilience — 30 min):** Explore Homepage, `/used-car`, and `/tata-cars/punch/` in a fresh browser profile to observe notification prompts, city modals, Google One Tap overlays, and ad slots; verify whether any overlay blocks primary CTAs or navigation menus.

2. **Charter EXP-02 (Filter State & Browser History — 30 min):** Apply 3+ filters on `/used-car/Pune`, sort by `Price: Low to High`, open a listing or refresh the page, and press Browser Back; verify filter persistence and `Clear All` recovery.

3. **Charter EXP-03 (Comparison Edge Cases — 30 min):** Attempt comparing identical bikes, swapping Bike 1 mid-comparison, toggling `Hide Common Features` on/off, and navigating directly to `/compare-cars` vs. clicking `Car Comparisons` from a vehicle detail page.

## 4. Entry Criteria, Exit Criteria & Defect Management

### 4.1 Entry Criteria

* Phase 1 Website Reconnaissance completed and reviewed.

* Target website (`https://www.zigwheels.com/`) is publicly reachable (HTTP 200).

* Test scenarios, test cases, and RTM reviewed and approved.

### 4.2 Exit Criteria

* 100% of planned Smoke and P1 Critical/High test cases executed.

* Zero open Blocker/Critical defects in core navigation, search, listing, or detail flows (or documented as known live-site limitations).

* Test execution report and evidence (screenshots, logs) archived with honest statuses (`PASS`, `FAIL`, `BLOCKED`, `NOT TESTED`).

### 4.3 Severity & Priority Classification

* **Severity:** `Critical` (core flow unusable/page crash), `High` (major feature broken without workaround), `Medium` (feature degraded with workaround), `Low` (minor UI/text issue).

* **Priority:** `P1 - High` (fix/verify immediately — smoke & core journeys), `P2 - Medium` (important regression coverage), `P3 - Low` (cosmetic/nice-to-have).

### 4.4 Defect Lifecycle

`New` -> `Assigned` -> `Open / In Progress` -> `Fixed` -> `Pending Retest` -> `Verified / Closed` (or `Reopened` if issue persists; `Deferred` / `Duplicate` / `Not a Bug` where applicable).

## 5. Risks & Mitigations

1. **Dynamic Live Data:** Vehicle prices, counts, and launch dates change frequently on production. **Mitigation:** Validate formats, non-empty values, and relative filter/sort logic rather than hardcoding static prices.

2. **Third-Party Overlays & Ads:** Notification prompts, Google One Tap, and ad banners can intercept clicks. **Mitigation:** Disable browser notifications in automation profiles and handle modals explicitly.

3. **OAuth / OTP Restrictions:** Social login and seller-details OTP cannot be bypassed. **Mitigation:** Restrict testing to UI modal presence and graceful dismissal.