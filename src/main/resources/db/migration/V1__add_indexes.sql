-- ============================================
-- Indexing Script for Appointment Service
-- Database: MySQL
-- Run this in production during low-traffic period
-- ============================================

USE appointment_db;

-- ============================================
-- APPOINTMENTS TABLE INDEXES
-- ============================================

-- Index for findByPatientId query
CREATE INDEX idx_appointments_patient_id ON appointments(patient_id);

-- Index for findByDoctorName query
CREATE INDEX idx_appointments_doctor_name ON appointments(doctor_name);

-- Index for findByStatus query
CREATE INDEX idx_appointments_status ON appointments(status);

-- Composite index for existsByPatientIdAndAppointmentDateAndAppointmentTime
CREATE INDEX idx_appointments_patient_date_time ON appointments(patient_id, appointment_date, appointment_time);

-- Index for created_at (useful for auditing and time-based queries)
CREATE INDEX idx_appointments_created_at ON appointments(created_at);

-- Composite index for date range queries with doctor
CREATE INDEX idx_appointments_doctor_date ON appointments(doctor_name, appointment_date);

-- ============================================
-- DOCTOR_SLOTS TABLE INDEXES
-- ============================================

-- Index for status filtering (finding available slots)
CREATE INDEX idx_doctor_slots_status ON doctor_slots(status);

-- Index for date range queries
CREATE INDEX idx_doctor_slots_slot_date ON doctor_slots(slot_date);

-- Composite index for finding all slots for a doctor on specific date
CREATE INDEX idx_doctor_slots_doctor_date ON doctor_slots(doctor_name, slot_date);

-- Index for created_at (auditing)
CREATE INDEX idx_doctor_slots_created_at ON doctor_slots(created_at);

-- ============================================
-- VERIFICATION QUERIES
-- ============================================

-- Check all indexes on appointments table
SHOW INDEX FROM appointments;

-- Check all indexes on doctor_slots table
SHOW INDEX FROM doctor_slots;

-- Analyze tables to update statistics
ANALYZE TABLE appointments;
ANALYZE TABLE doctor_slots;
