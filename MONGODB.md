# MongoDB Configuration

## To enable MongoDB in the project:

### 1. Install MongoDB locally

#### Option A: With Docker (Recommended)

```bash
docker run -d --name mongodb-webflux -p 27017:27017 mongo:latest
```

#### Option B: With Homebrew

```bash
brew install mongodb/brew/mongodb-community
brew services start mongodb/brew/mongodb-community
```

### 2. Modify the configuration

Edit `src/main/resources/application.yml`:

```yaml
app:
  mongodb:
    enabled: true

spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/webflux_products
      auto-index-creation: true
```

### 3. Run with MongoDB enabled

```bash
mvn spring-boot:run
```

## Available endpoints with MongoDB:

- `GET /api/products` - List products
- `POST /api/products` - Create product
- `GET /api/products/{id}` - Get product by ID
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product
- `PATCH /api/products/{id}/deactivate` - Deactivate product

## Example product:

```json
{
  "name": "iPhone 15",
  "description": "Latest iPhone model",
  "price": 999.99,
  "category": "electronics",
  "stock": 50
}
```
