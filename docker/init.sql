# MySQL Initialization Script
CREATE DATABASE IF NOT EXISTS mythical_creatures;
USE mythical_creatures;

# The table will be created automatically by Hibernate
# This file is for reference and initial data if needed

# Optional: Insert sample data
INSERT INTO creatures (name, type, origin, power_level, description, is_legendary, created_at, updated_at)
VALUES 
    ('Smaug', 'DRAGON', 'Middle-earth', 9500, 'The mighty dragon who guards the Lonely Mountain', true, NOW(), NOW()),
    ('Fawkes', 'PHOENIX', 'Ancient Egypt', 7800, 'Dumbledore\'s loyal phoenix companion', true, NOW(), NOW()),
    ('Black Pegasus', 'PEGASUS', 'Greek Mythology', 6200, 'A rare dark-winged pegasus', false, NOW(), NOW()),
    ('Ceto', 'KRAKEN', 'Norse Mythology', 8900, 'The terror of the deep seas', true, NOW(), NOW()),
    ('Nessie', 'HYDRA', 'Scottish Folklore', 5500, 'The mysterious Loch Ness creature', false, NOW(), NOW())
ON DUPLICATE KEY UPDATE name=name;
