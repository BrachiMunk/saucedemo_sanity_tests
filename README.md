SeleniumProject

Short Selenium + TestNG UI tests for SauceDemo.

How to run
- `mvn test`

Tech
- Java + Maven
- Selenium WebDriver 4 (Chrome via Selenium Manager)
- TestNG (suite in `testng.xml`)
- Allure (listener in `testng.xml`, results in `target/allure-results`)

Structure
- pages: BasePage, MenuPage, LoginPage, InventoryPage, ProductPage, CartPage, CheckOutPage
- testCases: BaseTest, LoginTests, InventoryTests, E2ETest
- utilities: Constants, Utilities, config.xml

Covered flows
- Login (success and error messages)
- Inventory (page load, product count, sort, add/remove to cart)
- E2E (login → open product → back → sort → add to cart → verify in cart → logout)

Config
- Base URL and credentials in `src/test/java/utilities/config.xml`

Note
- `Utilities.getData` reads `config.xml`; update the file path if you move the project.

