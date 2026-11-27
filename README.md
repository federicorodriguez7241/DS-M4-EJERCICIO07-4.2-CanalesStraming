Diseño de Software - Módulo 4
Ejercitación 4.E.2 - Patrón Observer
Ejercicio 7: Sistema de Suscripción a Canales de Video Streaming
Contexto del problema:
Una plataforma de contenidos multimedia permite a los usuarios suscribirse a canales de creadores independientes. Cuando un creador sube un nuevo video, solo los usuarios que forman parte de la lista de seguidores de ese canal específico deben recibir una alerta emergente.

Objetivo de aprendizaje:
Implementar un Observer que gestione suscripciones filtradas y selectivas bajo un entorno de múltiples canales independientes.

Requisitos funcionales:

Permitir que los usuarios se suscriban o cancelen su suscripción a canales de video particulares.

Publicar un nuevo contenido especificando el identificador del canal y asegurar que solo los usuarios registrados en dicho canal reciban la alerta.

Restricciones técnicas:

El sistema de canales debe actuar como un gestor de eventos indexados por identificador de emisor.

Los clientes observadores deben implementar una interfaz unificada que reciba los metadatos del video publicado.

Lógica y Funcionamiento del Programa:
Para resolver este ejercicio apliqué el patrón Observer indexado por identificador de canal, permitiendo administrar múltiples comunidades de seguidores independientes y enviar alertas únicamente a los usuarios suscritos a cada creador.

Clase Video: Encapsula los metadatos del contenido subido (idCanal, nombreCreador, titulo y duracionMinutos) para entregarlos de forma estructurada en cada notificación.

Interfaz Observador: Define el contrato unificado actualizar(Video video) mediante el cual cualquier receptor recibe los datos del nuevo video publicado.

Interfaz ServicioCanales: Establece los métodos suscribir(), desuscribir() y notificar() filtrados por el identificador único de cada canal.

Clase PlataformaStreaming: Implementa ServicioCanales y gestiona las suscripciones mediante un Map<String, List<Observador>> indexado por el identificador del canal. Al invocar publicarVideo(), localiza directamente la lista de seguidores de ese canal y notifica a cada oyente recorriendo una copia segura.

Clases UsuarioEspectador y NotificadorAppMovil: Son los observadores concretos. Ambos implementan Observador y reaccionan mostrando alertas emergentes o notificaciones push con los metadatos recibidos del video.

Clase Main: En la prueba suscribí distintos usuarios a dos canales (CH-JAVA y CH-GAMING), publiqué videos verificando el filtrado selectivo por emisor y luego desuscribí a una usuaria antes de subir un nuevo video para confirmar que deja de recibir alertas de ese canal.
***
# Ejecucion por consola
![Ejercicio7.png](Ejercicio7.png)