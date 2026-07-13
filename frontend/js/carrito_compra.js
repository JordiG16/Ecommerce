document
.getElementById("btnSeguir")
.addEventListener(
    "click",
    ()=>{

        window.location=
        "compra_articulos.html";

    }
);

document
.getElementById("btnEliminarCarrito")
.addEventListener(
    "click",
    eliminarCarrito
);

window.onload=cargarCarrito;

async function cargarCarrito(){

    try{

        const carrito=

        await API.consultaCarrito();

        mostrarCarrito(carrito);

    }catch(e){

        console.error(e);

        alert(
            "Error al consultar carrito."
        );

    }

}

function mostrarCarrito(lista){

    const div=

    document.getElementById("carrito");

    div.innerHTML="";

    let total=0;

    if(lista.length===0){

        div.innerHTML=

        "<h3>El carrito está vacío.</h3>";

        document.getElementById("total").textContent=0;

        return;

    }

    lista.forEach(item=>{

        const costo=

        item.precio*item.cantidad;

        total+=costo;

        let imagen="";

        if(item.foto){

            imagen=

            `<img
                src="data:image/jpeg;base64,${item.foto}"
                width="120">`;

        }

        div.innerHTML+=`

        <div class="card">

            ${imagen}

            <h3>

                ${item.nombre}

            </h3>

            <p>

                Cantidad:

                ${item.cantidad}

            </p>

            <p>

                Precio:

                $${item.precio}

            </p>

            <p>

                Costo:

                $${costo}

            </p>

            <button

                onclick="eliminarArticulo(${item.idArticulo})">

                Eliminar artículo

            </button>

        </div>

        <hr>

        `;

    });

    document
    .getElementById("total")
    .textContent=total.toFixed(2);

}

async function eliminarArticulo(idArticulo){

    if(!confirm("¿Eliminar artículo?")){

        return;

    }

    try{

        const respuesta=

        await API.eliminarArticulo(idArticulo);

        alert(respuesta.mensaje);

        cargarCarrito();

    }catch(e){

        console.error(e);

    }

}

async function eliminarCarrito(){

    if(!confirm("¿Eliminar carrito completo?")){

        return;

    }

    try{

        const respuesta=

        await API.eliminarCarrito();

        alert(respuesta.mensaje);

        cargarCarrito();

    }catch(e){

        console.error(e);

    }

}