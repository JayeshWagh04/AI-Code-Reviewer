🚀 AI Code Reviewer (Spring Boot + Ollama)

An AI-powered Code Review application built using Spring Boot and Ollama (Local LLM).
This application allows users to submit Java code and receive AI-generated improvement suggestions — completely FREE and running locally.

📌 Features

✅ Review Java code using AI

✅ Runs locally (No OpenAI API key required)

✅ Uses local LLM via Ollama

✅ Clean REST API architecture

✅ JSON response parsing

✅ Error handling included

🛠 Tech Stack

Java 17+

Spring Boot

RestTemplate

Jackson (JSON Parsing)

Ollama

Llama3 / Phi3 model

🧠 AI Model Used

Ollama

Llama 3 (or any supported local model)

⚙️ Prerequisites

Make sure you have installed:

Java 17+

Maven

Ollama

Check Ollama version:

ollama --version
📥 Install & Setup
1️⃣ Pull AI Model
ollama pull llama3

Or faster model:

ollama pull phi3

2️⃣ application.properties
ollama.api.url=http://localhost:11434/api/generate

3️⃣ Run Spring Boot Application
mvn spring-boot:run

Server runs on:

http://localhost:8081
📬 API Endpoint
🔹 POST Request
http://localhost:8080/api/review
🔹 Request Body (JSON)
{
"code": "public class Test { public static void main(String[] args){ System.out.println(\"Hello\"); }}"
}
🔹 Response
Here's a review of the given Java code with some suggestions for improvement:

**Code Review:**

The provided Java code is a simple `main` method that prints "Hello" to the console. It's a good starting point, but there are a few things you can do to improve it.

**Suggestions for Improvement:**

1. **Use meaningful variable names:** The `args` variable name doesn't provide much context about what it represents. Consider renaming it to something like `commandLineArguments`.

2. **Use meaningful class and method names:** The `Test` class and `main` method don't provide much context about the purpose of this code. Consider renaming them to something like `HelloWorldApp` and `printGreeting`, respectively.

3. **Add comments for better understanding:** Comments can help other developers (or your future self) understand what the code is doing. Add some Javadoc-style comments above the `main` method to describe its purpose and any assumptions it makes.

Here's the improved code:

```java
/**
 * This Java application prints a greeting message to the console.
 */
public class HelloWorldApp {
    public static void printGreeting(String[] commandLineArguments) {
        System.out.println("Hello");
    }

    public static void main(String[] commandLineArguments) {
        // Call the method that prints the greeting
        printGreeting(commandLineArguments);
    }
}
```

**Additional Tips:**

1. **Consider adding more functionality to your `main` method:** Right now, it just prints a greeting message and exits. You could consider adding more features, like asking for user input or performing some other useful task.

2. **Keep your code organized:** As you add more methods and classes to your project, keep them organized by using packages, interfaces, abstract classes, etc. This will make your code easier to maintain and understand in the long run.

3. **Use a consistent coding style:** Java has official coding conventions that you can follow to ensure your code looks professional and is easy to read. For example, you could use spaces consistently around parentheses and after commas.

I hope these suggestions are helpful! Let me know if you have any questions or need further assistance.

🏗 Project Structure
com.AI.Code.Reviewer
│
├── controller
│   └── CodeReviewController.java
│
├── service
│   └── CodeReviewService.java
│
├── dto
│   └── CodeRequest.java
│
└── application.properties


🚀 How It Works

User sends Java code via REST API.

Spring Boot forwards the prompt to Ollama.

Ollama runs the LLM locally.

AI response is parsed using Jackson.

Clean review text is returned to the client.

⚡ Performance Tips

Use smaller model like phi3 for faster response.

Keep Ollama warm by running model once.

Limit token size using num_predict.

🎯 Future Improvements

Add frontend UI

Add Swagger documentation

Support multiple programming languages

Add response streaming

Deploy on cloud server

👨‍💻 Author
Jayesh Wagh
AI Code Reviewer Project