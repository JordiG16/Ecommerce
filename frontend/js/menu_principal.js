document
    .getElementById("btnCaptura")
    .addEventListener("click",()=>{

        window.location =
        "captura_articulos.html";

    });

document
    .getElementById("btnCompra")
    .addEventListener("click",()=>{

        window.location =
        "compra_articulos.html";

    });

document
    .getElementById("btnCerrar")
    .addEventListener("click",()=>{

        API.cerrarSesion();

        window.location =
        "login.html";

    });