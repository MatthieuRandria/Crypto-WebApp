<%@ page import="mg.crypto.model.portefeuille.DetailsPortefeuille" %>
<%@ page import="mg.crypto.model.profil.User" %><%--
  Created by IntelliJ IDEA.
  User: Matthieu
  Date: 03/02/2025
  Time: 21:29
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  User user=(User) request.getSession().getAttribute("user");
  DetailsPortefeuille[] details_portefeuille=(DetailsPortefeuille[]) request.getAttribute("details_portefeuille");
%>

<html>
<head>
    <title>Details portefeuille</title>

    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/all.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/fontawesome.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/solid.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/sidebar.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/portefeuille.css">
    <script type="text/javascript" src="<%=request.getContextPath()%>/assets/js/app.js" defer></script>

</head>
<body>

    <jsp:include page="../../shared/sidebar.jsp">
        <jsp:param name="activePage" value="portefeuille" />
    </jsp:include>

    <main>
        <div class="container">
            <div class="user">
                <h1>Bienvenue Mr. / Mrs. <%=user.getNom()%></h1>
                <p><%=user.getEmail()%></p>
            </div>
        </div>

        <div class="container">
            <% if (details_portefeuille == null) {%>
                <div class="title">
                    <h2>Portefeuille vide</h2>
                </div>
            <% } else { %>
            <div class="title">
                <h2>Mon portefeuille</h2>
            </div>

            <div class="card_table">
                <div class="card-body">
                    <table id="cryptoTable" class="table">
                        <thead>
                            <th>Crypto</th>
                            <th>Acronyme</th>
                            <th>Quantite</th>
                        </thead>
                        <tbody>
                            <% for(DetailsPortefeuille portefeuille: details_portefeuille) { %>
                                  <tr>
                                        <td><%=portefeuille.getNom_crypto()%></td>
                                        <td><%=portefeuille.getAcronyme()%></td>
                                        <td><%=portefeuille.getQuantite()%></td>
                                  </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
            <%}%>
        </div>
    </main>
</body>
</html>
