# CodeAlpha AI Chatbot

An AI-powered chatbot built using Java Swing and Google's Gemini API. It provides an interactive graphical interface where users can ask questions and receive AI-generated responses.

## Features

- Interactive graphical user interface using Java Swing.
- AI-generated responses using Google Gemini API.
- Send messages using the Send button or Enter key.
- Clear Chat functionality.
- Asynchronous API requests using SwingWorker.
- Secure API key handling through environment variables.

## Technologies Used

- Java
- Java Swing
- Google Gemini API
- Java HTTP Client
- SwingWorker

## Project Structure

```text
CodeAlpha_AI_Chatbot/
│
├── AIChatbot.java
├── ChatService.java
└── .gitignore
```

## Requirements

- Java JDK 11 or above
- Visual Studio Code (recommended)
- Google Gemini API key

## How to Run

**1. Clone the repository**

```bash
git clone https://github.com/aryansingh-debug/CodeAlpha_AI_Chatbot.git
```

**2. Open the project folder**

```bash
cd CodeAlpha_AI_Chatbot
```

**3. Set your Gemini API key in PowerShell**

```powershell
$env:GEMINI_API_KEY="YOUR_API_KEY"
```

**4. Compile the Java files**

```bash
javac AIChatbot.java ChatService.java
```

**5. Run the chatbot**

```bash
java AIChatbot
```

## Security

Never share your Gemini API key or upload it to GitHub. Keep it in an environment variable.

## Author

Aryan Singh

GitHub: [aryansingh-debug](https://github.com/aryansingh-debug)
