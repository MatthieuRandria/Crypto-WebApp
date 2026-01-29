<%--
  Created by IntelliJ IDEA.
  User: Matthieu
  Date: 07/02/2025
  Time: 08:13
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String error=(String) request.getAttribute("error");
%>

<html>
<head>
    <title>Inscription</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
        }

        body {
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            background-color: #0A0E17;
            background-image: url('<%=request.getContextPath()%>/assets/img/logo3.jpg');
            background-size: cover;
            background-position: center;
            padding: 1rem;
            position: relative;
        }

        body::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            right: 0;
            bottom: 0;
            background: rgba(10, 14, 23, 0.8);
            z-index: 1;
        }

        .login-container {
            width: 100%;
            max-width: 850px;
            display: flex;
            border-radius: 24px;
            overflow: hidden;
            background-color: #1A1F2E;


            position: relative;
            z-index: 2;
        }

        .image-section {
            display: none;
            width: 50%;
            position: relative;
            padding: 0.5rem;

            height: 550px;
        }

        @media (min-width: 1024px) {
            .image-section {
                display: block;
            }
        }

        .image-section img {
            width: 100%;
            height: 100%;
            object-fit: cover;
            border-radius: 1rem;
        }

        .form-section {
            width: 100%;
            padding: 2rem;
        }

        @media (min-width: 1024px) {
            .form-section {
                width: 50%;
                padding: 3rem;
            }
        }

        .title {
            margin-bottom: 2rem;
        }

        h1 {
            font-size: 2rem;
            font-weight: bold;
            color: white;
            margin-bottom: 0.5rem;
        }

        .subtitle {
            color: #666;
        }

        .tabs {
            display: flex;
            gap: 1rem;
            margin-bottom: 2rem;
            background-color: #2A2F3E;
            padding: 0.5rem;
            border-radius: 0.75rem;
        }

        .tab {
            flex: 1;
            padding: 0.75rem;
            border: none;
            border-radius: 0.5rem;
            font-size: 0.875rem;
            font-weight: 500;
            color: #666;
            background: none;
            cursor: pointer;
            transition: all 0.2s;
        }

        .tab.active {
            background-color: #F89E30;
            color: black;
        }

        .form-content {
            display: none;
        }

        .form-content.active {
            display: block;
        }

        .input-group {
            margin-bottom: 1rem;
        }

        input[type="text"],
        input[type="email"],
        input[type="password"] {
            width: 100%;
            padding: 0.75rem;
            border-radius: 0.5rem;
            border: 1px solid #2A2F3E;
            background-color: #2A2F3E;
            color: white;
            margin-bottom: 1rem;
        }

        input[type="text"]:focus,
        input[type="email"]:focus,
        input[type="password"]:focus {
            outline: none;
            border-color: #F89E30;
        }

        input[type="submit"] {
            width: 100%;
            padding: 0.75rem;
            border: none;
            border-radius: 0.5rem;
            background-color: #F89E30;
            color: black;
            font-weight: 500;
            cursor: pointer;
            transition: background-color 0.2s;
        }

        input[type="submit"]:hover {
            background-color: #e08c2b;
        }

        .error-message {
            background-color: #ff4444;
            color: white;
            padding: 1rem;
            border-radius: 0.5rem;
            margin-bottom: 1rem;
        }

        a {
            color: #F89E30;
            font-size: 16px;
            font-weight: 700;
        }
    </style>
</head>
<body>
<div class="login-container">

    <div class="image-section">
        <img src="<%=request.getContextPath()%>/assets/img/logo3.jpg" alt="Background">
    </div>

    <div class="form-section">
        <div class="title">
            <h1>KRYPTO TECH</h1>
            <p class="subtitle">Welcome to you, subscribe here.</p>
        </div>

        <% if (error != null) { %>
        <div class="error-message">
            <%= error %>
        </div>
        <% } %>

        <div class="inscription" id="inscription">

            <form action="/identite/demander_pin" method="post">
                <div class="input-group">
                    <input type="text" name="nom" placeholder="Nom">
                </div>
                <div class="input-group">
                    <input type="email" name="email" placeholder="Email">
                </div>
                <div class="input-group">
                    <input type="password" name="mdp" placeholder="Mot de passe">
                </div>
                <input type="submit" value="Inscription">

                <a href="/crypto/liste" >Sign up</a>
            </form>
        </div>
    </div>

</div>

</body>
</html>

