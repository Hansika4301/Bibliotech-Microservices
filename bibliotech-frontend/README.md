# Bibliotech Frontend

React + Vite frontend for the Spring Boot Bibliotech microservices in the supplied project.

## Requirements
- Node.js 18+
- PostgreSQL and the backend services running
- API Gateway on `http://localhost:8080`
- Fine Service on `http://localhost:8084`

## Run
```bash
npm install
npm run dev
```
Open http://localhost:5173

## Backend services expected
- Eureka: 8761
- Auth Service: 8081
- API Gateway: 8080
- Book Service: 8082
- Rental Service: 8083
- Fine Service: 8084

Start Eureka and all backend services before using the frontend.

## Features
- Signup and login (JWT stored in browser localStorage)
- Dashboard summary
- Searchable book catalog and borrow action
- My borrowings and return action
- Fine list and administrator mark-paid action
- Admin/Librarian book create, update and delete

## API integration notes
Vite proxies `/api/*` to the API Gateway at port 8080. It proxies `/fine-api/*` directly to Fine Service at port 8084 because the supplied API Gateway configuration does not define a Fine Service route.

The supplied AuthController accepts `username`, `password`, and `role` as request parameters, so the frontend sends URL-encoded form parameters.

The frontend decodes the JWT payload only to display the signed-in user's username, id and role. Protected backend requests still send the token to the API Gateway for server-side validation.

## Important backend note
The Fine Service currently has no route in the supplied API Gateway configuration. This frontend uses the Vite development proxy to access Fine Service directly on port 8084. If you deploy the frontend separately, configure CORS and add a Gateway route for `/fines/**` to `lb://FINE-SERVICE`.
