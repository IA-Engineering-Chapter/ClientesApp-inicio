-- Datos iniciales: Spring Boot ejecuta este archivo despues de schema.sql
-- en cada arranque. Los ids 1 a 4 los genera H2 (IDENTITY).
INSERT INTO clientes (nombre, email, ciudad) VALUES
('Ana Rojas',    'ana.rojas@correo.com',    'Lima'),
('Luis Paz',     'luis.paz@correo.com',     'Bogota'),
('Mariana Soto', 'mariana.soto@correo.com', 'Quito'),
('Pedro Diaz',   'pedro.diaz@correo.com',   'Santiago');
