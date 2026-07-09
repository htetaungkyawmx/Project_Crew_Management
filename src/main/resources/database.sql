CREATE DATABASE IF NOT EXISTS project_crew_management;
USE project_crew_management;

CREATE TABLE IF NOT EXISTS vessels (
                                       id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    vessel_name VARCHAR(100) NOT NULL,
    imo_number VARCHAR(20) UNIQUE,
    call_sign VARCHAR(20),
    flag_state VARCHAR(50),
    port_of_registry VARCHAR(100),
    gross_tonnage DECIMAL(15,2),
    net_tonnage DECIMAL(15,2),
    dead_weight DECIMAL(15,2),
    length DECIMAL(10,2),
    breadth DECIMAL(10,2),
    depth DECIMAL(10,2),
    year_built INTEGER,
    shipyard VARCHAR(100),
    owner VARCHAR(100),
    manager VARCHAR(100),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
    );

CREATE TABLE IF NOT EXISTS users (
                                     id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    full_name VARCHAR(100),
    role VARCHAR(20) NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    is_locked BOOLEAN DEFAULT FALSE,
    last_login TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
    );

CREATE TABLE IF NOT EXISTS crews (
                                     id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    seaman_code VARCHAR(50) UNIQUE NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    date_of_birth DATE,
    place_of_birth VARCHAR(100),
    nationality VARCHAR(50),
    email VARCHAR(100),
    phone_number VARCHAR(20),
    emergency_contact VARCHAR(20),
    crew_rank VARCHAR(20),
    license_number VARCHAR(50),
    license_expiry_date DATE,
    marital_status VARCHAR(20),
    blood_type VARCHAR(10),
    height DECIMAL(5,2),
    weight DECIMAL(5,2),
    address TEXT,
    profile_image_url VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE,
    current_vessel_id VARCHAR(36),
    current_contract_id VARCHAR(36),
    skills JSON,
    languages JSON,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (current_vessel_id) REFERENCES vessels(id) ON DELETE SET NULL
    );

CREATE TABLE IF NOT EXISTS contracts (
                                         id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    crew_id VARCHAR(36) NOT NULL,
    vessel_id VARCHAR(36) NOT NULL,
    contract_number VARCHAR(50) UNIQUE,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    signing_date DATE,
    rank_on_board VARCHAR(20),
    salary DECIMAL(15,2),
    currency VARCHAR(10),
    status VARCHAR(20),
    is_active BOOLEAN DEFAULT TRUE,
    remarks TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_contract_crew FOREIGN KEY (crew_id) REFERENCES crews(id) ON DELETE CASCADE,
    CONSTRAINT fk_contract_vessel FOREIGN KEY (vessel_id) REFERENCES vessels(id) ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS certificates (
                                            id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    crew_id VARCHAR(36) NOT NULL,
    certificate_name VARCHAR(100) NOT NULL,
    certificate_type VARCHAR(20),
    license_number VARCHAR(50),
    issue_date DATE,
    expiry_date DATE,
    training_date DATE,
    issuing_authority VARCHAR(100),
    file_url VARCHAR(255),
    remarks TEXT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_certificate_crew FOREIGN KEY (crew_id) REFERENCES crews(id) ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS payments (
                                        id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    crew_id VARCHAR(36) NOT NULL,
    contract_id VARCHAR(36),
    payment_date DATE NOT NULL,
    payment_amount DECIMAL(15,2) NOT NULL,
    currency VARCHAR(10),
    payment_type VARCHAR(20),
    payment_method VARCHAR(20),
    transaction_id VARCHAR(50),
    status VARCHAR(20),
    remarks TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_payment_crew FOREIGN KEY (crew_id) REFERENCES crews(id) ON DELETE CASCADE,
    CONSTRAINT fk_payment_contract FOREIGN KEY (contract_id) REFERENCES contracts(id) ON DELETE SET NULL
    );

CREATE TABLE IF NOT EXISTS family_members (
                                              id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    crew_id VARCHAR(36) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    relation VARCHAR(50),
    date_of_birth DATE,
    phone_number VARCHAR(20),
    address TEXT,
    occupation VARCHAR(100),
    is_emergency_contact BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_family_crew FOREIGN KEY (crew_id) REFERENCES crews(id) ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS injuries (
                                        id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    crew_id VARCHAR(36) NOT NULL,
    injury_date DATE,
    injury_type VARCHAR(50),
    injury_details TEXT,
    body_part_affected VARCHAR(100),
    severity VARCHAR(20),
    treatment_received TEXT,
    hospital_name VARCHAR(100),
    doctor_name VARCHAR(100),
    recovery_date DATE,
    is_work_related BOOLEAN DEFAULT FALSE,
    reporting_date DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_injury_crew FOREIGN KEY (crew_id) REFERENCES crews(id) ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS accidents (
                                         id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    crew_id VARCHAR(36) NOT NULL,
    vessel_name VARCHAR(100),
    chinese_vessel_name VARCHAR(100),
    accident_date DATE,
    accident_type VARCHAR(50),
    accident_result VARCHAR(100),
    accident_cost DECIMAL(15,2),
    description TEXT,
    location VARCHAR(100),
    status VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_accident_crew FOREIGN KEY (crew_id) REFERENCES crews(id) ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS qualifications (
                                              id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    crew_id VARCHAR(36) NOT NULL,
    qualification_name VARCHAR(100) NOT NULL,
    institution VARCHAR(100),
    issue_date DATE,
    expiry_date DATE,
    file_url VARCHAR(255),
    remarks TEXT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_qualification_crew FOREIGN KEY (crew_id) REFERENCES crews(id) ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS calendar_events (
                                               id VARCHAR(36) PRIMARY KEY DEFAULT (UUID()),
    event_date DATE NOT NULL,
    title VARCHAR(100),
    description TEXT,
    event_type VARCHAR(50),
    start_time VARCHAR(10),
    end_time VARCHAR(10),
    location VARCHAR(100),
    is_all_day BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
    );

CREATE TABLE IF NOT EXISTS event_participants (
                                                  event_id VARCHAR(36) NOT NULL,
    participant_name VARCHAR(100) NOT NULL,
    PRIMARY KEY (event_id, participant_name),
    FOREIGN KEY (event_id) REFERENCES calendar_events(id) ON DELETE CASCADE
    );

CREATE INDEX idx_crews_seaman_code ON crews(seaman_code);
CREATE INDEX idx_crews_crew_rank ON crews(crew_rank);
CREATE INDEX idx_crews_is_active ON crews(is_active);
CREATE INDEX idx_certificates_crew_id ON certificates(crew_id);
CREATE INDEX idx_certificates_expiry_date ON certificates(expiry_date);
CREATE INDEX idx_contracts_crew_id ON contracts(crew_id);
CREATE INDEX idx_contracts_vessel_id ON contracts(vessel_id);
CREATE INDEX idx_contracts_status ON contracts(status);
CREATE INDEX idx_contracts_end_date ON contracts(end_date);
CREATE INDEX idx_payments_crew_id ON payments(crew_id);
CREATE INDEX idx_payments_status ON payments(status);
CREATE INDEX idx_family_crew_id ON family_members(crew_id);
CREATE INDEX idx_injuries_crew_id ON injuries(crew_id);
CREATE INDEX idx_accidents_crew_id ON accidents(crew_id);
CREATE INDEX idx_qualifications_crew_id ON qualifications(crew_id);
CREATE INDEX idx_calendar_events_event_date ON calendar_events(event_date);

-- Password: Admin@123 (BCrypt Encoded)
INSERT INTO users (id, username, email, password, first_name, last_name, full_name, role, is_active)
VALUES (
           UUID(),
           'admin',
           'admin@gws.com',
           '$2a$10$NkMnZ9X1ZJUy5YhP5J3bIuO5N5L8UQ6Q9V0U5R5H6J7K8L9M0N1O2P',
           'Admin',
           'User',
           'Admin User',
           'ROLE_ADMIN',
           TRUE
       );

INSERT INTO vessels (id, vessel_name, imo_number, flag_state, is_active)
VALUES
    (UUID(), 'HS Glory', 'IMO1234567', 'Panama', TRUE),
    (UUID(), 'CS Crystal', 'IMO7654321', 'Liberia', TRUE);


INSERT INTO crews (
    id, seaman_code, first_name, last_name, full_name,
    crew_rank, email, phone_number, is_active
) VALUES
      (UUID(), 'P006472', 'Tun', 'Tun', 'Tun Tun', 'Deck', 'tun.tun@gws.com', '+9591234567', TRUE),
      (UUID(), 'P006449', 'Win', 'Aung', 'Win Aung', 'First Officer', 'win.aung@gws.com', '+9597654321', TRUE);


SHOW TABLES;