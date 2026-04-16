import pandas as pd
import matplotlib.pyplot as plt
from sklearn.preprocessing import LabelEncoder
from sklearn.model_selection import train_test_split
from sklearn.neighbors import KNeighborsClassifier
from sklearn.metrics import accuracy_score, confusion_matrix
df = pd.read_csv("customers.csv")
df = df.drop("CustomerID", axis=1)
df['Spending_Label'] = (df['Spending Score (1-100)'] > 50).astype(int)
le = LabelEncoder()
df['Genre'] = le.fit_transform(df['Genre'])
X = df[['Genre', 'Age', 'Annual Income (k$)']]
y = df['Spending_Label']
X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.2, random_state=42)
model = KNeighborsClassifier(n_neighbors=5)
model.fit(X_train, y_train)
y_pred = model.predict(X_test)
print("Accuracy:", accuracy_score(y_test, y_pred))
cm = confusion_matrix(y_test, y_pred)
plt.imshow(cm)
plt.title("Confusion Matrix")
plt.colorbar()
plt.show()