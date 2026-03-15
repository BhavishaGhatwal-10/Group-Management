# Group Management System (Java)

## 📌Overview:

The **Group Management System** is a simple Java console application that allows users to create and manage a group of members.
Users can add members, remove members, and display all members of a group through a menu-driven interface.

This project demonstrates the use of:

* Java Classes and Objects
* ArrayList
* User Input using Scanner
* Basic Control Flow (Loops & Switch Statements)

---

## 🔥Features:

* Create a group with a custom group name
* Add members to the group
* Remove members from the group
* Display all members in the group
* Menu-driven console interface
* Handles cases where members do not exist

---

## ⚙️Technologies Used:

* **Java**
* **ArrayList (java.util)**
* **Scanner (java.util)**

---

## 🧩Project Structure:

```
GroupManagement.java
```

### 💻Classes:

#### 1. Group

Handles all group-related operations.

**Attributes**

* `groupName` – Stores the name of the group
* `members` – ArrayList storing member names

**Methods**

* `addMember(String member)` – Adds a new member
* `removeMember(String member)` – Removes a member if present
* `displayMembers()` – Displays all members in the group

---

#### 2. GroupManagement

Contains the `main()` method and provides a menu-driven interface for user interaction.

---

## 🔄How the Program Works:

1. User enters a **group name**.
2. The program displays a **menu** with options:

   * Add Member
   * Remove Member
   * Display Members
   * Exit
3. The user selects an option.
4. The program performs the requested operation.
5. The menu repeats until the user chooses **Exit**.

---

## 📜Menu Example:

```
--- Group Management Menu ---
1. Add Member
2. Remove Member
3. Display Members
4. Exit
Enter choice:
```

---

## 📤Example Output:

```
Enter Group Name: Women's Group

--- Group Management Menu ---
1. Add Member
2. Remove Member
3. Display Members
4. Exit
Enter choice: 1
Enter member name: Bhavisha Ghatwal
Bhavisha Ghatwal added to the group.

Enter choice: 3

Members of group: Women's Group
- Bhavisha Ghatwal
```

---

## 🔄How to Run the Program:

### Step 1: Compile the Program

```bash
javac GroupManagement.java
```

### Step 2: Run the Program

```
java GroupManagement
```

---

## 🔮Future Improvements

* Add multiple groups
* Save group members to a file
* Add member IDs
* Implement GUI using Java Swing or JavaFX

---

## 🔥Author:

[**Bhavisha Ghatwal**](https://github.com/BhavishaGhatwal-10/Group-Management)

