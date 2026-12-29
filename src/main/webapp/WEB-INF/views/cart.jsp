
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="com.tap.model.Cart" %>
<%@ page import="com.tap.model.CartItem" %>
<%@ page import="com.tap.model.Menu" %>
<%@ page import="java.math.BigDecimal" %>

<%!
    private String escape(String value) {

        if (value == null) return "";

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    private String fallbackImage(String name) {

        if (name == null) return "images/meals.jpg";

        name = name.toLowerCase(java.util.Locale.ROOT);

        if (name.contains("dosa"))
            return "images/dosa.jpg";

        if (name.contains("pizza"))
            return "images/pizza.jpg";

        if (name.contains("biryani"))
            return "images/vegbiryani.jpg";

        if (name.contains("burger"))
            return "images/vegburger.jpg";

        if (name.contains("paneer"))
            return "images/Paneer.jpg";

        if (name.contains("noodles"))
            return "images/noodles.jpg";

        if (name.contains("brownie"))
            return "images/brownie.jpg";

        if (name.contains("salad"))
            return "images/salad.jpg";

        if (name.contains("pani puri"))
            return "images/Panipuri.jpg";

        return "images/meals.jpg";
    }
%>

<%
    String context = request.getContextPath();

    Cart cart = (Cart) request.getAttribute("cart");

    boolean emptyCart =
        cart == null || cart.getItems().isEmpty();

    int totalQuantity = 0;

    int restaurantId = 0;

    BigDecimal totalAmount = BigDecimal.ZERO;

    if (!emptyCart) {

        totalAmount = cart.getTotalAmount();

        for (CartItem item : cart.getItems()) {

            totalQuantity += item.getQuantity();

            restaurantId =
                item.getMenu().getRestaurantId();

        }

    }
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <meta name="theme-color" content="#FAF9F3">

    <title>My Cart | FoodieWe</title>

    <link rel="icon"
          type="image/svg+xml"
          href="<%= context %>/images/logo.svg">

    <link rel="stylesheet"
          href="<%= context %>/css/style.css">

    <script defer
        src="https://unpkg.com/lucide@0.468.0/dist/umd/lucide.min.js">
    </script>

    <script defer
            src="<%= context %>/js/app.js">
    </script>

</head>

<body class="has-bottom-nav">

    <jsp:include page="components/navbar.jsp" />

    <main class="container">

        <!-- BREADCRUMB -->

        <div class="breadcrumb">

            <a href="<%= context %>/restaurants">

                <i data-lucide="arrow-left"></i>

                Back to restaurants

            </a>

            <i data-lucide="chevron-right"></i>

            <span>My cart</span>

        </div>

        <!-- CART HEADING -->

        <section class="cart-heading">

            <div>

                <span class="eyebrow">
                    Happiness in a bag
                </span>

                <h1>Your cart.</h1>

                <p class="text-muted">

                    Good food is just a few clicks away.

                </p>

            </div>

            <% if (!emptyCart) { %>

                <span class="cart-item-badge">

                    <i data-lucide="shopping-bag"></i>

                    <%= totalQuantity %> item(s)

                </span>

            <% } %>

        </section>

        <% if (emptyCart) { %>

            <!-- EMPTY CART -->

            <section class="empty-state cart-empty">

                <div class="empty-icon">

                    <i data-lucide="shopping-bag"></i>

                </div>

                <h2>Your cart is feeling lonely.</h2>

                <p class="text-muted">

                    Discover delicious food and add
                    your favourites to the cart.

                </p>

                <a href="<%= context %>/restaurants"
                   class="btn btn-primary">

                    Explore restaurants

                    <i data-lucide="arrow-right"></i>

                </a>

            </section>

        <% } else { %>

            <div class="checkout-layout cart-layout">

                <!-- CART ITEMS -->

                <section class="panel cart-panel">

                    <div class="cart-panel-header">

                        <h2>Your delicious choices</h2>

                        <!-- CLEAR CART -->

                        <form action="<%= context %>/cart"
                              method="post"
                              onsubmit="return confirm('Clear all items from your cart?');">

                            <input type="hidden"
                                   name="action"
                                   value="clear">

                            <button type="submit"
                                    class="clear-cart-btn">

                                <i data-lucide="trash-2"></i>

                                Clear cart

                            </button>

                        </form>

                    </div>

                    <% for (CartItem item : cart.getItems()) {

                        Menu menu = item.getMenu();

                        String fallback =
                            fallbackImage(menu.getItemName());

                        String imagePath = menu.getImagePath();

                        if (imagePath == null ||
                            !imagePath.matches(
                                "images/[a-zA-Z0-9_.-]+")) {

                            imagePath = fallback;

                        }

                    %>

                        <article class="cart-item">

                            <!-- FOOD IMAGE -->

                            <img
                                src="<%= context %>/<%= escape(imagePath) %>"
                                data-fallback="<%= context %>/<%= fallback %>"
                                alt="<%= escape(menu.getItemName()) %>"
                                class="cart-item-image">

                            <!-- FOOD DETAILS -->

                            <div class="cart-item-details">

                                <h3>

                                    <%= escape(menu.getItemName()) %>

                                </h3>

                                <p class="text-muted">

                                    &#8377;<%= menu.getPrice().toPlainString() %>
                                    per item

                                </p>

                                <!-- REMOVE ITEM -->

                                <form action="<%= context %>/cart"
                                      method="post">

                                    <input type="hidden"
                                           name="action"
                                           value="remove">

                                    <input type="hidden"
                                           name="menuId"
                                           value="<%= menu.getMenuId() %>">

                                    <button type="submit"
                                            class="remove-item-btn">

                                        <i data-lucide="trash-2"></i>

                                        Remove

                                    </button>

                                </form>

                            </div>

                            <!-- QUANTITY CONTROLS -->

                            <div class="cart-item-actions">

                                <div class="quantity-control">

                                    <!-- DECREASE -->

                                    <form action="<%= context %>/cart"
                                          method="post">

                                        <input type="hidden"
                                               name="action"
                                               value="decrease">

                                        <input type="hidden"
                                               name="menuId"
                                               value="<%= menu.getMenuId() %>">

                                        <button type="submit"
                                                aria-label="Decrease quantity">

                                            <i data-lucide="minus"></i>

                                        </button>

                                    </form>

                                    <!-- CURRENT QUANTITY -->

                                    <span class="quantity-value">

                                        <%= item.getQuantity() %>

                                    </span>

                                    <!-- INCREASE -->

                                    <form action="<%= context %>/cart"
                                          method="post">

                                        <input type="hidden"
                                               name="action"
                                               value="increase">

                                        <input type="hidden"
                                               name="menuId"
                                               value="<%= menu.getMenuId() %>">

                                        <button type="submit"
                                                aria-label="Increase quantity">

                                            <i data-lucide="plus"></i>

                                        </button>

                                    </form>

                                </div>

                                <!-- ITEM TOTAL -->

                                <strong class="price">

                                    &#8377;<%= item.getItemTotal().toPlainString() %>

                                </strong>

                            </div>

                        </article>

                    <% } %>

                    <!-- ADD MORE ITEMS -->

                    <a href="<%= context %>/menu?restaurantId=<%= restaurantId %>"
                       class="btn btn-outline add-more-btn">

                        <i data-lucide="plus"></i>

                        Add more items

                    </a>

                </section>

                <!-- ORDER SUMMARY -->

                <aside class="panel order-summary">

                    <span class="eyebrow">
                        Almost there
                    </span>

                    <h2>Order summary</h2>

                    <div class="summary-row">

                        <span>

                            Item total (<%= totalQuantity %>)

                        </span>

                        <strong>

                            &#8377;<%= totalAmount.toPlainString() %>

                        </strong>

                    </div>

                    <div class="summary-row">

                        <span>Delivery fee</span>

                        <strong class="free-delivery">

                            FREE

                        </strong>

                    </div>

                    <div class="summary-total">

                        <span>Grand total</span>

                        <strong>

                            &#8377;<%= totalAmount.toPlainString() %>

                        </strong>

                    </div>

                    <!-- CHECKOUT BUTTON -->

                    <a href="<%= context %>/checkout"
                       class="btn btn-primary btn-block checkout-btn">

                        Proceed to checkout

                        <i data-lucide="arrow-right"></i>

                    </a>

                    <div class="cart-summary-note">

                        <i data-lucide="shield-check"></i>

                        <p>

                            Review your order before
                            choosing a payment method.

                        </p>

                    </div>

                </aside>

            </div>

        <% } %>

    </main>

    <jsp:include page="components/footer.jsp" />

</body>

</html>
