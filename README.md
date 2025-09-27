# store-api
A RESTful e-commerce store API built with Java and Spring Boot, featuring JWT authentication, user management, product catalog, cart, and order handling.

## API Endpoints

### Auth & User Management
POST	/auth/signup	Register new user
POST	/auth/signin	Login & get JWT
POST	/auth/refresh	get JWT refresh
GET	/users/me	Get user profile
PUT	/users/me	Update profile
PATCH	/users/me/password	Change password
DELETE	/users/me	Delete account
GET	/admin/users	List all users
DELETE	/admin/users/{id}	Delete a user

### Product Catalog
GET	/products	List products
GET	/products/{id}	Get product details
POST	/products	Add product
PUT	/products/{id}	Update product
DELETE	/products/{id}	Delete product
GET	/categories	List categories
GET	/categories/{id}	Get category
POST	/categories	Add category
PUT	/categories/{id}	Update category
DELETE	/categories/{id}	Delete category

### Shopping Cart
GET	/cart	View current cart
POST	/cart	Add item to cart
PUT	/cart/{itemId}	Update item quantity
DELETE	/cart/{itemId}	Remove item from cart
DELETE	/cart	Clear cart

### Orders
POST	/orders	Create order (checkout)
GET	/orders	List user orders
GET	/orders/{id}	Get order details
PUT	/orders	Update order status
GET	/admin/orders	List all orders

