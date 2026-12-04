#!/bin/bash
BASE=http://localhost:8080/api/usuarios
H="Content-Type: application/json"

probar() {
  nombre="$1"; esperado="$2"; shift 2
  respuesta=$(curl -s -w "\n%{http_code}" "$@")
  codigo=$(echo "$respuesta" | tail -1)
  cuerpo=$(echo "$respuesta" | sed '$d')
  if [ "$codigo" = "$esperado" ]; then estado="OK  "; else estado="FALLO"; fi
  echo "[$estado] $nombre -> esperado $esperado, recibido $codigo"
  echo "        $cuerpo"
}

echo "Pruebas API usuarios - $(date)"
echo "----------------------------------------"
probar "1. Crear usuario" 201 -X POST $BASE -H "$H" -d '{"nombre":"Ana","correo":"ana@mail.com"}'
probar "2. Correo repetido" 409 -X POST $BASE -H "$H" -d '{"nombre":"Ana","correo":"ana@mail.com"}'
probar "3. Datos invalidos" 400 -X POST $BASE -H "$H" -d '{"nombre":"","correo":"no-es-correo"}'
probar "4. Listar usuarios" 200 $BASE
probar "5. Consultar usuario 1" 200 $BASE/1
probar "6. Editar usuario 1" 200 -X PUT $BASE/1 -H "$H" -d '{"nombre":"Ana Maria","correo":"ana@mail.com"}'
probar "7. Usuario inexistente" 404 $BASE/99999
probar "8. Eliminar usuario 1" 204 -X DELETE $BASE/1
probar "9. Consultar eliminado" 404 $BASE/1
