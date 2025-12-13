
import dao.PedidoDAO;
import database.DatabaseConnection;
import decorator.ExtraShotDecorator;
import decorator.LecheDecorator;
import factory.PedidoFactory;
import factory.ProductoFactory;
import model.*;
import observer.SistemaNotificacion;
import singleton.GestorInventario;
import strategy.*;
import java.sql.*;
import java.util.*;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("🎯 === SISTEMA DE GESTIÓN 'LA COSECHA' ===\n");

        Connection connection = null;
        try {
            // Conectar a la base de datos
            DatabaseConnection dbConnection = DatabaseConnection.getInstancia();
            connection = dbConnection.conexionBBDD();

            // Menú principal con Scanner
            int opcion;
            do {
                mostrarMenu();
                System.out.print("Seleccione una opción: ");
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer

                switch (opcion) {
                    case 1:
                        insertarProducto(connection);
                        break;
                    case 2:
                        consultarProductos(connection);
                        break;
                    case 3:
                        actualizarProducto(connection);
                        break;
                    case 4:
                        eliminarProducto(connection);
                        break;
                    case 5:
                        insertarIngrediente(connection);
                        break;
                    case 6:
                        consultarInventario(connection);
                        break;
                    case 7:
                        actualizarInventario(connection);
                        break;
                    case 8:
                        crearPedidoCompleto(connection);
                        break;
                    case 9:
                        consultarPedidos(connection);
                        break;
                    case 10:
                        demostrarPatrones();
                        break;
                    case 0:
                        System.out.println("👋 ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("❌ Opción inválida");
                }
                System.out.println();
            } while (opcion != 0);

        } catch (Exception e) {
            System.err.println("❌ Error en el sistema: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (connection != null) {
                DatabaseConnection.getInstancia().cerrarConexion(connection);
            }
            scanner.close();
        }
    }

    private static void mostrarMenu() {
        System.out.println("=" .repeat(50));
        System.out.println("MENÚ PRINCIPAL - LA COSECHA");
        System.out.println("=" .repeat(50));
        System.out.println("1. 📝 Insertar nuevo producto");
        System.out.println("2. 🔍 Consultar productos");
        System.out.println("3. ✏️ Actualizar producto");
        System.out.println("4. 🗑️ Eliminar producto");
        System.out.println("5. 📦 Insertar ingrediente");
        System.out.println("6. 📋 Consultar inventario");
        System.out.println("7. 🔄 Actualizar inventario");
        System.out.println("8. 🛒 Crear pedido completo");
        System.out.println("9. 📊 Consultar pedidos");
        System.out.println("10. 🎭 Demostrar patrones de diseño");
        System.out.println("0. ❌ Salir");
        System.out.println("=" .repeat(50));
    }

    // 1. INSERTAR PRODUCTO
    private static void insertarProducto(Connection connection) {
        try {
            System.out.println("\n📝 INSERTAR NUEVO PRODUCTO");
            System.out.print("Nombre del producto: ");
            String nombre = scanner.nextLine();

            System.out.print("Tipo (BEBIDA/ALIMENTO): ");
            String tipo = scanner.nextLine();

            System.out.print("Descripción: ");
            String descripcion = scanner.nextLine();

            System.out.print("Precio base: ");
            double precio = scanner.nextDouble();
            scanner.nextLine(); // Limpiar buffer

            String sql = "INSERT INTO productos (nombre, tipo, descripcion, precio_base) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, nombre);
                pstmt.setString(2, tipo);
                pstmt.setString(3, descripcion);
                pstmt.setDouble(4, precio);

                int filas = pstmt.executeUpdate();
                System.out.println("✅ Producto '" + nombre + "' insertado correctamente (" + filas + " filas afectadas)");
            }
        } catch (Exception e) {
            System.err.println("❌ Error insertando producto: " + e.getMessage());
        }
    }

    // 2. CONSULTAR PRODUCTOS
    private static void consultarProductos(Connection connection) {
        try {
            System.out.println("\n🔍 PRODUCTOS DISPONIBLES");
            String sql = "SELECT * FROM productos WHERE activo = 1 ORDER BY tipo, nombre";

            try (Statement stmt = connection.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                System.out.println("┌─────┬────────────────────┬──────────┬────────────┬────────┐");
                System.out.println("│ ID  │ NOMBRE             │ TIPO     │ DESCRIPCIÓN│ PRECIO │");
                System.out.println("├─────┼────────────────────┼──────────┼────────────┼────────┤");

                while (rs.next()) {
                    System.out.printf("│ %-3d │ %-18s │ %-8s │ %-10s │ S/%-5.2f│\n",
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("tipo"),
                            rs.getString("descripcion").substring(0, Math.min(10, rs.getString("descripcion").length())),
                            rs.getDouble("precio_base"));
                }
                System.out.println("└─────┴────────────────────┴──────────┴────────────┴────────┘");
            }
        } catch (Exception e) {
            System.err.println("❌ Error consultando productos: " + e.getMessage());
        }
    }

    // 3. ACTUALIZAR PRODUCTO
    private static void actualizarProducto(Connection connection) {
        try {
            System.out.println("\n✏️ ACTUALIZAR PRODUCTO");
            consultarProductos(connection);

            System.out.print("ID del producto a actualizar: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            System.out.print("Nuevo precio: ");
            double nuevoPrecio = scanner.nextDouble();
            scanner.nextLine(); // Limpiar buffer

            String sql = "UPDATE productos SET precio_base = ? WHERE id = ?";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setDouble(1, nuevoPrecio);
                pstmt.setInt(2, id);

                int filas = pstmt.executeUpdate();
                if (filas > 0) {
                    System.out.println("✅ Producto actualizado correctamente");
                } else {
                    System.out.println("❌ No se encontró el producto con ID: " + id);
                }
            }
        } catch (Exception e) {
            System.err.println("❌ Error actualizando producto: " + e.getMessage());
        }
    }

    // 4. ELIMINAR PRODUCTO
    private static void eliminarProducto(Connection connection) {
        try {
            System.out.println("\n🗑️ ELIMINAR PRODUCTO");
            consultarProductos(connection);

            System.out.print("ID del producto a eliminar: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            // Eliminación lógica (cambiar activo a 0)
            String sql = "UPDATE productos SET activo = 0 WHERE id = ?";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setInt(1, id);

                int filas = pstmt.executeUpdate();
                if (filas > 0) {
                    System.out.println("✅ Producto eliminado correctamente");
                } else {
                    System.out.println("❌ No se encontró el producto con ID: " + id);
                }
            }
        } catch (Exception e) {
            System.err.println("❌ Error eliminando producto: " + e.getMessage());
        }
    }

    // 5. INSERTAR INGREDIENTE
    private static void insertarIngrediente(Connection connection) {
        try {
            System.out.println("\n📦 INSERTAR NUEVO INGREDIENTE");
            System.out.print("Nombre del ingrediente: ");
            String ingrediente = scanner.nextLine();

            System.out.print("Cantidad: ");
            int cantidad = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            System.out.print("Unidad de medida: ");
            String unidad = scanner.nextLine();

            System.out.print("Stock mínimo: ");
            int stockMinimo = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            String sql = "INSERT INTO inventario (ingrediente, cantidad, unidad_medida, stock_minimo) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, ingrediente);
                pstmt.setInt(2, cantidad);
                pstmt.setString(3, unidad);
                pstmt.setInt(4, stockMinimo);

                int filas = pstmt.executeUpdate();
                System.out.println("✅ Ingrediente '" + ingrediente + "' insertado correctamente");
            }
        } catch (Exception e) {
            System.err.println("❌ Error insertando ingrediente: " + e.getMessage());
        }
    }

    // 6. CONSULTAR INVENTARIO
    private static void consultarInventario(Connection connection) {
        try {
            System.out.println("\n📋 INVENTARIO ACTUAL");
            String sql = "SELECT * FROM inventario WHERE activo = 1 ORDER BY ingrediente";

            try (Statement stmt = connection.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                System.out.println("┌────────────────────┬──────────┬──────────────┬─────────────┐");
                System.out.println("│ INGREDIENTE        │ CANTIDAD │ UNIDAD       │ STOCK MÍN.  │");
                System.out.println("├────────────────────┼──────────┼──────────────┼─────────────┤");

                while (rs.next()) {
                    System.out.printf("│ %-18s │ %-8d │ %-12s │ %-11d │\n",
                            rs.getString("ingrediente"),
                            rs.getInt("cantidad"),
                            rs.getString("unidad_medida"),
                            rs.getInt("stock_minimo"));
                }
                System.out.println("└────────────────────┴──────────┴──────────────┴─────────────┘");
            }
        } catch (Exception e) {
            System.err.println("❌ Error consultando inventario: " + e.getMessage());
        }
    }

    // 7. ACTUALIZAR INVENTARIO
    private static void actualizarInventario(Connection connection) {
        try {
            System.out.println("\n🔄 ACTUALIZAR INVENTARIO");
            consultarInventario(connection);

            System.out.print("Ingrediente a actualizar: ");
            String ingrediente = scanner.nextLine();

            System.out.print("Nueva cantidad: ");
            int nuevaCantidad = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            String sql = "UPDATE inventario SET cantidad = ? WHERE ingrediente = ?";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setInt(1, nuevaCantidad);
                pstmt.setString(2, ingrediente);

                int filas = pstmt.executeUpdate();
                if (filas > 0) {
                    System.out.println("✅ Inventario actualizado correctamente");
                } else {
                    System.out.println("❌ No se encontró el ingrediente: " + ingrediente);
                }
            }
        } catch (Exception e) {
            System.err.println("❌ Error actualizando inventario: " + e.getMessage());
        }
    }

    // 8. CREAR PEDIDO COMPLETO
    private static void crearPedidoCompleto(Connection connection) {
        try {
            System.out.println("\n🛒 CREAR NUEVO PEDIDO");

            System.out.print("Código del pedido: ");
            String codigo = scanner.nextLine();

            System.out.print("Nombre del cliente: ");
            String cliente = scanner.nextLine();

            System.out.print("Tipo (LOCAL/ONLINE): ");
            String tipo = scanner.nextLine();

            // Crear pedido usando Factory Method
            Pedido pedido;
            if ("LOCAL".equalsIgnoreCase(tipo)) {
                System.out.print("Número de mesa: ");
                String mesa = scanner.nextLine();
                pedido = PedidoFactory.crearPedidoLocal(codigo, cliente, mesa);
            } else {
                System.out.print("Dirección de entrega: ");
                String direccion = scanner.nextLine();
                pedido = PedidoFactory.crearPedidoOnline(codigo, cliente, direccion);
            }

            // Configurar Observer
            SistemaNotificacion notifCliente = new SistemaNotificacion("Cliente");
            SistemaNotificacion notifCocina = new SistemaNotificacion("Cocina");
            pedido.agregarObservador(notifCliente);
            pedido.agregarObservador(notifCocina);

            // Agregar productos al pedido
            boolean agregarMas = true;
            while (agregarMas) {
                consultarProductos(connection);
                System.out.print("ID del producto a agregar: ");
                int productoId = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer

                // Buscar producto en BD
                Producto producto = buscarProductoPorId(connection, productoId);
                if (producto != null) {
                    pedido.agregarProducto(producto);
                    System.out.println("✅ Producto agregado: " + producto.getDescripcion());
                } else {
                    System.out.println("❌ Producto no encontrado");
                }

                System.out.print("¿Agregar otro producto? (s/n): ");
                agregarMas = scanner.nextLine().equalsIgnoreCase("s");
            }

            // Aplicar estrategia de precio
            System.out.println("\n💰 ESTRATEGIA DE PRECIO");
            System.out.println("1. Regular");
            System.out.println("2. Descuento membresía (15%)");
            System.out.println("3. Happy hour (20%)");
            System.out.print("Seleccione estrategia: ");
            int estrategia = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (estrategia) {
                case 1:
                    pedido.setEstrategiaPrecio(new EstrategiaRegular());
                    break;
                case 2:
                    pedido.setEstrategiaPrecio(new EstrategiaDescuentoMembresia());
                    break;
                case 3:
                    pedido.setEstrategiaPrecio(new EstrategiaHappyHour());
                    break;
                default:
                    pedido.setEstrategiaPrecio(new EstrategiaRegular());
            }

            // Guardar pedido en BD
            PedidoDAO pedidoDAO = new PedidoDAO();
            boolean guardado = pedidoDAO.guardarPedido(pedido);

            if (guardado) {
                System.out.println("✅ Pedido guardado en BD");

                // Cambiar estados
                pedido.cambiarEstado("CONFIRMADO");
                Thread.sleep(500);
                pedido.cambiarEstado("EN PREPARACIÓN");
                Thread.sleep(500);
                pedido.cambiarEstado("LISTO");

                System.out.println("📊 Resumen del pedido:");
                System.out.println("   Código: " + pedido.getId());
                System.out.println("   Cliente: " + pedido.getCliente());
                System.out.println("   Total: S/ " + pedido.calcularPrecioFinal());
            } else {
                System.out.println("❌ Error guardando pedido");
            }

        } catch (Exception e) {
            System.err.println("❌ Error creando pedido: " + e.getMessage());
        }
    }

    // 9. CONSULTAR PEDIDOS
    private static void consultarPedidos(Connection connection) {
        try {
            System.out.println("\n📊 PEDIDOS REGISTRADOS");
            String sql = "SELECT * FROM pedidos ORDER BY fecha_creacion DESC";

            try (Statement stmt = connection.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                System.out.println("┌────────────────────┬────────────────────┬────────────┬────────┬────────┐");
                System.out.println("│ CÓDIGO             │ CLIENTE            │ TIPO       │ ESTADO │ TOTAL  │");
                System.out.println("├────────────────────┼────────────────────┼────────────┼────────┼────────┤");

                while (rs.next()) {
                    System.out.printf("│ %-18s │ %-18s │ %-10s │ %-6s │ S/%-5.2f│\n",
                            rs.getString("codigo_pedido"),
                            rs.getString("cliente_nombre"),
                            rs.getString("tipo_pedido"),
                            rs.getString("estado"),
                            rs.getDouble("total"));
                }
                System.out.println("└────────────────────┴────────────────────┴────────────┴────────┴────────┘");
            }
        } catch (Exception e) {
            System.err.println("❌ Error consultando pedidos: " + e.getMessage());
        }
    }

    // 10. DEMOSTRAR PATRONES DE DISEÑO
    private static void demostrarPatrones() {
        System.out.println("\n🎭 DEMOSTRACIÓN DE PATRONES DE DISEÑO");

        // Factory Method
        System.out.println("\n🏭 FACTORY METHOD:");
        Bebida espresso = ProductoFactory.crearBebida("espresso", "Italiano", 8.50);
        Alimento sandwich = ProductoFactory.crearAlimento("sandwich", "Club", 12.00);
        System.out.println("   Bebida creada: " + espresso.getDescripcion());
        System.out.println("   Alimento creado: " + sandwich.getDescripcion());

        // Decorator
        System.out.println("\n🎨 DECORATOR:");
        Producto espressoPersonalizado = new LecheDecorator(espresso, "almendra", 2.50);
        espressoPersonalizado = new ExtraShotDecorator(espressoPersonalizado, 3.00);
        System.out.println("   Producto personalizado: " + espressoPersonalizado.getDescripcion());
        System.out.println("   Precio final: S/ " + espressoPersonalizado.getPrecio());

        // Singleton
        System.out.println("\n👑 SINGLETON:");
        GestorInventario inventario1 = GestorInventario.getInstancia();
        GestorInventario inventario2 = GestorInventario.getInstancia();
        System.out.println("   Misma instancia: " + (inventario1 == inventario2));
        inventario1.mostrarInventario();

        // Strategy
        System.out.println("\n🎯 STRATEGY:");
        Pedido pedidoDemo = PedidoFactory.crearPedidoLocal("DEMO-001", "Cliente Demo", "Mesa 1");
        pedidoDemo.agregarProducto(espressoPersonalizado);
        pedidoDemo.agregarProducto(sandwich);

        pedidoDemo.setEstrategiaPrecio(new EstrategiaRegular());
        System.out.println("   Precio regular: S/ " + pedidoDemo.calcularPrecioFinal());

        pedidoDemo.setEstrategiaPrecio(new EstrategiaDescuentoMembresia());
        System.out.println("   Precio con membresía: S/ " + pedidoDemo.calcularPrecioFinal());

        // Observer
        System.out.println("\n👀 OBSERVER:");
        SistemaNotificacion notif = new SistemaNotificacion("Sistema");
        pedidoDemo.agregarObservador(notif);
        pedidoDemo.cambiarEstado("CONFIRMADO");
    }

    // METODO AUXILIAR PARA BUSCAR PRODUCTO POR ID
    private static Producto buscarProductoPorId(Connection connection, int id) {
        try {
            String sql = "SELECT * FROM productos WHERE id = ? AND activo = 1";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        return new Producto(
                                rs.getString("nombre"),
                                rs.getString("descripcion"),
                                rs.getDouble("precio_base")
                        ) {
                            @Override
                            public String getDescripcion() {
                                return getNombre() + " - " + getDescripcionBase();
                            }

                            @Override
                            public double getPrecio() {
                                return getPrecioBase();
                            }
                        };
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("❌ Error buscando producto: " + e.getMessage());
        }
        return null;
    }
    }
