<%--
  Created by IntelliJ IDEA.
  User: Mahery
  Date: 06/02/2025
  Time: 21:10
  To change this template use File | Settings | File Templates.
--%>

<nav id="sidebar">
    <ul>
        <li>
            <h1 class="logo"> KRYPTO TECH</h1>
            <button onclick=toggleSidebar() id="toggle-btn">
                <svg xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" fill="#e8eaed"><path d="m313-480 155 156q11 11 11.5 27.5T468-268q-11 11-28 11t-28-11L228-452q-6-6-8.5-13t-2.5-15q0-8 2.5-15t8.5-13l184-184q11-11 27.5-11.5T468-692q11 11 11 28t-11 28L313-480Zm264 0 155 156q11 11 11.5 27.5T732-268q-11 11-28 11t-28-11L492-452q-6-6-8.5-13t-2.5-15q0-8 2.5-15t8.5-13l184-184q11-11 27.5-11.5T732-692q11 11 11 28t-11 28L577-480Z"/></svg>
            </button>
        </li>

        <li class="${param.activePage == 'portefeuille' ? 'active' : ''}">
            <a href="/portefeuille/details">
                <svg xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" fill="#e8eaed"><path d="M240-160q-33 0-56.5-23.5T160-240v-480q0-33 23.5-56.5T240-800h480q33 0 56.5 23.5T800-720v480q0 33-23.5 56.5T720-160H240Zm0-80h480v-400H240v400Zm240-120q-66 0-113-47t-47-113q0-66 47-113t113-47q66 0 113 47t47 113q0 66-47 113t-113 47ZM240-240v-400 400Zm240-160q33 0 56.5-23.5T560-480q0-33-23.5-56.5T480-560q-33 0-56.5 23.5T400-480q0 33 23.5 56.5T480-400Z"/></svg>
                <span>Mon portefeuille</span>
            </a>
        </li>

        <li class="${param.activePage == 'fonds' ? 'active' : ''}">
            <a href="/fonds">
                <svg xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" fill="#e8eaed"><path d="M280-280h80v-200h-80v200Zm160 0h80v-400h-80v400Zm160 0h80v-280h-80v280ZM200-120q-33 0-56.5-23.5T120-200v-560q0-33 23.5-56.5T200-840h560q33 0 56.5 23.5T840-760v560q0 33-23.5 56.5T760-120H200Zm0-80h560v-560H200v560Zm0-560v560-560Z"/></svg>
                <span>Fonds</span>
            </a>
        </li>

        <li class="${param.activePage == 'cours' ? 'active' : ''}">
            <a href="/crypto/cours">
                <svg xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" fill="#e8eaed"><path d="M480-380q17 0 28.5-11.5T520-420q0-17-11.5-28.5T480-460q-17 0-28.5 11.5T440-420q0 17 11.5 28.5T480-380Zm-40-140h80v-40q0-17 11.5-28.5T560-600q17 0 28.5-11.5T600-640q0-17-11.5-28.5T560-680q-17 0-28.5 11.5T520-640h-80q0-33 23.5-56.5T520-720q33 0 56.5 23.5T600-640q0 23-13 41t-33 27q3 5 4.5 11t1.5 13v38q17 0 28.5 11.5T600-470q0 17-11.5 28.5T560-430q-17 0-28.5-11.5T520-470h-80q0-17 11.5-28.5T480-520ZM280-160q-33 0-56.5-23.5T200-240v-480q0-33 23.5-56.5T280-800h400q33 0 56.5 23.5T760-720v480q0 33-23.5 56.5T680-160H280Zm0-80h400v-480H280v480Zm0 0v-480 480Z"/></svg>
                <span>Cours crypto</span>
            </a>
        </li>

        <li class="${param.activePage == 'analyse' ? 'active' : ''}">
            <a href="/analyse/crypto">
                <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <circle cx="11" cy="11" r="8"></circle>
                    <path d="M21 21l-4.35-4.35"></path>
                </svg>
                <span>Analyse des cryptos</span>
            </a>
        </li>

        <li class="${param.activePage == 'transaction' ? 'active' : ''}">
            <a href="/transaction/liste">
                <svg xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" fill="#e8eaed"><path d="M280-280h280q17 0 28.5-11.5T600-320q0-17-11.5-28.5T560-360H280q-17 0-28.5 11.5T240-320q0 17 11.5 28.5T280-280Zm0-160h400q17 0 28.5-11.5T720-480q0-17-11.5-28.5T680-520H280q-17 0-28.5 11.5T240-480q0 17 11.5 28.5T280-440Zm0-160h400q17 0 28.5-11.5T720-640q0-17-11.5-28.5T680-680H280q-17 0-28.5 11.5T240-640q0 17 11.5 28.5T280-600ZM200-120q-33 0-56.5-23.5T120-200v-560q0-33 23.5-56.5T200-840h560q33 0 56.5 23.5T840-760v560q0 33-23.5 56.5T760-120H200Zm0-80h560v-560H200v560Zm0-560v560-560Z"/></svg>
                <span>Liste des transactions</span>
            </a>
        </li>

        <li class="${param.activePage == 'total_transaction' ? 'active' : ''}">
            <a href="/transaction/total">
                <svg xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" fill="#e8eaed"><path d="M280-280h280q17 0 28.5-11.5T600-320q0-17-11.5-28.5T560-360H280q-17 0-28.5 11.5T240-320q0 17 11.5 28.5T280-280Zm0-160h400q17 0 28.5-11.5T720-480q0-17-11.5-28.5T680-520H280q-17 0-28.5 11.5T240-480q0 17 11.5 28.5T280-440Zm0-160h400q17 0 28.5-11.5T720-640q0-17-11.5-28.5T680-680H280q-17 0-28.5 11.5T240-640q0 17 11.5 28.5T280-600ZM200-120q-33 0-56.5-23.5T120-200v-560q0-33 23.5-56.5T200-840h560q33 0 56.5 23.5T840-760v560q0 33-23.5 56.5T760-120H200Zm0-80h560v-560H200v560Zm0-560v560-560Z"/></svg>
                <span>Total transactions</span>
            </a>
        </li>

        <li class="${param.activePage == 'deconnexion' ? 'active' : ''}" style="margin-top: 20px">
            <a href="/logout">
                <svg xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" fill="#e8eaed"><path d="M200-120q-33 0-56.5-23.5T120-200v-560q0-33 23.5-56.5T200-840h280v80H200v560h280v80H200Zm440-160-55-58 102-102H360v-80h327L585-622l55-58 200 200-200 200Z"/></svg>
                <span>Se deconnecter</span>
            </a>
        </li>
    </ul>
</nav>