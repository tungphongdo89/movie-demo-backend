-- USERS
INSERT INTO users (id, username, password, role, created_at)
VALUES
(RANDOM_UUID(), 'admin', '$2a$10$1s3.f0nWJRoR/516dEyjKODESJ9HUyRw.ahik3Mgg5FlQnzMu8AZu', 'ADMIN', CURRENT_TIMESTAMP),
(RANDOM_UUID(), 'user1', '$2a$10$1s3.f0nWJRoR/516dEyjKODESJ9HUyRw.ahik3Mgg5FlQnzMu8AZu', 'USER', CURRENT_TIMESTAMP);

-- GENRES
INSERT INTO genres (id, name) VALUES
(1, 'Action'),
(2, 'Drama'),
(3, 'Comedy'),
(4, 'Sci-Fi'),
(5, 'Adventure');

-- MOVIES
INSERT INTO movies (id, title, overview, poster_url, release_date, runtime, rating, created_at)
VALUES
(RANDOM_UUID(), 'Interstellar', 'Space exploration mission', 'https://vcdn1-giaitri.vnecdn.net/2022/04/01/o-INTERSTELLAR-TRAILER-faceboo-8922-7824-1648780601.jpg?w=0&h=0&q=100&dpr=2&fit=crop&s=Ydr0lJl709p5yfdKGFD1hg', '2014-11-07', 169, 8.6, CURRENT_TIMESTAMP),
(RANDOM_UUID(), 'The Dark Knight', 'Batman vs Joker', 'https://www.galaxycine.vn/media/2022/11/28/hdmmdc-02-a19_1669618098652.jpg', '2008-07-18', 152, 9.0, CURRENT_TIMESTAMP),
(RANDOM_UUID(), 'Avengers Endgame', 'Final battle against Thanos', 'https://special.vietnamplus.vn/wp-content/uploads/2021/03/posterpayof-1556374037-66.jpg', '2019-04-26', 181, 8.4, CURRENT_TIMESTAMP),
(RANDOM_UUID(), 'Inception', 'Dream within a dream', 'https://upload.wikimedia.org/wikipedia/vi/1/11/Inception_poster_1.jpg', '2010-07-16', 148, 8.8, CURRENT_TIMESTAMP),
(RANDOM_UUID(), 'The Matrix', 'Reality is a simulation', 'https://upload.wikimedia.org/wikipedia/vi/c/c1/The_Matrix_Poster.jpg', '1999-03-31', 136, 8.7, CURRENT_TIMESTAMP);


-- MOVIE_GENRES mapping
INSERT INTO movie_genres (movie_id, genre_id)
SELECT m.id, g.id
FROM movies m, genres g
WHERE m.title = 'Interstellar' AND g.name = 'Sci-Fi';

INSERT INTO movie_genres (movie_id, genre_id)
SELECT m.id, g.id
FROM movies m, genres g
WHERE m.title = 'Interstellar' AND g.name = 'Adventure';

INSERT INTO movie_genres (movie_id, genre_id)
SELECT m.id, g.id
FROM movies m, genres g
WHERE m.title = 'The Dark Knight' AND g.name = 'Action';

INSERT INTO movie_genres (movie_id, genre_id)
SELECT m.id, g.id
FROM movies m, genres g
WHERE m.title = 'The Dark Knight' AND g.name = 'Drama';

INSERT INTO movie_genres (movie_id, genre_id)
SELECT m.id, g.id
FROM movies m, genres g
WHERE m.title = 'Avengers Endgame' AND g.name = 'Action';

INSERT INTO movie_genres (movie_id, genre_id)
SELECT m.id, g.id
FROM movies m, genres g
WHERE m.title = 'Avengers Endgame' AND g.name = 'Adventure';

INSERT INTO movie_genres (movie_id, genre_id)
SELECT m.id, g.id
FROM movies m, genres g
WHERE m.title = 'Inception' AND g.name = 'Sci-Fi';

INSERT INTO movie_genres (movie_id, genre_id)
SELECT m.id, g.id
FROM movies m, genres g
WHERE m.title = 'Inception' AND g.name = 'Action';

INSERT INTO movie_genres (movie_id, genre_id)
SELECT m.id, g.id
FROM movies m, genres g
WHERE m.title = 'The Matrix' AND g.name = 'Sci-Fi';

INSERT INTO movie_genres (movie_id, genre_id)
SELECT m.id, g.id
FROM movies m, genres g
WHERE m.title = 'The Matrix' AND g.name = 'Action';