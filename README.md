# 📰 News Compose

**News Compose** is an Android application built with **Jetpack Compose** and **Kotlin** that allows users to browse and search for the latest news in real time using the **NewsData.io API**.

---

## ✨ Features

- 🔍 **Search news** by keyword  
- 🧭 **View detailed news** with title, image, and link to full content  
- 📱 **Modern UI** with Jetpack Compose  
- ⚡ **Live data loading** using ViewModel and Coroutines  
- 🎨 Custom **color theme** with a clean and elegant layout  

---

## 📸 Preview

### 🏠 Home Screen  
Search and browse the latest news.

<img src="gif/app.gif" alt="App Preview" width="300"/>

---

## 🛠️ Built With

- **Kotlin**  
- **Jetpack Compose**  
- **ViewModel & LiveData**  
- **Coil** (for image loading)  
- **NewsData.io API** (for fetching live news)  

---

## 🚀 Getting Started

### 1. Clone the repository
```bash
git clone https://github.com/adrprates/news-compose.git
````

### 2. Open in Android Studio

* Launch **Android Studio**
* Open the project folder
* Wait for **Gradle** to sync automatically

### 3. Add your API key

Inside your `NewsViewModel` (or your `Repository` class), replace:

```kotlin
const val API_KEY = "YOUR_API_KEY"
```

with your actual key from [NewsData.io](https://newsdata.io/).

### 4. Run the app

* Choose an **emulator** or connect a **physical device**
* Press **Run ▶️**

---

## 📱 Screens Overview

| Screen               | Description                                                   |
| -------------------- | ------------------------------------------------------------- |
| 🏠 **Home Screen**   | Displays the search bar and list of articles                  |
| 📰 **Detail Screen** | Shows full article information and link to the source website |

---

## 📄 Folder Structure

```
news-compose/
 ┣ 📁 model/          # Data classes (e.g., Article)
 ┣ 📁 screens/        # Compose screens (List & Details)
 ┣ 📁 ui/theme/       # Color palette and typography
 ┣ 📁 viewmodel/      # ViewModel and API logic
 ┣ 📄 MainActivity.kt # App entry point
 ┗ 📄 README.md       # Project documentation
```

---

## 🔗 API Reference

The app uses **NewsData.io** to fetch news.
You can get your free API key at:
👉 [https://newsdata.io/](https://newsdata.io/)

Example API endpoint:

```
https://newsdata.io/api/1/news?apikey=YOUR_API_KEY&country=br&language=pt
```

---

## 🧠 Future Improvements

* 🌍 Add **category filters** (sports, tech, business, etc.)
* 🕶️ Support **dark mode**
* 💾 Cache news locally with Room
* 🔔 Push notifications for trending topics

---

## 👨‍💻 Author

**Adriano Prates**
📎 [GitHub](https://github.com/adrprates)

---
