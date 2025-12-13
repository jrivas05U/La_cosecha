-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 29-11-2025 a las 07:43:50
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `lacosecha_db`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `historial_estados`
--

CREATE TABLE `historial_estados` (
  `id` int(11) NOT NULL,
  `pedido_codigo` varchar(20) NOT NULL,
  `estado` varchar(50) NOT NULL,
  `fecha_cambio` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `historial_estados`
--

INSERT INTO `historial_estados` (`id`, `pedido_codigo`, `estado`, `fecha_cambio`) VALUES
(1, 'LOC-001', 'CONFIRMADO', '2025-11-25 06:02:29'),
(2, 'LOC-001', 'EN PREPARACIÓN', '2025-11-25 06:02:30'),
(3, 'LOC-001', 'LISTO', '2025-11-25 06:02:31'),
(4, 'LOC-001', 'ENTREGADO', '2025-11-25 06:02:31'),
(5, 'LOC-001', 'CONFIRMADO', '2025-11-25 06:29:10'),
(6, 'LOC-001', 'EN PREPARACIÓN', '2025-11-25 06:29:11'),
(7, 'LOC-001', 'LISTO', '2025-11-25 06:29:11'),
(8, 'LOC-001', 'ENTREGADO', '2025-11-25 06:29:12'),
(9, 'DEMO-001', 'CONFIRMADO', '2025-11-25 06:38:05'),
(10, '', 'CONFIRMADO', '2025-11-25 06:43:08'),
(11, '', 'EN PREPARACIÓN', '2025-11-25 06:43:08'),
(12, '', 'LISTO', '2025-11-25 06:43:09'),
(13, 'P002', 'CONFIRMADO', '2025-11-25 06:52:07'),
(14, 'P002', 'EN PREPARACIÓN', '2025-11-25 06:52:07'),
(15, 'P002', 'LISTO', '2025-11-25 06:52:08'),
(16, 'P003', 'CONFIRMADO', '2025-11-25 06:54:03'),
(17, 'P003', 'EN PREPARACIÓN', '2025-11-25 06:54:03'),
(18, 'P003', 'LISTO', '2025-11-25 06:54:04');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `inventario`
--

CREATE TABLE `inventario` (
  `id` int(11) NOT NULL,
  `ingrediente` varchar(100) NOT NULL,
  `cantidad` int(11) NOT NULL,
  `unidad_medida` varchar(20) NOT NULL,
  `stock_minimo` int(11) NOT NULL,
  `activo` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `inventario`
--

INSERT INTO `inventario` (`id`, `ingrediente`, `cantidad`, `unidad_medida`, `stock_minimo`, `activo`) VALUES
(1, 'cafe', 96, 'kg', 10, 1),
(2, 'leche', 48, 'litros', 5, 1),
(3, 'azucar', 200, 'kg', 20, 1),
(4, 'vasos', 300, 'unidades', 50, 1),
(5, 'pan', 98, 'unidades', 20, 1),
(11, 'chocolate', 30, 'kg', 5, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pedidos`
--

CREATE TABLE `pedidos` (
  `id` int(11) NOT NULL,
  `codigo_pedido` varchar(20) NOT NULL,
  `cliente_nombre` varchar(100) NOT NULL,
  `tipo_pedido` varchar(20) NOT NULL,
  `estado` varchar(20) NOT NULL DEFAULT 'PENDIENTE',
  `subtotal` decimal(10,2) NOT NULL,
  `descuento` decimal(10,2) DEFAULT 0.00,
  `total` decimal(10,2) NOT NULL,
  `estrategia_precio` varchar(50) DEFAULT NULL,
  `mesa` varchar(10) DEFAULT NULL,
  `direccion_entrega` text DEFAULT NULL,
  `fecha_creacion` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `pedidos`
--

INSERT INTO `pedidos` (`id`, `codigo_pedido`, `cliente_nombre`, `tipo_pedido`, `estado`, `subtotal`, `descuento`, `total`, `estrategia_precio`, `mesa`, `direccion_entrega`, `fecha_creacion`) VALUES
(1, 'LOC-001', 'Juan Pérez', 'PEDIDOLOCAL', 'EN PREPARACIÓN', 30.50, 0.00, 24.40, 'Estrategia Happy Hour (20%)', 'Mesa 5', NULL, '2025-11-25 06:02:31'),
(3, '', '', 'PEDIDOONLINE', 'PENDIENTE', 15.00, 0.00, 15.00, 'Estrategia Regular', NULL, '', '2025-11-25 06:43:08'),
(4, 'P002', 'Ivan', 'PEDIDOLOCAL', 'PENDIENTE', 25.00, 0.00, 20.00, 'Estrategia Happy Hour (20%)', '1', NULL, '2025-11-25 06:52:07'),
(5, 'P003', 'Juan', 'PEDIDOONLINE', 'PENDIENTE', 10.00, 0.00, 8.50, 'Estrategia Descuento Membresía (15%)', NULL, 'Av.San isidro 512', '2025-11-25 06:54:03');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pedido_items`
--

CREATE TABLE `pedido_items` (
  `id` int(11) NOT NULL,
  `pedido_id` int(11) NOT NULL,
  `producto_nombre` varchar(100) NOT NULL,
  `cantidad` int(11) NOT NULL DEFAULT 1,
  `precio_unitario` decimal(10,2) NOT NULL,
  `descripcion_final` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `pedido_items`
--

INSERT INTO `pedido_items` (`id`, `pedido_id`, `producto_nombre`, `cantidad`, `precio_unitario`, `descripcion_final`) VALUES
(1, 1, 'Italiano', 1, 15.50, 'Espresso Italiano con leche almendra + extra shot + chantilly'),
(2, 1, 'Club', 1, 15.00, 'Sandwich Club + aguacate'),
(3, 3, 'Ensalada César', 1, 15.00, 'Ensalada César - Ensalada con pollo y aderezo césar'),
(4, 4, 'Ensalada César', 1, 15.00, 'Ensalada César - Ensalada con pollo y aderezo césar'),
(5, 4, 'Cafe', 1, 10.00, 'Cafe - Muy bueno'),
(6, 5, 'Cappuccino', 1, 10.00, 'Cappuccino - Cappuccino cremoso');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `personalizaciones`
--

CREATE TABLE `personalizaciones` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `tipo` varchar(50) NOT NULL,
  `precio_extra` decimal(10,2) NOT NULL,
  `activo` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `personalizaciones`
--

INSERT INTO `personalizaciones` (`id`, `nombre`, `tipo`, `precio_extra`, `activo`) VALUES
(1, 'Leche Almendra', 'LECHE', 2.50, 1),
(2, 'Leche Soja', 'LECHE', 2.00, 1),
(3, 'Extra Shot', 'CAFE', 3.00, 1),
(4, 'Chantilly', 'TOPPING', 1.50, 1),
(5, 'Sirope Vainilla', 'SABOR', 1.00, 1),
(6, 'Sin Azúcar', 'SALUDABLE', 0.00, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `productos`
--

CREATE TABLE `productos` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `tipo` varchar(50) NOT NULL,
  `descripcion` text DEFAULT NULL,
  `precio_base` decimal(10,2) NOT NULL,
  `activo` tinyint(1) DEFAULT 1,
  `fecha_creacion` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `productos`
--

INSERT INTO `productos` (`id`, `nombre`, `tipo`, `descripcion`, `precio_base`, `activo`, `fecha_creacion`) VALUES
(1, 'Espresso', 'BEBIDA', 'Café espresso tradicional', 9.00, 1, '2025-11-25 06:02:29'),
(2, 'Cappuccino', 'BEBIDA', 'Cappuccino cremoso', 10.00, 1, '2025-11-25 06:02:29'),
(3, 'Té Negro', 'BEBIDA', 'Té negro premium', 8.00, 1, '2025-11-25 06:02:29'),
(4, 'Sandwich Club', 'ALIMENTO', 'Sandwich de pollo y vegetales', 12.00, 1, '2025-11-25 06:02:29'),
(5, 'Ensalada César', 'ALIMENTO', 'Ensalada con pollo y aderezo césar', 15.00, 1, '2025-11-25 06:02:29'),
(6, 'Espresso', 'BEBIDA', 'Café espresso tradicional', 9.00, 1, '2025-11-25 06:29:10'),
(7, 'Cappuccino', 'BEBIDA', 'Cappuccino cremoso', 10.00, 1, '2025-11-25 06:29:10'),
(8, 'Té Negro', 'BEBIDA', 'Té negro premium', 7.00, 1, '2025-11-25 06:29:10'),
(9, 'Sandwich Club', 'ALIMENTO', 'Sandwich de pollo y vegetales', 12.00, 1, '2025-11-25 06:29:10'),
(10, 'Ensalada César', 'ALIMENTO', 'Ensalada con pollo y aderezo césar', 15.00, 1, '2025-11-25 06:29:10'),
(12, 'Cafe', 'bebida', 'Muy bueno', 10.00, 1, '2025-11-25 06:36:31');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `historial_estados`
--
ALTER TABLE `historial_estados`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `inventario`
--
ALTER TABLE `inventario`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `ingrediente` (`ingrediente`);

--
-- Indices de la tabla `pedidos`
--
ALTER TABLE `pedidos`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `codigo_pedido` (`codigo_pedido`);

--
-- Indices de la tabla `pedido_items`
--
ALTER TABLE `pedido_items`
  ADD PRIMARY KEY (`id`),
  ADD KEY `pedido_id` (`pedido_id`);

--
-- Indices de la tabla `personalizaciones`
--
ALTER TABLE `personalizaciones`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `productos`
--
ALTER TABLE `productos`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `historial_estados`
--
ALTER TABLE `historial_estados`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- AUTO_INCREMENT de la tabla `inventario`
--
ALTER TABLE `inventario`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT de la tabla `pedidos`
--
ALTER TABLE `pedidos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `pedido_items`
--
ALTER TABLE `pedido_items`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT de la tabla `personalizaciones`
--
ALTER TABLE `personalizaciones`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT de la tabla `productos`
--
ALTER TABLE `productos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `pedido_items`
--
ALTER TABLE `pedido_items`
  ADD CONSTRAINT `pedido_items_ibfk_1` FOREIGN KEY (`pedido_id`) REFERENCES `pedidos` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
