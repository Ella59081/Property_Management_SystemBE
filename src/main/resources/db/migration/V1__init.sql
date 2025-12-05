CREATE TABLE IF NOT EXISTS properties (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR (255) NOT NULL UNIQUE,
  location TEXT,
  city VARCHAR(255),
  country VARCHAR(255),
  property_type TEXT,
  price TEXT,
  description TEXT,
  images TEXT[],
  created_at TIMESTAMP DEFAULT NOW(),
  updated_at TIMESTAMP DEFAULT NOW()
)