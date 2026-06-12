# E-Commerce Marketplace ER Diagram

This ER design covers all core entities for the marketplace backend.

Entities:
- users
- roles
- permissions
- user_roles
- addresses
- categories
- brands
- products
- product_images
- product_variants
- inventory
- carts
- cart_items
- wishlists
- wishlist_items
- orders
- order_items
- payments
- refunds
- reviews
- coupons
- notifications
- seller_profiles
- stores
- banners
- audit_logs

Relationships:
- users -> user_roles -> roles
- roles -> role_permissions -> permissions
- users -> addresses
- categories -> products
- brands -> products
- products -> product_images
- products -> product_variants -> inventory
- users -> carts -> cart_items -> product_variants
- users -> wishlists -> wishlist_items -> products
- users -> orders -> order_items -> product_variants
- orders -> payments -> refunds
- users -> reviews -> products
- users -> notifications
- users -> seller_profiles -> stores
- audit_logs tracks actions across resources

Indexes:
- products(category_id)
- products(brand_id)
- orders(user_id)
- order_items(order_id)
- cart_items(cart_id)
- notifications(user_id)
- reviews(product_id)
- seller_profiles(user_id)

This design supports role-based access, search, checkout, inventory, seller stores, notifications, and audit logging.
