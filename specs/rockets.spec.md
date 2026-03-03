# Rocket Management API Specification
## Problem Description
- As a software analyst, I want to **define the requirements for a rocket management API** so that developers can implement endpoints to manage rockets in the AstroBookings travel application.
## Solution Overview
- Provide a simple set of CRUD endpoints where rockets can be created, retrieved, updated, and deleted. Each rocket record will contain a name, a range (suborbital, orbital, moon, mars), and a capacity between 1 and 10 passengers. No complex infrastructure is needed beyond a backing data store and standard REST API conventions.
## Acceptance Criteria
- [ ] **When** a client requests to create a rocket **then** the system accepts name, range, and capacity and stores the rocket.
- [ ] **When** a client requests the list of rockets **then** the system returns all saved rockets.
- [ ] **When** a client requests a specific rocket by ID **then** the system returns the rocket details.
- [ ] **When** a client submits an update for a rocket **then** the system modifies the rocket’s properties.
- [ ] **When** a client deletes a rocket **then** the system removes it from storage.
- [ ] **When** a client provides an invalid range **then** the system rejects the request with a validation error.
- [ ] **When** a client provides a capacity outside 1-10 **then** the system rejects the request with a validation error.
- [ ] **When** a requested rocket does not exist **then** the system returns an appropriate error response.
- [ ] **When** a rocket is successfully created or updated **then** the system returns the complete rocket record including its ID.