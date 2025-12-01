let boton =document.getElementById("btnRegistrar");
boton.addEventListener("click", evento=>{
    evento.preventDefault(); // Evita recarga del formulario
    registrarBaja();
});

let registrarBaja = async ()=>{
let respuesta ={};
respuesta.trabajador = {};
respuesta.trabajador.nombre=document.getElementById("nombre").value;
respuesta.trabajador.apellido1=document.getElementById("apellido1").value;
respuesta.trabajador.apellido2=document.getElementById("apellido2").value;
respuesta.fecha_inicio=document.getElementById("inicio").value;
respuesta.fecha_fin=document.getElementById("final").value;
respuesta.motivo=document.getElementById("motivo").value;

 // Control de campos obligatorios (excepto apellido2)
    if (
        !respuesta.trabajador.nombre ||
        !respuesta.trabajador.apellido1 ||
        !respuesta.fecha_inicio ||
        !respuesta.fecha_fin ||
        !respuesta.motivo
    ) {
        alert("Por favor, rellena todos los campos obligatorios.");
        return;
    }

    // Control de fechas
    if (new Date(respuesta.fecha_fin) <= new Date(respuesta.fecha_inicio)) {
        alert("La fecha final debe ser posterior a la fecha de inicio.");
        return;
    }  

const peticion = await fetch("http://localhost:8082/baja",
{
  method: 'POST',
  headers:{
    'Accept': 'application/json',
    'Content-Type': 'application/json'
  },
  body: JSON.stringify(respuesta)
});
console.log("Respuesta del servidor: " + JSON.stringify(respuesta));

if (peticion.ok) {
    alert("Baja introducida correctamente");
} else {
    const errorText = await peticion.text();
    alert("Error al introducir la baja:\n" + errorText);
    console.log("Error al introducir la baja: "+errorText);
    return; 
}}