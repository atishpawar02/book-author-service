INSERT INTO author (name, age, created_at) VALUES
('George Orwell', 46, CURRENT_TIMESTAMP),
('Jane Austen', 41, CURRENT_TIMESTAMP),
('Mark Twain', 74, CURRENT_TIMESTAMP),
('J.K. Rowling', 55, CURRENT_TIMESTAMP),
('Agatha Christie', 85, CURRENT_TIMESTAMP);

INSERT INTO book (title, pages, selling_price, buying_price, author_id, publish_date) VALUES
('1984', 328, 499.00, 300.00, 1, '1949-06-08'),
('Animal Farm', 112, 299.00, 150.00, 1, '1945-08-17'),
('Pride and Prejudice', 432, 599.00, 350.00, 2, '1813-01-28'),
('Emma', 474, 549.00, 320.00, 2, '1815-12-23'),
('Adventures of Huckleberry Finn', 366, 399.00, 220.00, 3, '1884-12-10'),
('The Adventures of Tom Sawyer', 274, 349.00, 200.00, 3, '1876-06-01'),
('Harry Potter and the Philosopher''s Stone', 223, 699.00, 400.00, 4, '1997-06-26'),
('Harry Potter and the Chamber of Secrets', 251, 749.00, 420.00, 4, '1998-07-02'),
('Murder on the Orient Express', 256, 499.00, 280.00, 5, '1934-01-01'),
('The ABC Murders', 272, 459.00, 260.00, 5, '1936-01-06');