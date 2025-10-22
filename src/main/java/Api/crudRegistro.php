<?php
include_once "conexion.php";

class CrudRegistro
{

    public static function select()
    {
        $connect = new Conexion();
        $conectat = $connect->connect();
        // Devuelve todos los registros de la tabla Registro junto con el nombre del cliente (LEFT JOIN)
        $sql = "SELECT r.ID, r.nombreProducto, r.Cedula, c.Nombre AS NombreCliente
                FROM Registro r
                LEFT JOIN Cliente c ON r.Cedula = c.Cedula";
        $stmt = $conectat->prepare($sql);
        $stmt->execute();
        $data = $stmt->fetchAll(PDO::FETCH_ASSOC);

        echo json_encode($data);
    }

    public static function  selectCed()
    {
        $connect = new Conexion();
        $conectat = $connect->connect();
        // Obtener registros por cédula de cliente (todos los registros asociados)
        if (!isset($_GET['cedula'])) {
            http_response_code(400);
            echo json_encode(["error" => "Falta el parámetro 'cedula'"]);
            return;
        }

        $cedula = $_GET['cedula'];
        $sql = "SELECT r.ID, r.nombreProducto, r.Cedula, c.Nombre AS NombreCliente
                FROM Registro r
                LEFT JOIN Cliente c ON r.Cedula = c.Cedula
                WHERE r.Cedula = :cedula";
        $stmt = $conectat->prepare($sql);
        $stmt->bindParam(':cedula', $cedula);
        $stmt->execute();
        $data = $stmt->fetchAll(PDO::FETCH_ASSOC);

        echo json_encode($data);
    }

    public static function insert()
    {
        $connect = new Conexion();
        $conectat = $connect->connect();
        // Insertar un nuevo registro en la tabla Registro
        // Se aceptan datos por POST: nombreProducto, cedula (opcional)
        $nombreProducto = isset($_POST['nombreProducto']) ? trim($_POST['nombreProducto']) : null;
        $cedula = isset($_POST['cedula']) && $_POST['cedula'] !== '' ? $_POST['cedula'] : null;

        if (!$nombreProducto) {
            http_response_code(400);
            echo json_encode(["error" => "Falta el campo 'nombreProducto'"]);
            return;
        }

        $sql = "INSERT INTO Registro (nombreProducto, Cedula) VALUES (:nombreProducto, :cedula)";
        $stmt = $conectat->prepare($sql);
        $stmt->bindParam(':nombreProducto', $nombreProducto);
        $stmt->bindParam(':cedula', $cedula);
        $stmt->execute();

        // Devolver el ID insertado
        $insertedId = $conectat->lastInsertId();
        echo json_encode(["message" => "Insertado", "id" => $insertedId]);
    }

    public static function update()
    {
        $connect = new Conexion();
        $conectat = $connect->connect();

        // Actualizar un registro de Registro por ID
        // Se espera ID por GET y datos por POST (o _PUT emulado)
        if (!isset($_GET['id'])) {
            http_response_code(400);
            echo json_encode(["error" => "Falta el parámetro 'id'"]);
            return;
        }

        $id = (int)$_GET['id'];
        // permitir campos opcionales
        $nombreProducto = isset($_POST['nombreProducto']) ? trim($_POST['nombreProducto']) : null;
        $cedula = isset($_POST['cedula']) && $_POST['cedula'] !== '' ? $_POST['cedula'] : null;

        // construir dinámicamente la consulta según los campos proporcionados
        $fields = [];
        $params = [];
        if ($nombreProducto !== null) {
            $fields[] = "nombreProducto = :nombreProducto";
            $params[':nombreProducto'] = $nombreProducto;
        }
        if ($cedula !== null) {
            $fields[] = "Cedula = :cedula";
            $params[':cedula'] = $cedula;
        }

        if (empty($fields)) {
            http_response_code(400);
            echo json_encode(["error" => "No hay campos para actualizar"]);
            return;
        }

        $sql = "UPDATE Registro SET " . implode(', ', $fields) . " WHERE ID = :id";
        $stmt = $conectat->prepare($sql);
        foreach ($params as $k => $v) {
            $stmt->bindValue($k, $v);
        }
        $stmt->bindValue(':id', $id, PDO::PARAM_INT);
        $stmt->execute();

        echo json_encode(["message" => "Actualizado"]);
    }

    public static function delete()
    {
        $connect = new Conexion();
        $conectat = $connect->connect();

        // se obtienen los datos enviados por DELETE
        // OBTENEMOS LA cEDULA POR LA URL
        // EL Get es para obtener los datos de la URL
        // ejemplo: api.php?cedula=123456         
        // Eliminar un registro de Registro por ID
        if (!isset($_GET['id'])) {
            http_response_code(400);
            echo json_encode(["error" => "Falta el parámetro 'id'"]);
            return;
        }

        $id = (int)$_GET['id'];
        $sql = "DELETE FROM Registro WHERE ID = :id";
        $stmt = $conectat->prepare($sql);
        $stmt->bindValue(':id', $id, PDO::PARAM_INT);
        $stmt->execute();

        echo json_encode(["message" => "Eliminado"]);
    }
}
