<?php

include_once "crudRegistro.php";

$opc = $_SERVER["REQUEST_METHOD"];

switch ($opc) {
    case 'GET':
        if (isset($_GET['cedula'])) {
            CrudRegistro::selectCed();
        } else {
            CrudRegistro::select();
        }
        break;
    case 'POST':
        CrudRegistro::insert();
        break;
    case 'PUT':
        CrudRegistro::update();
        break;
    case 'DELETE':
        CrudRegistro::delete();
        break;

    default:
        http_response_code(405);
        echo json_encode(["error" => "Método no permitido"]);
        break;
}
