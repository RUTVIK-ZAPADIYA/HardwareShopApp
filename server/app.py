from flask import Flask, request, jsonify
from flask_cors import CORS
from flask_sqlalchemy import SQLAlchemy
from datetime import datetime
import os

app = Flask(__name__)
app.config['SQLALCHEMY_DATABASE_URI'] = 'sqlite:///hardware_shop.db'
app.config['SQLALCHEMY_TRACK_MODIFICATIONS'] = False
db = SQLAlchemy(app)

# Enable CORS for all routes
CORS(app)

# Product Model
class Product(db.Model):
    id = db.Column(db.Integer, primary_key=True)
    name = db.Column(db.String(100), nullable=False)
    description = db.Column(db.Text)
    price = db.Column(db.Float, nullable=False)
    quantity = db.Column(db.Integer, default=0)
    category = db.Column(db.String(50))
    created_at = db.Column(db.DateTime, default=datetime.utcnow)
    updated_at = db.Column(db.DateTime, default=datetime.utcnow, onupdate=datetime.utcnow)

# Create database tables
with app.app_context():
    db.create_all()

@app.route('/')
def home():
    return jsonify({
        'message': 'Hardware Shop Management Server',
        'status': 'running',
        'endpoints': {
            'GET /products': 'Get all products',
            'POST /products': 'Add new product',
            'PUT /products/<id>': 'Update product',
            'DELETE /products/<id>': 'Delete product',
            'GET /products/search': 'Search products'
        }
    })

@app.route('/products', methods=['GET'])
def get_products():
    try:
        products = Product.query.all()
        product_list = []
        for product in products:
            product_list.append({
                'id': product.id,
                'name': product.name,
                'description': product.description,
                'price': product.price,
                'quantity': product.quantity,
                'category': product.category,
                'created_at': product.created_at.isoformat(),
                'updated_at': product.updated_at.isoformat()
            })
        return jsonify({'success': True, 'products': product_list})
    except Exception as e:
        return jsonify({'success': False, 'error': str(e)}), 500

@app.route('/products', methods=['POST'])
def add_product():
    try:
        data = request.get_json()
        
        # Validate required fields
        if not data or 'name' not in data or 'price' not in data:
            return jsonify({'success': False, 'error': 'Name and price are required'}), 400
        
        # Create new product
        new_product = Product(
            name=data['name'],
            description=data.get('description', ''),
            price=float(data['price']),
            quantity=int(data.get('quantity', 0)),
            category=data.get('category', 'General')
        )
        
        db.session.add(new_product)
        db.session.commit()
        
        return jsonify({
            'success': True,
            'message': 'Product added successfully',
            'product': {
                'id': new_product.id,
                'name': new_product.name,
                'description': new_product.description,
                'price': new_product.price,
                'quantity': new_product.quantity,
                'category': new_product.category,
                'created_at': new_product.created_at.isoformat()
            }
        }), 201
        
    except Exception as e:
        db.session.rollback()
        return jsonify({'success': False, 'error': str(e)}), 500

@app.route('/products/<int:product_id>', methods=['PUT'])
def update_product(product_id):
    try:
        product = Product.query.get_or_404(product_id)
        data = request.get_json()
        
        if 'name' in data:
            product.name = data['name']
        if 'description' in data:
            product.description = data['description']
        if 'price' in data:
            product.price = float(data['price'])
        if 'quantity' in data:
            product.quantity = int(data['quantity'])
        if 'category' in data:
            product.category = data['category']
        
        product.updated_at = datetime.utcnow()
        db.session.commit()
        
        return jsonify({
            'success': True,
            'message': 'Product updated successfully',
            'product': {
                'id': product.id,
                'name': product.name,
                'description': product.description,
                'price': product.price,
                'quantity': product.quantity,
                'category': product.category,
                'updated_at': product.updated_at.isoformat()
            }
        })
        
    except Exception as e:
        db.session.rollback()
        return jsonify({'success': False, 'error': str(e)}), 500

@app.route('/products/<int:product_id>', methods=['DELETE'])
def delete_product(product_id):
    try:
        product = Product.query.get_or_404(product_id)
        db.session.delete(product)
        db.session.commit()
        
        return jsonify({
            'success': True,
            'message': 'Product deleted successfully'
        })
        
    except Exception as e:
        db.session.rollback()
        return jsonify({'success': False, 'error': str(e)}), 500

@app.route('/products/search', methods=['GET'])
def search_products():
    try:
        query = request.args.get('q', '')
        category = request.args.get('category', '')
        
        products_query = Product.query
        
        if query:
            products_query = products_query.filter(
                Product.name.contains(query) | 
                Product.description.contains(query)
            )
        
        if category:
            products_query = products_query.filter(Product.category == category)
        
        products = products_query.all()
        product_list = []
        
        for product in products:
            product_list.append({
                'id': product.id,
                'name': product.name,
                'description': product.description,
                'price': product.price,
                'quantity': product.quantity,
                'category': product.category,
                'created_at': product.created_at.isoformat()
            })
        
        return jsonify({'success': True, 'products': product_list})
        
    except Exception as e:
        return jsonify({'success': False, 'error': str(e)}), 500

@app.route('/stats', methods=['GET'])
def get_stats():
    try:
        total_products = Product.query.count()
        total_value = db.session.query(db.func.sum(Product.price * Product.quantity)).scalar() or 0
        categories = db.session.query(Product.category, db.func.count(Product.id)).group_by(Product.category).all()
        
        return jsonify({
            'success': True,
            'stats': {
                'total_products': total_products,
                'total_inventory_value': round(total_value, 2),
                'categories': [{'name': cat, 'count': count} for cat, count in categories]
            }
        })
        
    except Exception as e:
        return jsonify({'success': False, 'error': str(e)}), 500

if __name__ == '__main__':
    print("🚀 Starting Hardware Shop Management Server...")
    print("📱 Server will be accessible at: http://localhost:5000")
    print("🌐 Make sure your laptop and mobile devices are on the same WiFi network")
    print("📊 Database will be created automatically")
    
    # Get local IP address for network access
    import socket
    try:
        hostname = socket.gethostname()
        local_ip = socket.gethostbyname(hostname)
        print(f"💻 Your laptop's local IP: {local_ip}")
        print(f"📱 Mobile apps should connect to: http://{local_ip}:5000")
    except:
        print("⚠️  Could not determine local IP address")
    
    app.run(host='0.0.0.0', port=5000, debug=True)
