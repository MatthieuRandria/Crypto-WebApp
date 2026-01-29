<%@ page import="mg.crypto.model.transaction.TotalTransaction" %><%--
  Created by IntelliJ IDEA.
  User: Matthieu
  Date: 06/02/2025
  Time: 21:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  String error=(String) request.getAttribute("error");
  TotalTransaction[] total_transactions=(TotalTransaction[])  request.getAttribute("total_transactions");
%>
<html>
<head>
    <title>Total transaction</title>

    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/all.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/fontawesome.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/solid.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/sidebar.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/total-transaction.css">
    <script type="text/javascript" src="<%=request.getContextPath()%>/assets/js/app.js" defer></script>

</head>
<body>

  <jsp:include page="../../shared/sidebar.jsp">
    <jsp:param name="activePage" value="total_transaction" />
  </jsp:include>

  <main>
    <div class="container">
      <% if (error != null) {%>
        <script>alert("<%=error%>")</script>
      <% } %>

        <div class="card">
          <div class="card-body">
            <form action="/transaction/total" method="get">
              <div class="content-form">
                <label>Date et heure max. </label>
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
          <% if (total_transactions == null) { %>
              <h2>Aucune transaction</h2>
          <% } else { %>
          <table id="cryptoTable" class="table">
            <thead>
              <tr>
                <th>User</th>
                <th>Total achat</th>
                <th>Total vente</th>
                <th>Valeur du portefeuille</th>
              </tr>
            </thead>
            <tbody>
              <% for(TotalTransaction total: total_transactions) { %>
              <tr>
                <td><%=total.getNom()%></td>
                <td><%=total.getTotal_achat()%></td>
                <td><%=total.getTotal_vente()%></td>
                <td><%=total.getValeur_portefeuille()%></td>
              </tr>
              <% } %>
            </tbody>
          </table>
          <% } %>
        </div>
      </div>
    </div>
  </main>

</body>
</html>
