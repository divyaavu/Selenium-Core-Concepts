Selenium Core Concepts Practice (Java 17 + Maven)

This repository contains hands-on Selenium WebDriver practice scripts created to learn and demonstrate real-time UI automation concepts.  
Each script is categorized based on the Selenium feature it focuses on.  
This structure helps in interview preparation and clear understanding of core automation topics.

## 🚀 Technology Stack
- Java 17
- Selenium WebDriver
- WebDriverManager
- Maven
- Chrome / ChromeDriver
- Eclipse IDE

## 📂 Project Structure
bash
Copy code
src/main/java/coreconcepts/
│
├── waits/
│    ├── SynchronizationWaitsDemo.java         # Demonstrates implicit & explicit waits
│    ├── WaitsAndHoverExample.java             # Explicit waits + mouse hover interactions
│
├── frames/
│    ├── HandleFramesExample.java              # Switching into iframes / nested frames
│
├── windows/
│    ├── WindowSwitchingExample.java           # Handling multiple browser windows / tabs
│
├── actions/
│    ├── AutomationPracticeDemo.java           # Interacting with UI elements, tables, dropdowns, etc.
yaml
Copy code

## 🎯 Concepts Covered

| Concept | Description |
|--------|-------------|
| Locators Strategy | XPath, CSS Selectors, ID, LinkText, etc. |
| Waits & Synchronization | Implicit Wait, Explicit Wait (WebDriverWait + ExpectedConditions) |
| Frames Handling | switchTo().frame() and switchTo().defaultContent() |
| Window Handling | getWindowHandle(), getWindowHandles(), switching windows |
| Alerts | accept(), dismiss(), getText() |
| Mouse Actions | moveToElement(), click(), drag & drop |
| Web Tables | Counting rows/columns, extracting cell data dynamically |
| Dropdowns | Using Select class and visible text/value/index |

---

## ▶️ How to Run

1. Install Chrome browser (latest recommended)
2. Open project in Eclipse
3. Ensure Java 17 is set as Project JRE
4. Open any file containing a `main()` method
5. Run → `Run As → Java Application`

WebDriverManager automatically handles driver setup — no manual driver downloads required.

---
