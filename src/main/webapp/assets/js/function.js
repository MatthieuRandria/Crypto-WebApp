function updateTable() {
    fetch('/crypto/cours', {
        headers: {
            'X-Requested-With': 'XMLHttpRequest'
        }
    })
        .then(response => response.json())
        .then(data => {
            const tbody = document.querySelector("#cryptoTable tbody");
            console.log(tbody);
            tbody.innerHTML="";
            data.forEach(crypto => {
                const row=document.createElement("tr");
                const tdNom=document.createElement("td");
                tdNom.className="crypto-link";
                const a=document.createElement("a");
                a.setAttribute("href", "/graphe/"+crypto.id_crypto);
                a.textContent=crypto.nom_crypto;
                tdNom.appendChild(a);
                const tdAcro=document.createElement("td");
                tdAcro.textContent=crypto.acronyme;
                const tdPrix=document.createElement("td");
                tdPrix.className="prix";
                tdPrix.textContent=crypto.prix.toFixed(2);
                row.appendChild(tdNom);
                row.appendChild(tdAcro);
                row.appendChild(tdPrix);
                tbody.appendChild(row);
            });
        })
        .catch(error => console.error('Erreur lors de la mise à jour:', error));
}

// Mise à jour toutes les 10 secondes
setInterval(updateTable, 10000);