CREATE DATABASE IF NOT EXISTS IncidentApp;

CREATE TABLE IncidentApp.incidents (
    `incident_id` INT AUTO_INCREMENT,
    `title` VARCHAR(255),
    `description` VARCHAR(255),
    `severity` VARCHAR(255),
    `status` VARCHAR(255),
    `detected_at` DATETIME,
PRIMARY KEY (incident_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE IncidentApp.incident_events (
    `incident_event_id` INT AUTO_INCREMENT,
    `incident_id` INT,
    `event_type` VARCHAR(255),
    `description` VARCHAR(255),
    `occurred_at` DATETIME,
PRIMARY KEY (incident_event_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE IncidentApp.incident_assignments (
    `incident_assignment_id` INT AUTO_INCREMENT,
    `incident_id` INT,
    `assigned_to` VARCHAR(255),
    `assigned_at` DATETIME,
PRIMARY KEY (incident_assignment_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE IncidentApp.incident_resolutions (
    `incident_resolution_id` INT AUTO_INCREMENT,
    `incident_id` INT,
    `root_cause` VARCHAR(255),
    `resolution` VARCHAR(255),
    `resolved_at` DATETIME,
PRIMARY KEY (incident_resolution_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

USE drcvelocity;
