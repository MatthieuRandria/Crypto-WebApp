<%--
  Created by IntelliJ IDEA.
  User: Matthieu
  Date: 06/02/2025
  Time: 15:22
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String commission=(String) request.getAttribute("commission");
    String error=(String) request.getAttribute("error");
%>
<html>
<head>
    <title>formulaire commission</title>

    <script src="<%=request.getContextPath()%>/assets/vendor/chart.js/chart.umd.js"></script>
    <script src="<%=request.getContextPath()%>/assets/js/function.js"></script>

    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/all.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/fontawesome.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/solid.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/sidebar.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/forme_admin.css">
    <script type="text/javascript" src="<%=request.getContextPath()%>/assets/js/app.js" defer></script>

</head>
<body>

    <jsp:include page="../../shared/sidebar_admin.jsp">
        <jsp:param name="activePage" value="update" />
    </jsp:include>

    <main>
        <div class="container">
            <% if (error != null) {%>
                <script>alert("<%=error%>")</script>
            <%}%>
            <% if (commission != null) {%>
                <script>alert("<%=commission%>")</script>
            <%}%>

            <div class="card">
                <div class="card-body">
                    <form action="/commission/update" method="post">
                        <div class="content-form">
                            <label>Type</label>
                            <select name="type_transaction">
                                <option value="achat">Achat</option>
                                <option value="vente">Vente</option>
                            </select>
                        </div>

                        <div class="content-form">
                            <label>Valeur en %</label>
                            <input type="text" name="valeur">
                        </div>

                        <button type="submit">Update</button>
                    </form>
                </div>
            </div>
        </div>
    </main>
</body>
</html>
