import pandas as pd

data = [
    {"ProductID": 101, "ProductName": " Laptop ", "Price": 55000, "Stock": 10},
    {"ProductID": 102, "ProductName": "Wireless Mouse", "Price": 1200, "Stock": 25},
    {"ProductID": 103, "ProductName": "Keyboard", "Price": 2500, "Stock": 15},
    {"ProductID": 104, "ProductName": "Monitor", "Price": -500, "Stock": 5},
    {"ProductID": 105, "ProductName": "", "Price": 3000, "Stock": 8},
    {"ProductID": 106, "ProductName": "Headphones", "Price": 1800, "Stock": -2}
]

df = pd.DataFrame(data)
df.to_excel("ProductData.xlsx", index=False)

print("ProductData.xlsx created successfully")
print(df.to_string(index=False))
