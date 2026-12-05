-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 05-12-2026 a las 02:21:10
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
-- Base de datos: `proyectocorte3`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

CREATE TABLE `cliente` (
  `cedula` int(15) NOT NULL,
  `nombrecompleto` varchar(60) NOT NULL,
  `direccion` varchar(60) DEFAULT NULL,
  `telefono` varchar(17) DEFAULT NULL,
  `correo` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Volcado de datos para la tabla `cliente`
--

INSERT INTO `cliente` (`cedula`, `nombrecompleto`, `direccion`, `telefono`, `correo`) VALUES
(63314256, 'Angela Mercedes Riaño Alvarez', 'Calle 12 # 32 - 35', '3012341212', 'angela@laforesta.edu.co'),
(91234512, 'Pedro Alonso Paquetiva Fontecha', 'Carrera 41 # 15 - 20', '3124501234', 'ppaquetiva@floresta.edu.co'),
(91245123, 'Mario Alberto Yepes López', 'Calle 334 # 12 - 45', '3152341333', 'malberto@floresta.edu.co');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `detalleventa`
--

CREATE TABLE `detalleventa` (
  `id` int(11) NOT NULL,
  `idVenta` int(11) NOT NULL,
  `idProducto` int(11) NOT NULL,
  `cantidadProducto` int(11) NOT NULL,
  `valorVenta` double NOT NULL,
  `valorIva` double NOT NULL,
  `valorTotal` double NOT NULL,
  `cantidad_producto` int(11) DEFAULT NULL,
  `id_producto` int(11) DEFAULT NULL,
  `id_venta` int(11) DEFAULT NULL,
  `valor_iva` double DEFAULT NULL,
  `valor_total` double DEFAULT NULL,
  `valor_venta` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Volcado de datos para la tabla `detalleventa`
--

INSERT INTO `detalleventa` (`id`, `idVenta`, `idProducto`, `cantidadProducto`, `valorVenta`, `valorIva`, `valorTotal`, `cantidad_producto`, `id_producto`, `id_venta`, `valor_iva`, `valor_total`, `valor_venta`) VALUES
(1, 1, 1, 2, 50338, 9564, 59902, NULL, NULL, NULL, NULL, NULL, NULL),
(2, 1, 2, 5, 107745, 20472, 128217, NULL, NULL, NULL, NULL, NULL, NULL),
(3, 3, 1, 1, 30351, 5766.69, 36117.69, NULL, NULL, NULL, NULL, NULL, NULL);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `productos`
--

CREATE TABLE `productos` (
  `codigo` int(11) NOT NULL,
  `nombre` varchar(255) NOT NULL,
  `nitproveedor` int(15) NOT NULL,
  `precio_compra` double NOT NULL,
  `iva` double NOT NULL,
  `precio_venta` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Volcado de datos para la tabla `productos`
--

INSERT INTO `productos` (`codigo`, `nombre`, `nitproveedor`, `precio_compra`, `iva`, `precio_venta`) VALUES
(1, 'Melocotones', 1, 25505, 19, 30351),
(2, 'Manzanas', 3, 18108, 19, 21549),
(3, 'Plátanos', 2, 29681, 19, 35320);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `proveedor`
--

CREATE TABLE `proveedor` (
  `nit` int(15) NOT NULL,
  `nombre` varchar(255) NOT NULL,
  `direccion` varchar(255) DEFAULT NULL,
  `ciudad` varchar(60) DEFAULT NULL,
  `telefono` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Volcado de datos para la tabla `proveedor`
--

INSERT INTO `proveedor` (`nit`, `nombre`, `direccion`, `ciudad`, `telefono`) VALUES
(1, 'La Surtidora', 'Calle Central # 10', 'Bucaramanga', '3248114328'),
(2, 'Despensa A la Orden', 'Avenida 6 # 22', 'Cali', '3255913511'),
(3, 'Solo Frutas', 'Carrera 50 # 14', 'Medellín', '3256044807');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuario`
--

CREATE TABLE `usuario` (
  `idUsuario` int(11) NOT NULL,
  `clave` varchar(255) DEFAULT NULL,
  `correo` varchar(255) DEFAULT NULL,
  `nombre_usuario` varchar(255) DEFAULT NULL,
  `tipo_usuario` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Volcado de datos para la tabla `usuario`
--

INSERT INTO `usuario` (`idUsuario`, `clave`, `correo`, `nombre_usuario`, `tipo_usuario`) VALUES
(1, '1234', 'admin@uts.edu.co', 'admin', 'Administrador'),
(2, '123', 'operador@uts.edu.co', '', ''),
(3, '1096539435', 'juan.nino@uts.edu.co', '', ''),
(6, 'felipo', 'felipo1@gmail.com', 'felipo', 'Vendedor');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `venta`
--

CREATE TABLE `venta` (
  `id` int(11) NOT NULL,
  `cedulaCliente` int(15) NOT NULL,
  `idUsuario` int(11) NOT NULL,
  `valorVenta` double NOT NULL,
  `ivaVenta` double NOT NULL,
  `totalVenta` double NOT NULL,
  `cedula_cliente` int(11) DEFAULT NULL,
  `id_usuario` int(11) DEFAULT NULL,
  `iva_venta` double DEFAULT NULL,
  `total_venta` double DEFAULT NULL,
  `valor_venta` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_general_ci;

--
-- Volcado de datos para la tabla `venta`
--

INSERT INTO `venta` (`id`, `cedulaCliente`, `idUsuario`, `valorVenta`, `ivaVenta`, `totalVenta`, `cedula_cliente`, `id_usuario`, `iva_venta`, `total_venta`, `valor_venta`) VALUES
(1, 91234512, 1, 256881, 48807, 305688, NULL, NULL, NULL, NULL, NULL),
(2, 63314256, 2, 216497, 41135, 257632, NULL, NULL, NULL, NULL, NULL),
(3, 63314256, 1, 30351, 5766.69, 36117.69, NULL, NULL, NULL, NULL, NULL);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `cliente`
--
ALTER TABLE `cliente`
  ADD PRIMARY KEY (`cedula`);

--
-- Indices de la tabla `detalleventa`
--
ALTER TABLE `detalleventa`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FK_DETALLE_VENTA` (`idVenta`),
  ADD KEY `FK_DETALLE_PRODUCTO` (`idProducto`);

--
-- Indices de la tabla `productos`
--
ALTER TABLE `productos`
  ADD PRIMARY KEY (`codigo`),
  ADD KEY `FK_PRODUCTO_PROVEEDOR` (`nitproveedor`);

--
-- Indices de la tabla `proveedor`
--
ALTER TABLE `proveedor`
  ADD PRIMARY KEY (`nit`);

--
-- Indices de la tabla `usuario`
--
ALTER TABLE `usuario`
  ADD PRIMARY KEY (`idUsuario`);

--
-- Indices de la tabla `venta`
--
ALTER TABLE `venta`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FK_VENTA_CLIENTE` (`cedulaCliente`),
  ADD KEY `FK_VENTA_USUARIO` (`idUsuario`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `detalleventa`
--
ALTER TABLE `detalleventa`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `productos`
--
ALTER TABLE `productos`
  MODIFY `codigo` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `usuario`
--
ALTER TABLE `usuario`
  MODIFY `idUsuario` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT de la tabla `venta`
--
ALTER TABLE `venta`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `detalleventa`
--
ALTER TABLE `detalleventa`
  ADD CONSTRAINT `FK_DETALLE_PRODUCTO` FOREIGN KEY (`idProducto`) REFERENCES `productos` (`codigo`),
  ADD CONSTRAINT `FK_DETALLE_VENTA` FOREIGN KEY (`idVenta`) REFERENCES `venta` (`id`);

--
-- Filtros para la tabla `productos`
--
ALTER TABLE `productos`
  ADD CONSTRAINT `FK_PRODUCTO_PROVEEDOR` FOREIGN KEY (`nitproveedor`) REFERENCES `proveedor` (`nit`);

--
-- Filtros para la tabla `venta`
--
ALTER TABLE `venta`
  ADD CONSTRAINT `FK_VENTA_CLIENTE` FOREIGN KEY (`cedulaCliente`) REFERENCES `cliente` (`cedula`),
  ADD CONSTRAINT `FK_VENTA_USUARIO` FOREIGN KEY (`idUsuario`) REFERENCES `usuario` (`idUsuario`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
