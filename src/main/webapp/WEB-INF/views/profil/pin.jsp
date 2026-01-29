<%
    String type=(String) request.getSession().getAttribute("type");
    String email=(String) request.getSession().getAttribute("email");
    String error=(String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Code PIN - Vérification</title>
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
            padding: 1rem;
        }

        .container {
            max-width: 500px;
            width: 100%;
            background: rgba(26, 31, 46, 0.7);
            backdrop-filter: blur(10px);
            padding: 2.5rem;
            border-radius: 24px;
            box-shadow: 0 15px 35px rgba(0, 0, 0, 0.2);
            border: 1px solid rgba(255, 255, 255, 0.1);
        }

        .title {
            text-align: center;
            margin-bottom: 2rem;
        }

        .title p {
            color: #cbd4ef;
        }

        h1 {
            font-size: 2rem;
            color: white;
            margin-bottom: 0.5rem;
            background: linear-gradient(45deg, #F89E30, #FF6B6B);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
        }

        .subtitle {
            color: #666;
            font-size: 1rem;
        }

        .otp-container {
            display: flex;
            gap: 1rem;
            justify-content: center;
            margin-bottom: 2rem;
        }

        .otp-input {
            width: 50px;
            height: 60px;
            border: 2px solid #2A2F3E;
            border-radius: 12px;
            text-align: center;
            font-size: 1.5rem;
            font-weight: 600;
            color: #F89E30;
            background: #2A2F3E;
            transition: all 0.3s ease;
        }

        .otp-input:focus {
            outline: none;
            border-color: #F89E30;
            box-shadow: 0 0 0 3px rgba(248, 158, 48, 0.1);
            transform: translateY(-2px);
        }

        .verify-button {
            width: 100%;
            padding: 1rem;
            border: none;
            border-radius: 12px;
            background: linear-gradient(45deg, #F89E30, #FF6B6B);
            color: white;
            font-size: 1rem;
            font-weight: 600;
            cursor: pointer;
            transition: all 0.3s ease;
            margin-bottom: 1rem;
        }

        .verify-button:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(248, 158, 48, 0.2);
        }

        .verify-button:disabled {
            opacity: 0.5;
            cursor: not-allowed;
            transform: none;
        }

        .timer {
            text-align: center;
            color: #666;
            font-size: 0.9rem;
        }

        .resend-link {
            color: #F89E30;
            text-decoration: none;
            cursor: pointer;
            display: none;
        }

        .resend-link:hover {
            text-decoration: underline;
        }

        .error-message {
            background-color: rgba(255, 68, 68, 0.1);
            border: 1px solid #ff4444;
            color: #ff4444;
            padding: 1rem;
            border-radius: 12px;
            margin-bottom: 1rem;
            display: none;
        }

        @media (max-width: 480px) {
            .container {
                padding: 1.5rem;
            }

            .otp-container {
                gap: 0.5rem;
            }

            .otp-input {
                width: 40px;
                height: 50px;
                font-size: 1.25rem;
            }
        }

        .retour {
            display: inline-block;
            padding: 0.75rem 1.5rem;
            background: rgba(248, 158, 48, 0.1);
            color: #F89E30;
            text-decoration: none;
            border-radius: 8px;
            font-weight: 500;
            border: 1px solid rgba(248, 158, 48, 0.2);
            transition: all 0.2s ease;
            margin-bottom: 1.5rem;
        }

        .retour:hover {
            background: rgba(248, 158, 48, 0.2);
            border-color: rgba(248, 158, 48, 0.3);
            transform: translateX(-4px);
        }

        .retour:active {
            transform: translateX(-2px);
        }

        @media (max-width: 800px) {
            .retour {
                padding: 0.5rem 1rem;
                font-size: 0.9rem;
            }
        }
    </style>
</head>
<body>
<div class="container">
    <a href="/crypto/liste" class="retour">Retour </a>
    <% if (error != null) { %>
    <div class="error-message" style="color:#fff0b3">
        <%= error %>
    </div>
    <% } %>
    <% if(type != null && type.equals("reinitialisation")){ %>
    <div class="title">
        <h1>Verification</h1>
        <p>Entrez le PIN de reinitialisation pour <%=email%></p>
    </div>
    <form id="otpForm" action="/profil/reinitialiser" method="POST">
    <% }
    else { %>
        <div class="title">
            <h1>Verification</h1>
            <p>Entrez le PIN pour l'inscription</p>
        </div>
    <form id="otpForm" action="/identite/verif_pin" method="POST">
    <%    } %>
        <div class="otp-container">
            <input type="text" class="otp-input" maxlength="1" inputmode="numeric">
            <input type="text" class="otp-input" maxlength="1" inputmode="numeric">
            <input type="text" class="otp-input" maxlength="1" inputmode="numeric">
            <input type="text" class="otp-input" maxlength="1" inputmode="numeric">
            <input type="text" class="otp-input" maxlength="1" inputmode="numeric">
            <input type="text" class="otp-input" maxlength="1" inputmode="numeric">
        </div>
        <input type="hidden" name="pin" id="otpHidden">
        <button type="submit" class="verify-button" id="verifyButton" disabled>Verifier</button>
    </form>
</div>

<script>
    document.addEventListener('DOMContentLoaded', () => {
        const inputs = document.querySelectorAll('.otp-input');
        const verifyButton = document.getElementById('verifyButton');
        const otpHidden = document.getElementById('otpHidden');
        const form = document.getElementById('otpForm');

        inputs[0].focus();

        inputs.forEach((input, index) => {
            input.addEventListener('input', (e) => {
                if (!/\d/.test(e.target.value)) {
                    input.value = '';
                    return;
                }
                if (index < inputs.length - 1) {
                    inputs[index + 1].focus();
                }
                verifyButton.disabled = !Array.from(inputs).every(inp => inp.value);
            });
            input.addEventListener('keydown', (e) => {
                if (e.key === 'Backspace' && !e.target.value && index > 0) {
                    inputs[index - 1].focus();
                }
            });
        });

        form.addEventListener('submit', (e) => {
            const code = Array.from(inputs).map(input => input.value).join('');
            otpHidden.value = code;
            console.log('Code soumis:', code);
        });
    });
</script>
</body>

</html>