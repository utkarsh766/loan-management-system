-- Run once on the existing loan_management database.
-- Hashed passwords (pbkdf2$...) are about 85 characters long, so the column must be wide enough.
ALTER TABLE users MODIFY password VARCHAR(255) NOT NULL;

-- Nothing else is needed: users who registered with the old version can still log in,
-- and their password is converted to a salted hash automatically at their first login.
