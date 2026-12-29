
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="com.tap.model.Cart" %>
<%@ page import="com.tap.model.CartItem" %>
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
%>

<%
    String context = request.getContextPath();

    Cart cart = (Cart) request.getAttribute("cart");

    if (cart == null || cart.getItems().isEmpty()) {

        response.sendRedirect(context + "/cart");
        return;

    }

    String username =
        (String) session.getAttribute("username");

    BigDecimal totalAmount = cart.getTotalAmount();

    int totalQuantity = 0;

    for (CartItem item : cart.getItems()) {

        totalQuantity += item.getQuantity();

    }
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <meta name="theme-color" content="#FAF9F3">

    <title>Checkout | FoodieWe</title>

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

        <!-- BACK NAVIGATION -->

        <div class="breadcrumb">

            <a href="<%= context %>/cart">

                <i data-lucide="arrow-left"></i>

                Back to cart

            </a>

            <i data-lucide="chevron-right"></i>

            <span>Checkout</span>

        </div>

        <!-- PAGE HEADING -->

        <section class="cart-heading">

            <div>

                <span class="eyebrow">
                    Almost time to eat
                </span>

                <h1>Let's checkout.</h1>

                <p class="text-muted">

                    Choose your payment method
                    and complete your order.

                </p>

            </div>

        </section>

        <!-- CHECKOUT PROGRESS -->

        <div class="checkout-steps">

            <div class="checkout-step completed">

                <span class="step-number">

                    <i data-lucide="check"></i>

                </span>

                <span>Cart</span>

            </div>

            <div class="step-line"></div>

            <div class="checkout-step current">

                <span class="step-number">2</span>

                <span>Checkout</span>

            </div>

            <div class="step-line"></div>

            <div class="checkout-step">

                <span class="step-number">3</span>

                <span>Confirmation</span>

            </div>

        </div>

        <!-- CHECKOUT FORM -->

        <form action="<%= context %>/checkout"
              method="post"
              data-loading>

            <div class="checkout-layout checkout-page-layout">

                <!-- LEFT SECTION -->

                <div class="checkout-details">

                    <!-- CUSTOMER DETAILS -->

                    <section class="panel">

                        <div class="checkout-section-heading">

                            <span class="checkout-section-icon">

                                <i data-lucide="map-pin"></i>

                            </span>

                            <div>

                                <h2>Delivery details</h2>

                                <p class="text-muted">
                                    Your registered delivery address
                                </p>

                            </div>

                        </div>

                        <div class="delivery-address-box">

                            <div class="flex gap-sm">

                                <i data-lucide="user-round"></i>

                                <strong>

                                    <%= escape(username == null
                                        ? "Customer" : username) %>

                                </strong>

                            </div>

                            <p>

                                This order uses the delivery
                                address provided during registration.

                            </p>

                        </div>

                    </section>

                    <!-- PAYMENT METHODS -->

                    <section class="panel">

                        <div class="checkout-section-heading">

                            <span class="checkout-section-icon">

                                <i data-lucide="wallet"></i>

                            </span>

                            <div>

                                <h2>Payment method</h2>

                                <p class="text-muted">

                                    Choose how you want to pay.

                                </p>

                            </div>

                        </div>

                        <div class="payment-options">

                            <!-- CASH ON DELIVERY -->

                            <label class="payment-option selected">

                                <input type="radio"
                                       name="paymentMethod"
                                       value="Cash"
                                       checked
                                       required>

                                <span class="payment-icon">

                                    <i data-lucide="banknote"></i>

                                </span>

                                <span class="payment-details">

                                    <strong>Cash on delivery</strong>

                                    <small>
                                        Pay when your food arrives
                                    </small>

                                </span>

                            </label>

                            <!-- UPI -->

                            <label class="payment-option">

                                <input type="radio"
                                       name="paymentMethod"
                                       value="UPI">

                                <span class="payment-icon">

                                    <i data-lucide="smartphone"></i>

                                </span>

                                <span class="payment-details">

                                    <strong>UPI</strong>

                                    <small>
                                        Simulated UPI payment
                                    </small>

                                </span>

                            </label>

                            <!-- CARD PAYMENT -->

                            <label class="payment-option">

                                <input type="radio"
                                       name="paymentMethod"
                                       value="Card">

                                <span class="payment-icon">

                                    <i data-lucide="credit-card"></i>

                                </span>

                                <span class="payment-details">

                                    <strong>Credit / Debit card</strong>

                                    <small>
                                        Simulated card payment
                                    </small>

                                </span>

                            </label>

                        </div>

                        <div class="payment-demo-note">

                            <i data-lucide="info"></i>

                            <p>

                                This is a demonstration project.
                                No real online payment will be processed.

                            </p>

                        </div>

                    </section>

                </div>

                <!-- RIGHT: ORDER SUMMARY -->

                <aside class="panel order-summary">

                    <span class="eyebrow">
                        Your delicious choices
                    </span>

                    <h2>Order summary</h2>

                    <div class="checkout-order-items">

                        <% for (CartItem item : cart.getItems()) { %>

                            <div class="checkout-order-item">

                                <span class="checkout-item-quantity">

                                    <%= item.getQuantity() %>&times;

                                </span>

                                <span class="checkout-item-name">

                                    <%= escape(
                                        item.getMenu().getItemName()
                                    ) %>

                                </span>

                                <strong>

                                    &#8377;<%=
                                        item.getItemTotal()
                                            .toPlainString()
                                    %>

                                </strong>

                            </div>

                        <% } %>

                    </div>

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

                    <!-- PLACE ORDER -->

                    <button type="submit"
                            class="btn btn-primary btn-block checkout-btn">

                        <span>

                            Place order &middot;

                            &#8377;<%= totalAmount.toPlainString() %>

                        </span>

                        <i data-lucide="arrow-right"></i>

                    </button>

                    <div class="cart-summary-note">

                        <i data-lucide="heart"></i>

                        <p>

                            Good food. Good mood.
                            Almost there!

                        </p>

                    </div>

                </aside>

            </div>

        </form>

    </main>

    <jsp:include page="components/footer.jsp" />

</body>

</html>
