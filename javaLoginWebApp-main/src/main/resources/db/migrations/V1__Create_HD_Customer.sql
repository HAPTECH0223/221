CREATE TABLE HD_Customer (
  Customer_ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  Customer_First_Name VARCHAR(100),
  Customer_Last_Name VARCHAR(100),
  email VARCHAR(150)
);
