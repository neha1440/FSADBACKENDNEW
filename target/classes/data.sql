INSERT INTO app_users (name, email, password, role)
SELECT 'Admin One', 'admin@learnhub.com', 'admin123', 'ADMIN'
WHERE NOT EXISTS (SELECT 1 FROM app_users WHERE email = 'admin@learnhub.com');

INSERT INTO app_users (name, email, password, role)
SELECT 'Samuel', 'user@learnhub.com', 'user123', 'USER'
WHERE NOT EXISTS (SELECT 1 FROM app_users WHERE email = 'user@learnhub.com');
