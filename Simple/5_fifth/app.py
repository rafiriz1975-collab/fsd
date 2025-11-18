# app.py
from flask import Flask, request, render_template, make_response

app = Flask(__name__)

@app.route('/')
def index():
    # Get visit count
    visits = int(request.cookies.get('visits', 0)) + 1
    
    # Get language preference
    user_language = request.cookies.get('user_language')
    print(f"User language: {user_language}, Visits: {visits}")
    
    # Create response with updated visit count
    resp = make_response(render_template('index.html', visits=visits, user_language=user_language))
    resp.set_cookie('visits', str(visits))
    return resp

@app.route('/set_language/<language>')
def set_language(language):
    resp = make_response(f'''
        <html>
        <head><style>body{{font-family:Arial;text-align:center;margin-top:100px}}</style></head>
        <body>
            <h1>Language Updated!</h1>
            <p>Your language has been set to <strong>{language}</strong></p>
            <p><a href="/" style="color:#007bff">Go back to home</a></p>
        </body>
        </html>
    ''')
    resp.set_cookie('user_language', language)
    return resp

@app.route('/reset')
def reset():
    resp = make_response('''
        <html>
        <head><style>body{font-family:Arial;text-align:center;margin-top:100px}</style></head>
        <body>
            <h2>Counter Reset!</h2>
            <p><a href="/" style="color:#007bff">Go back</a></p>
        </body>
        </html>
    ''')
    resp.set_cookie('visits', '0')
    return resp

if __name__ == '__main__':
    app.run(debug=True)