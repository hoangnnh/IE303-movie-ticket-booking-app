-- Drop tables if you need to reset
DROP TABLE IF EXISTS tickets, showtimes, movies, users CASCADE;

CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) DEFAULT 'USER'
);

CREATE TABLE movies (
    id SERIAL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    poster_url VARCHAR(255),
    description TEXT
);

CREATE TABLE showtimes (
    id SERIAL PRIMARY KEY,
    movie_id INT REFERENCES movies(id),
    show_time TIMESTAMP,
    price DECIMAL(10, 2)
);

CREATE TABLE tickets (
    id SERIAL PRIMARY KEY,
    user_id INT REFERENCES users(id),
    showtime_id INT REFERENCES showtimes(id),
    seat_number VARCHAR(10),
    payment_status VARCHAR(20) DEFAULT 'PAID'
);

-- Insert dummy data so we don't have an empty app
INSERT INTO movies (title, poster_url, description) VALUES 
('Dune: Part Two', 'https://via.placeholder.com/300x450', 'Paul Atreides unites with Chani and the Fremen.'),
('Godzilla x Kong', 'https://via.placeholder.com/300x450', 'Two ancient titans clash in an epic battle.'),
('Kung Fu Panda 4', 'https://via.placeholder.com/300x450', 'Po must train a new warrior.');

INSERT INTO showtimes (movie_id, show_time, price) VALUES 
(1, '2026-04-15 18:00:00', 120000),
(1, '2026-04-15 21:00:00', 120000),
(2, '2026-04-16 19:30:00', 100000);