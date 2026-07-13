document
    .getElementById("btnLogin")
    .addEventListener("click", login);

document
    .getElementById("btnAlta")
    .addEventListener("click", () => {

        window.location = "alta_usuario.html";

    });

async function login() {

    const email =
        document.getElementById("email").value.trim();

    const password =
        document.getElementById("password").value;

    const mensaje =
        document.getElementById("mensaje");

    mensaje.textContent = "";

    if (email === "" || password === "") {

        mensaje.textContent = "Capture todos los campos.";
        return;

    }

    try {

        const respuesta = await API.login(email, password);

        console.log(respuesta);
        if (respuesta.idUsuario) {

            API.guardarSesion(
                respuesta.idUsuario,
                respuesta.token
            );

            window.location = "menu_principal.html";
            return;
        }

        mensaje.textContent = respuesta.mensaje;

    } catch (e) {

        console.error("ERROR:", e);

        mensaje.textContent = e.message;

    }   

}