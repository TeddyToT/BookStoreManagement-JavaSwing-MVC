# BookStoreManagement - User Guide

## Step 1: Initialize the Database

* Configure **SQL Server** to use the **sa** account.
* Run the provided `initSQL.sql` file to create the database.

## Step 2: Run the Project

You may use **NetBeans** or **VS Code** (with Java extensions installed):

* Open the file **QLHS.java** located in the `qlhs` package.
* Right-click the file and select **Run File**.

## Step 3: Login

When the login screen appears, use one of the following accounts:

1. **Admin role**: user = `admin`, password = `12345`
2. **Warehouse staff**: user = `kho`, password = `12345`
3. **Sales staff**: user = `banhang`, password = `12345`

Click the **Login** button.
The home dashboard will appear.

> **Note:** Dates must be entered in the format **dd/mm/yyyy**.

---

## Step 4: Employee Management

* From the home page, click the **Quản lý nhân viên** button.
* **Add employee**: Click **Thêm**, then fill in all required fields.
* **Edit employee**: Select an employee from the list, modify the fields, then click **Sửa**.
* **Delete employee**: Select an employee and click **Xoá**.
* **Salary calculation**:

  1. Salary is automatically calculated when adding a new employee.
  2. For employees without a calculated salary, click **Sửa** to trigger calculation.

---

## Step 5: Book Management

* From the home page, click the **Quản lý sách** button.
* **Add book**: Click **Thêm**, then fill in all required information.
* **Edit book**: Select a book → update fields → click **Sửa**.
* **Delete book**: Select a book → click **Xoá**.

---

## Step 6: Account Management

* From the home page, click **Quản lý tài khoản**.
* **Add account**: Select an employee and enter login credentials.
* **Delete account**: Select an account → click **Xoá**.

---

## Step 7: Customer Management

* From the home page, click **Quản lý khách hàng**.
* **Add customer**: Click **Thêm**, enter all required info.
* **Edit customer**: Select a customer → update information → click **Sửa**.

---

## Step 8: Invoice Management

* From the home page, click **Quản lý hoá đơn**.
* **Add invoice**: Click **Thêm**, then select all required details.
* **Delete invoice**: Select an invoice → click **Xoá**.

---

