# Seller API Spec
### (in user access)

## Create Seller

Endpoint : POST /api/sellers

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Request Body :

```json
{
  "initCourier" : "BBB",
  "username" : "seller",
  "password" : "test",
  "name" : "Seller",
  "address" : "Address",
  "phone" : "08122222222",
  "bankName" : "Bank",
  "bankAccount" : "34512378",
  "accountHolderName" : "Seller",
  "sellerAreaCode" : "AAA"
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
        "initCourier": "BBB",
        "name": "Seller",
        "address": "Address",
        "phone": "08122222222",
        "bankName" : "Bank",
        "bankAccount" : "34512378",
        "accountHolderName" : "Seller",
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
    "message": "username: must not be blank",
    "data": null
}
```

## Update Seller

Endpoint : PUT /api/sellers/{id}

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Request Body :

```json
{
  "initCourier" : "BBB",
  "password" : "test",
  "name" : "Seller",
  "address" : "Address",
  "phone" : "08122222222",
  "bankName" : "Bank",
  "bankAccount" : "34512378",
  "accountHolderName" : "Seller",
  "sellerAreaCode" : "AAA",
  "isActive": 0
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
        "initCourier": "BBB",
        "name": "Seller",
        "address": "Address",
        "phone": "08122222222",
        "bankName" : "Bank",
        "bankAccount" : "34512378",
        "accountHolderName" : "Seller",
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
    "message": "Seller not found",
    "data": null
}
```

## Get Seller

Endpoint : GET /api/seller/{id}

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Response Body (Success) :

```json
{
    "header": {
        "statusCode": 201,
        "responseType": "application/json"
    },
    "message": "Success",
    "data": {
        "initCourier": "BBB",
        "name": "Seller",
        "address": "Address",
        "phone": "08122222222",
        "bankName" : "Bank",
        "bankAccount" : "34512378",
        "accountHolderName" : "Seller",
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
    "message": "Seller not found",
    "data": null
}
```

## Remove Seller

Endpoint : DELETE /api/sellers/{id}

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
    "message": "Seller not found",
    "data": null
}
```

## Search (List) Seller

Endpoint : GET /api/sellers

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Request Params

```json
{
    "initCourier": "GAG",     // optional
    "name" : "Name",          // optional
    "address" : "Address",    // optional
    "phone" : "0812222222",   // optional
    "sellerAreaCode" : "DDD", // optional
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
            "initCourier": "BBB",
            "name": "Seller1",
            "address": "Address1",
            "phone": "08122222222",
            "bankName" : "Bank",
            "bankAccount" : "34512378",
            "accountHolderName" : "Seller1",
            "courierAreaCode": "AAA",
            "isActive": 1
        },
        {
            "initCourier": "CCC",
            "name": "Seller2",
            "address": "Address2",
            "phone": "08122222222",
            "bankName" : "Bank",
            "bankAccount" : "34512378",
            "accountHolderName" : "Seller2",
            "courierAreaCode": "AAA",
            "isActive": 1
        },
        {
            "initCourier": "DDD",
            "name": "Seller3",
            "address": "Address3",
            "phone": "08122222222",
            "bankName" : "Bank",
            "bankAccount" : "34512378",
            "accountHolderName" : "Seller3",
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
