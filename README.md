# Run
Needs JDK 17, Maven and MySQL on localhost:3306 (user root, password root; otherwise set DB_PASSWORD or edit application.properties). Databases and tables are created automatically.
In three terminals, starting with admin-server: `cd <folder>` then `mvn spring-boot:run`

# Test
- POST http://localhost:8081/api/orders  {"customerId":"101","product":"Laptop","amount":99}
- POST http://localhost:8082/api/customers  {"name":"Test User","email":"test@example.com"}
- GET http://localhost:8081/actuator, then /actuator/health, /info, /beans, /metrics
- Dashboard: http://localhost:8888 (both services should be UP)
- Stop a service to see it go offline on the dashboard.
