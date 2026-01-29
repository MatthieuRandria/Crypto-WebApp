<%--
  Created by IntelliJ IDEA.
  User: Matthieu
  Date: 03/02/2025
  Time: 11:54
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>404 - Page Not Found</title>
    <style>
        * {
            padding: 0;
            margin: 0;
            font-family: system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;
        }

        body {
            margin: 0;
            padding: 0;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            font-family: Arial, sans-serif;
            background-color: #0A0E17;
        }

        .error-container {
            text-align: center;
            background-color: #1A1F2E;
            padding: 2rem;
            border-radius: 20px;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.3);
            max-width: 700px;
            width: 90%;
            border: 1px solid #2A2F3E;
        }

        .error-numbers {
            display: flex;
            justify-content: center;
            align-items: center;
            gap: 1rem;
            margin-bottom: 1rem;
        }

        .number {
            font-size: 14rem;
            font-weight: bold;
            color: #FFF;
            font-family: 'Arial', sans-serif;
        }

        .minion-img {
            width: 120px;
            height: auto;
            background-color: #F89E30;
            border-radius: 50%;
            padding: 10px;
        }

        .error-message {
            font-size: 1.2rem;
            color: #FFF;
            margin: 1rem 0;
        }

        .error {
            color: #666;
            background-color: #2A2F3E;
            border: 1px solid #2A2F3E;
            border-radius: 12px;
            padding: 1rem;
            margin: 1rem 0;
            text-align: left;
            font-size: 0.9rem;
            word-break: break-word;
        }

        .go-back-btn {
            background-color: #F89E30;
            color: #000;
            border: none;
            padding: 0.8rem 2rem;
            border-radius: 12px;
            font-size: 1.2rem;
            cursor: pointer;
            transition: background-color 0.3s;
            text-decoration: none;
            display: inline-block;
            font-weight: 500;
        }

        .go-back-btn:hover {
            background-color: #d88b2a;
        }
    </style>
</head>

<body>
<div class="error-container">
    <div class="error-numbers">
        <span class="number">4</span>
        <img src="<%=request.getContextPath()%>/assets/img/steve.jpg" alt="Minion" class="minion-img">
        <span class="number">4</span>
    </div>
    <div class="error-message">Oops! Page Not Found</div>
    <div class="error">
        Une erreur s'est produite
    </div>
    <a href="/crypto/liste" class="go-back-btn">Go Back</a>
</div>
</body>

</html>
