<%@ page import="mg.crypto.model.crypto.Crypto" %>
<%@ page import="mg.crypto.model.commission.AnalyseCommission" %>
<%@ page import="mg.crypto.model.commission.Commission" %><%--
  Created by IntelliJ IDEA.
  User: Matthieu
  Date: 06/02/2025
  Time: 15:22
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String error=(String) request.getAttribute("error");
    Commission commission_achat=(Commission) request.getAttribute("commission_achat");
    Commission commission_vente=(Commission) request.getAttribute("commission_vente");
    Crypto[] cryptos=(Crypto[]) request.getAttribute("cryptos");
    String nom_colonne=(String) request.getAttribute("nom_colonne");
    AnalyseCommission[] analyse_achat=(AnalyseCommission[]) request.getAttribute("analyse_achat");
    AnalyseCommission[] analyse_vente=(AnalyseCommission[]) request.getAttribute("analyse_vente");
%>
<html>
<head>
    <title>analyse commission</title>

    <script src="<%=request.getContextPath()%>/assets/vendor/chart.js/chart.umd.js"></script>
    <script src="<%=request.getContextPath()%>/assets/js/function.js"></script>

    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/all.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/fontawesome.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/solid.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/sidebar.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/commission_admin.css">
    <script type="text/javascript" src="<%=request.getContextPath()%>/assets/js/app.js" defer></script>

</head>
<body>

    <jsp:include page="../../shared/sidebar_admin.jsp">
        <jsp:param name="activePage" value="commission" />
    </jsp:include>

    <main>
        <div class="container">
            <% if (error != null) {%>
                <script>alert("<%=error%>")</script>
            <% } %>

            <div class="title">
                <h2>Analyse des commissions </h2>

                <div class="dashboard">
                    <div class="achat">
                        <label>Commission d'achat actuel</label>
                        <p><%=commission_achat.getValeur()%>%</p>
                    </div>

                    <div class="vente">
                        <label>Commission de vente actuel</label>
                        <p><%=commission_vente.getValeur()%>%</p>
                    </div>
                </div>
            </div>
        </div>

        <div class="container">
            <div class="card">
                <div class="card-body">
                    <form action="/commission/analyse_commission" method="get">
                        <div class="content-form">
                            <label>Type d'analyse</label>
                            <select name="type_analyse">
                                <option value="moyenne">Moyenne</option>
                                <option value="somme">Somme</option>
                            </select>
                        </div>

                        <div class="content-form">
                            <label>Liste des Cryptos</label>
                            <select name="id_crypto">
                                <option value="">Tous</option>
                                <%  for(int i=0;i<cryptos.length;i++){ %>
                                    <option value="<%=cryptos[i].getId_crypto()%>"><%=cryptos[i].getNom_crypto()%></option>
                                <% } %>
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

                        <button type="submit">filtrer</button>
                    </form>
                </div>
            </div>
        </div>

        <div class="container">
            <div class="title">
                <h2>Commission Achat</h2>
            </div>
            <div class="card_table">
                <div class="card-body">
                    <table id="cryptoTable" class="table">
                        <thead>
                            <tr>
                                <th>Crypto</th>
                                <th><%=nom_colonne%></th>
                            </tr>
                        </thead>
                        <tbody>
                            <% for(AnalyseCommission analyse: analyse_achat) { %>
                            <tr>
                                <td><%=analyse.getNom_crypto()%></td>
                                <% if (nom_colonne .equals("moyenne")) {   %>
                                    <td><%=analyse.getMoyenne()%></td>
                                <% } %>
                                <% if (nom_colonne .equals("somme")) {   %>
                                    <td><%=analyse.getSomme()%></td>
                                <% } %>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>

        <div class="container">
            <div class="title">
                <h2>Commission Vente</h2>
            </div>
            <div class="card_table">
                <div class="card-body">
                    <table id="cryptoTable" class="table">
                        <thead>
                            <tr>
                                <th>Crypto</th>
                                <th><%=nom_colonne%></th>
                            </tr>
                        </thead>
                        <tbody>
                            <% for(AnalyseCommission analyse: analyse_vente) { %>
                            <tr>
                                <td><%=analyse.getNom_crypto()%></td>
                                <% if (nom_colonne .equals("moyenne")) {   %>
                                    <td><%=analyse.getMoyenne()%></td>
                                <% } %>
                                <% if (nom_colonne .equals("somme")) {   %>
                                    <td><%=analyse.getSomme()%></td>
                                <% } %>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </main>

</body>
</html>
