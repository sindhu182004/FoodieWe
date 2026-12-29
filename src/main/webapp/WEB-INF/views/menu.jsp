<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.Restaurant" %>
<%@ page import="com.tap.model.Menu" %>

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

        if (name.contains("puri"))
            return "images/Panipuri.jpg";

        return "images/meals.jpg";
    }
%>

<%
    String context = request.getContextPath();

    Restaurant restaurant =
        (Restaurant) request.getAttribute("restaurant");
@SuppressWarnings("unchecked")
    List<Menu> menus =
        (List<Menu>) request.getAttribute("menus");

    if (restaurant == null) {

        response.sendRedirect(context + "/restaurants");
        return;

    }
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <meta name="theme-color" content="#FAF9F3">

    <title>
        <%= escape(restaurant.getName()) %> | FoodieWe
    </title>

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

            <a href="<%= context %>/restaurants">

                <i data-lucide="arrow-left"></i>

                All restaurants

            </a>

            <i data-lucide="chevron-right"></i>

            <span>
                <%= escape(restaurant.getName()) %>
            </span>

        </div>

        <!-- RESTAURANT BANNER -->

        <section class="menu-hero">

            <div class="menu-hero-content">

                <span class="eyebrow">
                    Discover delicious
                </span>

                <h1>
                    <%= escape(restaurant.getName()) %>
                </h1>

                <p class="menu-cuisine">
                    <%= escape(restaurant.getCuisineType()) %>
                </p>

                <div class="menu-restaurant-meta">

                    <span>

                        <i data-lucide="star"></i>

                        <%= restaurant.getRating() %> rating

                    </span>

                    <span>

                        <i data-lucide="clock"></i>

                        <%= restaurant.getDeliveryTime() %> min

                    </span>

                    <span>

                        <i data-lucide="map-pin"></i>

                        <%= escape(restaurant.getAddress()) %>

                    </span>

                </div>

            </div>

            <div class="menu-hero-illustration">

                <i data-lucide="utensils-crossed"></i>

            </div>

        </section>

        <!-- MENU SECTION -->

        <section class="section">

            <div class="section-header">

                <div>

                    <span class="eyebrow">
                        Made for your cravings
                    </span>

                    <h2>What's on the menu?</h2>

                    <p>

                        <%= menus == null ? 0 : menus.size() %>

                        delicious options to explore

                    </p>

                </div>

                <!-- LIVE FOOD SEARCH -->

                <div class="search-box restaurant-search">

                    <i data-lucide="search"></i>

                    <input type="search"
                           id="searchInput"
                           placeholder="Search food items..."
                           aria-label="Search menu items">

                </div>

            </div>

            <!-- DYNAMIC MENU CARDS -->

            <div class="menu-grid">

                <%
                    if (menus != null) {

                        for (Menu menu : menus) {

                            String fallback =
                                fallbackImage(menu.getItemName());

                            String imagePath =
                                menu.getImagePath();

                            if (imagePath == null ||
                                !imagePath.matches(
                                    "images/[a-zA-Z0-9_.-]+"
                                )) {

                                imagePath = fallback;

                            }
                %>

                <article class="menu-card">

                    <!-- FOOD IMAGE -->

                    <div class="card-image">

                        <img src="<%= context %>/<%=
                                 escape(imagePath) %>"
                             data-fallback="<%= context %>/<%=
                                 escape(fallback) %>"
                             alt="<%= escape(menu.getItemName()) %>"
                             loading="lazy">

                    </div>

                    <!-- FOOD DETAILS -->

                    <div class="card-content">

                        <h3>
                            <%= escape(menu.getItemName()) %>
                        </h3>

                        <p class="card-description">

                            <%= escape(menu.getDescription()) %>

                        </p>

                        <div class="menu-card-bottom">

                            <!-- PRICE -->

                            <div class="menu-price">

                                <small>Price</small>

                                <span class="price">

                                    &#8377;<%=
                                        menu.getPrice()
                                            .toPlainString()
                                    %>

                                </span>

                            </div>

                            <!-- ADD TO CART FORM -->

                            <form action="<%= context %>/cart"
                                  method="post">

                                <input type="hidden"
                                       name="action"
                                       value="add">

                                <input type="hidden"
                                       name="menuId"
                                       value="<%= menu.getMenuId() %>">

                                <button type="submit"
                                        class="btn btn-lime add-to-cart">

                                    <i data-lucide="plus"></i>

                                    Add

                                </button>

                            </form>

                        </div>

                    </div>

                </article>

                <%
                        }

                    }
                %>

            </div>

            <!-- EMPTY SEARCH RESULTS -->

            <div id="noResults"
                 class="empty-state <%=
                    menus == null || menus.isEmpty()
                    ? "" : "hidden" %>">

                <div class="empty-icon">

                    <i data-lucide="utensils"></i>

                </div>

                <h3>No food items found.</h3>

                <p>
                    Try searching for something different.
                </p>

                <a href="<%= context %>/menu?restaurantId=<%=
                         restaurant.getRestaurantId() %>"
                   class="btn btn-primary">

                    View full menu

                </a>

            </div>

        </section>

        <!-- CART CTA -->

        <section class="home-cta">

            <div>

                <span class="eyebrow">
                    Something delicious awaits
                </span>

                <h2>Ready to satisfy your cravings?</h2>

                <p>
                    Review your favourite food items
                    and complete your order.
                </p>

            </div>

            <a href="<%= context %>/cart"
               class="btn btn-lime">

                <i data-lucide="shopping-bag"></i>

                View my cart

                <i data-lucide="arrow-right"></i>

            </a>

        </section>

    </main>

    <jsp:include page="components/footer.jsp" />

</body>

</html>
