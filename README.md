Autor: Manuel Sandoval Mendoza

Descripción: Aplicación Catálogo de películas de estudios Ghibli

- Arquitectura: MVVM
- UI Framework: XML Views con RecyclerViewer
- Pantalla principal dividida en 3 secciones: Mejor rankeadas, Recientes y Joyas Escondidas

Se implementó pull to refresh para la pantalla principal. 

Instrucciones de uso: 
Compilar con las debidas versiones de Kotlin, AGP y Gradle Wrapper, se requiere conexión a internet
para consultar la API seleccionada, se maneja debidamente los errores como dispositivo sin conexión
al darle click a alguna imagen de la película se abre la actividad de FilmDetailActivity 

Mejoras propuestas a futuro: 

- Funcionalidad de agregar lista de "por ver"
- Escribir una reseña propia y calificar la película
- Los puntos anteriores llevan a la creación de un perfil de usuario, personalizar la experiencia
- Agregar mas detalles sobre personajes, lugares y especies (información dada en la API)