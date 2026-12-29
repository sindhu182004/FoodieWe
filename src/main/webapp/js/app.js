
// ========================================
// FOODIEWE - GLOBAL INTERACTIONS
// ========================================

document.addEventListener("DOMContentLoaded", () => {

    initIcons();
    initMobileMenu();
    initSearchAndFilters();
    initPasswordToggle();
    initScrollAnimations();
    initImageFallback();
    initPaymentSelection();
    initFormSubmission();

});

// ========================================
// 1. LUCIDE ICONS
// ========================================

function initIcons() {

    if (window.lucide) {
        window.lucide.createIcons();
    }

}

// ========================================
// 2. RESPONSIVE HAMBURGER MENU
// ========================================

function initMobileMenu() {

    const hamburger = document.querySelector(".hamburger");
    const mobileMenu = document.querySelector(".mobile-menu");

    if (!hamburger || !mobileMenu) return;

    function setMenu(open) {

        hamburger.classList.toggle("active", open);
        mobileMenu.classList.toggle("open", open);

        hamburger.setAttribute("aria-expanded", String(open));

        hamburger.setAttribute(
            "aria-label",
            open ? "Close navigation" : "Open navigation"
        );

    }

    hamburger.addEventListener("click", () => {

        setMenu(!mobileMenu.classList.contains("open"));

    });

    mobileMenu.querySelectorAll("a").forEach(link => {

        link.addEventListener("click", () => setMenu(false));

    });

    document.addEventListener("click", event => {

        if (!hamburger.contains(event.target) &&
            !mobileMenu.contains(event.target)) {

            setMenu(false);

        }

    });

    document.addEventListener("keydown", event => {

        if (event.key === "Escape" &&
            mobileMenu.classList.contains("open")) {

            setMenu(false);
            hamburger.focus();

        }

    });

    window.addEventListener("resize", () => {

        if (window.innerWidth >= 1024) {
            setMenu(false);
        }

    });

}

// ========================================
// 3. LIVE SEARCH AND CUISINE FILTERS
// ========================================

function initSearchAndFilters() {

    const searchInput = document.querySelector("#searchInput");

    const cards = document.querySelectorAll(
        ".restaurant-card, .menu-card"
    );

    const chips = document.querySelectorAll(".category-chip");

    const emptyState = document.querySelector("#noResults");

    let activeCategory = "all";

    function filterCards() {

        const query = searchInput
            ? searchInput.value.trim().toLowerCase()
            : "";

        let visibleCount = 0;

        cards.forEach(card => {

            const text = card.textContent.toLowerCase();

            const category =
                (card.dataset.category || "").toLowerCase();

            const matchesSearch = text.includes(query);

            const matchesCategory =
                activeCategory === "all" ||
                category === activeCategory;

            const visible = matchesSearch && matchesCategory;

            card.classList.toggle("hidden", !visible);

            if (visible) visibleCount++;

        });

        if (emptyState) {

            emptyState.classList.toggle(
                "hidden",
                visibleCount !== 0
            );

        }

    }

    if (searchInput) {

        searchInput.addEventListener("input", filterCards);

    }

    chips.forEach(chip => {

        chip.addEventListener("click", () => {

            chips.forEach(item => {

                item.classList.remove("active");
                item.setAttribute("aria-pressed", "false");

            });

            chip.classList.add("active");
            chip.setAttribute("aria-pressed", "true");

            activeCategory =
                (chip.dataset.category || "all").toLowerCase();

            filterCards();

        });

    });

}

// ========================================
// 4. PASSWORD VISIBILITY
// ========================================

function initPasswordToggle() {

    document.querySelectorAll("[data-toggle-password]")
        .forEach(button => {

            button.addEventListener("click", () => {

                const input = document.getElementById(
                    button.dataset.togglePassword
                );

                if (!input) return;

                const isHidden = input.type === "password";

                input.type = isHidden ? "text" : "password";

                button.setAttribute(
                    "aria-label",
                    isHidden ? "Hide password" : "Show password"
                );

                button.innerHTML = isHidden
                    ? '<i data-lucide="eye-off"></i>'
                    : '<i data-lucide="eye"></i>';

                initIcons();

            });

        });

}

// ========================================
// 5. TOAST NOTIFICATIONS
// ========================================

function showToast(message, type = "success") {

    const existingToast = document.querySelector(".toast");

    if (existingToast) {
        existingToast.remove();
    }

    const toast = document.createElement("div");

    toast.className = "toast";
    toast.setAttribute("role", "status");

    toast.style.display = "flex";
    toast.style.alignItems = "center";
    toast.style.gap = "12px";

    const icon = document.createElement("i");

    icon.setAttribute(
        "data-lucide",
        type === "error" ? "alert-circle" : "check-circle"
    );

    const text = document.createElement("span");

    text.textContent = message;

    toast.append(icon, text);

    document.body.appendChild(toast);

    initIcons();

    setTimeout(() => {

        toast.remove();

    }, 3000);

}

// ========================================
// 6. SCROLL REVEAL ANIMATIONS
// ========================================

function initScrollAnimations() {

    const elements = document.querySelectorAll(".reveal");

    if (window.matchMedia(
        "(prefers-reduced-motion: reduce)"
    ).matches) return;

    if (!("IntersectionObserver" in window)) return;

    const observer = new IntersectionObserver(entries => {

        entries.forEach(entry => {

            if (entry.isIntersecting) {

                entry.target.classList.add("visible");
                observer.unobserve(entry.target);

            }

        });

    }, {
        threshold: 0.1
    });

    elements.forEach(element => {

        element.classList.add("reveal-ready");
        observer.observe(element);

    });

}

// ========================================
// 7. IMAGE FALLBACK
// ========================================

function initImageFallback() {

    document.querySelectorAll("img[data-fallback]")
        .forEach(image => {

            function replaceImage() {

                const fallback = image.dataset.fallback;

                if (!fallback) return;

                image.removeEventListener(
                    "error", replaceImage
                );

                image.src = fallback;

            }

            image.addEventListener("error", replaceImage);

            if (image.complete && image.naturalWidth === 0) {
                replaceImage();
            }

        });

}

// ========================================
// 8. PAYMENT METHOD SELECTION
// ========================================

function initPaymentSelection() {

    const options = document.querySelectorAll(
        'input[name="paymentMethod"]'
    );

    function updateSelection() {

        options.forEach(option => {

            const card = option.closest(".payment-option");

            if (card) {

                card.classList.toggle(
                    "selected",
                    option.checked
                );

            }

        });

    }

    options.forEach(option => {

        option.addEventListener("change", updateSelection);

    });

    updateSelection();

}

// ========================================
// 9. PREVENT REPEATED FORM SUBMISSIONS
// ========================================

function initFormSubmission() {

    document.querySelectorAll("form[data-loading]")
        .forEach(form => {

            form.addEventListener("submit", event => {

                if (event.defaultPrevented) return;

                if (form.dataset.submitting === "true") {

                    event.preventDefault();
                    return;

                }

                form.dataset.submitting = "true";

                const button = event.submitter ||
                    form.querySelector('button[type="submit"]');

                if (!button) return;

                button.dataset.originalText = button.innerHTML;

                button.innerHTML =
                    '<span class="spinner"></span> Please wait...';

                button.setAttribute("aria-busy", "true");

                setTimeout(() => {

                    button.disabled = true;

                }, 0);

            });

        });

    // Restore buttons when navigating back

    window.addEventListener("pageshow", () => {

        document.querySelectorAll("form[data-loading]")
            .forEach(form => {

                delete form.dataset.submitting;

                form.querySelectorAll("[data-original-text]")
                    .forEach(button => {

                        button.disabled = false;

                        button.innerHTML =
                            button.dataset.originalText;

                        button.removeAttribute("aria-busy");

                        delete button.dataset.originalText;

                    });

            });

        initIcons();

    });

}
