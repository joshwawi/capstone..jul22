# Wawii Fitness Gym Club Membership Management System

## System Overview
The **Wawii Fitness Gym Club Membership Management System** is a JavaFX desktop application designed to streamline gym operations. It features key fob-based 24/7 entrance scanning, member registration and record management, fitness class bookings, and automated system audit logging.

## Major Features
- **Door Access Scanner (Key Fob Entry):** Simulates real-time gym access validation using RFID key fob IDs with instant visual feedback and audit logging.
- **Member Management & Registration:** Full management for gym member profiles, membership plan assignments (Monthly, Annual, VIP), and status tracking (Active/Inactive).
- **Class Booking System:** Allows members to reserve spots in available fitness classes with real-time capacity tracking and printable reservation receipts.
- **Audit Logging:** System-wide activity logs tracking user scans, registrations, and class bookings.
- **Session Serialization:** Persistent session state management via binary object serialization.

---

## Session Serialization Mechanism
To maintain active user sessions and handle authentication state across system operations:
- **Creation & Saving:** Upon successful key fob scanning or authentication, a `Usersession` object containing user credentials and role details is created. The `SessionManager` class serializes this object and writes it to a binary file named `session.dat` using `ObjectOutputStream`.
- **Validation & Persistence:** On application startup or tab navigation, `SessionManager.loadSession()` deserializes `session.dat` via `ObjectInputStream` to restore the active `Usersession` object and validate permissions.
- **Deletion:** When a user logs out or terminates the session, `SessionManager.clearSession()` automatically deletes `session.dat` from the root directory and redirects the application to the login/scan screen.

---

## SOLID Design Principles Applied

### 1. Single Responsibility Principle (SRP)
- **Classes Involved:** `HelloController`, `SessionManager`, `GymSystem`, `MemberRecord`
- **Implementation:** Each class has a single, well-defined responsibility. `HelloController` strictly handles UI event interactions and JavaFX view updates. `SessionManager` is exclusively responsible for file-based session serialization/deserialization. `GymSystem` handles core business logic and member data lists.
- **Benefits Gained:** Clean separation of concerns, high maintainability, and simplified unit testing without UI dependencies.

### 2. Dependency Inversion Principle (DIP)
- **Classes Involved:** High-level Controller modules and lower-level data services (`DatabaseService` / `GymSystem` abstraction).
- **Implementation:** Controller components depend on high-level data abstractions and services rather than concrete low-level database implementations.
- **Benefits Gained:** Decouples presentation logic from underlying data sources, allowing seamless swapping between in-memory storage, SQL databases (e.g., MySQL/phpMyAdmin), or serialized files without modifying UI logic.