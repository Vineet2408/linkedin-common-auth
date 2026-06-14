# Common Auth

A reusable Spring Boot authentication library for microservices.

## Overview

Common Auth provides a centralized mechanism for propagating authenticated user information across microservices.

Instead of every service parsing JWT tokens independently, authentication is performed at the API Gateway level. The gateway extracts the authenticated user identifier and forwards it to downstream services using request headers.

This library intercepts incoming requests, extracts user information from headers, and stores it in a request-scoped context using ThreadLocal storage.

## Features

* Authentication context propagation
* Request interceptor for incoming HTTP requests
* Thread-safe request-scoped user context
* Lightweight integration with Spring Boot applications
* Centralized authentication handling across services

## Architecture

Client Request
→ API Gateway
→ JWT Validation
→ Add X-User-Id Header
→ Microservice
→ RequestInterceptor
→ AuthContextHolder
→ Business Logic

## Components

### AuthContextHolder

Stores authenticated user information for the current request.

Example:

```java
Long currentUserId = AuthContextHolder.getCurrentUserId();
```

### RequestInterceptor

Intercepts incoming requests and extracts the following header:

```http
X-User-Id
```

The user ID is then stored in AuthContextHolder.

### WebMvcConfig

Registers RequestInterceptor with Spring MVC.

## Requirements

* Java 21+
* Spring Boot 3.x

## Installation

Add dependency:

```xml
<dependency>
    <groupId>com.shuttle.linkedIn</groupId>
    <artifactId>common-auth</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Usage

Inside a service:

```java
Long userId = AuthContextHolder.getCurrentUserId();
```

Example:

```java
public void sendConnectionRequest(Long receiverUserId) {

    Long senderUserId = AuthContextHolder.getCurrentUserId();

    // business logic
}
```

## API Gateway Requirement

The gateway must add:

```http
X-User-Id
```

to forwarded requests.

Example:

```java
ServerWebExchange mutatedExchange = exchange.mutate()
    .request(r -> r.header("X-User-Id", userId))
    .build();
```

## Future Enhancements

* AuthContext object
* User roles support
* Permission support
* Auto-configuration starter
* Custom authorization annotations
* OAuth2 integration

## Version

Current Version: 1.0.0
