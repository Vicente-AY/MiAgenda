# MiAgenda 2.1 De Views a Jetpack Compose

## Capturas de pantalla.
### Lista de contactos de Main Activity.
![Lista de contactos xml](capturas/MainActivity.png)
![Lista de contactos Compose](capturas/MainActivityCompose.png)

### Detalle contacto.
![Detalle contacto xml](capturas/ContactoDetalleActivity.png)
![Detalle contacto Compose](capturas/ContactoDetalleActivityCompose.png)

## Decisiones de diseño de esta practica.
* Uso de mutableStateOF para refrescar la cabecera sin necesidad de re-crear vistas o duplicar codigo 
onResume.
* He usado combinedClickable para seguir pudiendo acceder a la vista de detalles del contacto 
manteniendo la consistencia entre la anterior versión (xml) y esta (Jetpack Compose).
* Los datos de la vista detalles se envuelven en un elemento Card scroleable verticalmente por si se 
introduce una nota muy larga o por si, en el futuro se añadieran mas tipos de datos a los contactos.

