window.onload =function() {
    listarBajas();
}

let listarBajas = async () => {
    const peticion = await fetch("http://localhost:8082/bajas", {
        method: 'GET',
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json'
        }
    });
    if (peticion.ok) {
        const bajas = await peticion.json();
        let contenidoTabla="";
        const hoy = new Date();
    for (let baja of bajas) {
         let id_baja=baja.id_baja;
            let inicio = new Date(baja.fecha_inicio);
            let fin = new Date(baja.fecha_fin);

            
            let clase = (hoy >= inicio && hoy <= fin) ? "fila-verde" : "";
        let contenidoFila = `<tr class="${clase}">
            <td>${baja.id_baja}</td>
            <td>${baja.trabajador.nombre}</td>
            <td>${baja.trabajador.apellido1}</td>
            <td>${baja.trabajador.apellido2}</td>
            <td>${baja.fecha_inicio}</td>
            <td>${baja.fecha_fin}</td>
            <td>${baja.motivo}</td>
            <td>
           
            <i onClick="editarBaja(${id_baja})" class="material-icons button edit">edit</i>
            <i onClick="borrarBaja(${id_baja})" class="material-icons button delete">delete</i>
            </td>
        </tr>`;

        contenidoTabla += contenidoFila;
    }
    document.querySelector("#table tbody").outerHTML = contenidoTabla;
    
    } else {
        const errorText = await peticion.text();
        alert("Error al cargar las bajas:\n" + errorText);
    }
    

    
}

let borrarBaja = async (id_baja) => {
        const peticion = await fetch(`http://localhost:8082/`+id_baja, {
            method: 'DELETE',
            headers: {
                'Accept': 'application/json',
                'Content-Type': 'application/json'
            }
        });

        if (peticion.ok) {
            alert("Baja eliminada correctamente");
            listarBajas();

        } else {
            const errorText = await peticion.text();
        alert("Error al eliminar la baja:\n" + errorText);
        }
    }
   

        
let editarBaja = async (id_baja) => {
    mostrarFormulario();
    const peticion = await fetch(`http://localhost:8082/baja/${id_baja}`, {
        method: 'GET',
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json'
        }
    });

    const baja = await peticion.json();
    
    document.getElementById("nombre").value = baja.trabajador.nombre;
    document.getElementById("apellido1").value = baja.trabajador.apellido1;
    document.getElementById("apellido2").value = baja.trabajador.apellido2;
    document.getElementById("inicio").value = baja.fecha_inicio;
    document.getElementById("final").value = baja.fecha_fin;
    document.getElementById("motivo").value = baja.motivo;
    window.id_baja = baja.id_baja;
    
    document.getElementById("nombre").readOnly = true;
    document.getElementById("apellido1").readOnly = true;
    document.getElementById("apellido2").readOnly = true;
}
document.getElementById("btnModificar").addEventListener("click", evento => {
    aplicarActualizacion(window.id_baja)}
);
let aplicarActualizacion = async (id_baja) => {
    let baja = {};

        baja.id_baja = id_baja
        baja.trabajador={}
        baja.trabajador.nombre = document.getElementById("nombre").value
        baja.trabajador.apellido1 = document.getElementById("apellido1").value
        baja.trabajador.apellido2 = document.getElementById("apellido2").value
        baja.fecha_inicio = document.getElementById("inicio").value
        baja.fecha_fin = document.getElementById("final").value
        baja.motivo = document.getElementById("motivo").value
    
if (new Date(baja.fecha_fin) <= new Date(baja.fecha_inicio)) {
        alert("La fecha final debe ser posterior a la fecha de inicio.");
        return;
    }
    


    const peticion = await fetch("http://localhost:8082/baja",
{
  method: 'PUT',
  headers:{
    'Accept': 'application/json',
    'Content-Type': 'application/json'

  },
body: JSON.stringify(baja)
});
const respuesta = await peticion.text();

    if (peticion.ok) {
        alert("Baja actualizada correctamente");
        listarBajas();
        document.getElementById("formulario").style.visibility = "hidden";
    } else {
        const errorText = await peticion.text();
        alert("Error al actualizar la baja:\n" + errorText);
    }

}
function mostrarFormulario() {
    document.getElementById("formulario").style.visibility = "visible";
}