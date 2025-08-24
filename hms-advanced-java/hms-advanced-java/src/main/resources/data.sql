-- Seed demo users (passwords are plain for demo due to NoOpPasswordEncoder)
INSERT INTO users (username, password, role) VALUES
('admin', 'admin123', 'ADMIN'),
('dr.jones', 'doc123', 'DOCTOR'),
('reception1', 'rec123', 'RECEPTIONIST'),
('patient1', 'pat123', 'PATIENT');

-- Seed doctors
INSERT INTO doctors (name, specialization, phone, schedule) VALUES
('Dr. Sarah Jones', 'Cardiology', '9876543210', 'Mon-Fri 10:00-16:00'),
('Dr. Amit Verma', 'Orthopedics', '9876543211', 'Mon-Sat 11:00-17:00');

-- Seed patients
INSERT INTO patients (name, age, gender, phone, address, registeredOn) VALUES
('Ravi Kumar', 34, 'Male', '9991112223', 'Patna, Bihar', CURRENT_DATE),
('Anita Sharma', 28, 'Female', '9991112224', 'Lucknow, UP', CURRENT_DATE);
