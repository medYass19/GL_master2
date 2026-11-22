class Product:

    def __init__(self, price, quantity, stock):
        self.price = price
        self.quantity = quantity
        self.stock = stock

    # 1. Add products to stock
    def add_product(self, qte):
        self.stock += qte

    # 2. Purchase products
    def purchase(self, qte):
        if qte <= self.stock:
            self.stock -= qte
            self.quantity += qte
            print("Purchase successful!")
        else:
            print("Not enough stock!")

    # 3. Calculate total value of stock
    def calculate_stock_value(self):
        return self.price * self.stock

    # 4. Change product price
    def update_price(self, new_price):
        if new_price > 0:
            self.price = new_price

    # 5. Display product information
    def display_info(self):
        print("Price:", self.price)
        print("Quantity purchased:", self.quantity)
        print("Stock:", self.stock)
