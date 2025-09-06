# eCommerce OOP — Semana 4 (Polimorfismo, Sobrecarga y Sobrescritura)

## 1. Descripción
Mini-plataforma en **Java (JDK 24)** para demostrar:
- **Polimorfismo** (subtipos `ProductoFisico` y `ProductoDigital` tratados como `Producto`).
- **Sobrecarga** (`Carrito.agregarProducto(...)` con 3 firmas).
- **Sobrescritura** (`mostrarDetalle()` redefinido en subclases).

## 2. Ejecutar
```bash
java -version     # debe ser 24
mvn -q clean package
mvn -q exec:java -Dexec.mainClass=app.App
```

## 3. Estructura
```
src/main/java/
  app/App.java
  dominio/producto/Producto.java
  dominio/producto/ProductoFisico.java
  dominio/producto/ProductoDigital.java
  dominio/carrito/Carrito.java
  infra/RepositorioProductos.java
```

## 4. Evidencias
Sube capturas de: estructura del proyecto, terminal de ejecución y clases clave a `/docs/`.
