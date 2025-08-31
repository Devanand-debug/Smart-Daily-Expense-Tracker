# 📊 Smart Daily Expense Tracker

**Smart Daily Expense Tracker** is a full-featured Android module designed for small business owners to track, analyze,
and manage daily expenses efficiently. The app helps digitize expense management, reducing lost records and improving cash flow visibility.

---

## 🚀 Features

### 💰 Expense Entry
- Input expense **Title**, **Amount (₹)**, **Category** (Staff, Travel, Food, Utility), optional notes, and receipt image.  
- Real-time display of **Total Spent Today**.  
- Smooth animations on adding expense.  
- Validations: amount > 0, title non-empty.  

### 📋 Expense List
- View **today’s expenses** or filter by previous dates.  
- Group expenses by **category** or **time**.  
- Shows total count and total amount.  
- Handles empty states elegantly.  

### 📈 Expense Reports
- Mock report for the last 7 days: daily totals and category-wise totals.  
- Bar or line chart visualization.  
- Simulated export to **PDF/CSV** and optional share intent.  

### 🌟 Bonus Features
- Light/Dark **theme switcher**.  
- Offline-first **mock sync**.  
- Duplicate detection for expenses.  
- Reusable UI components.

---

## 🛠 Technology Stack
- **Language:** Kotlin  
- **Architecture:** MVVM (Model-View-ViewModel)  
- **UI:** Jetpack Compose (preferred)  
- **State Management:** StateFlow / LiveData  
- **Local Storage:** Room / Datastore (optional)  
- **Navigation:** Jetpack Navigation Compose  

---

## 📸 Screenshots
*(Add screenshots of your app here)*
![Expense_Entry_Screen](https://github.com/user-attachments/assets/dc690677-a0b2-42d4-89e2-fc7ad4025dc2)
![Exppense_Report_Screen](https://github.com/user-attachments/assets/5a0c7f86-22a6-4d21-b2b0-147382399d1c)
![Expense_List_Screen](https://github.com/user-attachments/assets/3b4c957f-5ad6-4260-8a37-e3d1d3a75a30)
![Exppense_Calender_Screen](https://github.com/user-attachments/assets/1ad80f8c-f3ca-4f6f-9944-d6363f6bd559)

---

## ⚙️ Installation / Setup
1. Clone the repository:  
   ```bash
   git clone https://github.com/Devanand-debug/Smart-Daily-Expense-Tracker.git

2. Open the project in Android Studio.
3. Sync Gradle and build the project.
4. Run the app on an emulator or physical device.
