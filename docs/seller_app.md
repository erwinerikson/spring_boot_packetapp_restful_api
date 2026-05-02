# Seller Application API Spec
### (in seller access)

## Login Seller

Endpoint : POST /api/auth/seller/login

Request Body :

```json
{
  "username" : "seller",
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

## GET Packet Data based on Packet ID

Endpoint: GET /api/seller/packet/{id}

Request Header:
- SELLER-API-TOKEN: token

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

Endpoint: GET /api/seller/packet/pick-up/{id}

Request Header:
- SELLER-API-TOKEN: token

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

Endpoint: GET /api/seller/packet/delivery/{id}

Request Header:
- SELLER-API-TOKEN: token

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

Endpoint: GET /api/seller/packet/delivered/{id}

Request Header:
- SELLER-API-TOKEN: token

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

Endpoint: GET /api/seller/packet/cancel/{id}

Request Header:
- SELLER-API-TOKEN: token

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

## Logout Seller

Endpoint : DELETE /api/auth/seller/logout

Request Header :

- SELLER-API-TOKEN : Token (Mandatory)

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
