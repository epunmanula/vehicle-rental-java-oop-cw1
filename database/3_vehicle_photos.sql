
CREATE TABLE vehicle_photos (
    number_plate VARCHAR(20) PRIMARY KEY REFERENCES vehicles (number_plate) ON DELETE CASCADE,
    photo        BYTEA       NOT NULL 
);

ALTER TABLE vehicle_photos ENABLE ROW LEVEL SECURITY;
GRANT SELECT ON vehicle_photos TO customer_app;
CREATE POLICY customer_reads_photos ON vehicle_photos FOR SELECT TO customer_app USING (true);
