-- =============================================================================
-- Database QA Validation Queries for zigwheels_qa_mock
-- =============================================================================

USE zigwheels_qa_mock;

-- 1. Verify total vehicle catalog count > 0
SELECT COUNT(*) AS total_vehicles FROM vehicles;

-- 2. Verify no duplicate vehicle slugs exist (expected: 0 rows)
SELECT slug, COUNT(*) AS duplicate_count
FROM vehicles
GROUP BY slug
HAVING COUNT(*) > 1;

-- 3. Verify no negative or zero prices exist (expected: 0 rows)
SELECT vehicle_id, brand, model_name, ex_showroom_price_inr
FROM vehicles
WHERE ex_showroom_price_inr <= 0;

-- 4. Verify referential integrity for used_car_listings (expected: 0 orphan rows)
SELECT u.listing_id, u.vehicle_id
FROM used_car_listings u
LEFT JOIN vehicles v ON u.vehicle_id = v.vehicle_id
WHERE v.vehicle_id IS NULL;

-- 5. Verify active Used Car listings grouped by city
SELECT city, COUNT(*) AS active_listings, MIN(asking_price_inr) AS min_price, MAX(asking_price_inr) AS max_price
FROM used_car_listings
WHERE listing_status = 'ACTIVE'
GROUP BY city
ORDER BY active_listings DESC;

-- 6. Verify bike comparisons reference two distinct bike records
SELECT bc.comparison_slug, v1.model_name AS bike_1, v2.model_name AS bike_2
FROM bike_comparisons bc
JOIN vehicles v1 ON bc.primary_vehicle_id = v1.vehicle_id
JOIN vehicles v2 ON bc.secondary_vehicle_id = v2.vehicle_id;
