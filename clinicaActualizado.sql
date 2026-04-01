-- phpMyAdmin SQL Dump
-- version 4.8.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1:3306
-- Tiempo de generación: 20-02-2019 a las 09:08:34
-- Versión del servidor: 5.7.21
-- Versión de PHP: 5.6.35

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
SET AUTOCOMMIT = 0;
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `clinica`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `afiliaciones`
--

DROP TABLE IF EXISTS `afiliaciones`;
CREATE TABLE IF NOT EXISTS `afiliaciones` (
  `dni` int(8) NOT NULL,
  `Cuit` int(11) NOT NULL,
  `plan` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `fecha_de_afiliacion` date NOT NULL,
  KEY `FK_dni` (`dni`),
  KEY `FK_Cuit` (`Cuit`)
) ENGINE=MyISAM DEFAULT CHARSET=latin1 COLLATE=latin1_spanish_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `horariosdetrabajo`
--

DROP TABLE IF EXISTS `horariosdetrabajo`;
CREATE TABLE IF NOT EXISTS `horariosdetrabajo` (
  `matricula` int(8) NOT NULL,
  `diaDeTrabajo` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `horaDeEntrada` time NOT NULL,
  `horaDeSalida` time NOT NULL,
  KEY `FK_matricula` (`matricula`)
) ENGINE=MyISAM DEFAULT CHARSET=latin1 COLLATE=latin1_spanish_ci;

--
-- Volcado de datos para la tabla `horariosdetrabajo`
--

INSERT INTO `horariosdetrabajo` (`matricula`, `diaDeTrabajo`, `horaDeEntrada`, `horaDeSalida`) VALUES
(300, 'martes', '15:00:00', '22:00:00'),
(3100, 'lunes', '13:00:00', '21:00:00'),
(3100, 'martes', '13:00:00', '21:00:00'),
(301, 'lunes ', '18:00:00', '04:00:00'),
(301, 'sabado', '21:00:00', '07:00:00'),
(3100, 'sabado', '10:00:00', '23:00:00'),
(300, 'miercoles', '05:00:00', '17:00:00');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `medicos`
--

DROP TABLE IF EXISTS `medicos`;
CREATE TABLE IF NOT EXISTS `medicos` (
  `matricula` int(8) NOT NULL,
  `nombre` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `apellido` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `especialidad` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `telefono` bigint(10) NOT NULL,
  `correo` varchar(45) COLLATE latin1_spanish_ci NOT NULL
) ENGINE=MyISAM DEFAULT CHARSET=latin1 COLLATE=latin1_spanish_ci;

--
-- Volcado de datos para la tabla `medicos`
--

INSERT INTO `medicos` (`matricula`, `nombre`, `apellido`, `especialidad`, `telefono`, `correo`) VALUES
(300, 'Raul', 'Alvarez', 'cardiólogo', 4399022, 'raul_alvarez@gmail.com'),
(301, 'jachim', 'vustamente', 'urologo', 8020202, 'j_vustamante'),
(302, 'Raul', 'Manzanas', 'pediatra', 82020202, 'raul_:manzanas@yahoo.com'),
(3100, 'Damian', 'Puerta', 'otorrinolaringologo', 4700102, 'dami_puerta89@yahoo.com'),
(3200, 'sergio', 'santaella', 'otorrinolaringologo', 35002910, 'sSantaella@hotmail.es');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `obrassociales`
--

DROP TABLE IF EXISTS `obrassociales`;
CREATE TABLE IF NOT EXISTS `obrassociales` (
  `Cuit` int(11) NOT NULL,
  `nombre` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `direccion` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `telefono` bigint(11) NOT NULL
) ENGINE=MyISAM DEFAULT CHARSET=latin1 COLLATE=latin1_spanish_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pacientes`
--

DROP TABLE IF EXISTS `pacientes`;
CREATE TABLE IF NOT EXISTS `pacientes` (
  `dni` int(8) NOT NULL,
  `nombre` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `apellido` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `mutual` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `fechaDeNacimiento` date NOT NULL,
  `direccion` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `telefono` bigint(10) NOT NULL
) ENGINE=MyISAM DEFAULT CHARSET=latin1 COLLATE=latin1_spanish_ci;

--
-- Volcado de datos para la tabla `pacientes`
--

INSERT INTO `pacientes` (`dni`, `nombre`, `apellido`, `mutual`, `fechaDeNacimiento`, `direccion`, `telefono`) VALUES
(28000111, 'eliseo', 'padilla', 'osde', '1994-04-14', 'catitas 1900', 8200202),
(33500199, 'yazmin', 'oliva', 'osep', '2004-05-14', 'tucuman 778', 48001002),
(34000111, 'matias', 'damien', 'osplad', '1989-06-16', 'chacabuco 1000', 8009292);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `prestaciones`
--

DROP TABLE IF EXISTS `prestaciones`;
CREATE TABLE IF NOT EXISTS `prestaciones` (
  `matricula` int(8) NOT NULL,
  `Cuit` int(11) NOT NULL,
  `fecha_ingreso` date NOT NULL,
  KEY `FK_matricula` (`matricula`) USING BTREE,
  KEY `FK_Cuit` (`Cuit`) USING BTREE
) ENGINE=MyISAM DEFAULT CHARSET=latin1 COLLATE=latin1_spanish_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `turnos`
--

DROP TABLE IF EXISTS `turnos`;
CREATE TABLE IF NOT EXISTS `turnos` (
  `codigo` int(9) NOT NULL AUTO_INCREMENT,
  `matricula` int(8) NOT NULL,
  `dni` int(8) NOT NULL,
  `motivo` varchar(50) COLLATE latin1_spanish_ci NOT NULL,
  `fechaHora` datetime NOT NULL,
  PRIMARY KEY (`codigo`),
  KEY `FK_matricula` (`matricula`),
  KEY `FK_dni` (`dni`)
) ENGINE=MyISAM AUTO_INCREMENT=4 DEFAULT CHARSET=latin1 COLLATE=latin1_spanish_ci;

--
-- Volcado de datos para la tabla `turnos`
--

INSERT INTO `turnos` (`codigo`, `matricula`, `dni`, `motivo`, `fechaHora`) VALUES
(1, 300, 28000111, 'traqueola', '2019-04-20 15:00:00'),
(2, 301, 33500199, 'pendicitis', '2018-04-13 15:00:00');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
CREATE TABLE IF NOT EXISTS `usuarios` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `usuario` varchar(30) COLLATE latin1_spanish_ci NOT NULL,
  `contrasenia` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `esAdmin` tinyint(1) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=latin1 COLLATE=latin1_spanish_ci;

--
-- Volcado de datos para la tabla `usuarios`
--

INSERT INTO `usuarios` (`id`, `usuario`, `contrasenia`, `esAdmin`) VALUES
(1, 'administrador', '81dc9bdb52d04dc20036dbd8313ed055', 1),
(2, 'medico', '81dc9bdb52d04dc20036dbd8313ed055', 0);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
