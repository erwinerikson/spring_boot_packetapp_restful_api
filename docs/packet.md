# Packet API Spec
### (in user access)

## Update Packet

Endpoint : PATCH /api/users/packets/{id}

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Request Body :

```json
{
  "deliveryCourier" : "CDF",                    // Optional
  "packetAreaCode" : "AAA",                     // Optional
  "deliveryDate" : "20-10-2025 11:23:54",       // Optional | pattern = "dd-MM-yyyy HH:mm:ss"
  "deliveredDate" : "20-10-2025 11:23:54",      // Optional | pattern = "dd-MM-yyyy HH:mm:ss"
  "transactionDate" : "20-10-2025 11:23:54",    // Optional | pattern = "dd-MM-yyyy HH:mm:ss"
  "userTransaction" : "qwerty",                 // Optional
  "pricePacket" : "20",                         // Optional
  "shippingCost" : "10",                        // Optional
  "isPaidCash" : "0",                           // Optional
  "isReturnPacket" : "0",                       // Optional
  "statusPacket" : "2"                          // Optional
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
        "id": "PK0000000001",
        "pickUpCourier": "ABC",
        "deliveryCourier": "CDF",
        "sellerId": "",
        "packetAreaCode": "AAA",
        "photoPacketLabel": "http://bla.com/uploads/images/1776085153744_495644537.jpg",
        "pickUpDate": "2026-04-13T17:48:18.596Z",
        "deliveryDate": "2026-04-13T17:48:18.596Z",
        "deliveredDate": "2026-04-13T17:48:18.596Z",
        "transactionDate": "2026-04-13T17:48:18.596Z",
        "userTransaction": "qwerty",
        "pricePacket": 20,
        "shippingCost": 10,
        "isPaidCash": 0,
        "isReturnPacket": 0,
        "statusPacket": 2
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
    "message": "Packet not found",
    "data": null
}
```

## Search (List) Packet

Endpoint : GET /users/search

Request Header :

- USER-API-TOKEN : Token (Mandatory)

Request Params

```json
{
    "id": "PK0000000001",               // optional
    "pickUpCourier" : "BBB",            // optional
    "deliveryCourier" : "CCC",          // optional
    "sellerId" : "seller",              // optional
    "packetAreaCode" : "JKT",           // optional
    "pickUpDate" : "03-02-2026",        // optional | pattern = "dd-MM-yyyy"
    "deliveryDate" : "03-02-2026",      // optional | pattern = "dd-MM-yyyy"
    "deliveredDate" : "03-02-2026",     // optional | pattern = "dd-MM-yyyy"
    "transactionDate" : "03-02-2026",   // optional | pattern = "dd-MM-yyyy"
    "userTransaction" : "user",         // optional
    "pricePacket" : "20",               // optional
    "shippingCost" : "10",              // optional
    "isPaidCash" : "0",                 // optional | must be between 0 and 1
    "isReturnPacket" : "1",             // optional | must be between 0 and 1
    "statusPacket" : "3",               // optional | must be between 0 and 4
    "page" : "0",                       // default 0
    "size" : "10"                       // default 10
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
            "id": "PK0000000001",
            "pickUpCourier": "ABC",
            "deliveryCourier": "CDF",
            "sellerId": "",
            "packetAreaCode": "AAA",
            "photoPacketLabel": "http://bla.com/uploads/images/1776085153744_495644537.jpg",
            "pickUpDate": "2026-04-13T17:48:18.596Z",
            "deliveryDate": "2026-04-13T17:48:18.596Z",
            "deliveredDate": "2026-04-13T17:48:18.596Z",
            "transactionDate": "2026-04-13T17:48:18.596Z",
            "userTransaction": "qwerty",
            "pricePacket": 20,
            "shippingCost": 10,
            "isPaidCash": 0,
            "isReturnPacket": 0,
            "statusPacket": 2
        },
        {
            "id": "PK0000000002",
            "pickUpCourier": "ABC",
            "deliveryCourier": "CDF",
            "sellerId": "",
            "packetAreaCode": "AAA",
            "photoPacketLabel": "http://bla.com/uploads/images/1776085153744_495644537.jpg",
            "pickUpDate": "2026-04-13T17:48:18.596Z",
            "deliveryDate": "2026-04-13T17:48:18.596Z",
            "deliveredDate": "2026-04-13T17:48:18.596Z",
            "transactionDate": "2026-04-13T17:48:18.596Z",
            "userTransaction": "qwerty",
            "pricePacket": 20,
            "shippingCost": 10,
            "isPaidCash": 0,
            "isReturnPacket": 0,
            "statusPacket": 2
        },
    ],
    "paging": {
        "currentPage": 0,
        "totalPage": 10,
        "size": 2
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

## Packet Transactions

Endpoint : GET /api/users/transactions/{initial}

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
        "totalDeliveryPrice": 340000,
        "totalPricePaidInCash": 80000,
        "remainingDeliveryMoney": 260000,
        "totalShippingCost": 170000,
        "totalFeeShippingCost": 34000,
        "totalTransactions": 294000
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

## Remove Packet

Endpoint : DELETE /api/users/packets/{id}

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
    "message": "Packet not found",
    "data": null
}
```
