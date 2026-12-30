# AI-Powered Text Summarizer

An AI-powered web application built using Java and Spring Boot that converts lengthy text into concise, easy-to-understand summaries using the Google Gemini API.

## Features

- **AI Text Summarization:** Generates meaningful summaries from lengthy text.
- **Custom Summary Length:** Choose your preferred approximate summary length (50, 100, 150, 200, or 300 words).
- **Copy Summary:** Copy the generated summary with one click.
- **Clear All:** Clear the input text and generated summary easily.
- **Error Handling:** Displays user-friendly messages when the AI service is unavailable.
- **Responsive UI:** Clean, dark-themed interface.

## Technologies Used

- Java 25
- Spring Boot 4.2.1
- LangChain4j
- Google Gemini API
- Thymeleaf
- HTML5
- CSS3
- JavaScript
- Maven

## Project Structure

```text
AI-Powered-Text-Summarizer/
├── src/
│   └── main/
│       ├── java/
│       │   └── org/example/
│       │       ├── AiPoweredTextSummarizerApplication.java
│       │       ├── GeminiConfig.java
│       │       ├── HomeController.java
│       │       └── service/
│       │           └── SummarizerService.java
│       └── resources/
│           ├── static/css/
│           │   └── style.css
│           └── templates/
│               └── index.html
├── .gitignore
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

- JDK 25 or later
- Maven
- IntelliJ IDEA (recommended)
- Google Gemini API key

### Setup Instructions

**1. Clone the repository**

```bash
git clone https://github.com/karaiyajhalak-dev/AI-Powered-Text-Summarizer.git
```

**2. Open the project**

Open the cloned project in IntelliJ IDEA and allow Maven to download the dependencies.

**3. Configure the Gemini API key**

Create a Google Gemini API key and configure it as an environment variable:

```text
GEMINI_API_KEY=your_api_key_here
```

Do not hardcode your API key in the source code or commit it to GitHub.

**4. Run the application**

Run `AiPoweredTextSummarizerApplication.java` from IntelliJ IDEA.

**5. Open in browser**

```text
http://localhost:8080
```

## How It Works

1. Enter the text you want to summarize.
2. Select your desired summary length.
3. Click the Summarize button.
4. The application sends the text and instructions to Google Gemini through LangChain4j.
5. The generated summary is displayed on the screen.
6. Copy or clear the summary using the available buttons.

## Learning Outcomes

Through this project, I explored:

- Integrating a Generative AI API into a Java Spring Boot application.
- Working with LangChain4j to communicate with an AI model.
- Understanding prompt engineering.
- Handling external API errors.
- Building an interactive web application using Spring Boot and Thymeleaf.

## Author

**Jhalak Karaiya**

- GitHub: [karaiyajhalak-dev](https://github.com/karaiyajhalak-dev)