-- phpMyAdmin SQL Dump
-- version 4.8.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1:3306
-- Tiempo de generación: 15-01-2019 a las 16:58:56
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
-- Estructura de tabla para la tabla `horariosdetrabajo`
--

DROP TABLE IF EXISTS `horariosdetrabajo`;
CREATE TABLE IF NOT EXISTS `horariosdetrabajo` (
  `matricula` int(8) NOT NULL,
  `diaDeTrabajo` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `horaDeEntrada` time NOT NULL,
  `horaDeSalida` time NOT NULL,
  PRIMARY KEY (`matricula`,`diaDeTrabajo`,`horaDeEntrada`),
  KEY `FK_matricula` (`matricula`)
) ENGINE=MyISAM DEFAULT CHARSET=latin1 COLLATE=latin1_spanish_ci;

--
-- Volcado de datos para la tabla `horariosdetrabajo`
--

INSERT INTO `horariosdetrabajo` (`matricula`, `diaDeTrabajo`, `horaDeEntrada`, `horaDeSalida`) VALUES
(1, 'martes', '14:00:00', '21:00:00'),
(1, 'sabado', '06:00:00', '19:00:00'),
(1, 'domingo', '13:00:00', '09:00:00'),
(1, 'miercoles', '10:00:00', '19:00:00'),
(3, 'sabado', '13:00:00', '21:00:00');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `medicos`
--

DROP TABLE IF EXISTS `medicos`;
CREATE TABLE IF NOT EXISTS `medicos` (
  `matricula` int(8) NOT NULL AUTO_INCREMENT,
  `nombre` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `apellido` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `especialidad` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `telefono` bigint(10) NOT NULL,
  `correo` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  PRIMARY KEY (`matricula`)
) ENGINE=MyISAM AUTO_INCREMENT=5 DEFAULT CHARSET=latin1 COLLATE=latin1_spanish_ci;

--
-- Volcado de datos para la tabla `medicos`
--

INSERT INTO `medicos` (`matricula`, `nombre`, `apellido`, `especialidad`, `telefono`, `correo`) VALUES
(1, 'Roberto', 'Sambueza', 'Cardiólogo', 9192022, 'r.sambueza@gmail.com'),
(2, 'ezequiel', 'villalba', 'cirujano', 939101, 'e.villalba@yahoo.com'),
(3, 'mariano', 'Moreno', 'cardiologo', 483922, 'm.moreno@yahoo.com');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pacientes`
--

DROP TABLE IF EXISTS `pacientes`;
CREATE TABLE IF NOT EXISTS `pacientes` (
  `dni` int(8) NOT NULL AUTO_INCREMENT,
  `nombre` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `apellido` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `fechaDeNacimiento` date NOT NULL,
  `direccion` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  `telefono` bigint(10) NOT NULL,
  `obraSocial` varchar(45) COLLATE latin1_spanish_ci NOT NULL,
  PRIMARY KEY (`dni`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=latin1 COLLATE=latin1_spanish_ci;

--
-- Volcado de datos para la tabla `pacientes`
--

INSERT INTO `pacientes` (`dni`, `nombre`, `apellido`, `fechaDeNacimiento`, `direccion`, `telefono`, `obraSocial`) VALUES
(1, 'juan', 'Vasconcelos', '1992-06-18', 'Las cañas 889', 9302320, 'osep'),
(2, 'Raul', 'Kirich', '1993-01-16', 'Balaceta 555', 2091309, 'osplad');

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
  `fechaHora` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`codigo`,`matricula`,`dni`),
  KEY `FK_matricula` (`matricula`),
  KEY `FK_dni` (`dni`)
) ENGINE=MyISAM AUTO_INCREMENT=5 DEFAULT CHARSET=latin1 COLLATE=latin1_spanish_ci;

--
-- Volcado de datos para la tabla `turnos`
--

INSERT INTO `turnos` (`codigo`, `matricula`, `dni`, `motivo`, `fechaHora`) VALUES
(1, 3, 2, 'tuberculosis', '2018-04-14 16:00:00'),
(2, 2, 1, 'Samaparis', '2018-12-16 18:00:00'),
(3, 1, 2, 'ansiedad', '2019-01-01 15:00:00');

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
  PRIMARY KEY (`id`,`esAdmin`)
) ENGINE=MyISAM AUTO_INCREMENT=4 DEFAULT CHARSET=latin1 COLLATE=latin1_spanish_ci;

--
-- Volcado de datos para la tabla `usuarios`
--

INSERT INTO `usuarios` (`id`, `usuario`, `contrasenia`, `esAdmin`) VALUES
(1, 'mr dog', '81dc9bdb52d04dc20036dbd8313ed055', 1),
(2, 'perro', '81dc9bdb52d04dc20036dbd8313ed055', 0);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
