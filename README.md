# FoodieWe – Online Food Delivery Application

FoodieWe is a Java-based online food delivery web application that allows customers to explore restaurants, browse menus, manage their shopping cart, and place food orders through a simple and responsive interface.

## Features

- Customer registration and login
- Secure password hashing using BCrypt
- Browse restaurants and food menus
- Add, update, and remove cart items
- Checkout and place food orders
- Multiple payment method selections (demo)
- Editable customer profile
- Responsive user interface

## Technologies Used

**Backend:** Java, JDBC, Servlets, JSP

**Frontend:** HTML, CSS, JavaScript

**Database:** MySQL

**Tools:** Eclipse IDE, Apache Tomcat 10, Git, GitHub

**Libraries:** MySQL Connector/J, jBCrypt

## Project Structure

```text
FoodDeliveryApp/
├── src/main/java/
│   └── com/tap/
│       ├── dao/
│       ├── daoimpl/
│       ├── model/
│       ├── servlet/
│       ├── test/
│       └── util/
├── src/main/webapp/
│   ├── css/
│   ├── images/
│   ├── js/
│   └── WEB-INF/
└── .gitignore
```

## Setup Instructions

1. Clone this repository.
2. Import the project into Eclipse as an existing web project.
3. Configure Apache Tomcat 10.
4. Create the MySQL database named `tap_foods`.
5. Configure the database connection and `DB_PASSWORD` environment variable.
6. Add the required database tables and sample data.
7. Run the application on Tomcat.

## Future Enhancements

- Admin dashboard
- Delivery partner portal
- Order history and tracking
- Saved delivery addresses
- Real payment gateway integration

## Author

Gagana Sindhu

GitHub: https://github.com/sindhu182004

---

*This project is developed for learning and demonstration purposes.*
