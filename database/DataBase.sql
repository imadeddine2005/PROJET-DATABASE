-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: internship_db
-- ------------------------------------------------------
-- Server version	9.5.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ '7a350a45-bffc-11f0-bf67-38f3ab1ee497:1-114';

--
-- Table structure for table `internships`
--

DROP TABLE IF EXISTS `internships`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `internships` (
  `id` int NOT NULL AUTO_INCREMENT,
  `company` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `end_date` date NOT NULL,
  `note` double DEFAULT NULL,
  `phone` varchar(255) NOT NULL,
  `report_file_path` varchar(255) DEFAULT NULL,
  `start_date` date NOT NULL,
  `subject` varchar(2000) DEFAULT NULL,
  `supervisor` varchar(255) NOT NULL,
  `student_id` int NOT NULL,
  `status` varchar(20) NOT NULL,
  `remarque` varchar(1000) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKmdf8pa4y18f6c5oakqx8kpgv1` (`student_id`),
  CONSTRAINT `FKmdf8pa4y18f6c5oakqx8kpgv1` FOREIGN KEY (`student_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=36 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `internships`
--

LOCK TABLES `internships` WRITE;
/*!40000 ALTER TABLE `internships` DISABLE KEYS */;
INSERT INTO `internships` VALUES (4,'jesa','okratiimad9@gmail.com','2026-01-06',NULL,'+212718181333','uploads/reports/a8c99ed9-0b35-404e-80cf-f19db0622a2f.pdf','2026-01-05','Auction platform','hicham',1,'EN_ATTENTE',NULL),(5,'ocp','okratiimad10@gmail.com','2026-01-07',99,'+212652571989',NULL,'2025-12-29','tets','ahmed',1,'APPROUVE',NULL),(6,'test','okratiimad10@gmail.com','2026-01-05',NULL,'+212652571989','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-12-29','test','test',1,'DESAPPROUVE','gorriger\r\n'),(7,'OCP Group','contact@ocpgroup.ma','2025-09-30',85.5,'+212 522230025','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-07-01','D??veloppement application web gestion ressources mini??res','Dr. Fatima Zahra Bennani',5,'APPROUVE',NULL),(8,'Maroc Telecom','recrutement@iam.ma','2025-09-15',NULL,'+212 537719000','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-15','Optimisation r??seaux t??l??communication 5G','Youssef Alami',6,'EN_ATTENTE',NULL),(9,'BMCE Bank','stages@bmcebank.ma','2025-10-15',92,'+212 522204800','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-07-15','D??veloppement syst??me gestion bancaire s??curis??','Nadia Berrada',7,'APPROUVE',NULL),(10,'Dell Technologies','careers.morocco@dell.com','2025-08-31',NULL,'+212 522957500','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-01','Intelligence artificielle pour analyse de donn??es massives','Hassan Tazi',8,'DESAPPROUVE','Les informations sur encadrant sont incompl??tes. Veuillez fournir plus de d??tails.'),(11,'Capgemini Maroc','morocco@capgemini.com','2025-09-30',88.5,'+212 522990000','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-07-01','Migration vers le cloud et DevOps','Laila Hammoudi',9,'APPROUVE',NULL),(12,'Groupe CDG','rh@cdg.ma','2025-09-20',NULL,'+212 537669600','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-20','D??veloppement plateforme gestion des investissements','Omar Bennani',10,'EN_ATTENTE',NULL),(13,'ONCF','recrutement@oncf.ma','2025-10-10',90,'+212 537774747','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-07-10','Syst??me gestion trafic ferroviaire intelligent','Samira Alaoui',11,'APPROUVE',NULL),(14,'Attijariwafa Bank','recrutement@attijariwafa.com','2025-09-15',87,'+212 522298888','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-15','Application mobile pour la banque digitale','Karim Bennani',12,'APPROUVE',NULL),(15,'Royal Air Maroc','careers@royalairmaroc.com','2025-10-05',NULL,'+212 522489797','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-07-05','Syst??me r??servation et gestion des vols','Amina Lahlou',13,'EN_ATTENTE',NULL),(16,'Microsoft Maroc','morocco@microsoft.com','2025-09-10',93.5,'+212 522997000','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-10','D??veloppement sur Azure et IA cognitive','Hamza Belkadi',14,'APPROUVE',NULL),(17,'Orange Maroc','recrutement@orange.ma','2025-09-30',NULL,'+212 800101010','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-07-01','Cybers??curit?? et protection des donn??es','Soumia Cherkaoui',15,'EN_ATTENTE',NULL),(18,'Soci??t?? G??n??rale Maroc','recrutement@sgmaroc.com','2025-09-25',89,'+212 522438888','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-25','Blockchain et finance d??centralis??e','Reda Lamrani',16,'APPROUVE',NULL),(19,'HP Morocco','morocco.careers@hp.com','2025-10-15',NULL,'+212 522958500','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-07-15','IoT et industrie 4.0','Malika Douiri',17,'DESAPPROUVE','Le sujet du stage ne correspond pas ?? votre formation.'),(20,'Accenture Maroc','morocco@accenture.com','2025-09-05',91.5,'+212 522430000','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-05','Transformation digitale et consulting IT','Younes Benjelloun',18,'APPROUVE',NULL),(21,'Inwi','careers@inwi.ma','2025-10-20',NULL,'+212 529001000','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-07-20','Big Data et analytics pour les t??l??coms','Samira Benmoussa',19,'EN_ATTENTE',NULL),(22,'CIH Bank','rh@cihbank.ma','2025-09-18',86,'+212 522479000','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-18','D??veloppement API REST et microservices','Hicham Alami',20,'APPROUVE',NULL),(23,'BMCI','recrutement@bmci.ma','2025-10-08',94,'+212 522468222','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-07-08','Machine Learning pour d??tection de fraude','Loubna Idrissi',21,'APPROUVE',NULL),(24,'Managem Group','contact@managemgroup.com','2025-09-28',NULL,'+212 522233800','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-28','Gestion ressources et optimisation logistique','Khalid Essaidi',22,'EN_ATTENTE',NULL),(25,'IBM Maroc','morocco@ibm.com','2025-09-12',95.5,'+212 522429600','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-12','Watson AI et cognitive computing','Karim Chakir',23,'APPROUVE',NULL),(26,'Huawei Maroc','morocco@huawei.com','2025-10-03',NULL,'+212 522950000','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-07-03','R??seaux 5G et technologies de pointe','Mehdi Boussetta',24,'EN_ATTENTE',NULL),(27,'Wafasalaf','recrutement@wafasalaf.ma','2025-09-22',88,'+212 522296900','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-22','Fintech et cr??dit digital','Rachida Amrani',25,'APPROUVE',NULL),(28,'Deloitte Maroc','morocco@deloitte.com','2025-10-18',NULL,'+212 522980000','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-07-18','Audit IT et gouvernance des syst??mes','Youssef Kettani',26,'DESAPPROUVE','Les dates de stage ne sont pas coh??rentes avec le calendrier acad??mique.'),(29,'Ericsson Maroc','morocco@ericsson.com','2025-09-08',90.5,'+212 522428800','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-08','Solutions r??seau et virtualisation','Laila Rachidi',27,'APPROUVE',NULL),(30,'PwC Maroc','morocco@pwc.com','2025-10-25',NULL,'+212 522999800','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-07-25','Consulting en transformation digitale','Hassan Filali',28,'EN_ATTENTE',NULL),(31,'Cr??dit du Maroc','recrutement@cdm.co.ma','2025-09-16',87.5,'+212 522477000','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-16','Application mobile et web banking','Sanaa Benkirane',29,'APPROUVE',NULL),(32,'Cisco Maroc','morocco@cisco.com','2025-10-12',92.5,'+212 522489000','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-07-12','Architecture r??seau et s??curit??','Mohamed Tazi',30,'APPROUVE',NULL),(33,'SAP Maroc','morocco@sap.com','2025-09-30',NULL,'+212 522420000','uploads/reports/3b818edc-0a65-4ba1-9bb7-5e6c3a5b7ba2.pdf','2025-06-30','ERP et syst??mes de gestion int??gr??s','Fatima Zahra Alaoui',31,'EN_ATTENTE',NULL),(34,'oracle','okratiimad9@gmail.com','2026-01-08',99,'+212718181333','uploads/reports/a0f2ad29-d65a-430d-89fa-b070d6d90f5e.pdf','2026-01-05','test','test',1,'APPROUVE',NULL),(35,'OCP','okratiimad9@gmail.com','2026-01-08',NULL,'+212654923233','uploads/reports/0ef10ca7-594e-445e-93c2-a6bd8065e25e.pdf','2025-12-29','test','test',1,'EN_ATTENTE',NULL);
/*!40000 ALTER TABLE `internships` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` int NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `email` varchar(100) NOT NULL,
  `full_name` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `updated_at` datetime(6) DEFAULT NULL,
  `user_type` varchar(31) NOT NULL,
  `department` varchar(100) DEFAULT NULL,
  `specialization` varchar(50) DEFAULT NULL,
  `year` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK6dotkott2kjsp8vw4d0m25fb7` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=35 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2026-01-08 18:13:21.739000','okratiimad9@gmail.com','IMAD EDDINE OUKRATI','$2a$10$d3ewtoEZmpVVNr9XMUNvxuvQaPNOPWNo9U/VC4SFyZpZ.hRUL.Jje','2026-01-08 18:13:21.739000','STUDENT',NULL,NULL,'IAGI2'),(4,'2026-01-08 18:55:44.264000','prof1@gmail.com','prof1','$2a$10$CfBqyjY32caflO6MvlOmvuLFs6tnOUSmu.Nf/678uaKRF2u5Icxe.','2026-01-08 18:55:44.265000','PROFESSOR',NULL,NULL,NULL),(5,NULL,'ahmed.benjelloun@student.ma','Ahmed Benjelloun','$2a$10$dummyPasswordHash1234567890',NULL,'Student',NULL,'IAGI','IAGI1'),(6,NULL,'salma.idrissi@student.ma','Salma Idrissi','$2a$10$dummyPasswordHash1234567891',NULL,'Student',NULL,'IAGI','IAGI1'),(7,NULL,'karim.elfassi@student.ma','Karim El Fassi','$2a$10$dummyPasswordHash1234567892',NULL,'Student',NULL,'IAGI','IAGI1'),(8,NULL,'zineb.amrani@student.ma','Zineb Amrani','$2a$10$dummyPasswordHash1234567893',NULL,'Student',NULL,'IAGI','IAGI1'),(9,NULL,'mehdi.zouani@student.ma','Mehdi Zouani','$2a$10$dummyPasswordHash1234567894',NULL,'Student',NULL,'IAGI','IAGI1'),(10,NULL,'leila.chahbi@student.ma','Leila Chahbi','$2a$10$dummyPasswordHash1234567895',NULL,'Student',NULL,'IAGI','IAGI1'),(11,NULL,'rachid.boujnane@student.ma','Rachid Boujnane','$2a$10$dummyPasswordHash1234567896',NULL,'Student',NULL,'IAGI','IAGI1'),(12,NULL,'imane.kortbi@student.ma','Imane Kortbi','$2a$10$dummyPasswordHash1234567897',NULL,'Student',NULL,'IAGI','IAGI1'),(13,NULL,'yassine.merabet@student.ma','Yassine Merabet','$2a$10$dummyPasswordHash1234567898',NULL,'Student',NULL,'IAGI','IAGI1'),(14,NULL,'fatima.kadiri@student.ma','Fatima Ezzahra Kadiri','$2a$10$dummyPasswordHash1234567899',NULL,'Student',NULL,'IAGI','IAGI2'),(15,NULL,'amine.hamdaoui@student.ma','Amine Hamdaoui','$2a$10$dummyPasswordHash1234567900',NULL,'Student',NULL,'IAGI','IAGI2'),(16,NULL,'nouha.taoufik@student.ma','Nouha Taoufik','$2a$10$dummyPasswordHash1234567901',NULL,'Student',NULL,'IAGI','IAGI2'),(17,NULL,'omar.filali@student.ma','Omar Filali','$2a$10$dummyPasswordHash1234567902',NULL,'Student',NULL,'IAGI','IAGI2'),(18,NULL,'khadija.mansouri@student.ma','Khadija Mansouri','$2a$10$dummyPasswordHash1234567903',NULL,'Student',NULL,'IAGI','IAGI2'),(19,NULL,'bilal.azizi@student.ma','Bilal Azizi','$2a$10$dummyPasswordHash1234567904',NULL,'Student',NULL,'IAGI','IAGI2'),(20,NULL,'malak.saidi@student.ma','Malak Saidi','$2a$10$dummyPasswordHash1234567905',NULL,'Student',NULL,'IAGI','IAGI2'),(21,NULL,'hamza.bennis@student.ma','Hamza Bennis','$2a$10$dummyPasswordHash1234567906',NULL,'Student',NULL,'IAGI','IAGI2'),(22,NULL,'sara.elmoussaoui@student.ma','Sara Elmoussaoui','$2a$10$dummyPasswordHash1234567907',NULL,'Student',NULL,'IAGI','IAGI2'),(23,NULL,'imad.ziani@student.ma','Imad Eddine Ziani','$2a$10$dummyPasswordHash1234567908',NULL,'Student',NULL,'IAGI','IAGI3'),(24,NULL,'houda.sekkat@student.ma','Houda Sekkat','$2a$10$dummyPasswordHash1234567909',NULL,'Student',NULL,'IAGI','IAGI3'),(25,NULL,'tarik.slaoui@student.ma','Tarik Slaoui','$2a$10$dummyPasswordHash1234567910',NULL,'Student',NULL,'IAGI','IAGI3'),(26,NULL,'meriem.benchekroun@student.ma','Meriem Benchekroun','$2a$10$dummyPasswordHash1234567911',NULL,'Student',NULL,'IAGI','IAGI3'),(27,NULL,'zakaria.bensaid@student.ma','Zakaria Bensaid','$2a$10$dummyPasswordHash1234567912',NULL,'Student',NULL,'IAGI','IAGI3'),(28,NULL,'nadia.ouazzani@student.ma','Nadia Ouazzani','$2a$10$dummyPasswordHash1234567913',NULL,'Student',NULL,'IAGI','IAGI3'),(29,NULL,'adil.berrada@student.ma','Adil Berrada','$2a$10$dummyPasswordHash1234567914',NULL,'Student',NULL,'IAGI','IAGI3'),(30,NULL,'asmae.boulahcen@student.ma','Asmae Boulahcen','$2a$10$dummyPasswordHash1234567915',NULL,'Student',NULL,'IAGI','IAGI3'),(31,NULL,'ismail.tounsi@student.ma','Ismail Tounsi','$2a$10$dummyPasswordHash1234567916',NULL,'Student',NULL,'IAGI','IAGI3'),(32,'2026-01-09 10:54:03.822000','ff@gmail.com','ffff','$2a$10$DHHo4ahA9LXRHCCqgQkn5uaH.e7JqEzeLP4Cz7l9BS8xHOziSu.vm','2026-01-09 10:54:03.822000','STUDENT',NULL,NULL,'IAGI2'),(33,'2026-01-09 10:55:57.953000','fff@gmail.com','fff123','$2a$10$4oYXaUKLV3q3ClUW.UrIZOJBGP/hirA5CX6vXBAxEU1sHwNBdZTPG','2026-01-09 10:55:57.953000','STUDENT',NULL,NULL,'IAGI2'),(34,'2026-01-09 10:58:14.768000','testf@gmail.com','testf','$2a$10$fu3E7VXhZVFnHSRLWD5b6.Ncn/e4dXX8gQd0S0Kb2.VIPTSyPmcSO','2026-01-09 10:58:14.768000','STUDENT',NULL,NULL,'IAGI2');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-01-09 13:26:12
