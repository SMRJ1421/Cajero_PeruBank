🏦 Nuevo Peru Bank - ATM System
Este es un sistema de Cajero Automático (ATM) desarrollado en Java con una interfaz gráfica en Swing y persistencia de datos en Oracle SQL. El proyecto simula las operaciones bancarias principales, permitiendo una gestión segura y en tiempo real de los saldos de los usuarios.

🚀 Características Principales
Interfaz Intuitiva: Diseño con paneles dinámicos manejados por CardLayout.

Seguridad: Validación de acceso mediante DNI y clave personal (PIN).

Transacciones Reales: Actualización inmediata de saldos en la base de datos Oracle tras depósitos o retiros.

Lógica de Efectivo: Algoritmo inteligente para la distribución de billetes de S/ 100, S/ 50 y S/ 20.

Diseño Institucional: Personalizado con colores y logos representativos de SENATI.

🛠️ Tecnologías Utilizadas
Lenguaje: Java 17+

IDE: Apache NetBeans 29

Base de Datos: Oracle Database Express Edition (XE)

Librerías: JDBC para la conexión de base de datos.

📊 Estructura de la Base de Datos
El sistema utiliza un modelo relacional sencillo pero robusto:

persona: Almacena datos del cliente (DNI, Nombres, Saldo, Password).

billete: Controla el stock de efectivo disponible en el cajero.

💻 Instalación y Uso
Clona este repositorio:

Bash
git clone https://github.com/SMRJ1421/Cajero_PeruBank.git
Ejecuta el script situado en /database/script_db.sql en tu instancia de Oracle.

Configura las credenciales de conexión en la clase ConexionDB.java.

Limpia y construye el proyecto en NetBeans (Maven).

¡Inicia la aplicación desde frmCajero.java!

Desarrollado por: Rafael Jeyson Seguil Martinez

Fecha: Marzo 2026