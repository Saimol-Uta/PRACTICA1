<?php
include_once "conexion.php";

class CRUD
{

    public static function select()
    {
        $connect = new Conexion();
        $conectat = $connect->connect();
        //se crea la consulta
        $sqlSelect = "SELECT * FROM Cliente";
        //preparar la consulta
        //el prepare es para evitar inyecciones SQL porque
        //si se pone directamente en el execute puede ser peligroso 
        $result = $conectat->prepare($sqlSelect);
        // el execute ejecuta la consulta
        $result->execute();
        //fetchAll obtiene todos los registros
        // PDO::FETCH_ASSOC obtiene solo los nombres de las columnas
        // ejemplo: array("Cedula"=>"123456","Nombre"=>"Juan")
        $data = $result->fetchAll(PDO::FETCH_ASSOC);
  
        echo json_encode($data);
    }

    public static function  selectCed()
    {
        $connect = new Conexion();
        $conectat = $connect->connect();

        // Validar parámetro requerido
        if (!isset($_GET['Cedula'])) {
            http_response_code(400);
            echo json_encode(["error" => "Falta el parámetro 'Cedula'"]);
            return;
        }

        $cedula = $_GET['Cedula'];
        // Se crea la consulta para buscar por cédula
        $sqlSelect = "SELECT * FROM Cliente WHERE Cedula = :cedula";
        $result = $conectat->prepare($sqlSelect);
        $result->bindParam(':cedula', $cedula);
        $result->execute();
        $data = $result->fetchAll(PDO::FETCH_ASSOC);

        echo json_encode($data);
    }

    public static function insert()
    {
        $connect = new Conexion();
        $conectat = $connect->connect();

        // se obtienen los datos enviados por POST esto se puede
        // cambiar por los datos que se quieran enviar
        // en este caso se envían los datos del cliente
        if (!isset($_POST['Cedula']) || !isset($_POST['Nombre'])) {
            http_response_code(400);
            echo json_encode(["error" => "Faltan parámetros requeridos"]);
            return;
        }

        $cedula = $_POST['Cedula'];
        $nombre = $_POST['Nombre'];
        // se crea la consulta
        $sqlInsert = "INSERT INTO Cliente (Cedula, Nombre) VALUES (:cedula, :nombre)";
        $resultado = $conectat->prepare($sqlInsert);
        $resultado->bindParam(':cedula', $cedula);
        $resultado->bindParam(':nombre', $nombre);
        $resultado->execute();
        $data = "Insertado";
        echo json_encode($data);
    }

    public static function update()
    {
        $connect = new Conexion();
        $conectat = $connect->connect();

        // se obtienen los datos enviados por PUT
        // OBTENEMOS LA CEDULA POR LA URL
        // EL Get es para obtener los datos de la URL
        // ejemplo: api.php?Cedula=123456&Nombre=Juan
        if (!isset($_GET['Cedula']) || !isset($_GET['Nombre'])) {
            http_response_code(400);
            echo json_encode(["error" => "Faltan parámetros requeridos"]);
            return;
        }
        
        $cedula = $_GET['Cedula'];
        $nombre = $_GET['Nombre'];

        // se crea la consulta con WHERE para actualizar solo el registro específico
        $sqlUpdate = "UPDATE Cliente SET Nombre = :nombre WHERE Cedula = :cedula";
        $resultado = $conectat->prepare($sqlUpdate);
        $resultado->bindParam(':nombre', $nombre);
        $resultado->bindParam(':cedula', $cedula);
        $resultado->execute();
        $data = "Actualizado";
        echo json_encode($data);
    }

    public static function delete()
    {
        $connect = new Conexion();
        $conectat = $connect->connect();

        // se obtienen los datos enviados por DELETE
        // OBTENEMOS LA CEDULA POR LA URL
        // EL Get es para obtener los datos de la URL
        // ejemplo: api.php?Cedula=123456         
        if (!isset($_GET['Cedula'])) {
            http_response_code(400);
            echo json_encode(["error" => "Falta el parámetro 'Cedula'"]);
            return;
        }
        
        $cedula = $_GET['Cedula'];
        // se crea la consulta
        $sqlDelete = "DELETE FROM Cliente WHERE Cedula = :cedula";
        $resultado = $conectat->prepare($sqlDelete);
        $resultado->bindParam(':cedula', $cedula);
        $resultado->execute();
        $data = "Eliminado";
        echo json_encode($data);
    }
}
