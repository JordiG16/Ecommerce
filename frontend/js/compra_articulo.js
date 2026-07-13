document
.getElementById("btnBuscar")
.addEventListener(
    "click",
    buscar
);

document
.getElementById("btnCarrito")
.addEventListener(
    "click",
    ()=>{

        window.location=
        "carrito_compra.html";

    }
);

document
.getElementById("btnMenu")
.addEventListener(
    "click",
    ()=>{

        window.location=
        "menu_principal.html";

    }
);

async function buscar(){

    const palabra=
    document
    .getElementById("palabra")
    .value;

    try{

        const articulos=
        await API.consultaArticulos(
            palabra
        );

        mostrarArticulos(
            articulos
        );

    }catch(e){

        console.error(e);

        alert(
            "Error al consultar artículos."
        );

    }

}

function mostrarArticulos(lista){

    const div=
    document.getElementById("resultado");

    div.innerHTML="";

    if(lista.length===0){

        div.innerHTML=
        "<h3>No se encontraron artículos.</h3>";

        return;

    }

    lista.forEach(articulo=>{

        let imagen="";

        if(articulo.foto){

            imagen=
            `<img
                src="data:image/jpeg;base64,${articulo.foto}"
                width="120">`;

        }

        div.innerHTML+=`

        <div class="card">

            ${imagen}

            <h3>

                ${articulo.nombre}

            </h3>

            <p>

                ${articulo.descripcion}

            </p>

            <h4>

                $${articulo.precio}

            </h4>

            Cantidad

            <input

                type="number"

                value="1"

                min="1"

                id="cantidad_${articulo.idArticulo}"

            >

            <button

                onclick="comprar(${articulo.idArticulo})">

                Comprar

            </button>

        </div>

        <hr>

        `;

    });

}

async function comprar(idArticulo){

    const cantidad=

    parseInt(

        document.getElementById(

            "cantidad_"+idArticulo

        ).value

    );

    try{

        const respuesta=

        await API.compraArticulo(

            idArticulo,

            cantidad

        );

        alert(

            respuesta.mensaje

        );

    }catch(e){

        console.error(e);

    }

}