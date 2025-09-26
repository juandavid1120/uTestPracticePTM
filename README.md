# 📝 Proyecto Automatización - Serenity BDD con Screenplay  

Este proyecto implementa pruebas automatizadas usando **Serenity BDD** con el patrón **Screenplay**, desarrollado en **Java 17** y gestionado con **Gradle**.  

## 📂 Estructura del Proyecto  
```bash
uTestPracticePTM/
│── src/
│   ├── main/java/co/com/comercialcard/   # Clases de negocio (Tasks, Questions, UI, Exceptions, Utils)
│   └── test/java/co/com/comercialcard/       # Step Definitions y Runners
│── build.gradle                          # Configuración de Gradle
│── settings.gradle                       # Configuración del proyecto
│── gradlew / gradlew.bat                 # Wrapper de Gradle
│── .gitignore                            # Archivos y carpetas ignoradas
│── README.md                             # Este archivo
```

## ⚙️ Tecnologías Usadas  
- ☕ **Java 17**  
- 🎭 **Serenity BDD** + **Cucumber**  
- 🧪 **JUnit**  
- 🛠️ **Gradle**  
- 🌐 **Selenium WebDriver**  
- 🖥️ **Google Chrome 120.0.6099.71** (versión usada para ejecutar las pruebas)  

## ▶️ Ejecución de Pruebas  
Desde la raíz del proyecto, ejecutar:  
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/TU_USUARIO/uTestPracticePTM.git
   cd uTestPracticePTM
   ```
2. Verificar que tienes instalado **Java 17** y que `JAVA_HOME` está configurado:
   ```bash
   java -version
   ```
3. Ejecutar las pruebas con:
    ```bash
   ./gradlew clean test aggregate
   ```

## 📊 Reportes Serenity  
Una vez ejecutadas las pruebas, el reporte se genera en:  

```
target/site/serenity/index.html
```

Abrir en el navegador para visualizar resultados detallados.  

## 📖 Casos de Prueba Automatizados  
- Navegar al formulario de práctica  
- Completar formulario **About Yourself**  
- Completar formulario **Address**  
- Completar formulario **Devices**  
- Completar el último paso y validar mensaje de confirmación  

## 📝 Notas importantes

- El proyecto incluye un `.gitignore` que evita subir archivos innecesarios (ejecutables, reports, etc.).
- El proyecto está configurado y probado con **Google Chrome 120.0.6099.71** y el driver correspondiente (**ChromeDriver** compatible con esa versión).
- Si necesitas correr el proyecto en otro sistema operativo, asegúrate de tener el **driver del navegador** correspondiente (ChromeDriver, GeckoDriver, etc.) y ubicarlo en `src/test/resources/webdriver/`.

## 👨‍💻 Autor  
**Juan David Flórez González**  
- 🎓 Estudiante de Ingeniería de Sistemas  
- 💼 Experiencia en desarrollo y automatización de pruebas  
- 🚀 Enfoque en Serenity BDD + Screenplay  
