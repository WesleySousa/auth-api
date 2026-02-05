## Project for study Spring Boot with Spring Security


### Main goals
- A JWT authentication filter extracts and validates the token from the request header.
- Whitelist some API routes and protect those requiring a token.
- Perform the authentication, generate the JWT, and set an expiration time.
- Use the JWT generated to access protected routes.
- Catch authentication exceptions to customize the response sent to the client.


This study was created with reading the article in https://medium.com/@tericcabrel/implement-jwt-authentication-in-a-spring-boot-3-application-5839e4fd8fac
