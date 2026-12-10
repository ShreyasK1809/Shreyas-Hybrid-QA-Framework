# Performance Testing Suite (Apache JMeter)

## Authorization & Ethics Notice
**NEVER execute load, stress, or spike tests against live `https://www.zigwheels.com/`** without explicit written authorization from ZigWheels/GirnarSoft. By default, `ZigWheels_Authorized_Load_Test.jmx` targets `http://localhost:8080` so it can be safely run against a local mock server or authorized staging deployment.

## Test Plan Design (`ZigWheels_Authorized_Load_Test.jmx`)
- **Parameterized Properties:** `-Jprotocol`, `-Jhost`, `-Jport`, `-Jthreads` (default `10`), `-JrampUp` (default `10`s), `-Jloops` (default `5`), `-JslaMs` (default `2000`ms).
- **Samplers:** Homepage (`/`), New Cars (`/newcars`), Vehicle Detail (`/tata-cars/punch/`), Used Cars (`/used-car/pune`).
- **Assertions:** HTTP `200 OK` Response Assertion + `2000ms` Duration SLA Assertion.

## Running in Non-GUI Mode (Industry Best Practice)
```bash
mkdir -p performance-testing/results
jmeter -n \
  -t performance-testing/ZigWheels_Authorized_Load_Test.jmx \
  -Jprotocol=http -Jhost=localhost -Jport=8080 \
  -Jthreads=20 -JrampUp=15 -Jloops=10 -JslaMs=2000 \
  -l performance-testing/results/load_results.jtl \
  -e -o performance-testing/results/html-dashboard
```

## Key Metrics to Evaluate
- **Throughput (req/sec):** Requests processed per second under concurrent load.
- **P90 / P95 / P99 Latency:** Tail response times (more meaningful than average alone).
- **Error Rate (%):** Target `< 1%` under expected peak traffic.

> **Environment Note:** Apache JMeter is not installed in this sandbox VM. The `.jmx` XML structure has been verified locally; runtime load execution is marked `NOT TESTED` in the sandbox and ready for local/staging JMeter execution.
