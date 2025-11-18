// Import http module
const http = require('http');
const os = require('os');
const path = require('path');

// Create a server
const server = http.createServer((req, res) => {
    res.writeHead(200, { 'Content-Type': 'text/plain' });
    res.end('Hello, this is a custom server!');
});

// Define a port
const PORT = 3000;

// Start listening on the port
server.listen(PORT, () => {
    console.log(`✅ Server is listening on port ${PORT}`);
});
