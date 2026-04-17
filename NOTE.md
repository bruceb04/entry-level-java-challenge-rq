## Quick note for external testing/usage

The API requires a key to be sent in the header for security. 

This is currently is set to be the environment variable for `API_SECURITY_KEY` and is also partially documented in `api/src/main/java/com/challenge/api/security/ApiKeyInterceptor.java`

An example request for testing would look like:
`curl -i -H "X-API-Key: dev-secret" http://localhost:8080/api/v1/employee/<uuid>`