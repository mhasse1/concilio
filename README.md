# Concilio

An evacuee shelter management and reconciliation system built as a team project for **CMSC 4375 — Software Engineering** at [Benedictine University](https://ben.edu) (c. 2009).

## Overview

Concilio manages evacuee information across two shelter database systems:

- **AGS** (Assistance to Golfahs System) — primary shelter/evacuee management
- **DGS** (Disaster General System) — alternate shelter/evacuee management

The system provides tools for importing evacuee records, generating match reports to identify potential duplicates, and reconciling data between the two systems.

## Project Structure

The `workspace/` directory contains seven Eclipse projects:

| Project | Description |
|---------|-------------|
| **AGS** | Core AGS shelter and evacuee management |
| **DGS** | Core DGS shelter and evacuee management with tabbed Swing GUI |
| **AGSMenu** | Launcher/menu interface that ties the AGS tools together |
| **AGSImport** | Imports evacuee data into the AGS system |
| **AGSGenMatchReport** | Generates match reports to find duplicate evacuee records |
| **DGSCFImport** | Imports control files into the DGS system |
| **DGSExract** | Extracts evacuee data from the DGS system |

## Tech Stack

- **Language:** Java
- **GUI:** Swing
- **Database:** PostgreSQL (via JDBC)
- **IDE:** Eclipse

## Setup

1. Import the projects under `workspace/` into Eclipse
2. Add the PostgreSQL JDBC driver to each project's classpath
3. Create a `concilio_v1` PostgreSQL database
4. Update the credentials in each project's `DB.java`

## Note

This is archived coursework and is not maintained. It is preserved here for reference.
