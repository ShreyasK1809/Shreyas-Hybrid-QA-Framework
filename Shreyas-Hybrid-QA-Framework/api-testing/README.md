# API Testing Suite (Postman)

## Scope & Ethical Policy
ZigWheels does not publish an official public REST API. To respect site terms and avoid inventing undocumented private endpoints, this folder provides:
1. **Read-only Public HTTP Health Checks** against verified ZigWheels web routes (`/`, `/newcars`, `/newbikes`, `/used-car/pune`, `/tata-cars/punch/`, and a negative `404` route check).
2. **Authorized Public JSON REST API Contract Tests** against `https://jsonplaceholder.typicode.com` demonstrating `GET`, `POST`, JSON schema assertions, and `404` negative validation.

## Files
- `ZigWheels_Public_HTTP_Health_And_API_Collection.postman_collection.json`
- `ZigWheels_QA.postman_environment.json`

## How to Run
### Option 1: Postman Desktop App
1. Open Postman and click **Import**.
2. Import both JSON files from `api-testing/`.
3. Select the **ZigWheels QA Environment** in the top-right dropdown.
4. Click **Run collection** to execute all 9 requests and review test assertions.

### Option 2: CLI via Newman (CI/CD Ready)
```bash
newman run api-testing/ZigWheels_Public_HTTP_Health_And_API_Collection.postman_collection.json \
  -e api-testing/ZigWheels_QA.postman_environment.json \
  --reporters cli,junit
```
> **Environment Note:** `newman` is not pre-installed in the sandbox VM, so JSON schema validity was verified locally; runtime execution is marked `NOT TESTED` in the sandbox and ready for execution in Postman Desktop or CI.
