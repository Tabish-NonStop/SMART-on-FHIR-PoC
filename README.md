# SMART-on-FHIR PoC

## 1. What It Does
This is a simple **Proof-of-Concept (PoC)** application demonstrating how to interact with a **HAPI FHIR Server** in a Spring Boot application.

It provides basic **CRUD operations** for FHIR `Patient` resources via REST endpoints:

- **Create a Patient**
- **Read a Patient by ID**
- **Update a Patient's family name**
- **Delete a Patient by ID**

---

## 2. How It Works
1. **FHIR Client Setup**  
   The application uses **HAPI FHIR's `IGenericClient`** to communicate with the FHIR server.

2. **Controller Layer**  
   `PatientController` exposes REST endpoints (`/patient/create`, `/patient/read/{id}`, `/patient/update/{id}`, `/patient/delete/{id}`) to perform operations on `Patient` resources.

3. **Security**  
   For simplicity, all security is disabled, allowing requests from **Postman** without authentication.

4. **Endpoints**
    - **POST** `/patient/create?familyName=Smith` → Creates a new patient with family name `Smith`.
    - **GET** `/patient/read/{id}` → Returns patient details for the given ID.
    - **PUT** `/patient/update/{id}?newFamilyName=Johnson` → Updates the patient’s family name.
    - **DELETE** `/patient/delete/{id}` → Deletes the patient with the given ID.

---

## 3. How to Run

```bash
git clone https://github.com/Tabish-NonStop/SMART-on-FHIR-PoC.git
```

```bash
docker pull hapiproject/hapi:latest
docker run -p 8080:8080 hapiproject/hapi:latest
```

### Run the spring boot app

## 4. Test the APIs
Eg: POST http://localhost:8080/patient/create?familyName=Smith
