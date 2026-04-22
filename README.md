# Walkie Talkies Chat Application

A simple client-server chat application built in Java using sockets for communication and Swing for the graphical user interface.

## Features

- Real-time messaging between client and server
- GUI-based chat interface
- Automatic scrolling message area
- Connection handling with error messages

## Prerequisites

- Java Development Kit (JDK) installed on your system
- Optional: "Clogo.jpeg" image file in the project directory for the client icon

## How to Run

1. **Compile the code:**
   ```
   javac Server.java Client.java
   ```

2. **Start the Server:**
   ```
   java Server
   ```
   The server will start listening on port 12345.

3. **Start the Client:**
   ```
   java Client
   ```
   The client will connect to the server at 127.0.0.1:12345.

4. **Chat:**
   - Type messages in the input field and press Enter to send.
   - Messages will appear in the chat area.
   - Type "exit" to terminate the chat from the server side.

## Notes

- The client connects to localhost (127.0.0.1). To connect over a network, modify the IP address in Client.java.
- Ensure the server is running before starting the client.
- The application uses a simple socket connection and does not include advanced features like user authentication or encryption.

## Troubleshooting

- If connection fails, check that the server is running and the port is not blocked.
- Ensure Java is properly installed and the classpath is set.
- For GUI issues, verify that Swing components are supported on your system.