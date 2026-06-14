# Changelog

All notable changes to this project will be documented in this file.

## [1.0.0] - 2026-06-14

### Added

* AuthContextHolder for request-scoped user storage
* RequestInterceptor for extracting user information from request headers
* WebMvcConfig for interceptor registration
* Support for X-User-Id propagation from API Gateway
* ThreadLocal based authentication context management

### Notes

Initial stable release.
