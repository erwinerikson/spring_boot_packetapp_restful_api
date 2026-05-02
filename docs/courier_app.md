# Courier Application API Spec
### (in courier access)

## Login Courier

Endpoint : POST /api/auth/courier/login

Request Body :

```json
{
  "username" : "courier",
  "password" : "test"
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

Response Body (Failed) :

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
## Upload Packet Data

Endpoint: POST /api/packets/upload

Request Header:
- COURIER-API-TOKEN: token

Request Param:
```json
{
    "pickUpCourier": "ABC",
    "sellerId": "",             // Optional
    "packetAreaCode": "AAA",    // Optional
    "pricePacket": 20,
    "shippingCost": 10,
    "isPaidCash": 0,            // Choice only 0 or 1, Default 0 (not paid in cash)
    "isReturnPacket": 0,        // Choice only 0 or 1, Default 0 (no return packet)
    "file": MultipartFile       // ContentType: image/png, image/jpeg, image/jpg
}
```
Response Body (Success):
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
        "sellerId": "",
        "photoPacketLabel": "http://bla.com/uploads/images/1776085153744_495644537.jpg",
        "packetAreaCode": "AAA",
        "pricePacket": 20,
        "shippingCost": 10,
        "isPaidCash": 0,
        "isReturnPacket": 0
    }
}
```
Response Body (Failed):
```json
{
    "header": {
        "statusCode": 400,
        "responseType": "application/json"
    },
    "message": "pickUpCourier: must not be blank",
    "data": null
}
```

## GET Packet Data based on Packet ID

Endpoint: GET /api/courier/packet/{id}

Request Header:
- COURIER-API-TOKEN: token

Response Body (Success):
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
        "deliveryCourier": "",
        "sellerId": "",
        "packetAreaCode": "AAA",
        "photoPacketLabel": "http://bla.com/uploads/images/1776085153744_495644537.jpg",
        "pickUpDate": "2026-04-13T17:48:18.596Z",
        "deliveryDate": null,
        "deliveredDate": null,
        "pricePacket": 20,
        "shippingCost": 10,
        "isPaidCash": 0,
        "isReturnPacket": 0,
        "statusPacket": 0
    }
}
```
Response Body (Failed):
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
## GET Packet Data based on Packet PickUp

Endpoint: GET /api/courier/packet/pick-up/{initial}

Request Header:
- COURIER-API-TOKEN: token

Response Body (Success):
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
            "deliveryCourier": "",
            "sellerId": "",
            "packetAreaCode": "AAA",
            "photoPacketLabel": "http://bla.com/uploads/images/1776085153744_495644537.jpg",
            "pickUpDate": "2026-04-13T17:48:18.596Z",
            "deliveryDate": null,
            "deliveredDate": null,
            "pricePacket": 20,
            "shippingCost": 10,
            "isPaidCash": 0,
            "isReturnPacket": 0,
            "statusPacket": 0
        },
        {
            "id": "PK0000000002",
            "pickUpCourier": "ABC",
            "deliveryCourier": "",
            "sellerId": "",
            "packetAreaCode": "AAA",
            "photoPacketLabel": "http://bla.com/uploads/images/1776085153453_495644545.jpg",
            "pickUpDate": "2026-04-13T17:48:18.596Z",
            "deliveryDate": null,
            "deliveredDate": null,
            "pricePacket": 20,
            "shippingCost": 10,
            "isPaidCash": 0,
            "isReturnPacket": 0,
            "statusPacket": 0
        }
    ]
}
```
Response Body (Failed):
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
## GET Packet Data based on Packet Delivery

Endpoint: GET /api/courier/packet/delivery/{initial}

Request Header:
- COURIER-API-TOKEN: token

Response Body (Success):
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
            "deliveryCourier": "CDE",
            "sellerId": "",
            "packetAreaCode": "AAA",
            "photoPacketLabel": "http://bla.com/uploads/images/1776085153744_495644537.jpg",
            "pickUpDate": "2026-04-13T17:48:18.596Z",
            "deliveryDate": "2026-04-13T17:48:18.596Z",
            "deliveredDate": null,
            "pricePacket": 20,
            "shippingCost": 10,
            "isPaidCash": 0,
            "isReturnPacket": 0,
            "statusPacket": 1
        },
        {
            "id": "PK0000000002",
            "pickUpCourier": "ABC",
            "deliveryCourier": "CDE",
            "sellerId": "",
            "packetAreaCode": "AAA",
            "photoPacketLabel": "http://bla.com/uploads/images/1776085153453_495644545.jpg",
            "pickUpDate": "2026-04-13T17:48:18.596Z",
            "deliveryDate": "2026-04-13T17:48:18.596Z",
            "deliveredDate": null,
            "pricePacket": 20,
            "shippingCost": 10,
            "isPaidCash": 0,
            "isReturnPacket": 0,
            "statusPacket": 1
        }
    ]
}
```
Response Body (Failed):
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
## GET Packet Data based on Packet Delivered

Endpoint: GET /api/courier/packet/delivered/{initial}

Request Header:
- COURIER-API-TOKEN: token

Response Body (Success):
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
            "deliveryCourier": "CDE",
            "sellerId": "",
            "packetAreaCode": "AAA",
            "photoPacketLabel": "http://bla.com/uploads/images/1776085153744_495644537.jpg",
            "pickUpDate": "2026-04-13T17:48:18.596Z",
            "deliveryDate": "2026-04-13T17:48:18.596Z",
            "deliveredDate": "2026-04-13T17:48:18.596Z",
            "pricePacket": 20,
            "shippingCost": 10,
            "isPaidCash": 0,
            "isReturnPacket": 0,
            "statusPacket": 2
        },
        {
            "id": "PK0000000002",
            "pickUpCourier": "ABC",
            "deliveryCourier": "CDE",
            "sellerId": "",
            "packetAreaCode": "AAA",
            "photoPacketLabel": "http://bla.com/uploads/images/1776085153453_495644545.jpg",
            "pickUpDate": "2026-04-13T17:48:18.596Z",
            "deliveryDate": "2026-04-13T17:48:18.596Z",
            "deliveredDate": "2026-04-13T17:48:18.596Z",
            "pricePacket": 20,
            "shippingCost": 10,
            "isPaidCash": 0,
            "isReturnPacket": 0,
            "statusPacket": 2
        }
    ]
}
```
Response Body (Failed):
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
## GET Packet Data Cancel

Endpoint: GET /api/courier/packet/cancel/{initial}

Request Header:
- COURIER-API-TOKEN: token

Response Body (Success):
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
            "deliveryCourier": "CDE",
            "sellerId": "",
            "packetAreaCode": "AAA",
            "photoPacketLabel": "http://bla.com/uploads/images/1776085153744_495644537.jpg",
            "pickUpDate": "2026-04-13T17:48:18.596Z",
            "deliveryDate": "2026-04-13T17:48:18.596Z",
            "deliveredDate": "2026-04-13T17:48:18.596Z",
            "pricePacket": 20,
            "shippingCost": 10,
            "isPaidCash": 0,
            "isReturnPacket": 0,
            "statusPacket": 4
        },
        {
            "id": "PK0000000002",
            "pickUpCourier": "ABC",
            "deliveryCourier": "CDE",
            "sellerId": "",
            "packetAreaCode": "AAA",
            "photoPacketLabel": "http://bla.com/uploads/images/1776085153453_495644545.jpg",
            "pickUpDate": "2026-04-13T17:48:18.596Z",
            "deliveryDate": "2026-04-13T17:48:18.596Z",
            "deliveredDate": "2026-04-13T17:48:18.596Z",
            "pricePacket": 20,
            "shippingCost": 10,
            "isPaidCash": 0,
            "isReturnPacket": 0,
            "statusPacket": 4
        }
    ]
}
```
Response Body (Failed):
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
## PUT Packet Update is being Delivery

Endpoint: PUT /api/courier/{initial}/packet/delivery/{id}

Request Header:
- COURIER-API-TOKEN: token

Request Params:
```json
    "initial"   : courier initial
    "id"        : packet id
```

Response Body (Success):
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
        "deliveredDate": null,
        "pricePacket": 20,
        "shippingCost": 10,
        "isPaidCash": 0,
        "isReturnPacket": 0,
        "statusPacket": 1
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
    "message": "Packet not found",
    "data": null
}
```
## PUT Packet Update has been Delivered

Endpoint: PUT /api/courier/{initial}/packet/delivered/{id}

Request Header:
- COURIER-API-TOKEN: token

Request Params:
```json
    "initial"   : courier initial
    "id"        : packet id
```

Response Body (Success):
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
        "pricePacket": 20,
        "shippingCost": 10,
        "isPaidCash": 0,
        "isReturnPacket": 0,
        "statusPacket": 2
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
    "message": "Packet not found",
    "data": null
}
```

## Packet Transactions

Endpoint : GET /api/courier/transactions/{initial}

Request Header :

- COURIER-API-TOKEN : Token (Mandatory)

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

## Logout Courier

Endpoint : DELETE /api/auth/courier/logout

Request Header :

- COURIER-API-TOKEN : Token (Mandatory)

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
