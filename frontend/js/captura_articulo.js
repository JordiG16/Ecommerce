document
.getElementById("btnGuardar")
.addEventListener(
"click",
guardarArticulo
);

document
.getElementById("btnMenu")
.addEventListener(
"click",
()=>{

window.location="menu_principal.html";

}
);

async function guardarArticulo(){

const nombre=
document.getElementById("nombre").value.trim();

const descripcion=
document.getElementById("descripcion").value.trim();

const precio=
parseFloat(
document.getElementById("precio").value
);

const cantidad=
parseInt(
document.getElementById("cantidad").value
);

const archivo=
document.getElementById("foto").files[0];

const mensaje=
document.getElementById("mensaje");

mensaje.textContent="";

if(
!nombre||
!descripcion||
isNaN(precio)||
isNaN(cantidad)||
!archivo){

mensaje.textContent=
"Capture todos los campos.";

return;

}

const reader=
new FileReader();

reader.onload=async function(){

const foto=
reader.result.split(",")[1];

try{

const respuesta=
await API.altaArticulo({

nombre,

descripcion,

precio,

cantidad,

foto

});

mensaje.textContent=
respuesta.mensaje;

}catch(e){

console.error(e);

mensaje.textContent=
"Error al conectar.";

}

};

reader.readAsDataURL(archivo);

}