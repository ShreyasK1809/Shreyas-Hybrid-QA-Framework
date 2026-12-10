-- =============================================================================
-- ZigWheels QA Mock Database Schema (Authorized Local Testing Only)
-- WARNING: Never target live ZigWheels production databases.
-- =============================================================================

CREATE DATABASE IF NOT EXISTS zigwheels_qa_mock;
USE zigwheels_qa_mock;

DROP TABLE IF EXISTS bike_comparisons;
DROP TABLE IF EXISTS used_car_listings;
DROP TABLE IF EXISTS vehicles;

CREATE TABLE vehicles (
    vehicle_id INT AUTO_INCREMENT PRIMARY KEY,
    brand VARCHAR(80) NOT NULL,
    model_name VARCHAR(120) NOT NULL,
    vehicle_type ENUM('CAR', 'BIKE', 'SCOOTER', 'EV_BIKE') NOT NULL,
    fuel_type VARCHAR(40) NOT NULL,
    ex_showroom_price_inr DECIMAL(12, 2) NOT NULL CHECK (ex_showroom_price_inr > 0),
    is_upcoming BOOLEAN NOT NULL DEFAULT FALSE,
    slug VARCHAR(160) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE used_car_listings (
    listing_id INT AUTO_INCREMENT PRIMARY KEY,
    vehicle_id INT NOT NULL,
    city VARCHAR(60) NOT NULL,
    model_year INT NOT NULL CHECK (model_year >= 2005 AND model_year <= 2027),
    km_driven INT NOT NULL CHECK (km_driven >= 0),
    asking_price_inr DECIMAL(12, 2) NOT NULL CHECK (asking_price_inr > 0),
    listing_status ENUM('ACTIVE', 'SOLD', 'ARCHIVED') NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_used_car_vehicle FOREIGN KEY (vehicle_id) REFERENCES vehicles(vehicle_id)
);

CREATE TABLE bike_comparisons (
    comparison_id INT AUTO_INCREMENT PRIMARY KEY,
    primary_vehicle_id INT NOT NULL,
    secondary_vehicle_id INT NOT NULL,
    comparison_slug VARCHAR(200) NOT NULL UNIQUE,
    CONSTRAINT fk_comp_primary FOREIGN KEY (primary_vehicle_id) REFERENCES vehicles(vehicle_id),
    CONSTRAINT fk_comp_secondary FOREIGN KEY (secondary_vehicle_id) REFERENCES vehicles(vehicle_id),
    CONSTRAINT chk_distinct_bikes CHECK (primary_vehicle_id <> secondary_vehicle_id)
);

CREATE INDEX idx_vehicles_type_brand ON vehicles(vehicle_type, brand);
CREATE INDEX idx_used_cars_city_status ON used_car_listings(city, listing_status);
