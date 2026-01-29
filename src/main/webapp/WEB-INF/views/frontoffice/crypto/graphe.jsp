<%@ page import="mg.crypto.model.crypto.Graphe" %>
<%@ page import="mg.crypto.model.profil.User" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    Graphe[] cryptos = (Graphe[]) request.getAttribute("evolution_cryptos");
    String error = (String) request.getAttribute("error");
    User user = (User) request.getSession().getAttribute("user");
    String achat=(String) request.getParameter("achat");
    String vente=(String) request.getParameter("vente");
    String error_transaction=(String) request.getParameter("error_transaction");
%>
<html>
<head>
    <title>Graphique Crypto</title>

    <script src="<%=request.getContextPath()%>/assets/vendor/chart.js/chart.umd.js"></script>
    <script src="<%=request.getContextPath()%>/assets/js/function.js"></script>

    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/all.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/fontawesome.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/fa/css/solid.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/sidebar.css">
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/graphe.css">
    <script type="text/javascript" src="<%=request.getContextPath()%>/assets/js/app.js" defer></script>

</head>
<body>

    <jsp:include page="../../shared/sidebar.jsp">
        <jsp:param name="activePage" value="cours" />
    </jsp:include>

    <main>

        <% if (error != null) { %>
        <script>alert("<%=error%>")</script>
        <% } %>
        <% if (achat != null) { %>
        <script>alert("<%=achat%>")</script>
        <% } %>
        <% if (vente != null) { %>
        <script>alert("<%=vente%>")</script>
        <% } %>
        <% if (error_transaction != null) {%>
        <script>alert("<%=error_transaction%>")</script>
        <% } %>

        <div class="container">
            <div class="chart-container">
                <canvas id="cryptoChart"></canvas>
            </div>
        </div>

        <div class="container">
            <div class="title">
                <h2>Effectuer une transaction</h2>
            </div>

            <div class="card">
                <div class="card-body">
                    <form action="/transaction/achat" method="post">
                        <input type="hidden" name="nom_crypto" value="<%=cryptos[0].getNom_crypto()%>">
                        <input type="hidden" name="acronyme" value="<%=cryptos[0].getAcronyme()%>">
                        <input type="hidden" name="id_crypto" value="<%=cryptos[0].getId_crypto()%>">
                        <div class="content-form">
                            <label for="prix-achat">Prix Actuel</label>
                            <input type="text" id="prix-achat" name="prix" style="text-align: left" readonly>
                        </div>
                        <div class="content-form">
                            <label for="quantite-achat">Quantite</label>
                            <input type="text" id="quantite-achat" name="quantite" style="text-align: center" required>
                        </div>
                        <button type="submit">Acheter</button>
                    </form>
                </div>
            </div>

            <div class="card">
                <div class="card-body">
                    <form action="/transaction/vente" method="post">
                        <input type="hidden" name="nom_crypto" value="<%=cryptos[0].getNom_crypto()%>">
                        <input type="hidden" name="acronyme" value="<%=cryptos[0].getAcronyme()%>">
                        <input type="hidden" name="id_crypto" value="<%=cryptos[0].getId_crypto()%>">
                        <div class="content-form">
                            <label for="prix-vente">Prix actuel</label>
                            <input type="text" id="prix-vente" name="prix" style="text-align: left" readonly>
                        </div>
                        <div class="content-form">
                            <label for="quantite-vente">Quantite</label>
                            <input type="text" id="quantite-vente" name="quantite" style="text-align: center" required>
                        </div>
                        <button type="submit">Vendre</button>
                    </form>
                </div>
            </div>
        </div>
    </main>


    <script>
        let chartInstance = null;
        let chartData = []; // Pour stocker les données glissantes
        const MAX_POINTS = 20; // Nombre maximum de points à afficher
        const idCrypto = window.location.pathname.split('/').pop();

        // Formater les timestamps pour l'affichage
        const formatDateTime = (date) => {
            return date.toLocaleDateString('fr-FR', {
                day: '2-digit',
                month: '2-digit'
            }) + '\n' + date.toLocaleTimeString('fr-FR', {
                hour: '2-digit',
                minute: '2-digit',
                second: '2-digit'
            });
        };

        // Format pour le tooltip
        const formatDateTimeTooltip = (date) => {
            return date.toLocaleDateString('fr-FR', {
                day: '2-digit',
                month: '2-digit',
                year: 'numeric'
            }) + ' ' + date.toLocaleTimeString('fr-FR', {
                hour: '2-digit',
                minute: '2-digit',
                second: '2-digit'
            });
        };

        // Fonction pour mettre à jour les données glissantes
        function updateChartData(newData) {
            // Ajouter les nouvelles données
            chartData = [...chartData, ...newData];
            // Ne garder que les 10 derniers points
            if (chartData.length > MAX_POINTS) {
                chartData = chartData.slice(-MAX_POINTS);
            }
            return chartData;
        }

        // Fonction pour créer ou mettre à jour le graphique
        function updateChart(cryptoData) {
            // Mettre à jour les données glissantes
            const currentData = updateChartData(cryptoData);
            console.log(cryptoData);

            const labels = currentData.map(data => formatDateTime(new Date(data.updated_at)));
            const prices = currentData.map(data => data.prix);
            const id_crypto=currentData.map(data => data.id_crypto);
            const minPrice = Math.min(...prices) - 0.01;
            const maxPrice = Math.max(...prices) + 0.01;

            lastPrice = prices[prices.length - 1]; // Mettre à jour le dernier prix
            document.getElementById("prix-achat").value = lastPrice.toFixed(3);
            document.getElementById("prix-vente").value = lastPrice.toFixed(3);

            const config = {
                type: 'line',
                data: {
                    labels: labels,
                    datasets: [{
                        label: 'Prix en temps réel',
                        data: prices,
                        borderColor: '#F89E30',
                        backgroundColor: 'rgba(231,187,176,0.1)',
                        borderWidth: 2,
                        pointRadius: 3,
                        pointBackgroundColor: '#F89E30',
                        fill: true,
                        tension: 0.4
                    }]
                },
                options: {
                    responsive: true,
                    maintainAspectRatio: false,
                    animation: {
                        duration: 750, // Animation plus douce pour les transitions
                        easing: 'easeInOutQuart'
                    },
                    plugins: {
                        title: {
                            display: true,
                            text: 'Évolution du prix en temps réel '+cryptoData[0].nom_crypto+'/'+cryptoData[0].acronyme+' (20 derniers points)',
                            font: {
                                size: 16,
                                weight: 'bold'
                            }
                        },
                        legend: {
                            display: false
                        },
                        tooltip: {
                            mode: 'index',
                            intersect: false,
                            backgroundColor: 'rgba(255, 255, 255, 0.9)',
                            titleColor: '#666',
                            bodyColor: '#666',
                            borderColor: '#ddd',
                            borderWidth: 1,
                            padding: 10,
                            callbacks: {
                                label: function(context) {
                                    return `Prix: ${context.parsed.y.toFixed(3)} €`;
                                },
                                title: function(tooltipItems) {
                                    return formatDateTimeTooltip(new Date(currentData[tooltipItems[0].dataIndex].updated_at));
                                }
                            }
                        }
                    },
                    scales: {
                        y: {
                            beginAtZero: false,
                            min: minPrice,
                            max: maxPrice,
                            grid: {
                                color: 'rgba(0, 0, 0, 0.05)'
                            },
                            ticks: {
                                callback: function(value) {
                                    return value.toFixed(3) + ' €';
                                }
                            }
                        },
                        x: {
                            grid: {
                                display: false
                            },
                            ticks: {
                                maxRotation: 45,
                                minRotation: 45
                            }
                        }
                    }
                }
            };

            if (chartInstance) {
                chartInstance.data = config.data;
                chartInstance.options = config.options;
                chartInstance.update('none'); // Mise à jour sans animation pour plus de fluidité
            } else {
                const ctx = document.getElementById('cryptoChart').getContext('2d');
                chartInstance = new Chart(ctx, config);
            }
        }

        // Fonction pour charger les données initiales
        function loadInitialData() {
            const cryptoData = [
                <% if(cryptos != null) {
                    for(int i = 0; i < cryptos.length; i++) { %>
                {
                    nom_crypto: '<%= cryptos[i].getNom_crypto() %>',
                    acronyme: '<%= cryptos[i].getAcronyme() %>',
                    updated_at: '<%= cryptos[i].getUpdated_at() %>',
                    prix: <%= cryptos[i].getPrix() %>
                }<%= i < cryptos.length - 1 ? "," : "" %>
                <% }
                } %>
            ];
            updateChart(cryptoData.slice(-MAX_POINTS)); // Ne prendre que les 10 derniers points
        }

        // Fonction pour rafraîchir les données du graphique
        function updateGraphData() {
            fetch('/graphe/'+idCrypto, {
                headers: {
                    'X-Requested-With': 'XMLHttpRequest'
                }
            })
                .then(response => response.json())
                .then(data => {
                    // Ne prendre que le dernier point des nouvelles données
                    const latestData = [data[data.length - 1]];
                    updateChart(latestData);
                })
                .catch(error => console.error('Erreur lors du rafraîchissement du graphique:', error));
        }

        // Charger les données initiales
        loadInitialData();

        // Mettre en place le rafraîchissement automatique
        setInterval(updateGraphData, 10000);
        updateTable();
    </script>
</body>
</html>