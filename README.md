# Grocery Store API

The back end for an online grocery store, built with Java, Spring Boot and MySQL.
Shoppers can browse and filter products, and admins can manage the categories.

For this project I built the categories feature, fixed two bugs and wrote unit tests.
The website and starter code were provided by Year Up United. I added the holiday
welcome screen and the category tiles with help from AI.

## The Store

![Welcome screen](images/welcome.png)

**Start shopping** slides down to the store. Shoppers can pick a category tile, or filter by
price and type. The categories come from my API.

![Store with the Dairy & Eggs tile picked](images/home.png)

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

| Bug | What was wrong | How I fixed it |
|---|---|---|
| Search was hiding products | Only 24 of the 62 products showed, because it only let featured ones through | I removed that filter |
| New stock numbers didn't save | Updating a product skipped the stock | I added the missing line |

I wrote a unit test for each fix, and both pass.

## My Favorite Code

```java
@PostMapping
@PreAuthorize("hasRole('ROLE_ADMIN')")
public ResponseEntity<Category> addCategory(@RequestBody Category category)
{
    Category saved = categoryService.create(category);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
}
```

This code adds a new category to the store. Before anything runs, it checks if you're an admin.
If you are, the new category gets saved. If you're a shopper, it stops you.
I like it because one line keeps the store safe.

## Looking Back

**What I liked that I did**

- Revising for the project
- Adding a holiday welcome screen
- Using branches

**What I would do differently**

- Start coding sooner, so there is time for the cart
- Use the GitHub board more often
- Do more practice projects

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
