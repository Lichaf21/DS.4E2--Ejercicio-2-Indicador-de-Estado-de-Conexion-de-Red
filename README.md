# DS.4E2--Ejercicio-2-Indicador-de-Estado-de-Conexi-n-de-Red

## Explicacion y Razonamiento de la Solucion

Para resolver este ejercicio del monitor de red, aplique el patron Observer para permitir que el estado central de la conexion notifique de manera automatica y pasiva a las representaciones visuales (icono de la barra de herramientas y texto de la barra de estado) cada vez que ocurre una variacion.

El razonamiento de la solucion fue el siguiente:

* La interfaz (ObservadorRed): Define el contrato comun mediante el metodo actualizarEstadoRed. De este modo, los componentes visuales reaccionan a las notificaciones recibidas sin necesidad de hacer consultas de sondeo continuo (polling).
* La interfaz (SujetoRed): Declara las operaciones para registrar, desvincular y notificar a los observadores.
* El Sujeto Concreto (MonitorRed): Encapsula la lista interna de suscriptores y el estado actual de la conexion. Cuando se invoca el metodo cambiarEstado, actualiza su atributo interno y notifica inmediatamente a todas las vistas registradas.
* Los Observadores Concretos (IconoBarraHerramientas y TextoBarraEstado): Implementan la interfaz ObservadorRed. El icono ajusta su representacion de color (verde, amarillo o rojo) y el texto cambia la leyenda de estado mostrada al usuario.

Con esta estructura se logra desacoplar totalmente la supervision de la red de las interfaces de usuario, permitiendo agregar nuevos indicadores visuales sin modificar el monitor central.

<img width="851" height="572" alt="image" src="https://github.com/user-attachments/assets/11fd3ea0-3714-4732-8c42-52a08a33ed0d" />

