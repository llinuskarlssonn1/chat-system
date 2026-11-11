# Encrypted Chat App

A small proof-of-concept chat application built in Java.

## How to Run It

1. **Compile the code (from the root project folder):**
   ```bash
   javac -d bin chatsystem/src/main/shared/*.java chatsystem/src/main/server/*.java chatsystem/src/main/client/*.java
   ```
2. **Start the server:**
   ```bash
   java -cp bin main.server.ChatServer
   ```
3. **Open clients:**
   ```bash
   java -cp bin main.client.ChatClient
   ```

## Key Features
- Hybrid encryption (RSA + AES)
- Multi-client support using threads