const API = {

    usuarios: "http://localhost:8080",

    articulos: "http://localhost:8081",

    compras: "http://localhost:8082",

    /*
    ============================================
                SHA-256
    ============================================
    */

    async sha256(texto){

        const encoder = new TextEncoder();

        const data = encoder.encode(texto);

        const hash = await crypto.subtle.digest(
            "SHA-256",
            data
        );

        return Array
            .from(new Uint8Array(hash))
            .map(b => b.toString(16).padStart(2,"0"))
            .join("");

    },

    /*
    ============================================
                SESION
    ============================================
    */

    guardarSesion(idUsuario,token){

        localStorage.setItem(
            "idUsuario",
            idUsuario
        );

        localStorage.setItem(
            "token",
            token
        );

    },

    obtenerSesion(){

        return{

            idUsuario:
                localStorage.getItem("idUsuario"),

            token:
                localStorage.getItem("token")

        };

    },

    cerrarSesion(){

        localStorage.removeItem("idUsuario");

        localStorage.removeItem("token");

    },

    /*
    ============================================
            PROCESAR RESPUESTA
    ============================================
    */

    async procesarRespuesta(response){

        console.group("HTTP");

        console.log(
            "Status:",
            response.status,
            response.statusText
        );

        const json =
            await response.json();

        console.log(
            "Respuesta:",
            json
        );

        console.groupEnd();

        return json;

    },

    /*
    ============================================
                LOGIN
    ============================================
    */

    async login(email,password){

        const hash =
            await this.sha256(password);

        const response =
            await fetch(

                this.usuarios +
                "/usuarios/login",

                {

                    method:"POST",

                    headers:{

                        "Content-Type":"application/json"

                    },

                    body:JSON.stringify({

                        email,

                        password:hash

                    })

                }

            );

        return this.procesarRespuesta(
            response
        );

    },

    /*
    ============================================
            ALTA USUARIO
    ============================================
    */

    async altaUsuario(datos){

        datos.password =
            await this.sha256(
                datos.password
            );

        const response =
            await fetch(

                this.usuarios +
                "/usuarios/alta_usuario",

                {

                    method:"POST",

                    headers:{

                        "Content-Type":"application/json"

                    },

                    body:JSON.stringify(
                        datos
                    )

                }

            );

        return this.procesarRespuesta(
            response
        );

    },

    /*
    ============================================
            ALTA ARTICULO
    ============================================
    */

    async altaArticulo(datos){

        const sesion =
            this.obtenerSesion();

        datos.idUsuario =
            sesion.idUsuario;

        datos.token =
            sesion.token;

        const response =
            await fetch(

                this.articulos +
                "/articulos/alta_articulo",

                {

                    method:"POST",

                    headers:{

                        "Content-Type":"application/json"

                    },

                    body:JSON.stringify(
                        datos
                    )

                }

            );

        return this.procesarRespuesta(
            response
        );

    },
        /*
    ============================================
        CONSULTA ARTICULOS
    ============================================
    */

    async consultaArticulos(palabra){

        const sesion =
            this.obtenerSesion();

        const response =
            await fetch(

                this.articulos
                + "/articulos/consulta_articulos"

                + "?palabra="
                + encodeURIComponent(palabra)

                + "&idUsuario="
                + sesion.idUsuario

                + "&token="
                + sesion.token

            );

        return this.procesarRespuesta(
            response
        );

    },

    /*
    ============================================
            COMPRA ARTICULO
    ============================================
    */

    async compraArticulo(
        idArticulo,
        cantidad
    ){

        const sesion =
            this.obtenerSesion();

        const response =
            await fetch(

                this.compras
                + "/compras/compra_articulo",

                {

                    method:"PUT",

                    headers:{

                        "Content-Type":"application/json"

                    },

                    body:JSON.stringify({

                        idArticulo,

                        cantidad,

                        idUsuario:
                            sesion.idUsuario,

                        token:
                            sesion.token

                    })

                }

            );

        return this.procesarRespuesta(
            response
        );

    },

    /*
    ============================================
            CONSULTA CARRITO
    ============================================
    */

    async consultaCarrito(){

        const sesion =
            this.obtenerSesion();

        const response =
            await fetch(

                this.compras
                + "/compras/consulta_carrito"

                + "?idUsuario="
                + sesion.idUsuario

                + "&token="
                + sesion.token

            );

        return this.procesarRespuesta(
            response
        );

    },

    /*
    ============================================
        ELIMINAR ARTICULO
    ============================================
    */

    async eliminarArticulo(
        idArticulo
    ){

        const sesion =
            this.obtenerSesion();

        const response =
            await fetch(

                this.compras
                + "/compras/elimina_articulo_carrito_compra",

                {

                    method:"DELETE",

                    headers:{

                        "Content-Type":"application/json"

                    },

                    body:JSON.stringify({

                        idUsuario:
                            sesion.idUsuario,

                        idArticulo,

                        token:
                            sesion.token

                    })

                }

            );

        return this.procesarRespuesta(
            response
        );

    },

    /*
    ============================================
        ELIMINAR CARRITO
    ============================================
    */

    async eliminarCarrito(){

        const sesion =
            this.obtenerSesion();

        const response =
            await fetch(

                this.compras
                + "/compras/elimina_carrito_compra",

                {

                    method:"DELETE",

                    headers:{

                        "Content-Type":"application/json"

                    },

                    body:JSON.stringify({

                        idUsuario:
                            sesion.idUsuario,

                        token:
                            sesion.token

                    })

                }

            );

        return this.procesarRespuesta(
            response
        );

    }

};