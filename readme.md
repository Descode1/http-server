# Minimal HTTP Server

A simple HTTP server built from scratch in Java using raw sockets.

## Setup

1. Compile: `javac Main.java`
2. Run: `java Main`

## Usage

- `http://localhost:6969/` - Serves index.html
- `http://localhost:6969/hello` - Serves greeting page
- Any other path returns 404

## Features

- Serves static files and dynamic content
- Basic HTTP/1.1 response formatting
- Simple path routing

Built to learn HTTP fundamentals without frameworks.