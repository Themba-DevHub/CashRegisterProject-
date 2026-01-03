# Fish & Chips Tuck Shop Point of Sale

A robust, Java-based Point of Sale (POS) system designed for a small tuck shop. This application manages product sales, tracks transaction history, and persists data securely.

## Features
- **Modern User Interface**: Clean, Swing-based GUI with a responsive layout.
- **Product Management**: Pre-loaded database of items (Fish, Chips, Drinks, etc.).
- **Shopping Cart**: Real-time sales calculation and itemized receipts.
- **Transaction History**: View past sales and daily totals.
- **Data Persistence**: Automatic saving of sales and products to local files (No external database setup required).

## Technical Details
- **Architecture**: MVC (Model-View-Controller) design pattern.
- **Database**: Custom file-based persistence (supports reliability without dependency complexity).
- **Language**: Java (JDK 8+ compatible).

## How to Run
1. Open the project in NetBeans (or any Java IDE).
2. Build and clean the project.
3. Run `CashRegisterProject.java`.

## Project Structure
- `src/cashregisterproject/models`: Business objects (Product, Sale, Cart).
- `src/cashregisterproject/services`: Data handling and persistence logic.
- `src/cashregisterproject/ui`: User interface components.
- `src/cashregisterproject/utils`: Constants and helpers.

Developed by [Your Name/Student ID]
