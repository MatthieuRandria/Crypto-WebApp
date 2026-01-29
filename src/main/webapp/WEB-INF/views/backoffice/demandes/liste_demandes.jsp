<%@ page import="mg.crypto.model.profil.Admin" %>
<%@ page import="mg.crypto.model.fonds.Fonds" %><%--
  Created by IntelliJ IDEA.
  User: Matthieu
  Date: 04/02/2025
  Time: 09:04
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  Admin admin=(Admin) request.getSession().getAttribute("admin");
  Fonds[] demandes=(Fonds[]) request.getAttribute("demandes");
  String error=(String) request.getAttribute("error");
%>

<html>
<head>
    <title>Liste des demandes</title>

    <script src="<%=request.getContextPath()%>/assets/vendor/chart.js/chart.umd.js"></script>
    <script src="<%=request.getContextPath()%>/assets/js/function.js"></script>

    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/all.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/fontawesome.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/solid.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/sidebar.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/demandes_admin.css">
    <script type="text/javascript" src="<%=request.getContextPath()%>/assets/js/app.js" defer></script>

</head>
<body>

    <jsp:include page="../../shared/sidebar_admin.jsp">
        <jsp:param name="activePage" value="demande" />
    </jsp:include>

    <main>
        <div class="container">
            <% if (error != null) {%>
                <script>alert("<%=error%>")</script>
            <%}%>

            <div class="card_table">
                <div class="card-body">
                    <% if (demandes == null) {%>
                    <h2> Aucune demande trouvée</h2>
                    <% } else { %>
                    <table id="cryptoTable" class="table">
                        <thead>
                            <tr>
                                <th>Id User</th>
                                <th>Demande de depot</th>
                                <th>Demande de retrait</th>
                                <th>Date</th>
                                <th>Validation</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% for(Fonds demande: demandes) { %>
                            <tr>
                                <td><%=demande.getId_user()%></td>
                                <td><%=demande.getDepot()%></td>
                                <td><%=demande.getRetrait()%></td>
                                <td><%=demande.getDaty()%></td>
                                <td><a href="/fonds/valider_demande/<%=demande.getId_fonds()%>" class="demande_boutton">Valider</a></td>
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
