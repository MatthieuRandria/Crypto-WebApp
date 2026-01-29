<%@ page import="mg.crypto.model.fonds.DetailsFonds" %><%--
  Created by IntelliJ IDEA.
  User: Matthieu
  Date: 04/02/2025
  Time: 09:27
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String demande=(String)request.getAttribute("demande");
    String error=(String)request.getAttribute("error");
    DetailsFonds detailsFonds=(DetailsFonds) request.getAttribute("details_fonds");
%>
<html>
<head>
    <title>demande</title>

    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/all.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/fontawesome.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/solid.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/sidebar.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/demande.css">
    <script type="text/javascript" src="<%=request.getContextPath()%>/assets/js/app.js" defer></script>

</head>
<body>

    <jsp:include page="../../shared/sidebar.jsp">
        <jsp:param name="activePage" value="fonds" />
    </jsp:include>

    <main>
        <% if (error != null) {%>
        <script>alert("<%=error%>")</script>
        <%}%>
        <% if (demande != null) {%>
        <script>alert("<%=demande%>")</script>
        <%}%>

        <div class="container">
            <div class="title">
                <h2> Mon fond </h2>

                <div class="dashboard">
                    <div class="fond">
                        <label> mon compte est de :</label>
                        <p><%=detailsFonds.getMontant_total()%> MGA</p>
                    </div>
                </div>

            </div>
        </div>

        <div class="container">
            <div class="container-2">
                <div class="card">
                    <div class="card-body">
                        <h2> Depot :</h2>
                        <form action="/fonds/demander/depot" method="post">
                            <div class="content-form">
                                <label> Montant </label>
                                <input type="text" name="montant">
                            </div>
                            <div class="content-form">
                                <button type="submit" >Depot</button>
                            </div>
                        </form>
                    </div>
                </div>

                <div class="card">
                    <div class="card-body">
                        <h2> Retrait :</h2>
                        <form action="/fonds/demander/retrait" method="post">
                            <div class="content-form">
                                <label> Montant </label>
                                <input type="text" name="montant">
                            </div>
                            <div class="content-form">
                                <button type="submit">Retrait</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </main>
</body>
</html>
