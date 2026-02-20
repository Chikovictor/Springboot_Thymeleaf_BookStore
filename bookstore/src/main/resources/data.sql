INSERT IGNORE INTO books (title, author, isbn, category, price, publicationdate, createdat, updatedat)
VALUES
('Effective Java', 'Joshua Bloch', '9780134685991', 'Technology', 54.99, '2018-01-06', CURDATE(), CURDATE()),
('Clean Code', 'Robert C. Martin', '9780132350884', 'Technology', 49.99, '2008-08-01', CURDATE(), CURDATE()),
('Spring in Action', 'Craig Walls', '9781617294945', 'Technology', 59.99, '2019-11-15', CURDATE(), CURDATE()),
('The Pragmatic Programmer', 'David Thomas', '9780135957059', 'Technology', 44.99, '2019-09-13', CURDATE(), CURDATE());