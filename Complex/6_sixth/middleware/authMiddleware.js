const jwt = require('jsonwebtoken');
const SECRET_KEY = '20b1dd68b6630b716b5ab5a86a00d296cfa736e58fb86cbe4342b96f050154b54b0a35231259357919ba5375997f6c6f2ca7413eb5854d2336a88f6f1603383d';

// Middleware to protect routes
function authenticateToken(req, res, next) {
    const token = req.headers['authorization']?.split(' ')[1];
    if (!token) return res.status(401).json({ message: 'Access token missing' });

    jwt.verify(token, SECRET_KEY, (err, user) => {
        if (err) return res.status(403).json({ message: 'Invalid token' });
        req.user = user; // attach user info to request
        next();
    });
}

module.exports = authenticateToken;
