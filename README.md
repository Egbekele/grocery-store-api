# Grocery Store API

The back end for an online grocery store, built with Java, Spring Boot and MySQL.
Shoppers can browse and filter products, and admins can manage the categories.

For this project I built the categories feature, fixed two bugs and wrote unit tests.
The website and starter code were provided by Year Up United. I added the holiday
welcome screen with help from AI.

## The Store

![Welcome screen](images/welcome.png)

Shoppers can filter by category, price and type. The category list comes from my API.

![Store with the category filter open](images/home.png)

## Only Admins Can Change Categories

A shopper who tries to add a category is blocked with a 403.

![Shopper blocked](images/admin-only.png)

An admin can add one, and gets a 201.

![Admin allowed](images/admin-allowed.png)

## How It Works

```mermaid
flowchart LR
    A[Website] --> B[Controller] --> C[Service] --> D[Repository] --> E[(MySQL)]
```

## What I Built

| Request | What it does | Who can use it |
|---|---|---|
| GET /categories | Shows all categories | Everyone |
| GET /categories/{id} | Shows one category | Everyone |
| GET /categories/{id}/products | Shows the products in a category | Everyone |
| POST /categories | Adds a category | Admin |
| PUT /categories/{id} | Updates a category | Admin |
| DELETE /categories/{id} | Deletes a category | Admin |

## Bugs I Fixed

1. **Missing products:** search only showed 24 of the 62 products, because it hid any that weren't featured.
2. **Stock didn't save:** updating a product skipped the stock, so the new number was lost.

I wrote a unit test for each fix.

## Interesting Code

```java
Category category = categoryService.getById(id);
if (category == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);

return category;
```

This code gets a category by its id, using the method I wrote in CategoryService. If the category isn't found, it responds with a 404 Not Found. If it is found, it returns the category.

## How to Run It

1. Run `database/create_database_grocerystore.sql` in MySQL.
2. Set `DB_NAME=grocerystore`, `DB_USERNAME` and `DB_PASSWORD`.
3. Run `ECommerceApplication`.
4. Open `http://localhost:8080/products`.

## Future Features
These aren't built yet. They're what I would add next, in order:

1. Shopping cart, so shoppers can save what they want to buy
2. Checkout, to turn a cart into an order
3. User profile, so shoppers can update their address

Thank you and Enjoy ✨
