
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="java.util.Set" %>
<%@ page import="java.util.LinkedHashSet" %>
<%@ page import="com.tap.model.Restaurant" %>

<%!
    // Escape dynamic text before displaying it in HTML

    private String escape(String value) {

        if (value == null) return "";

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    // Fallback images for restaurants

    private String fallbackImage(int id) {

        switch (id) {

            case 1: return "images/dosa.jpg";
            case 2: return "images/pizza.jpg";
            case 3: return "images/vegbiryani.jpg";
            case 4: return "images/vegburger.jpg";
            case 5: return "images/Paneer.jpg";
            case 6: return "images/noodles.jpg";
            case 7: return "images/meals.jpg";
            case 8: return "images/brownie.jpg";
            case 9: return "images/salad.jpg";
            case 10: return "images/Panipuri.jpg";

            default: return "images/meals.jpg";

        }

    }
%>

<%
    String context = request.getContextPath();
@SuppressWarnings("unchecked")

    List<Restaurant> restaurants =
        (List<Restaurant>) request.getAttribute("restaurants");

    String username =
        (String) session.getAttribute("username");

    Set<String> cuisines = new LinkedHashSet<>();

    if (restaurants != null) {

        for (Restaurant restaurant : restaurants) {

            if (restaurant.getCuisineType() != null) {
                cuisines.add(restaurant.getCuisineType());
            }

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

    <title>Explore restaurants | FoodieWe</title>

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

    <!-- REUSABLE NAVBAR -->

    <jsp:include page="components/navbar.jsp" />

    <main class="container">

        <!-- WELCOME SECTION -->

        <section class="welcome-section">

            <div>

                <span class="eyebrow">
                    Your happy place for food
                </span>

                <h2>

                    Hey,
                    <%= escape(username == null
                        ? "Foodie" : username) %>!

                </h2>

                <p class="text-muted">
                    What are you craving today?
                </p>

            </div>

            <div class="location-pill">

                <i data-lucide="map-pin"></i>

                <div>

                    <small>Explore in</small>

                    <strong>Bengaluru</strong>

                </div>

            </div>

        </section>

        <!-- HERO BANNER -->

        <section class="hero">

            <div class="hero-content">

                <span class="eyebrow">
                    Good food. Good mood.
                </span>

                <h1>
                    Cravings,<br>
                    sorted.
                </h1>

                <p>
                    From comforting classics to exciting
                    new flavours, find something delicious
                    for every mood.
                </p>

                <a href="#restaurants"
                   class="btn btn-primary">

                    Explore restaurants

                    <i data-lucide="arrow-up-right"></i>

                </a>

            </div>

            <div class="hero-visual">

                <img src="<%= context %>/images/meals.jpg"
                     class="hero-image"
                     alt="Delicious Indian vegetarian meal">

                <div class="hero-floating-label">

                    <i data-lucide="heart"></i>

                    Made for food lovers

                </div>

            </div>

        </section>

        <!-- FEATURE STRIP -->

        <section class="feature-strip">

            <div class="feature-item">

                <span class="feature-icon">
                    <i data-lucide="utensils"></i>
                </span>

                <div>

                    <strong>Explore flavours</strong>
                    <p>Something for every craving</p>

                </div>

            </div>

            <div class="feature-item">

                <span class="feature-icon">
                    <i data-lucide="shopping-bag"></i>
                </span>

                <div>

                    <strong>Easy ordering</strong>
                    <p>Your favourites in a few taps</p>

                </div>

            </div>

            <div class="feature-item">

                <span class="feature-icon">
                    <i data-lucide="heart"></i>
                </span>

                <div>

                    <strong>Food you love</strong>
                    <p>Make every meal a happy moment</p>

                </div>

            </div>

        </section>

        <!-- CUISINE FILTERS -->

        <section class="section cuisine-section"
                 id="categories">

            <div class="section-header">

                <div>

                    <span class="eyebrow">
                        Follow your cravings
                    </span>

                    <h2>Find your flavour.</h2>

                    <p>
                        Explore restaurants by cuisine.
                    </p>

                </div>

            </div>

            <div class="category-list">

                <button type="button"
                        class="category-chip active"
                        data-category="all"
                        aria-pressed="true">

                    All cuisines

                </button>

                <% for (String cuisine : cuisines) { %>

                    <button type="button"
                            class="category-chip"
                            data-category="<%= escape(cuisine) %>"
                            aria-pressed="false">

                        <%= escape(cuisine) %>

                    </button>

                <% } %>

            </div>

        </section>

        <!-- RESTAURANT LIST -->

        <section class="section restaurants-section"
                 id="restaurants">

            <div class="section-header">

                <div>

                    <span class="eyebrow">
                        Discover something delicious
                    </span>

                    <h2>Explore restaurants.</h2>

                    <p>

                        <%= restaurants == null
                            ? 0 : restaurants.size() %>

                        restaurants to explore

                    </p>

                </div>

                <!-- LIVE SEARCH -->

                <div class="search-box restaurant-search">

                    <i data-lucide="search"></i>

                    <input type="search"
                           id="searchInput"
                           placeholder="Search restaurants..."
                           aria-label="Search restaurants or cuisines">

                </div>

            </div>

            <!-- DYNAMIC RESTAURANT CARDS -->

            <div class="restaurant-grid">

                <%
                    if (restaurants != null) {

                        for (Restaurant restaurant : restaurants) {

                            String fallback =
                                fallbackImage(
                                    restaurant.getRestaurantId()
                                );

                            String imagePath =
                                restaurant.getImagePath();

                            if (imagePath == null ||
                                !imagePath.matches(
                                    "images/[a-zA-Z0-9_.-]+"
                                )) {

                                imagePath = fallback;

                            }
                %>

                <a class="restaurant-card"
                   data-category="<%= escape(
                       restaurant.getCuisineType()) %>"
                   href="<%= context %>/menu?restaurantId=<%=
                       restaurant.getRestaurantId() %>">

                    <!-- Restaurant image -->

                    <div class="card-image">

                        <img src="<%= context %>/<%=
                                 escape(imagePath) %>"
                             data-fallback="<%= context %>/<%=
                                 escape(fallback) %>"
                             alt="<%= escape(
                                 restaurant.getName()) %>"
                             loading="lazy">

                        <span class="restaurant-rating">

                            <i data-lucide="star"></i>

                            <%= restaurant.getRating() %>

                        </span>

                    </div>

                    <!-- Restaurant information -->

                    <div class="card-content">

                        <h3>

                            <%= escape(
                                restaurant.getName()) %>

                        </h3>

                        <p class="card-description">

                            <%= escape(
                                restaurant.getCuisineType()) %>

                        </p>

                        <div class="card-meta">

                            <span class="flex gap-sm">

                                <i data-lucide="clock"></i>

                                <%= restaurant.getDeliveryTime() %>
                                min

                            </span>

                        </div>

                        <p class="restaurant-address">

                            <i data-lucide="map-pin"></i>

                            <%= escape(
                                restaurant.getAddress()) %>

                        </p>

                        <div class="restaurant-card-bottom">

                            <span>View menu</span>

                            <span class="card-arrow">

                                <i data-lucide="arrow-up-right"></i>

                            </span>

                        </div>

                    </div>

                </a>

                <%
                        }

                    }
                %>

            </div>

            <!-- EMPTY SEARCH RESULT -->

            <div id="noResults"
                 class="empty-state <%=
                    restaurants == null || restaurants.isEmpty()
                    ? "" : "hidden" %>">

                <div class="empty-icon">

                    <i data-lucide="search-x"></i>

                </div>

                <h3>No restaurants found.</h3>

                <p>
                    Try another search or explore
                    a different cuisine.
                </p>

                <a href="<%= context %>/restaurants#restaurants"
                   class="btn btn-primary">

                    Reset filters

                </a>

            </div>

        </section>

        <!-- BOTTOM CTA -->

        <section class="home-cta">

            <div>

                <span class="eyebrow">
                    Happiness is a good meal
                </span>

                <h2>Life tastes better with FoodieWe.</h2>

                <p>
                    Find your favourite restaurant
                    and make today delicious.
                </p>

            </div>

            <a href="#restaurants"
               class="btn btn-lime">

                Find my food

                <i data-lucide="arrow-up-right"></i>

            </a>

        </section>

    </main>

    <!-- REUSABLE FOOTER -->

    <jsp:include page="components/footer.jsp" />

</body>

</html>
