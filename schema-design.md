# Smart Clinic Management System – MySQL Database Design

## 1. Overview

The Smart Clinic Management System uses MySQL as its relational database to manage doctors, patients, appointments, and prescriptions.

## 2. Database Tables

### Doctors Table

| Column | Data Type | Constraint |
|---|---|---|
| doctor_id | BIGINT | PRIMARY KEY, AUTO_INCREMENT |
| name | VARCHAR(100) | NOT NULL |
| email | VARCHAR(100) | UNIQUE, NOT NULL |
| password | VARCHAR(255) | NOT NULL |
| specialization | VARCHAR(100) | NOT NULL |
| phone | VARCHAR(15) | UNIQUE |
| available_times | JSON | NULL |

### Patients Table

| Column | Data Type | Constraint |
|---|---|---|
| patient_id | BIGINT | PRIMARY KEY, AUTO_INCREMENT |
| name | VARCHAR(100) | NOT NULL |
| email | VARCHAR(100) | UNIQUE, NOT NULL |
| password | VARCHAR(255) | NOT NULL |
| phone | VARCHAR(15) | UNIQUE |
| date_of_birth | DATE | NULL |
| gender | VARCHAR(20) | NULL |
| address | VARCHAR(255) | NULL |

### Appointments Table

| Column | Data Type | Constraint |
|---|---|---|
| appointment_id | BIGINT | PRIMARY KEY, AUTO_INCREMENT |
| doctor_id | BIGINT | FOREIGN KEY |
| patient_id | BIGINT | FOREIGN KEY |
| appointment_time | DATETIME | NOT NULL |
| status | VARCHAR(30) | NOT NULL |
| reason | VARCHAR(255) | NULL |

### Prescriptions Table

| Column | Data Type | Constraint |
|---|---|---|
| prescription_id | BIGINT | PRIMARY KEY, AUTO_INCREMENT |
| appointment_id | BIGINT | FOREIGN KEY |
| doctor_id | BIGINT | FOREIGN KEY |
| patient_id | BIGINT | FOREIGN KEY |
| medication | VARCHAR(255) | NOT NULL |
| dosage | VARCHAR(100) | NOT NULL |
| instructions | TEXT | NULL |
| prescribed_date | DATE | NOT NULL |

## 3. Relationships

- One doctor can have multiple appointments.
- One patient can book multiple appointments.
- Each appointment belongs to one doctor and one patient.
- One appointment can have a prescription.
- Each prescription is associated with a doctor and a patient.

## 4. Foreign Key Relationships

- Appointments.doctor_id references Doctors.doctor_id.
- Appointments.patient_id references Patients.patient_id.
- Prescriptions.appointment_id references Appointments.appointment_id.
- Prescriptions.doctor_id references Doctors.doctor_id.
- Prescriptions.patient_id references Patients.patient_id.

## 5. SQL Database Creation

```sql
CREATE DATABASE smart_clinic;
USE smart_clinic;
```

## 6. Conclusion

The database design uses four relational tables with primary keys and foreign key relationships to maintain data integrity and support doctor, patient, appointment, and prescription management.
