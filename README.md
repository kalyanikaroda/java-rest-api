# Item API - Java REST Backend

## Overview
This is a simple Java backend application that implements a RESTful API for managing a collection of items.  
The application demonstrates basic CRUD operations and input validation using **Java Servlets** with an **in-memory data store (ArrayList)**.  
This project can be used as a starting point for e-commerce-like applications, movie catalogs, or any item collection management system.

---

## Features
- Add a new item to the collection.
- Retrieve a single item by its ID.
- Input validation to ensure required fields are present.
- Simple and lightweight design using Java Servlets.
- Uses **Gson** library for JSON serialization.

---

## Technology Stack
- **Java 21**
- **Apache Tomcat 10.1**
- **Servlet API**
- **Gson** (for JSON handling)
- **In-memory storage** using ArrayList
- **Eclipse IDE** (development)

---


---

## API Endpoints

### 1. Add a new item
- **Method:** POST  
- **URL:** `/ItemApi/items`  
- **Headers:** `Content-Type: application/json`  
- **Request Body Example:**
```json
{
  "id": 1,
  "name": "Sample Item",
  "description": "This is a sample item description"
}

. Response: Returns the created item in JSON format.


### 2. Get a single item by ID

Method: GET

URL: /ItemApi/items?id={itemId}

Response:

200 OK with item details in JSON.

400 Bad Request if id is missing.

404 Not Found if the item does not exist.


***How to Run the Application***

1. Clone the repository
git clone https://github.com/kalyanikaroda/java-rest-api.git
cd java-rest-api

2. Open in Eclipse IDE (or any Java IDE)

Import as Existing Maven/Java Project if applicable.

Make sure the gson-2.10.1.jar is in WEB-INF/lib.

3. Deploy to Apache Tomcat

Add project to Tomcat server in Eclipse.

Start the server.

The base URL will be http://localhost:8080/ItemApi.

4.Test API

Use Postman or any HTTP client.

Send GET/POST requests to the endpoints described above.
#AUTHOR#
Kalyani Karoda

Email: karodakalyani74@gmail.com

GitHub: https://github.com/kalyanikaroda
