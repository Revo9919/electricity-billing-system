-- Creates the electricitydb database. Run: mysql -u root -p < database/schema.sql
CREATE DATABASE IF NOT EXISTS electricitydb CHARACTER SET utf8mb4;
USE electricitydb;

CREATE TABLE `customer` (
  `ID` int NOT NULL,
  `Balance` float NOT NULL,
  `email` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `fullName` varchar(30) NOT NULL,
  `gender` char(20) NOT NULL,
  `phone` int NOT NULL,
  PRIMARY KEY (`ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `admin` (
  `ID` int NOT NULL,
  `AdminSalary` float NOT NULL,
  `email` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `fullName` varchar(30) NOT NULL,
  `gender` char(20) NOT NULL,
  `phone` int NOT NULL,
  PRIMARY KEY (`ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `utilitycompany` (
  `UtilityCompanyID` int NOT NULL,
  `password` varchar(255) NOT NULL,
  PRIMARY KEY (`UtilityCompanyID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `balance` (
  `BalanceID` int NOT NULL,
  `Customer` int NOT NULL,
  `CurrentBalance` float NOT NULL,
  `RewardBalance` float NOT NULL,
  PRIMARY KEY (`BalanceID`),
  KEY `Customer` (`Customer`),
  CONSTRAINT `balance_ibfk_1` FOREIGN KEY (`Customer`) REFERENCES `customer` (`ID`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `bill` (
  `BillID` int NOT NULL,
  `CalculationStrategy` int NOT NULL,
  `PaymentDeadline` varchar(30) NOT NULL,
  `IssueDate` datetime NOT NULL,
  `Meter` int NOT NULL,
  `Customer` int NOT NULL,
  `Discount` float NOT NULL,
  `ExtraCharges` float NOT NULL,
  `BillAmount` float NOT NULL,
  PRIMARY KEY (`BillID`),
  KEY `Customer` (`Customer`),
  CONSTRAINT `bill_ibfk_1` FOREIGN KEY (`Customer`) REFERENCES `customer` (`ID`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `meter` (
  `MeterID` int NOT NULL,
  `State` varchar(30) NOT NULL,
  `StreetName` varchar(30) NOT NULL,
  `BuildingNum` varchar(30) NOT NULL,
  `ApartmentNum` int NOT NULL,
  `Owner` int NOT NULL,
  `MeterReading` float NOT NULL,
  `MeterRate` float NOT NULL,
  PRIMARY KEY (`MeterID`),
  KEY `Owner` (`Owner`),
  CONSTRAINT `meter_ibfk_1` FOREIGN KEY (`Owner`) REFERENCES `customer` (`ID`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `opinion` (
  `opinionID` int NOT NULL,
  `opiniontype` varchar(30) NOT NULL,
  `customerID` int NOT NULL,
  PRIMARY KEY (`opinionID`),
  KEY `customerID` (`customerID`),
  CONSTRAINT `opinion_ibfk_1` FOREIGN KEY (`customerID`) REFERENCES `customer` (`ID`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

