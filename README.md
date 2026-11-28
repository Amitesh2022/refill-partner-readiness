# Refill Partner Readiness

Confirm that participating venues are ready to refill bottles before their details are shared.

## Live demo

[Watch the recorded walkthrough](docs/demo.webm) or run both services to try it locally.

## Screenshots

![Partners](docs/screenshot.png)
![Record editor](docs/editor.png)

## Main features

- Search records by title, owner, reference or notes. Filter by venue type and sort by title or due date.
- Create and edit records with a checked value for opening days per week.
- Read completed evidence and download a CSV of completed records.

## Technology used

React, TypeScript, Java 21, Spring Boot, JDBC and H2.

## Installation instructions

Install Node.js 24, Java 21 and Maven. In `backend/`, run `mvn spring-boot:run`. From the project root, run `npm ci` and `npm run dev`. Open the address printed by the frontend.

## Commercial licensing/contact

Contact [Amitesh2022](https://github.com/Amitesh2022) for commercial licensing.

## Business problem and users

Outreach teams need to confirm access and opening days before sharing refill venue details. [Official background](https://www.brussels.be/drink-water).

## Key workflows

Add a record, check the reference, edit its stage and review the saved evidence. Record the opening hours and access instructions before confirming. This sample does not update the city map.

## Framework highlights

React hooks subscribe to state and memoise filtered results and stage counts.

## Java backend highlights

Spring Boot separates the API, service and JDBC repository. It supports list, search, create and update, along with validation, clear errors and a health endpoint. H2 stores records locally.

## Architecture and state flow

The frontend reads and writes `/api/records` through the development proxy. The API validates each write and returns the stored record. The queue, editor, guide and evidence pages have separate hash routes. CSV uses saved closed records.

## Accessibility and responsive behaviour

Fields have labels and visible keyboard focus. Status messages announce saves and errors. Layouts stack on narrow screens.

## Verification commands

- `npm test`, `npm run lint` and `npm run build`.
- `cd backend && mvn verify`.

## Structure

- `src/`: interface, state and tests.
- `backend/`: Java API, service, persistence and tests.
- `docs/`: screenshots and walkthrough.

## Tradeoffs

The sample records are fictional. This local workspace does not have sign-in, an audit history or production integrations.

## Roadmap

Add a seasonal opening-hours calendar and a separate public listing preview.
