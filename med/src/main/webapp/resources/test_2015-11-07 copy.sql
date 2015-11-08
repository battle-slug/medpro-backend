# ************************************************************
# Sequel Pro SQL dump
# Version 4499
#
# http://www.sequelpro.com/
# https://github.com/sequelpro/sequelpro
#
# Host: 192.168.56.101 (MySQL 5.1.73)
# Database: test
# Generation Time: 2015-11-08 01:36:25 +0000
# ************************************************************


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


# Dump of table clinic_profile
# ------------------------------------------------------------



LOCK TABLES `clinic_profile` WRITE;
/*!40000 ALTER TABLE `clinic_profile` DISABLE KEYS */;

INSERT INTO `clinic_profile` (`clinicprofile_id`, `cae`, `email`, `fax`, `nif`, `official_name`, `phone`, `postcode`, `schedule`, `telemovel`, `web`)
VALUES
	(1,'86220','cardiobraga@gmail.com','253 613 221','503644188','Cardiobraga - Clinica de Estudos Não Invasivos Cardiovasculares, Lda.','253 613 222','4700-387',NULL,'968 082 758','www.cardiobraga.pt'),
	(67,'86210','info@cliave.pt','252 330 869','502633190','Cliave - Clínica do Vale do Ave, Lda.','253 330 860','4760-101',NULL,'-','www.cliave.pt');

/*!40000 ALTER TABLE `clinic_profile` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table clinics
# ------------------------------------------------------------


LOCK TABLES `clinics` WRITE;
/*!40000 ALTER TABLE `clinics` DISABLE KEYS */;

INSERT INTO `clinics` (`clinic_id`, `address`, `commercial_name`, `description`, `gps_coord`, `image`, `map`, `rating`, `reviews`, `schedule`)
VALUES
	(1,'Avenida General Norton de Matos, 13 - 2º','Cardiobraga','create and/or update the tables based on the entity classes. How would i accomplish this?','41,553853, -8,423756','sony',NULL,7,5,'8:00 - 19:00 (Segunda a Sexta), Encerrados aos S bados e Domingos'),
	(67,'Avenida 25 de Abril, 601','Cliave','i tried that and get this error: 2006 [main] WARN org.hibernate.util.JDBCExceptionReporter - SQL Error: 1146, SQLState: 42S02 2006 [main] ERROR org.hibernate.util.JDBCExceptionReporter - Table \'icarus.servernode\' doesn\'t exist Caught: javax.persistence.Pe','41.406175, -8.526692','apple',NULL,8,7,'8:00 - 19:00 (Segunda a S bado), Encerrados aos Domingos');

/*!40000 ALTER TABLE `clinics` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table clinics_clinicprofiles
# ------------------------------------------------------------



LOCK TABLES `clinics_clinicprofiles` WRITE;
/*!40000 ALTER TABLE `clinics_clinicprofiles` DISABLE KEYS */;

INSERT INTO `clinics_clinicprofiles` (`clinicprofile_id`, `clinic_id`)
VALUES
	(1,1),
	(67,67);

/*!40000 ALTER TABLE `clinics_clinicprofiles` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table clinics_regions
# ------------------------------------------------------------



LOCK TABLES `clinics_regions` WRITE;
/*!40000 ALTER TABLE `clinics_regions` DISABLE KEYS */;

INSERT INTO `clinics_regions` (`clinic_id`, `region_id`)
VALUES
	(1,1),
	(67,1);

/*!40000 ALTER TABLE `clinics_regions` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table clinics_specialities
# ------------------------------------------------------------


LOCK TABLES `clinics_specialities` WRITE;
/*!40000 ALTER TABLE `clinics_specialities` DISABLE KEYS */;

INSERT INTO `clinics_specialities` (`clinic_id`, `specialities_id`)
VALUES
	(1,1),
	(67,1);

/*!40000 ALTER TABLE `clinics_specialities` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table counters
# ------------------------------------------------------------



LOCK TABLES `counters` WRITE;
/*!40000 ALTER TABLE `counters` DISABLE KEYS */;

INSERT INTO `counters` (`id`, `quantityOfAppointments`, `quantityOfClinics`, `quantityOfDoctors`, `quantityOfReviews`, `timestamp`)
VALUES
	(1,1,1,1,1,'2015-11-06 09:29:52');

/*!40000 ALTER TABLE `counters` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table district_region
# ------------------------------------------------------------



LOCK TABLES `district_region` WRITE;
/*!40000 ALTER TABLE `district_region` DISABLE KEYS */;

INSERT INTO `district_region` (`district_id`, `region_id`)
VALUES
	(1,1),
	(1,2),
	(1,3),
	(1,4),
	(1,5),
	(1,6),
	(1,7),
	(1,8),
	(1,9),
	(1,10),
	(1,11),
	(1,12),
	(1,13),
	(1,14),
	(1,15),
	(1,16),
	(1,17),
	(1,18),
	(2,19),
	(2,20),
	(2,21),
	(2,22),
	(2,23),
	(2,24),
	(2,25),
	(2,26),
	(2,27),
	(2,28),
	(2,29),
	(2,30),
	(2,31),
	(3,32),
	(3,33),
	(3,34),
	(3,35),
	(3,36),
	(3,37),
	(3,38),
	(3,39),
	(3,40),
	(3,41),
	(3,42),
	(3,43),
	(3,44),
	(3,45),
	(4,46),
	(4,47),
	(4,48),
	(4,49),
	(4,50),
	(4,51),
	(4,52),
	(4,53),
	(4,54),
	(4,55),
	(4,56),
	(5,57),
	(5,58),
	(5,59),
	(5,60),
	(5,61),
	(5,62),
	(5,63),
	(5,64),
	(5,65),
	(5,66),
	(5,67),
	(6,68),
	(6,69),
	(6,70),
	(6,71),
	(6,72),
	(6,73),
	(6,74),
	(6,75),
	(6,76),
	(6,77),
	(6,78),
	(6,79),
	(6,80),
	(6,81),
	(6,82),
	(6,83),
	(6,84),
	(7,85),
	(7,86),
	(7,87),
	(7,88),
	(7,89),
	(7,90),
	(7,91),
	(7,92),
	(7,93),
	(7,94),
	(7,95),
	(7,96),
	(7,97),
	(7,98),
	(8,99),
	(8,100),
	(8,101),
	(8,102),
	(8,103),
	(8,104),
	(8,105),
	(8,106),
	(8,107),
	(8,108),
	(8,109),
	(8,110),
	(8,111),
	(8,112),
	(8,113),
	(8,114),
	(9,115),
	(9,116),
	(9,117),
	(9,118),
	(9,119),
	(9,120),
	(9,121),
	(9,122),
	(9,123),
	(9,124),
	(9,125),
	(9,126),
	(9,127),
	(10,128),
	(10,129),
	(10,130),
	(10,131),
	(10,132),
	(10,133),
	(10,134),
	(10,135),
	(10,136),
	(10,137),
	(10,138),
	(10,139),
	(10,140),
	(10,141),
	(10,142),
	(11,143),
	(11,144),
	(11,145),
	(11,146),
	(11,147),
	(11,148),
	(11,149),
	(11,150),
	(11,151),
	(11,152),
	(11,153),
	(11,154),
	(11,155),
	(11,156),
	(11,157),
	(11,158),
	(12,159),
	(12,160),
	(12,161),
	(12,162),
	(12,163),
	(12,164),
	(12,165),
	(12,166),
	(12,167),
	(12,168),
	(12,169),
	(12,170),
	(12,171),
	(13,172),
	(13,173),
	(13,174),
	(13,175),
	(13,176),
	(13,177),
	(13,178),
	(13,179),
	(13,180),
	(13,181),
	(13,182),
	(13,183),
	(13,184),
	(13,185),
	(13,186),
	(13,187),
	(13,188),
	(13,189),
	(14,190),
	(14,191),
	(14,192),
	(14,193),
	(14,194),
	(14,195),
	(14,196),
	(14,197),
	(14,198),
	(15,199),
	(15,200),
	(15,201),
	(15,202),
	(15,203),
	(15,204),
	(16,205),
	(16,206),
	(16,207),
	(16,208),
	(16,209),
	(16,210),
	(16,211),
	(16,212),
	(16,213),
	(16,214),
	(16,215),
	(16,216),
	(16,217),
	(16,218),
	(16,219),
	(16,220),
	(16,221),
	(16,222),
	(16,223),
	(16,224),
	(16,225),
	(17,226),
	(17,227),
	(17,228),
	(17,229),
	(17,230),
	(17,231),
	(17,232),
	(17,233),
	(17,234),
	(17,235),
	(17,236),
	(17,237),
	(18,238),
	(18,239),
	(18,240),
	(18,241),
	(18,242),
	(18,243),
	(18,244),
	(18,245),
	(18,246),
	(18,247),
	(19,248),
	(19,249),
	(19,250),
	(19,251),
	(19,252),
	(19,253),
	(19,254),
	(19,255),
	(19,256),
	(19,257),
	(19,258),
	(19,259),
	(19,260),
	(19,261),
	(20,262),
	(20,263),
	(20,264),
	(20,265),
	(20,266),
	(20,267),
	(20,268),
	(20,269),
	(20,270),
	(20,271),
	(20,272),
	(20,273),
	(20,274),
	(20,275),
	(20,276),
	(20,277),
	(20,278),
	(20,279),
	(20,280),
	(20,281),
	(20,282),
	(20,283),
	(20,284),
	(20,285);

/*!40000 ALTER TABLE `district_region` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table districts
# ------------------------------------------------------------



LOCK TABLES `districts` WRITE;
/*!40000 ALTER TABLE `districts` DISABLE KEYS */;

INSERT INTO `districts` (`district_id`, `distname`)
VALUES
	(1,'Aveiro'),
	(2,'Beja'),
	(3,'Braga'),
	(4,'Bragança'),
	(5,'Castelo Branco'),
	(6,'Coimbra'),
	(7,'Évora'),
	(8,'Faro'),
	(9,'Guarda'),
	(10,'Leiria'),
	(11,'Lisboa'),
	(12,'Portalegre'),
	(13,'Porto'),
	(14,'Região Autónoma da Madeira'),
	(15,'Região Autónoma dos Açores'),
	(16,'Santarém'),
	(17,'Setúbal'),
	(18,'Viana do Castelo'),
	(19,'Vila Real'),
	(20,'Viseu');

/*!40000 ALTER TABLE `districts` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table doctors
# ------------------------------------------------------------



LOCK TABLES `doctors` WRITE;
/*!40000 ALTER TABLE `doctors` DISABLE KEYS */;

INSERT INTO `doctors` (`doctor_id`, `description`, `firstname`, `image`, `lastname`, `price`, `rating`, `reviews`, `startedworking`, `timestamp`)
VALUES
	(1,'t is a long established fact that a reader will be distracted by the readable content of a page when looking at its layout. The point of using Lorem Ipsum is that it has a more-or-less normal distribution of letters, as opposed to using \'Content here, con','Tiago','test','Pereira',32.5,9,4,1982,NULL),
	(2,'Ele é especialista no tratamento, diagnóstico de doenças do aparelho geniturinário no homem, do trato urinário em mulheres.\nProfissionalmente tratar a infertilidade masculina, adenoma de próstata, impotência, disfunção erétil, litíase urinária, e outros.\n','Alexis',NULL,'Kurilov',56.7,10,8,1954,NULL);

/*!40000 ALTER TABLE `doctors` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table doctors_clinics
# ------------------------------------------------------------



LOCK TABLES `doctors_clinics` WRITE;
/*!40000 ALTER TABLE `doctors_clinics` DISABLE KEYS */;

INSERT INTO `doctors_clinics` (`clinic_id`, `doctor_id`)
VALUES
	(1,1),
	(67,2);

/*!40000 ALTER TABLE `doctors_clinics` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table doctors_regions
# ------------------------------------------------------------



LOCK TABLES `doctors_regions` WRITE;
/*!40000 ALTER TABLE `doctors_regions` DISABLE KEYS */;

INSERT INTO `doctors_regions` (`doctor_id`, `region_id`)
VALUES
	(1,1),
	(2,1);

/*!40000 ALTER TABLE `doctors_regions` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table doctors_specialities
# ------------------------------------------------------------



LOCK TABLES `doctors_specialities` WRITE;
/*!40000 ALTER TABLE `doctors_specialities` DISABLE KEYS */;

INSERT INTO `doctors_specialities` (`doctor_id`, `specialities_id`)
VALUES
	(1,1),
	(1,3),
	(1,4),
	(2,5),
	(2,1);

/*!40000 ALTER TABLE `doctors_specialities` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table regions
# ------------------------------------------------------------



LOCK TABLES `regions` WRITE;
/*!40000 ALTER TABLE `regions` DISABLE KEYS */;

INSERT INTO `regions` (`region_id`, `regname`)
VALUES
	(1,'Águeda'),
	(2,'Albergaria-a-Velha'),
	(3,'Anadia'),
	(4,'Arouca'),
	(5,'Aveiro'),
	(6,'Castelo de Paiva'),
	(7,'Espinho'),
	(8,'Estarreja'),
	(9,'Ílhavo'),
	(10,'Murtosa'),
	(11,'Oliveira de Azeméis'),
	(12,'Oliveira do Bairro'),
	(13,'Ovar'),
	(14,'Santa Maria da Feira'),
	(15,'São João da Madeira'),
	(16,'Sever do Vouga'),
	(17,'Vagos'),
	(18,'Vale de Cambra'),
	(19,'Aljustrel'),
	(20,'Almodôvar'),
	(21,'Alvito'),
	(22,'Beja'),
	(23,'Castro Verde'),
	(24,'Cuba'),
	(25,'Ferreira do Alentejo'),
	(26,'Mértola'),
	(27,'Moura'),
	(28,'Odemira'),
	(29,'Ourique'),
	(30,'Serpa'),
	(31,'Vidigueira'),
	(32,'Amares'),
	(33,'Barcelos'),
	(34,'Braga'),
	(35,'Cabeceiras de Basto'),
	(36,'Celorico de basto'),
	(37,'Esposende'),
	(38,'Fafe'),
	(39,'Guimarães'),
	(40,'Póvoa de Lanhoso'),
	(41,'Terras de Bouro'),
	(42,'Vieira do Minho'),
	(43,'Vila Nova de Famalicão'),
	(44,'Vila Verde'),
	(45,'Vizela'),
	(46,'Alfandega da Fé'),
	(47,'Bragança'),
	(48,'Carrazeda de Ansiães'),
	(49,'Macedo de Cavaleiros'),
	(50,'Miranda do Douro'),
	(51,'Mirandela'),
	(52,'Mogadouro'),
	(53,'Torre de Moncorvo'),
	(54,'Vila Flor'),
	(55,'Vimioso'),
	(56,'Vinhais'),
	(57,'Belmonte'),
	(58,'Castelo Branco'),
	(59,'Covilhã'),
	(60,'Fundão'),
	(61,'Idanha-a-Nova'),
	(62,'Oleiros'),
	(63,'Penamacor'),
	(64,'Proença-a-Nova'),
	(65,'Sertã'),
	(66,'Vila de Rei'),
	(67,'Vila velha de Rodão'),
	(68,'Arganil'),
	(69,'Cantanhede'),
	(70,'Coimbra'),
	(71,'Condeixa-a-Nova'),
	(72,'Figueira da Foz'),
	(73,'Góis'),
	(74,'Lousã'),
	(75,'Mira'),
	(76,'Miranda do Corvo'),
	(77,'Montemor-o-Velho'),
	(78,'Oliveira do Hospital'),
	(79,'Pampilhosa da Serra'),
	(80,'Penacova'),
	(81,'Penela'),
	(82,'Soure'),
	(83,'Tábua'),
	(84,'Vila Nova de Poiares'),
	(85,'Alandroal'),
	(86,'Arraiolos'),
	(87,'Borba'),
	(88,'Estremoz'),
	(89,'Évora'),
	(90,'Montemor-o-Novo'),
	(91,'Mora'),
	(92,'Mourão'),
	(93,'Portel'),
	(94,'Redondo'),
	(95,'Reguengos de Monsaraz'),
	(96,'Vendas Novas'),
	(97,'Viana do Alentejo'),
	(98,'Vila Viçosa'),
	(99,'Albufeira'),
	(100,'Alcoutim'),
	(101,'Aljezur'),
	(102,'Castro Marim'),
	(103,'Faro'),
	(104,'Lagoa (Algarve)'),
	(105,'Lagos'),
	(106,'Loulé'),
	(107,'Monchique'),
	(108,'Olhão'),
	(109,'Portimão'),
	(110,'São Brás de Alportel'),
	(111,'Silves'),
	(112,'Tavira'),
	(113,'Vila do Bispo'),
	(114,'Vila real de Santo António'),
	(115,'Aguiar da Beira'),
	(116,'Almeida'),
	(117,'Celorico da Beira'),
	(118,'Figueira de Castelo Rodrigo'),
	(119,'Fornos de Algodres'),
	(120,'Gouveia'),
	(121,'Guarda'),
	(122,'Meda'),
	(123,'Pinhel'),
	(124,'Sabugal'),
	(125,'Seia'),
	(126,'Trancoso'),
	(127,'Vila Nova de Foz Côa'),
	(128,'Alcobaça'),
	(129,'Alvaiázere'),
	(130,'Ansião'),
	(131,'Batalha'),
	(132,'Bombarral'),
	(133,'Caldas da Rainha'),
	(134,'Castanheira de Pêra'),
	(135,'Figueiró dos Vinhos'),
	(136,'Leiria'),
	(137,'Marinha Grande'),
	(138,'Nazaré'),
	(139,'Óbidos'),
	(140,'Peniche'),
	(141,'Pombal'),
	(142,'Porto de Mós'),
	(143,'Alenquer'),
	(144,'Amadora'),
	(145,'Arruda dos Vinhos'),
	(146,'Azambuja'),
	(147,'Cadaval'),
	(148,'Cascais'),
	(149,'Lisboa'),
	(150,'Loures'),
	(151,'Lourinhã'),
	(152,'Mafra'),
	(153,'Odivelas'),
	(154,'Oeiras'),
	(155,'Sintra'),
	(156,'Sobral de Monte Agraço'),
	(157,'Torres Vedras'),
	(158,'Vila Franca de Xira'),
	(159,'Alter do Chão'),
	(160,'Arronches'),
	(161,'Avis'),
	(162,'Campo Maior'),
	(163,'Crato'),
	(164,'Elvas'),
	(165,'Fronteira'),
	(166,'Gavião'),
	(167,'Monforte'),
	(168,'Nisa'),
	(169,'Ponte de Sor'),
	(170,'Portalegre'),
	(171,'Sousel'),
	(172,'Amarante'),
	(173,'Baião'),
	(174,'Felgueiras'),
	(175,'Gondomar'),
	(176,'Lousada'),
	(177,'Maia'),
	(178,'Marco de Canaveses'),
	(179,'Matosinhos'),
	(180,'Paços de Ferreira'),
	(181,'Paredes'),
	(182,'Penafiel'),
	(183,'Porto'),
	(184,'Póvoa de Varzim'),
	(185,'Santo Tirso'),
	(186,'Trofa'),
	(187,'Valongo'),
	(188,'Vila do Conde'),
	(189,'Vila Nova de Gaia'),
	(190,'Calheta (Madeira)'),
	(191,'Câmara de Lobos'),
	(192,'Funchal'),
	(193,'Machico'),
	(194,'Ponta do Sol'),
	(195,'Ribeira Brava'),
	(196,'Santa Cruz'),
	(197,'Santana'),
	(198,'São Vicente'),
	(199,'Angra do Heroísmo'),
	(200,'Ponta Delgada'),
	(201,'Povoação'),
	(202,'Praia da Vitória'),
	(203,'Ribeira Grande'),
	(204,'Vila Franca do Campo'),
	(205,'Abrantes'),
	(206,'Alcanena'),
	(207,'Almeirim'),
	(208,'Alpiarça'),
	(209,'Benavente'),
	(210,'Cartaxo'),
	(211,'Chamusca'),
	(212,'Constância'),
	(213,'Coruche'),
	(214,'Entroncamento'),
	(215,'Ferreira do Zêzere'),
	(216,'Golegã'),
	(217,'Mação'),
	(218,'Ourém'),
	(219,'Rio Maior'),
	(220,'Salvaterra de Magos'),
	(221,'Santarém'),
	(222,'Sardoal'),
	(223,'Tomar'),
	(224,'Torres Novas'),
	(225,'Vila Nova da Barquinha'),
	(226,'Alcácer do Sal'),
	(227,'Alcochete'),
	(228,'Almada'),
	(229,'Barreiro'),
	(230,'Grândola'),
	(231,'Montijo'),
	(232,'Palmela'),
	(233,'Santiago do Cacém'),
	(234,'Seixal'),
	(235,'Sesimbra'),
	(236,'Setúbal'),
	(237,'Sines'),
	(238,'Arcos de Valdevez'),
	(239,'Caminha'),
	(240,'Melgaço'),
	(241,'Monção'),
	(242,'Paredes de Coura'),
	(243,'Ponte da Barca'),
	(244,'Ponte de Lima'),
	(245,'Valença'),
	(246,'Viana do Castelo'),
	(247,'Vila Nova de Cerveira'),
	(248,'Alijó'),
	(249,'Boticas'),
	(250,'Chaves'),
	(251,'Mesão Frio'),
	(252,'Mondim de Basto'),
	(253,'Montalegre'),
	(254,'Murça'),
	(255,'Peso da Régua'),
	(256,'Ribeira de Pena'),
	(257,'Sabrosa'),
	(258,'Santa Marta de Penaguião'),
	(259,'Valpaços'),
	(260,'Vila Pouca de Aguiar'),
	(261,'Vila Real'),
	(262,'Armamar'),
	(263,'Carregal do Sal'),
	(264,'Castro Daire'),
	(265,'Cinfães'),
	(266,'Lamego'),
	(267,'Mangualde'),
	(268,'Moimenta da Beira'),
	(269,'Mortágua'),
	(270,'Nelas'),
	(271,'Oliveira de Frades'),
	(272,'Penalva do Castelo'),
	(273,'Penedono'),
	(274,'Resende'),
	(275,'Santa Comba Dão'),
	(276,'São João da Pesqueira'),
	(277,'São Pedro do Sul'),
	(278,'Sátão'),
	(279,'Sernancelhe'),
	(280,'Tabuaço'),
	(281,'Tarouca'),
	(282,'Tondela'),
	(283,'Vila Nova de paiva'),
	(284,'Viseu'),
	(285,'Vouzela');

/*!40000 ALTER TABLE `regions` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table specialities
# ------------------------------------------------------------



LOCK TABLES `specialities` WRITE;
/*!40000 ALTER TABLE `specialities` DISABLE KEYS */;

INSERT INTO `specialities` (`speciality_id`, `locale`, `specname`)
VALUES
	(1,'pt_PT','Anatomia Patológica'),
	(2,'pt_PT','Angiografia'),
	(3,'pt_PT','Biópsias'),
	(4,'pt_PT','Cardiologia'),
	(5,'pt_PT','Cardiologia Pediátrica'),
	(6,'pt_PT','Centro de Cirurgia Ambulatória'),
	(7,'pt_PT','Centro Ótico'),
	(8,'pt_PT','Cirurgia Cárdio-Torácica'),
	(9,'pt_PT','Cirurgia Geral'),
	(10,'pt_PT','Cirurgia Maxilo-Facial'),
	(11,'pt_PT','Cirurgia Pediátrica'),
	(12,'pt_PT','Cirurgia Plástica e Reconstrutiva'),
	(13,'pt_PT','Clínica Geral'),
	(14,'pt_PT','Densitometria Óssea'),
	(15,'pt_PT','Dermato-Venereologia'),
	(16,'pt_PT','Doppler'),
	(17,'pt_PT','Ecotomografia'),
	(18,'pt_PT','Endocrinologia'),
	(19,'pt_PT','Estomatologia'),
	(20,'pt_PT','Exames de Otorrinolaringologia'),
	(21,'pt_PT','Ginecologia'),
	(22,'pt_PT','Ginecologia - Obstetrícia'),
	(23,'pt_PT','Hematologia'),
	(24,'pt_PT','Hemodinâmica - Cardiologia Intervenção'),
	(25,'pt_PT','Hospital Privado'),
	(26,'pt_PT','Implantologia'),
	(27,'pt_PT','Imuno - Alergologia'),
	(28,'pt_PT','Imuno - Hemoterapia'),
	(29,'pt_PT','Laboratório de Análises Clínicas'),
	(30,'pt_PT','Mamografia'),
	(31,'pt_PT','Medicina Dentária'),
	(32,'pt_PT','Medicina Física e de Reabilitação'),
	(33,'pt_PT','Medicina Interna'),
	(34,'pt_PT','Medicina Nuclear'),
	(35,'pt_PT','Nefrologia'),
	(36,'pt_PT','Neuro - Cirurgia'),
	(37,'pt_PT','Neurologia'),
	(38,'pt_PT','Neurorradiologia'),
	(39,'pt_PT','Oftalmologia'),
	(40,'pt_PT','Oncologia'),
	(41,'pt_PT','Ortopedia'),
	(42,'pt_PT','Otorrinolaringologia'),
	(43,'pt_PT','Pediatria'),
	(44,'pt_PT','Pedo - Psiquiatria'),
	(45,'pt_PT','Pneumologia'),
	(46,'pt_PT','Próteses e Ortóteses'),
	(47,'pt_PT','Psicologia'),
	(48,'pt_PT','Psiquiatria'),
	(49,'pt_PT','Quimioterapia'),
	(50,'pt_PT','Radiologia (RX)'),
	(51,'pt_PT','Radioterapia'),
	(52,'pt_PT','Rastreio Pré-Natal'),
	(53,'pt_PT','Ressonância Magnética'),
	(54,'pt_PT','Reumatologia'),
	(55,'pt_PT','Sala de Partos'),
	(56,'pt_PT','Serviço de Atendimento Permanente'),
	(57,'pt_PT','Serviço de Atendimento Permanente Pediátrico'),
	(58,'pt_PT','Serviços Cárdio - Vasculares'),
	(59,'pt_PT','Serviços de Nefrologia'),
	(60,'pt_PT','Serviço de Neurofisiologia'),
	(61,'pt_PT','Serviço de Urgência'),
	(62,'pt_PT','Serviço de Urgência Pediátrica'),
	(63,'pt_PT','Serviço de Urologia'),
	(64,'pt_PT','Serviços Especiais de Dermato - Venereologia'),
	(65,'pt_PT','Serviços Especiais de Gastrenterologia'),
	(66,'pt_PT','Serviços Especiais de Imuno-Alergologia'),
	(67,'pt_PT','Serviços Especiais de Oftalmologia'),
	(68,'pt_PT','Serviços Especiais de Ortopedia'),
	(69,'pt_PT','Serviços Especiais de Pneumologia'),
	(70,'pt_PT','Serviços Especiais de Reumatologia'),
	(71,'pt_PT','Serviços Especiais em Cirurgia Vascular'),
	(72,'pt_PT','Serviços Especiais Ginecologia - Obstetrícia'),
	(73,'pt_PT','TAC'),
	(74,'pt_PT','Urologia');

/*!40000 ALTER TABLE `specialities` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table specialities_descriptions
# ------------------------------------------------------------



LOCK TABLES `specialities_descriptions` WRITE;
/*!40000 ALTER TABLE `specialities_descriptions` DISABLE KEYS */;

INSERT INTO `specialities_descriptions` (`description_id`, `speciality_id`)
VALUES
	(1,1);

/*!40000 ALTER TABLE `specialities_descriptions` ENABLE KEYS */;
UNLOCK TABLES;


# Dump of table specialitydescription
# ------------------------------------------------------------



LOCK TABLES `specialitydescription` WRITE;
/*!40000 ALTER TABLE `specialitydescription` DISABLE KEYS */;

INSERT INTO `specialitydescription` (`description_id`, `description_text`)
VALUES
	(1,'Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor i');

/*!40000 ALTER TABLE `specialitydescription` ENABLE KEYS */;
UNLOCK TABLES;



/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
