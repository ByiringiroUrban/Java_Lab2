-- PostgreSQL setup for mushroom app.
-- Run this while connected to the `mushroom_db` database.
-- (If you need to create the DB, do it separately in pgAdmin or psql.)

CREATE TABLE IF NOT EXISTS mushrooms (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    gills BOOLEAN NOT NULL,
    forest BOOLEAN NOT NULL,
    ring BOOLEAN NOT NULL,
    convex BOOLEAN NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert sample data (optional)
INSERT INTO mushrooms (name, gills, forest, ring, convex) VALUES
('Pied Bleu', false, false, false, true),
('Agaric Jaunissant', true, false, true, true),
('Amanite tue-mouche', true, true, true, true),
('Cepe de bordeau', true, true, false, false),
('Coprin chevelu', true, false, true, false),
('Girolle', false, true, false, false);
