document
    .getElementById("btnRegistrar")
    .addEventListener(
        "click",
        registrar
    );

document
    .getElementById("btnCancelar")
    .addEventListener(
        "click",
        ()=>{

            window.location =
            "login.html";

        }
    );

async function registrar(){

    const email =
    document.getElementById("email").value.trim();

    const password =
    document.getElementById("password").value;

    const nombre =
    document.getElementById("nombre").value.trim();

    const apellidos =
    document.getElementById("apellidos").value.trim();

    const mensaje =
    document.getElementById("mensaje");

    mensaje.textContent = "";

    if(
        email==="" ||
        password==="" ||
        nombre==="" ||
        apellidos===""){

        mensaje.textContent =
        "Capture todos los campos.";

        return;

    }

    try{

        const respuesta =
        await API.altaUsuario({

            email,

            password,

            nombre,

            apellidos

        });

        if(respuesta.mensaje==="OK"){

            alert("Usuario registrado correctamente.");

            window.location =
            "login.html";

            return;

        }

        mensaje.textContent =
        respuesta.mensaje;

    }catch(e){

        console.error(e);

        mensaje.textContent =
        "Error al conectar con el servidor.";

    }

}