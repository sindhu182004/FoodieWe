
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="com.tap.model.User" %>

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

    User user = (User) request.getAttribute("user");

    if (user == null) {
        response.sendRedirect(context + "/profile");
        return;
    }

    String successMessage =
        (String) request.getAttribute("successMessage");

    String errorMessage =
        (String) request.getAttribute("errorMessage");

    String username = user.getUsername();
    String email = user.getEmail();
    String phoneNumber = user.getPhoneNumber();
    String address = user.getAddress();

    String initial = (username != null && !username.isEmpty())
            ? username.substring(0, 1).toUpperCase()
            : "U";
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <meta name="theme-color" content="#FAF9F3">

    <title>My Profile | FoodieWe</title>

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

    <main class="container profile-page">

        <!-- BREADCRUMB -->

        <div class="breadcrumb">

            <a href="<%= context %>/restaurants">

                <i data-lucide="house"></i>

                Home

            </a>

            <i data-lucide="chevron-right"></i>

            <span>My profile</span>

        </div>

        <!-- PAGE HEADING -->

        <section class="profile-heading">

            <span class="eyebrow">
                Your personal space
            </span>

            <h1>My profile.</h1>

            <p class="text-muted">

                Keep your information up to date
                for a better FoodieWe experience.

            </p>

        </section>

        <!-- PROFILE CONTENT -->

        <div class="profile-layout">

            <!-- PROFILE SIDEBAR -->

            <aside class="panel profile-sidebar">

                <div class="profile-avatar-large">

                    <span><%= escape(initial) %></span>

                </div>

                <h2><%= escape(username) %></h2>

                <p class="text-muted">

                    <%= escape(email) %>

                </p>

                <span class="profile-customer-badge">

                    <i data-lucide="shield-check"></i>

                    Customer account

                </span>

                <div class="profile-sidebar-divider"></div>

                <div class="profile-sidebar-info">

                    <i data-lucide="user-round"></i>

                    <span>Personal information</span>

                </div>

                <div class="profile-sidebar-info">

                    <i data-lucide="map-pin"></i>

                    <span>Delivery details</span>

                </div>

            </aside>

            <!-- EDIT PROFILE FORM -->

            <section class="panel profile-form-panel">

                <div class="profile-form-heading">

                    <div>

                        <h2>Personal information</h2>

                        <p class="text-muted">

                            Edit your details below.

                        </p>

                    </div>

                    <span class="profile-edit-icon">

                        <i data-lucide="user-round-pen"></i>

                    </span>

                </div>

                <!-- SUCCESS MESSAGE -->

                <% if (successMessage != null) { %>

                    <div class="profile-alert profile-alert-success"
                         role="status">

                        <i data-lucide="check-circle"></i>

                        <span><%= escape(successMessage) %></span>

                    </div>

                <% } %>

                <!-- ERROR MESSAGE -->

                <% if (errorMessage != null) { %>

                    <div class="profile-alert profile-alert-error"
                         role="alert">

                        <i data-lucide="alert-circle"></i>

                        <span><%= escape(errorMessage) %></span>

                    </div>

                <% } %>

                <form action="<%= context %>/profile"
                      method="post"
                      class="profile-form">

                    <!-- FULL NAME -->

                    <div class="form-group">

                        <label for="username">

                            Full name

                        </label>

                        <div class="profile-input-wrapper">

                            <i data-lucide="user-round"></i>

                            <input
                                type="text"
                                id="username"
                                name="username"
                                class="form-control"
                                value="<%= escape(username) %>"
                                placeholder="Enter your full name"
                                maxlength="100"
                                required>

                        </div>

                    </div>

                    <!-- EMAIL -->

                    <div class="form-group">

                        <label for="email">

                            Email address

                        </label>

                        <div class="profile-input-wrapper">

                            <i data-lucide="mail"></i>

                            <input
                                type="email"
                                id="email"
                                name="email"
                                class="form-control"
                                value="<%= escape(email) %>"
                                placeholder="Enter your email"
                                maxlength="150"
                                required>

                        </div>

                    </div>

                    <!-- PHONE NUMBER -->

                    <div class="form-group">

                        <label for="phoneNumber">

                            Mobile number

                        </label>

                        <div class="profile-input-wrapper">

                            <i data-lucide="phone"></i>

                            <input
                                type="tel"
                                id="phoneNumber"
                                name="phoneNumber"
                                class="form-control"
                                value="<%= escape(phoneNumber) %>"
                                placeholder="Enter your mobile number"
                                maxlength="15"
                                pattern="\+?[0-9]{7,15}">

                        </div>

                        <small class="profile-field-hint">

                            Include country code if needed.
                            This field is optional.

                        </small>

                    </div>

                    <!-- ADDRESS -->

                    <div class="form-group">

                        <label for="address">

                            Delivery address

                        </label>

                        <div class="profile-input-wrapper profile-textarea-wrapper">

                            <i data-lucide="map-pin"></i>

                            <textarea
                                id="address"
                                name="address"
                                class="form-control"
                                rows="4"
                                placeholder="Enter your delivery address"><%= escape(address) %></textarea>

                        </div>

                    </div>

                    <!-- BUTTONS -->

                    <div class="profile-form-actions">

                        <a href="<%= context %>/restaurants"
                           class="btn btn-outline">

                            Cancel

                        </a>

                        <button type="submit"
                                class="btn btn-primary">

                            <i data-lucide="save"></i>

                            Save changes

                        </button>

                    </div>

                </form>

            </section>

        </div>

    </main>

    <jsp:include page="components/footer.jsp" />

</body>

</html>
