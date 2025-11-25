
import dao.PedidoDAO;
import dao.ProductoDAO;
import database.DatabaseConnection;
import decorator.ExtraShotDecorator;
import decorator.LecheDecorator;
import decorator.ToppingDecorator;
import factory.PedidoFactory;
import factory.ProductoFactory;
import model.*;
import observer.SistemaNotificacion;
import singleton.GestorInventario;
import strategy.*;



public class Main {

    public static void main(String[] args) {

        System.out.println("🎯 === SISTEMA DE GESTIÓN 'LA COSECHA' ===\n");

        try {
            // 1. Inicializar conexión a BD
            DatabaseConnection dbConnection = DatabaseConnection.getInstancia();

            // 2. Demostración Singleton - Gestor de Inventario
            System.out.println("1. 📦 GESTIÓN DE INVENTARIO (Singleton)");
            GestorInventario inventario = GestorInventario.getInstancia();
            inventario.mostrarInventario();

            // 3. Demostración DAO - Obtener productos desde BD
            System.out.println("\n2. 📋 PRODUCTOS DISPONIBLES (DAO)");
            ProductoDAO productoDAO = new ProductoDAO();
            productoDAO.obtenerTodosLosProductos().forEach(p ->
                    System.out.println("   • " + p.getNombre() + " - S/ " + p.getPrecioBase() + " - " + p.getDescripcionBase()));

            // 4. Crear pedidos con Factory Method
            System.out.println("\n3. 🏪 CREACIÓN DE PEDIDOS (Factory Method)");
            Pedido pedidoLocal = PedidoFactory.crearPedidoLocal("LOC-001", "Juan Pérez", "Mesa 5");
            Pedido pedidoOnline = PedidoFactory.crearPedidoOnline("ONL-001", "María García", "Av. Principal 123");

            System.out.println("   ✅ Pedido local creado: " + pedidoLocal);
            System.out.println("   ✅ Pedido online creado: " + pedidoOnline);

            // 5. Configurar Observer para notificaciones
            System.out.println("\n4. 🔔 SISTEMA DE NOTIFICACIONES (Observer)");
            SistemaNotificacion notifCliente = new SistemaNotificacion("Cliente");
            SistemaNotificacion notifCocina = new SistemaNotificacion("Cocina");
            SistemaNotificacion notifBarista = new SistemaNotificacion("Barista");

            pedidoLocal.agregarObservador(notifCliente);
            pedidoLocal.agregarObservador(notifCocina);
            pedidoLocal.agregarObservador(notifBarista);

            // 6. Crear y personalizar productos con Decorator - CORREGIDO
            System.out.println("\n5. ☕ PERSONALIZACIÓN DE PRODUCTOS (Decorator)");

            // Crear bebida base
            Bebida espresso = ProductoFactory.crearBebida("espresso", "Italiano", 8.50);
            System.out.println("   • Producto base: " + espresso.getDescripcion() + " - S/ " + espresso.getPrecio());

            // Aplicar decoradores - USANDO CASTING
            Producto espressoPersonalizado = new LecheDecorator(espresso, "almendra", 2.50);
            espressoPersonalizado = new ExtraShotDecorator(espressoPersonalizado, 3.00);
            espressoPersonalizado = new ToppingDecorator(espressoPersonalizado, "chantilly", 1.50);

            System.out.println("   • Producto personalizado: " + espressoPersonalizado.getDescripcion() + " - S/ " + espressoPersonalizado.getPrecio());

            // Crear alimento - CORREGIDO
            Alimento sandwich = ProductoFactory.crearAlimento("sandwich", "Club", 12.00);
            Producto sandwichPersonalizado = new ToppingDecorator(sandwich, "aguacate", 3.00);
            System.out.println("   • Alimento personalizado: " + sandwichPersonalizado.getDescripcion() + " - S/ " + sandwichPersonalizado.getPrecio());

            // 7. Agregar productos al pedido
            pedidoLocal.agregarProducto(espressoPersonalizado);
            pedidoLocal.agregarProducto(sandwichPersonalizado);

            // 8. Demostración Strategy - Diferentes estrategias de precio
            System.out.println("\n6. 💰 ESTRATEGIAS DE PRECIO (Strategy)");

            System.out.println("   Subtotal: S/ " + pedidoLocal.calcularSubtotal());

            // Estrategia regular
            pedidoLocal.setEstrategiaPrecio(new EstrategiaRegular());
            System.out.println("   • " + pedidoLocal.getEstrategiaPrecio() + ": S/ " + pedidoLocal.calcularPrecioFinal());

            // Estrategia membresía
            pedidoLocal.setEstrategiaPrecio(new EstrategiaDescuentoMembresia());
            System.out.println("   • " + pedidoLocal.getEstrategiaPrecio() + ": S/ " + pedidoLocal.calcularPrecioFinal());

            // Estrategia happy hour
            pedidoLocal.setEstrategiaPrecio(new EstrategiaHappyHour());
            System.out.println("   • " + pedidoLocal.getEstrategiaPrecio() + ": S/ " + pedidoLocal.calcularPrecioFinal());

            // Estrategia volumen
            pedidoLocal.setEstrategiaPrecio(new EstrategiaDescuentoVolumen());
            System.out.println("   • " + pedidoLocal.getEstrategiaPrecio() + ": S/ " + pedidoLocal.calcularPrecioFinal());

            // 9. Cambiar estados del pedido (se guarda en BD automáticamente)
            System.out.println("\n7. 📊 SEGUIMIENTO DE PEDIDO");
            pedidoLocal.cambiarEstado("CONFIRMADO");
            Thread.sleep(1000);
            pedidoLocal.cambiarEstado("EN PREPARACIÓN");
            Thread.sleep(1000);

            // 10. Guardar pedido en BD
            System.out.println("\n8. 💾 PERSISTENCIA EN BASE DE DATOS");
            PedidoDAO pedidoDAO = new PedidoDAO();
            boolean guardado = pedidoDAO.guardarPedido(pedidoLocal);
            System.out.println("   ✅ Pedido guardado en BD: " + (guardado ? "ÉXITO" : "FALLÓ"));

            // 11. Actualizar inventario en BD
            System.out.println("\n9. 📦 ACTUALIZACIÓN DE INVENTARIO");
            inventario.actualizarInventario("cafe", 2);
            inventario.actualizarInventario("leche", 1);
            inventario.actualizarInventario("pan", 1);
            inventario.mostrarInventario();

            // 12. Consultar pedidos desde BD
            System.out.println("\n10. 📋 CONSULTA DE PEDIDOS DESDE BD");
            System.out.println("   Pedidos EN PREPARACIÓN:");
            pedidoDAO.obtenerPedidosPorEstado("EN PREPARACIÓN").forEach(p ->
                    System.out.println("   • " + p));

            // 13. Finalizar pedido
            pedidoLocal.cambiarEstado("LISTO");
            Thread.sleep(1000);
            pedidoLocal.cambiarEstado("ENTREGADO");

            // 14. Mostrar historial de estados
            System.out.println("\n11. 📈 HISTORIAL DE ESTADOS DEL PEDIDO");
            pedidoDAO.obtenerHistorialEstados("LOC-001").forEach(estado ->
                    System.out.println("   • " + estado));

            // 15. Demostración refresco de inventario
            System.out.println("\n12. 🔄 REFRESCO DE INVENTARIO");
            inventario.refrescarInventario();
            inventario.mostrarInventario();

            System.out.println("\n🎉 ¡SISTEMA EJECUTADO EXITOSAMENTE!");

        } catch (Exception e) {
            System.err.println("❌ Error en el sistema: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Cerrar conexión al finalizar
            DatabaseConnection.getInstancia().closeConnection();
        }
    }
    }
