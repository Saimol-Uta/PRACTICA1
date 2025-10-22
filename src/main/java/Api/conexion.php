<?php

class Conexion
{


    public function connect()
    {
        $servername = "localhost";
        $username = "root";
        $password = "";
        $dbname = "tienda";


        try {
            $connect = new PDO("mysql:host=$servername;dbname=$dbname", $username, $password);
        } catch (\Throwable $th) {
            die("fallo conexion");
        }

        return $connect;
    }
}
