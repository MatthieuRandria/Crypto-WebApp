<%@ page import="mg.crypto.model.crypto.Crypto" %>
<%@ page import="mg.crypto.model.profil.User" %>
<%@ page import="mg.crypto.model.crypto.EvolutionCrypto" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    EvolutionCrypto[] cryptos = (EvolutionCrypto[]) request.getAttribute("evolution_cryptos");
    String error = (String) request.getAttribute("error");
    User user = (User) request.getSession().getAttribute("user");
%>

<html>
<head>
    <title>Liste crypto</title>

    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/all.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/fontawesome.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/solid.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/sidebar.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/list-crypto.css">
    <script type="text/javascript" src="<%=request.getContextPath()%>/assets/js/app.js" defer></script>

</head>
<body>

    <jsp:include page="../../shared/sidebar.jsp">
        <jsp:param name="activePage" value="cours" />
    </jsp:include>

    <main>

        <div class="container">
            <% if (error != null) { %>
            <script>alert("<%=error%>")</script>
            <% } %>

            <div class="user">
                <h1>Bienvenue Mr. / Mrs. <%=user.getNom()%></h1>
                <p><%=user.getEmail()%></p>
            </div>
        </div>

        <div class="container">
           <div class="title">
                <h2>Le cours des cryptomonnaies</h2>
            </div>

            <div class="card_table">
                <div class="card-body">
                    <table id="cryptoTable" class="table">
                        <thead>
                        <tr>
                            <th>Crypto</th>
                            <th>Acronyme</th>
                            <th>Prix</th>
                        </tr>
                        </thead>
                        <tbody>
                        <% for(EvolutionCrypto crypto: cryptos) { %>
                        <tr>
                            <td class="crypto-link"><a href="/graphe/<%=crypto.getId_crypto()%>"><%=crypto.getNom_crypto()%></a></td>
                            <td><%=crypto.getAcronyme()%></td>
                            <td class="prix"><%=String.format("%.2f", crypto.getPrix())%> </td>
                        </tr>
                        <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </main>

    <script src="<%=request.getContextPath()%>/assets/js/function.js">
        updateTable();
    </script>

</body>
</html>