# User API Spec
### (in user access)

## Register User

Endpoint : POST /api/users

Request Body :

```json
{
  "username" : "name",
  "password" : "rahasia",
  "name" : "Name" 
}
```

Response Body (Success) :

```json
{
    "header": {
        "statusCode": 201,
        "responseType": "application/json"
    },
    "message": "Success",
    "data": {
        "username": "name",
        "name": "Name"
    }
}
```

Response Body (Failed) :

```json
{
    "header": {
        "statusCode": 400,
        "responseType": "application/json"
    },
    "message": "username: must not be blank",
    "data": null
}
```

## Login User

Endpoint : POST /api/auth/login

Request Body :

```json
{
  "username" : "name",
  "password" : "rahasia" 
}
```

Response Body (Success) :

```json
{
    "header": {
        "statusCode": 200,
        "responseType": "application/json"
    },
    "message": "Success",
    "data": {
        "token": "9c6d20f8-8039-454e-ad1e-a4ed8166482b",
        "expiredAt": 1779814685515
    }
}
```

Response Body (Failed, 400) :

```json
{
    "header": {
        "statusCode": 400,
        "responseType": "application/json"
    },
    "message": "Username or password wrong",
    "data": null
}
```

## Get User

Endpoint : GET /api/users/current

Request Header :

- USER-API-TOKEN : Token (Mandatory) 

Response Body (Success) :

```json
{
    "header": {
        "statusCode": 200,
        "responseType": "application/json"
    },
    "message": "Success",
    "data": {
        "username": "test",
        "name": "Test"
    }
}
```

Response Body (Failed, 401) :

```json
{
    "header": {
        "statusCode": 401,
        "responseType": "application/json"
    },
    "message": "Unauthorized",
    "data": null
}
```

## Update User

Endpoint : PATCH /api/users/current

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Request Body : 

```json
{
  "name" : "Name Only",         // put if only want to update name
  "password" : "new password"   // put if only want to update password
}
```

Response Body (Success) :

```json
{
    "header": {
        "statusCode": 200,
        "responseType": "application/json"
    },
    "message": "Success",
    "data": {
        "username": "name",
        "name": "Name Only"
    }
}
```

Response Body (Failed, 401) :

```json
{
    "header": {
        "statusCode": 401,
        "responseType": "application/json"
    },
    "message": "Unauthorized",
    "data": null
}
```

## Logout User

Endpoint : DELETE /api/auth/logout

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Response Body (Success) :

```json
{
    "header": {
        "statusCode": 200,
        "responseType": "application/json"
    },
    "message": "Success",
    "data": null
}
```
Response Body (Failed, 401) :

```json
{
    "header": {
        "statusCode": 401,
        "responseType": "application/json"
    },
    "message": "Unauthorized",
    "data": null
}
```
