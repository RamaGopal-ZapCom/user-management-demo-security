# user-management-demo-security
curl --location 'http://localhost:9090/api/users/createUser' \
--header 'Content-Type: application/json' \
--header 'Authorization: Basic YWRtaW5AZXhhbXBsZS5jb206YWRtaW4xMjM=' \
--header 'Cookie: JSESSIONID=B894AB900554711703CBCE5B82CBD0DE' \
--data-raw '{
"email": "testuser113@example.com",
"fullName": "Test User",
"password": "testpass",
"role": "SUPER_ADMIN",
"propertyId": "property123",
"departmentIds": ["dept1", "dept2"]
}'







#
curl --location 'http://localhost:9090/api/users/createUser' \
--header 'Content-Type: application/json' \
--header 'Authorization: Basic YWRtaW5AZXhhbXBsZS5jb206YWRtaW4xMjM=' \
--header 'Cookie: JSESSIONID=B894AB900554711703CBCE5B82CBD0DE' \
--data-raw '{
"email": "testuser113@example.com",
"fullName": "Test User",
"password": "testpass",
"role": "SUPER_ADMIN",
"propertyId": "property123",
"departmentIds": ["dept1", "dept2"]
}'