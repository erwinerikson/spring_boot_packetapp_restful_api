# Area API Spec
### (in user access)

## Create Area

Endpoint : POST /api/areas

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Request Body :

```json
{
  "areaCode" : "AAA",
  "region" : "Region"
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
        "areaCode": "AAA",
        "region": "Region",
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
    "message": "areaCode: must not be blank",
    "data": null
}
```

## Update Area

Endpoint : PUT /api/areas/{areaCode}

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Request Body :

```json
{
  "region" : "New Region",
  "isActive" : 0              // 0 or 1 only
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
        "areaCode": "AAA",
        "region": "New Region",
        "isActive": 0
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
    "message": "areaCode: size must be between 0 and 3",
    "data": null
}
```

## Get Area

Endpoint : GET /api/areas/{areaCode}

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
        "areaCode": "AAA",
        "region": "Region",
        "isActive": 1
    }
}
```

Response Body (Failed, 404) :

```json
{
    "header": {
        "statusCode": 404,
        "responseType": "application/json"
    },
    "message": "Area not found",
    "data": null
}
```
