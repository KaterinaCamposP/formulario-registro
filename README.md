# Automatización de un formulario de registro con Selenium WebDriver

Objetivo: Automatizar la interacción con formularios web, manipulando distintos elementos HTML como input, textarea, checkbox, radio, select y multiselect.


Página base: https://demoqa.com/automation-practice-form

Se automatiza el siguiente flujo de relleno de formulario:
Campo Acción esperada
First Name Escribir “Laura”
Last Name Escribir “Rodríguez”
Email Escribir “laura@test.com”
Gender Seleccionar “Female”
Mobile Number Ingresar “987654321”
Hobbies Seleccionar “Reading” y “Music”
Current Address Ingresar dirección ficticia
State y City Seleccionar “NCR” y “Delhi”

Se validan  al menos tres campos tras su ingreso.

Se ejecuta la prueba con Maven.

Tecnologias Aplicadas:
Java 17
JUnit 5
Selenium WebDriver
Web Driver Manager