curl localhost:8080/v1/users/1 -v

curl localhost:8080/v1/users/register -X POST -H "Content-Type: application/json" -d '{"name":"John Doe","email":"john.doe@example.com"}' -v

curl localhost:8080/v1/users?page=0&size=5 -v

curl localhost:8080/v1/users/1 -X DELETE -v

curl localhost:8080/v1/users/1 -X PUT -H "Content-Type: application/json" -d '{"name":"John Doe","email":"john.email@example.com"}' -v
