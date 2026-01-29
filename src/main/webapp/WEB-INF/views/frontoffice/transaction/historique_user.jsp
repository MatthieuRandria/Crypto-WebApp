<%@ page import="mg.crypto.model.transaction.DetailsTransaction" %>
<%@ page import="mg.crypto.model.crypto.Crypto" %>
<%@ page import="mg.crypto.model.profil.User" %><%--
  Created by IntelliJ IDEA.
  User: Matthieu
  Date: 05/02/2025
  Time: 20:40
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    DetailsTransaction[] details_transaction = (DetailsTransaction[]) request.getAttribute("details_transaction");
    String error=(String)request.getAttribute("error");
    String id_user=(String)request.getAttribute("id_user");
    Crypto[] cryptos=(Crypto[]) request.getAttribute("cryptos");
%>
<html>
<head>
    <title>Historique user</title>

    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/all.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/fontawesome.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/solid.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/sidebar.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/historique-user.css">
    <script type="text/javascript" src="<%=request.getContextPath()%>/assets/js/app.js" defer></script>

</head>
<body>

<jsp:include page="../../shared/sidebar.jsp">
    <jsp:param name="activePage" value="transaction" />
</jsp:include>

<main>
    <div class="container">
        <% if (error != null) {%>
        <script>alert("<%=error%>")</script>
        <%}%>

        <a href="/transaction/liste" class="retour">Retour au transaction</a>

        <div class="card">
            <div class="card-body">
                <form action="/transaction/liste" method="get">
                    <div class="content-form">
                        <label>Liste des cryptos</label>
                        <input type="hidden" name="id_user" value="<%=id_user%>">
                        <input type="hidden" name="historique" value="user">
                        <select name="id_crypto">
                            <option value="">Tous</option>
                            <% for (Crypto crypto : cryptos){ %>
                            <option value="<%=crypto.getId_crypto()%>"><%=crypto.getNom_crypto()%></option>
                            <%  } %>
                        </select>
                    </div>

                    <div class="content-form">
                        <label>Date et heure min.</label>
                        <input type="datetime-local" name="daty_min">
                    </div>

                    <div class="content-form">
                        <label>Date et heure max.</label>
                        <input type="datetime-local" name="daty_max">
                    </div>

                    <div class="content-form">
                        <label>Type d'operation </label>
                        <select name="type">
                            <option value="">Tous</option>
                            <option value="achat">Achat</option>
                            <option value="vente">Vente</option>
                        </select>
                    </div>

                    <button type="submit">Filtrer</button>
                </form>
            </div>
        </div>
    </div>
    <div class="container">
    <div class="card_table">
        <div class="card-body">
            <%if(details_transaction == null){ %>
            <h2> Pas d'historique</h2>
            <%}%>
            <%if(details_transaction != null) { %>
            <table id="cryptoTable" class="table">
                    <thead>
                    <tr>
                        <th>Date</th>
                        <th>Utilisateur</th>
                        <th>Crypto</th>
                        <th>Type transaction</th>
                        <th>Quantite</th>
                        <th>Prix unitaire</th>
                        <th>Montant total</th>
                    </tr>
                    </thead>
                    <tbody>
                    <% for(DetailsTransaction details: details_transaction) { %>
                    <tr>
                        <td><%=details.getDaty()%></td>
                        <td><%=details.getNom()%></td>
                        <td><%=details.getNom_crypto()%></td>
                        <td><%=details.getType_transaction()%></td>
                        <td><%=details.getQuantite()%></td>
                        <td><%=details.getPrix_unitaire()%></td>
                        <td><%=details.getMontant_total()%></td>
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
