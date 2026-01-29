<%@ page import="mg.crypto.model.crypto.Analyse" %>
<%@ page import="mg.crypto.model.crypto.Crypto" %><%--
  Created by IntelliJ IDEA.
  User: Matthieu
  Date: 06/02/2025
  Time: 12:17
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  Crypto[] cryptos=(Crypto[]) request.getAttribute("cryptos");
  Analyse[] analyse_crypto=(Analyse[]) request.getAttribute("analyse_crypto");
  String error=(String) request.getAttribute("error");
  String nom_colonne=(String) request.getAttribute("nom_colonne");
%>
<html>
  <head>
    <title>analyse crypto</title>

    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/all.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/fontawesome.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/solid.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/sidebar.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/analyse-crypto.css">
    <script type="text/javascript" src="<%=request.getContextPath()%>/assets/js/app.js" defer></script>

  </head>
  <body>

    <jsp:include page="../../shared/sidebar.jsp">
      <jsp:param name="activePage" value="analyse" />
    </jsp:include>

    <main>
      <div class="container">
        <% if (error != null) { %>
        <script>alert("<%=error%>")</script>
        <% } %>

        <div class="card">
          <div class="card-body">
            <form action="/analyse/crypto" method="get">

              <div class="content-form">
                <label>Type d'analyse</label>
                <select name="type_analyse">
                  <option value="moyenne">Moyenne</option>
                  <option value="premier_quartile">1er quartile</option>
                  <option value="max">Max</option>
                  <option value="min">Min</option>
                  <option value="ecart_type">Ecart type</option>
                </select>
              </div>

              <div class="content-form">
                <label>Liste des cryptos</label>
                <input type="checkbox" name="id_cryptos" value="0">Tous
                <%  for(int i=0;i<cryptos.length;i++){ %>
                  <input type="checkbox" name="id_cryptos" value="<%=cryptos[i].getId_crypto()%>"><%=cryptos[i].getNom_crypto()%>
                <% } %>
              </div>

              <div class="content-form">
                <label>Date et heure min.</label>
                <input type="datetime-local" name="daty_min">
              </div>

              <div class="content-form">
                <label>Date et heure max.</label>
                <input type="datetime-local" name="daty_max">
              </div>

              <button type="submit"> Filtrer </button>

            </form>
          </div>
        </div>
      </div>

      <div class="container">
        <div class="card_table">
          <div class="card-body">
            <table id="cryptoTable" class="table">
              <thead>
                <tr>
                  <th>Crypto</th>
                  <th>Acronyme</th>
                  <th><%=nom_colonne%></th>
                </tr>
              </thead>
              <tbody>
              <% for(Analyse analyse: analyse_crypto) { %>
              <tr>
                <td><%=analyse.getNom_crypto()%></td>
                <td><%=analyse.getAcronyme()%></td>

                <% if (nom_colonne .equals("moyenne")) {   %>
                    <td><%=analyse.getMoyenne()%></td>
                <% } %>

                <% if (nom_colonne .equals("premier_quartile")) {   %>
                    <td><%=analyse.getPremier_quartile()%></td>
                <% } %>

                <% if (nom_colonne .equals("max")) {   %>
                    <td><%=analyse.getMax()%></td>
                <% } %>

                <% if (nom_colonne .equals("min")) {   %>
                <td><%=analyse.getMin()%></td>
                <% } %>

                <% if (nom_colonne .equals("ecart_type")) {   %>
                    <td><%=analyse.getEcart_type()%></td>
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
