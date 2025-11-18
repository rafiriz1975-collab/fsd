const EventEmitter = require('events');

// Create custom emitter
class MyEmitter extends EventEmitter {}

const myEmitter = new MyEmitter();

// Register a listener for 'greet' event
myEmitter.on('greet', (name) => {
    console.log(`Hello, ${name}! Welcome to Node.js Events!`);
});

// Emit the event
myEmitter.emit('greet', 'Ruhi');

// Another example — counting events
let count = 0;
myEmitter.on('count', () => {
    count++;
    console.log(`Event triggered ${count} times`);
});

myEmitter.emit('count');
myEmitter.emit('count');
myEmitter.emit('count');
