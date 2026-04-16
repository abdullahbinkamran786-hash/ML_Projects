import pandas as pd
import matplotlib.pyplot as plt
from sklearn.model_selection import train_test_split
from sklearn.preprocessing import LabelEncoder
from sklearn.linear_model import LinearRegression
from sklearn.metrics import mean_absolute_error, r2_score
df = pd.read_csv("property.csv")
df['property_type'].fillna(df['property_type'].mode()[0], inplace=True)
df['location'].fillna(df['location'].mode()[0], inplace=True)
df['city'].fillna(df['city'].mode()[0], inplace=True)
df['baths'].fillna(df['baths'].mean(), inplace=True)
df['bedrooms'].fillna(df['bedrooms'].mean(), inplace=True)
df['Total_Area'].fillna(df['Total_Area'].mean(), inplace=True)
le = LabelEncoder()
for col in ['property_type', 'location', 'city']:
    df[col] = le.fit_transform(df[col])
X = df.drop("price", axis=1)
y = df["price"]
X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.2, random_state=42)
model = LinearRegression()
model.fit(X_train, y_train)
y_pred = model.predict(X_test)
print("MAE:", mean_absolute_error(y_test, y_pred))
print("R2 Score:", r2_score(y_test, y_pred))
plt.scatter(y_test, y_pred)
plt.xlabel("Actual Price")
plt.ylabel("Predicted Price")
plt.title("Actual vs Predicted Property Prices")
plt.show()
sample = X.iloc[0].values.reshape(1, -1)
print("Sample Prediction:", model.predict(sample))