# 🚗 Car Parking System - Spring Boot Project

A **scalable**, **maintainable** multi-level car parking system built using **Spring Boot**, supporting **bikes**, **cars**, and **trucks**. The system includes real-time availability tracking, Tokening, and payment integration.

---

## 📑 Features

### ✅ Functional Requirements

- ✅ Multi-level floor support.
- ✅ Parking spots assigned based on vehicle type (Bike, Car, Truck).
- ✅ Real-time parking spot allocation on vehicle entry.
- ✅ Automatic Token generation with timestamp.
- ✅ Fee calculation on exit based on parking duration.
- ✅ Support for multiple payment methods (Card, UPI, Cash).
- ✅ System-level availability check for each vehicle type.
- ✅ Spot release after vehicle exits.

---

### 🔧 Non-Functional Requirements

- 🛠️ **Interactive & Normal modes**:
    - **Interactive mode**: Create, Delete, Update parking slots.
    - **Normal mode**: All other operations.
- 🧾 **Logging** using **SLF4J**.
- 💾 **Scalable** design with **DB-backed persistence**.
- 🔁 Maintainable codebase with **modular services**.

---

## 🏗️ Module Breakdown

### 1. 🚗 Vehicle Service
- Add new vehicle
- Identify vehicle type
- Assign appropriate spot size and type

### 2. 🏢 Floor Service
- Create/Read floors
- List spots and availability per floor
- Add/Remove parking spots

### 3. 📄 Token Service
- Issue Token on vehicle entry
- Store time of entry, vehicle info, assigned spot
- Close Token on exit and calculate charges

### 4. 💰 Payment Service
- `doPayment()` method
- Accept **Card**, **UPI**, **Cash**
- Store payment logs and link with Token

### 5. 🅿️ Spot Service
- CRUD operations for parking spots
- Track spot occupancy
- Get availability by floor and vehicle type

### 6. 🛬 Entry / Exit Vehicle Service
- `entryVehicle()`: Allocate spot, issue Token
- `exitVehicle()`: Calculate fee, process payment, free spot

---

## 🧠 System Design Highlights

### 💡 Level-based Parking:
- Levels organized by vehicle compatibility.
    - Example:
        - Floor 1 → Bikes
        - Floor 2 → Cars
        - Floor 3 → Trucks

### 🗃️ Database Support:
- Store:
    - Vehicle entries
    - Tokens
    - Spot status
    - Payment logs

### 📊 Availability Calculation:
- Real-time count of available spots by:
    - Vehicle type
    - Floor

---

## ⚙️ Tech Stack

| Component | Technology        |
|----------|--------------------|
| Backend  | Spring Boot        |
| Logging  | SLF4J + Logback     |
| Database | MySQL / H2         |
| API      | RESTful            |
| Testing  | JUnit, Mockito     |

---

## 📦 API Endpoints Overview

| Service  | Endpoint                         | Method | Description                             |
|----------|----------------------------------|--------|-----------------------------------------|
| Entry    | `/api/entry`                     | POST   | Enter vehicle, get Token               |
| Exit     | `/api/exit/{TokenId}`           | POST   | Exit vehicle, pay fee                   |
| Token   | `/api/Tokens/{TokenId}`        | GET    | Get Token details                      |
| Spot     | `/api/spots/availability`        | GET    | Get available spots by type/floor       |
| Payment  | `/api/payment`                   | POST   | Make payment for Token                 |
| Floor    | `/api/floors`                    | GET    | List all floors                         |
| Vehicle  | `/api/vehicles`                  | POST   | Register new vehicle                    |

---

## 🚀 How to Run

1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/car-parking-system.git
   cd smart-car-parking-system
