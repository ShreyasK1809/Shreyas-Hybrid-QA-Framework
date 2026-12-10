-- =============================================================================
-- Seed Data for zigwheels_qa_mock (aligned with Phase 4 UI test data)
-- =============================================================================

USE zigwheels_qa_mock;

INSERT INTO vehicles (brand, model_name, vehicle_type, fuel_type, ex_showroom_price_inr, is_upcoming, slug) VALUES
('Tata', 'Punch', 'CAR', 'Petrol/CNG', 580000.00, FALSE, '/tata-cars/punch/'),
('Mahindra', 'Thar', 'CAR', 'Petrol/Diesel', 1135000.00, FALSE, '/mahindra-cars/thar/'),
('Royal Enfield', 'Classic 350', 'BIKE', 'Petrol', 189000.00, FALSE, '/royal-enfield-bikes/classic-350/'),
('Royal Enfield', 'Bullet 350', 'BIKE', 'Petrol', 167000.00, FALSE, '/royal-enfield-bikes/bullet-350/'),
('Honda', 'Activa', 'SCOOTER', 'Petrol', 78684.00, FALSE, '/honda-bikes/activa-6g/'),
('Ola Electric', 'Roadster X', 'EV_BIKE', 'Electric', 99999.00, FALSE, '/ola-electric-bikes/roadster-x/');

INSERT INTO used_car_listings (vehicle_id, city, model_year, km_driven, asking_price_inr, listing_status) VALUES
(1, 'Pune', 2023, 18500, 645000.00, 'ACTIVE'),
(1, 'Mumbai', 2022, 24000, 610000.00, 'ACTIVE'),
(2, 'Delhi', 2023, 15200, 1290000.00, 'ACTIVE'),
(2, 'Pune', 2021, 41000, 1080000.00, 'SOLD');

INSERT INTO bike_comparisons (primary_vehicle_id, secondary_vehicle_id, comparison_slug) VALUES
(4, 3, 'royal-enfield-bullet-350-vs-royal-enfield-classic-350');
