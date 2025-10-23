let isLoggedIn = false;

function login() {
    const user = document.getElementById("username").value;
    const pass = document.getElementById("password").value;

    // Usuario admin hardcodeado
    if(user === "admin" && pass === "1234") {
        isLoggedIn = true;
        document.getElementById("loginDiv").classList.add("d-none");
        document.getElementById("adminDiv").classList.remove("d-none");
        loadHabitaciones();
    } else {
        alert("Usuario o contraseña incorrectos");
    }
}

function loadHabitaciones() {
    fetch('/api/habitaciones')
        .then(res => res.json())
        .then(data => {
            const tbody = document.getElementById("habitacionesTable");
            tbody.innerHTML = '';
            data.forEach(h => {
                const row = document.createElement("tr");
                row.innerHTML = `
                    <td>${h.id}</td>
                    <td>${h.numero}</td>
                    <td>${h.tipo}</td>
                    <td>${h.precio}</td>
                    <td>${h.estado == 0 ? 'Disponible' : 'Ocupada'}</td>
                    <td>
                        <button class="btn btn-warning btn-sm" onclick="editHabitacion(${h.id})">Editar</button>
                        <button class="btn btn-danger btn-sm" onclick="deleteHabitacion(${h.id})">Eliminar</button>
                    </td>
                `;
                tbody.appendChild(row);
            });
        });
}

function showForm() {
    document.getElementById("formDiv").classList.remove("d-none");
    document.getElementById("formTitle").innerText = "Agregar Habitación";
    document.getElementById("habitacionId").value = "";
}

function hideForm() {
    document.getElementById("formDiv").classList.add("d-none");
}

function saveHabitacion() {
    const id = document.getElementById("habitacionId").value;
    const habitacion = {
        numero: document.getElementById("numero").value,
        tipo: document.getElementById("tipo").value,
        precio: parseFloat(document.getElementById("precio").value),
        estado: parseInt(document.getElementById("estado").value)
    };

    let method = "POST";
    let url = "/api/habitaciones";

    if(id) {
        method = "PUT";
        url += "/" + id;
    }

    fetch(url, {
        method: method,
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(habitacion)
    }).then(res => {
        hideForm();
        loadHabitaciones();
    });
}

function editHabitacion(id) {
    fetch("/api/habitaciones/" + id)
        .then(res => res.json())
        .then(h => {
            document.getElementById("habitacionId").value = h.id;
            document.getElementById("numero").value = h.numero;
            document.getElementById("tipo").value = h.tipo;
            document.getElementById("precio").value = h.precio;
            document.getElementById("estado").value = h.estado;
            document.getElementById("formDiv").classList.remove("d-none");
            document.getElementById("formTitle").innerText = "Editar Habitación";
        });
}

function deleteHabitacion(id) {
    if(confirm("¿Seguro que deseas eliminar esta habitación?")) {
        fetch("/api/habitaciones/" + id, { method: "DELETE" })
            .then(res => loadHabitaciones());
    }
}
