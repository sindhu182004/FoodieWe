
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.math.BigDecimal" %>

<%
    String context = request.getContextPath();

    Integer orderId =
        (Integer) request.getAttribute("orderId");

    BigDecimal totalAmount =
        (BigDecimal) request.getAttribute("totalAmount");

    String paymentMethod =
        (String) request.getAttribute("paymentMethod");

    if (orderId == null || totalAmount == null) {

        response.sendRedirect(context + "/restaurants");
        return;

    }

    String paymentLabel;

    if ("Cash".equals(paymentMethod)) {

        paymentLabel = "Cash on delivery";

    } else if ("UPI".equals(paymentMethod)) {

        paymentLabel = "UPI (Demo)";

    } else if ("Card".equals(paymentMethod)) {

        paymentLabel = "Credit / Debit card (Demo)";

    } else {

        paymentLabel = "Not specified";

    }
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <meta name="theme-color" content="#FAF9F3">

    <title>Order confirmed | FoodieWe</title>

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

    <main class="container success-page">

        <section class="success-card">

            <!-- DECORATIVE CONFETTI -->

            <div class="success-confetti"
                 aria-hidden="true">

                <span></span>
                <span></span>
                <span></span>
                <span></span>
                <span></span>
                <span></span>

            </div>

            <!-- ANIMATED SUCCESS CHECKMARK -->

            <div class="success-animation"
                 aria-hidden="true">

                <svg class="success-checkmark"
                     viewBox="0 0 100 100">

                    <circle class="success-circle"
                            cx="50"
                            cy="50"
                            r="46" />

                    <path class="success-check"
                          d="M28 51 L43 66 L73 35" />

                </svg>

            </div>

            <!-- SUCCESS MESSAGE -->

            <span class="eyebrow">

                A little happiness is on the menu

            </span>

            <h1>Order confirmed!</h1>

            <p class="success-description">

                Your delicious choices have been ordered
                successfully. Thank you for choosing FoodieWe.

            </p>

            <!-- ORDER DETAILS -->

            <div class="success-order-details">

                <div class="success-detail-row">

                    <span>

                        <i data-lucide="receipt-text"></i>

                        Order ID

                    </span>

                    <strong>

                        #FW-<%= orderId %>

                    </strong>

                </div>

                <div class="success-detail-row">

                    <span>

                        <i data-lucide="wallet"></i>

                        Payment method

                    </span>

                    <strong>

                        <%= paymentLabel %>

                    </strong>

                </div>

                <div class="success-detail-row">

                    <span>

                        <i data-lucide="clock"></i>

                        Order status

                    </span>

                    <strong class="order-status-pill">

                        Pending

                    </strong>

                </div>

                <div class="success-detail-row success-total">

                    <span>Total amount</span>

                    <strong>

                        &#8377;<%= totalAmount.toPlainString() %>

                    </strong>

                </div>

            </div>

            <!-- PAYMENT INFORMATION -->

            <% if ("Cash".equals(paymentMethod)) { %>

                <div class="success-note">

                    <i data-lucide="banknote"></i>

                    <p>

                        Cash on delivery selected.

                    </p>

                </div>

            <% } else { %>

                <div class="success-note">

                    <i data-lucide="info"></i>

                    <p>

                        This is a simulated payment.
                        No money has been charged.

                    </p>

                </div>

            <% } %>

            <!-- CONTINUE EXPLORING -->

            <a href="<%= context %>/restaurants"
               class="btn btn-primary btn-block success-btn">

                Continue exploring

                <i data-lucide="arrow-up-right"></i>

            </a>

            <p class="success-thankyou">

                Made with

                <i data-lucide="heart"></i>

                for food lovers.

            </p>

        </section>

    </main>

    <jsp:include page="components/footer.jsp" />

</body>

</html>
