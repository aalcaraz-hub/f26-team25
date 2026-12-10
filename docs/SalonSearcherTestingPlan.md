**Project Name:** SalonSearcher \
**Version:** 1.0 \
**Date:** 2026-12-09 \
**Purpose:** Requirements test plan for the SalonSearcher application

## Actors

- Provider P: Beauty Professional
- Customer C: User seeking beauty services
- Service S: Beauty services offered by a provider

## Use Cases

#### 1. Customer: US‑1 — Register & update profile

1. Customer C1 registers with valid user credentials and creates a profile.
2. C1 updates their profile to reflect any changes.

#### 2. Customer: US‑2 — Browse beauty providers

1. Customer C1 logs in and navigates to the home or browse page.
2. C1 filters by provider name.
3. C1 views the list of providers matching the criteria.
4. C1 selects a provider P1 to view their profile and services offered.
5. C1 books an appointment with provider P1 for service S1 on a specific time/date.

#### 3. Customer: US‑3 — Book an appointment

1. Customer C1 registers with valid user credentials and creates a profile.
2. Customer C2 selects desired provider and books an appointment for service S1 with provider P1 on a specific date/time.
3. Customer C2 is able to cancel the appointment making it available to be booked by another customer.
4. Customer C2 completes an appointment with provider.

#### 4. Customer: US-4 - Leave a review on a completed appointment

1. Customer C2 Completes a booked appointment.
2. Customer C2 Writes a review for the completed appointment.
3. Customer C2 is able to book more appointments and their feedback is visible to other users.


## CROSS-CUTTING TEST SCENARIOS (Non-Functional Requirements)

### Performance Requirements

**Scenario P1: Home page response time < 2 seconds**

- **Setup:** Server under typical load
- **Steps:**
  1. Measure response time for "Browse" page load with 3 active providers, 3+ services
  2. Repeat 10 times
- **Expected Outcome:** 95% of requests ≤ 2 seconds

**Scenario P2:** Customer profile details load < 1.5 seconds

- **Setup:** Server under typical load
- **Steps:**
  1. Measure response time for loading a customer profile with 2 booked appointments and 1 completed
  2. Repeat 10 times
- **Expected Outcome:** 95% of requests ≤ 1.5 seconds

### Security & Privacy Requirements

**Scenario S1:** Customer cannot book an appointment if they are not logged into their account

- **Setup:** Customer tries to access a providers booking page without an account
- **Steps:**
  1. Customer goes to home page
  2. Customer views service provider profiles on browse page
  3. Attempts to book an appointment
- **Expected Outcome:**
  - Access is denied.
  - Customer is redirected to create account/login page.
  - No appointments are able to be booked without a valid customer account.

**Scenario S2:** Customer cannot leave a review on an appointment that hasn't been completed

- **Setup:** Customer is logged in and wants to leave a review for an uncompleted appointment
- **Steps:**
  1. Customer logs in
  2. Customer books an appointment
  3. Customer attempts to leave a review for a provider they have not had an appointment with
- **Expected Outcome:**
  - Access is denied.
  - There is no functional review button until an appointment has been marked completed
  - No fake reviews are able to be left to the provider

### Usability Requirements

**Scenario U1:** New customer completes registration and books an appointment within 5 minutes

- **Setup:** New customer wants to create an account and quickly find a service provider with an available appointment
- **Steps:**
  1. New customer logs in for the first time and creates a profile.
  2. Customer edits their profile if necessary
  3. Customer browses available providers and selects one.
  4. Customer books an appointment on an available date/time.
  5. Record the time taken from login to booking confirmation.
- **Expected Outcome:**
  - Time to complete registration and book an appointment is ≤ 5 minutes.