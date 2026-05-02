# Courier API Spec
### (in user access)

## Create Courier

Endpoint : POST /api/couriers

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Request Body :

```json
{
  "initial" : "BBB",
  "username" : "courier",
  "password" : "test",
  "name" : "Courier",
  "address" : "Address",
  "phone" : "08122222222",
  "courierAreaCode" : "AAA"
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
        "initial": "BBB",
        "username": "courier",
        "name": "Courier",
        "address": "Address",
        "phone": "0812345678",
        "courierAreaCode": "AAA",
        "isActive": 1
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
    "message": "initial: must not be blank",
    "data": null
}
```

## Update Courier

Endpoint : PUT /api/couriers/{initial}

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Request Body :

```json
{
  "password" : "tested",
  "name" : "New Courier",
  "address" : "New Address",
  "phone" : "0812333333",
  "courierAreaCode" : "AAA",
  "isActive": 0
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
        "initial": "BBB",
        "username": "courier",
        "name": "New Courier",
        "address": "New Address",
        "phone": "0812333333",
        "courierAreaCode": "AAA",
        "isActive": 0
    }
}
```

Response Body (Failed) :

```json
{
    "header": {
        "statusCode": 404,
        "responseType": "application/json"
    },
    "message": "Courier not found",
    "data": null
}
```

## Get Courier

Endpoint : GET /api/courier/{initial}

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
        "initial": "BBB",
        "username": "courier",
        "name": "Courier",
        "address": "Address",
        "phone": "0812345678",
        "courierAreaCode": "AAA",
        "isActive": 1
    }
}
```

Response Body (Failed) :

```json
{
    "header": {
        "statusCode": 404,
        "responseType": "application/json"
    },
    "message": "Courier not found",
    "data": null
}
```

## Remove Courier

Endpoint : DELETE /api/couriers/{initial}

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Response Body (Success) :

```json
{
    "header": {
        "statusCode": 204,
        "responseType": "application/json"
    },
    "message": "Success",
    "data": null
}
```

Response Body (Failed) :

```json
{
    "header": {
        "statusCode": 404,
        "responseType": "application/json"
    },
    "message": "Courier not found",
    "data": null
}
```

## Search (List) Courier

Endpoint : GET /api/couriers

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Request Params

```json
{
    "initial": "GAG",         // optional
    "name" : "Name",          // optional
    "address" : "Address",    // optional
    "phone" : "0812222222",   // optional
    "page" : 0,               // default 0
    "size" : 10               // default 10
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
    "data": [
        {
            "initial": "B15",
            "username": "courier15",
            "name": "Courier",
            "address": "Address",
            "phone": "0812345678",
            "courierAreaCode": "AAA",
            "isActive": 1
        },
        {
            "initial": "B16",
            "username": "courier16",
            "name": "Courier",
            "address": "Address",
            "phone": "0812345678",
            "courierAreaCode": "AAA",
            "isActive": 1
        },
        {
            "initial": "B17",
            "username": "courier17",
            "name": "Courier",
            "address": "Address",
            "phone": "0812345678",
            "courierAreaCode": "AAA",
            "isActive": 1
        }
    ],
    "paging": {
        "currentPage": 0,
        "totalPage": 10,
        "size": 10
    }
}
```
Response Body (Not Found) :

```json
"header": {
        "statusCode": 200,
        "responseType": "application/json"
    },
    "message": "Success",
    "data": []
}
```
