

<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="com.tap.model.Cart" %>
<%@ page import="com.tap.model.CartItem" %>

<%
    String navContext = request.getContextPath();

    boolean navLoggedIn =
        session.getAttribute("userId") != null;

    Cart navCart = (Cart) session.getAttribute("cart");

    int navCartCount = 0;

    if (navCart != null) {

        for (CartItem item : navCart.getItems()) {

            navCartCount += item.getQuantity();

        }
    }

    String navUsername =
        (String) session.getAttribute("username");

    if (navUsername == null || navUsername.trim().isEmpty()) {
        navUsername = "My account";
    }
%>

<header class="navbar">

    <div class="container nav-inner">

        <!-- BRAND LOGO -->

        <a href="<%= navContext %>/restaurants"
           class="brand"
           aria-label="FoodieWe home">

            <img src="<%= navContext %>/images/logo.svg"
                 class="brand-icon"
                 alt="">

            <span class="brand-name">
                foodie<span>We.</span>
            </span>

        </a>

        <!-- DESKTOP NAVIGATION -->

        <nav class="nav-links"
             aria-label="Main navigation">

            <a href="<%= navContext %>/restaurants">
                Home
            </a>

            <a href="<%= navContext %>/restaurants#restaurants">
                Explore
            </a>

            <a href="<%= navContext %>/restaurants#categories">
                Cuisines
            </a>

        </nav>

        <!-- NAVIGATION ACTIONS -->

        <div class="nav-actions">

            <!-- CART -->

            <a href="<%= navContext %>/cart"
               class="icon-btn"
               aria-label="Shopping cart">

                <i data-lucide="shopping-bag"></i>

                <% if (navCartCount > 0) { %>

                    <span class="cart-count">
                        <%= navCartCount %>
                    </span>

                <% } %>

            </a>

            <% if (navLoggedIn) { %>

                <!-- DESKTOP PROFILE DROPDOWN -->

                <details class="profile-dropdown desktop-account">

                    <summary class="profile-trigger"
                             aria-label="My account">

                        <span class="profile-avatar">
                            <i data-lucide="user-round"></i>
                        </span>

                        <i data-lucide="chevron-down"></i>

                    </summary>

                    <div class="profile-dropdown-menu">

                        <div class="profile-dropdown-header">

                            <strong>
                                Hi, <%= navUsername %>!
                            </strong>

                            <small>FoodieWe Customer</small>

                        </div>

                        <!-- MY PROFILE -->

                        <a href="<%= navContext %>/profile"
                           class="profile-menu-item">

                            <i data-lucide="user-round"></i>

                            My profile

                        </a>

                        <!-- MY ORDERS - UPCOMING -->

                        <button type="button"
                                class="profile-menu-item"
                                disabled>

                            <i data-lucide="shopping-bag"></i>

                            My orders

                        </button>

                        <!-- SAVED ADDRESSES - UPCOMING -->

                        <button type="button"
                                class="profile-menu-item"
                                disabled>

                            <i data-lucide="map-pin"></i>

                            Saved addresses

                        </button>

                        <!-- CHANGE PASSWORD - UPCOMING -->

                        <button type="button"
                                class="profile-menu-item"
                                disabled>

                            <i data-lucide="lock"></i>

                            Change password

                        </button>

                        <div class="profile-menu-divider"></div>

                        <!-- LOGOUT -->

                        <form action="<%= navContext %>/logout"
                              method="post">

                            <button type="submit"
                                    class="profile-menu-item logout-btn">

                                <i data-lucide="log-out"></i>

                                Logout

                            </button>

                        </form>

                    </div>

                </details>

            <% } else { %>

                <!-- SIGN IN -->

                <a href="<%= navContext %>/login.html"
                   class="btn btn-primary desktop-account">

                    Sign in

                    <i data-lucide="arrow-up-right"></i>

                </a>

            <% } %>

            <!-- MOBILE HAMBURGER -->

            <button type="button"
                    class="hamburger"
                    aria-label="Open navigation"
                    aria-expanded="false"
                    aria-controls="mobileMenu">

                <span></span>
                <span></span>
                <span></span>

            </button>

        </div>

    </div>

    <!-- MOBILE NAVIGATION DRAWER -->

    <nav class="mobile-menu"
         id="mobileMenu"
         aria-label="Mobile navigation">

        <!-- HOME -->

        <a href="<%= navContext %>/restaurants">

            <i data-lucide="house"></i>

            Home

        </a>

        <!-- EXPLORE -->

        <a href="<%= navContext %>/restaurants#restaurants">

            <i data-lucide="compass"></i>

            Explore restaurants

        </a>

        <!-- CUISINES -->

        <a href="<%= navContext %>/restaurants#categories">

            <i data-lucide="utensils"></i>

            Cuisines

        </a>

        <!-- CART -->

        <a href="<%= navContext %>/cart">

            <i data-lucide="shopping-bag"></i>

            My cart (<%= navCartCount %>)

        </a>

        <% if (navLoggedIn) { %>

            <!-- MOBILE MY PROFILE -->

            <a href="<%= navContext %>/profile">

                <i data-lucide="user-round"></i>

                My profile

            </a>

            <!-- MOBILE LOGOUT -->

            <form action="<%= navContext %>/logout"
                  method="post">

                <button type="submit"
                        class="mobile-logout-btn">

                    <i data-lucide="log-out"></i>

                    Logout

                </button>

            </form>

        <% } else { %>

            <!-- MOBILE SIGN IN -->

            <a href="<%= navContext %>/login.html">

                <i data-lucide="log-in"></i>

                Sign in

            </a>

            <!-- MOBILE REGISTER -->

            <a href="<%= navContext %>/register.html">

                <i data-lucide="user-plus"></i>

                Create account

            </a>

        <% } %>

    </nav>

</header>

<!-- MOBILE BOTTOM NAVIGATION -->

<nav class="mobile-bottom-nav"
     aria-label="Quick navigation">

    <a href="<%= navContext %>/restaurants">

        <i data-lucide="house"></i>

        <span>Home</span>

    </a>

    <a href="<%= navContext %>/restaurants#restaurants">

        <i data-lucide="search"></i>

        <span>Explore</span>

    </a>

    <a href="<%= navContext %>/restaurants#categories">

        <i data-lucide="utensils"></i>

        <span>Cuisines</span>

    </a>

    <a href="<%= navContext %>/cart">

        <i data-lucide="shopping-bag"></i>

        <span>Cart (<%= navCartCount %>)</span>

    </a>

</nav>
