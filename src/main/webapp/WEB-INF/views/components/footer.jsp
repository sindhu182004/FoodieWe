
<%@ page pageEncoding="UTF-8" %>

<%
    String footerContext = request.getContextPath();
%>

<footer class="footer">

    <div class="container">

        <div class="footer-grid">

            <!-- Brand section -->

            <div>

                <a href="<%= footerContext %>/restaurants"
                   class="brand">

                    <img src="<%= footerContext %>/images/logo.svg"
                         class="brand-icon"
                         alt="">

                    <span class="brand-name">
                        foodie<span>We.</span>
                    </span>

                </a>

                <h3 style="margin: 24px 0 12px;">
                    Good food.<br>
                    Good mood.
                </h3>

                <p>
                    Bringing your favourite flavours
                    closer, one delicious order at a time.
                </p>

            </div>

            <!-- Explore -->

            <div>

                <h4>Explore</h4>

                <ul>

                    <li>
                        <a href="<%= footerContext %>/restaurants">
                            Home
                        </a>
                    </li>

                    <li>
                        <a href="<%= footerContext %>/restaurants#restaurants">
                            Restaurants
                        </a>
                    </li>

                    <li>
                        <a href="<%= footerContext %>/restaurants#categories">
                            Cuisines
                        </a>
                    </li>

                </ul>

            </div>

            <!-- Quick links -->

            <div>

                <h4>Quick links</h4>

                <ul>

                    <li>
                        <a href="<%= footerContext %>/cart">
                            My cart
                        </a>
                    </li>

                    <li>
                        <a href="<%= footerContext %>/checkout">
                            Checkout
                        </a>
                    </li>

                    <li>
                        <a href="<%= footerContext %>/login.html">
                            Sign in
                        </a>
                    </li>

                </ul>

            </div>

            <!-- Project information -->

            <div>

                <h4>Made with care</h4>

                <p class="flex gap-sm">

                    <i data-lucide="map-pin"></i>
                    Bengaluru, India

                </p>

                <p class="flex gap-sm">

                    <i data-lucide="heart"></i>
                    Made for food lovers

                </p>

                <p>
                    A Java full-stack project.
                </p>

            </div>

        </div>

        <div class="footer-bottom">

            <div class="flex space-between footer-credit">

                <span>
                    &copy; <%= java.time.Year.now().getValue() %>
                    FoodieWe.
                </span>

                <span class="flex gap-sm">

                    Designed &amp; developed with

                    <i data-lucide="heart"
                       style="color: #C9F45C;"></i>

                    by Gagana

                </span>

            </div>

        </div>

    </div>

</footer>
