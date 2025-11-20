# Lead Management CRM Application

A comprehensive Customer Relationship Management system built with Java that helps businesses manage leads, track customer interactions, and analyze sales performance. This application demonstrates advanced object-oriented programming principles and database design concepts.

## 🚀 Features

### Core Functionality
- **Lead Management**: Add, view, and update customer leads with complete profiling
- **Product & Service Catalog**: Manage available products and services with pricing
- **Marketing Campaign Tracking**: Monitor campaign performance and ROI
- **Sales Reporting**: Generate comprehensive performance reports and analytics
- **Interactive Console Interface**: User-friendly menu-driven system

### Advanced Features
- **Lead Scoring System**: Prioritize leads based on engagement and potential
- **Status Tracking**: Monitor lead progression (New → Contacted → Converted → Lost)
- **Source Analytics**: Track lead sources (Telemarketing, Social Media, Conference)
- **Conversion Rate Calculation**: Automated performance metrics
- **Persistent Data Simulation**: In-memory data management with initialization

## 🛠 Technologies Used

### Backend & Core
- **Java 8+**: Core application logic and object-oriented design
- **OOP Principles**: Inheritance, encapsulation, polymorphism, abstraction
- **Collections Framework**: ArrayList, HashMap for efficient data management
- **Java Utilities**: Scanner, Random, Date formatting

### Database & Architecture
- **SQL Database Design**: Comprehensive relational database schema
- **Data Modeling**: Normalized table structures with proper relationships
- **Entity-Relationship Design**: Customer, Product, Service, Campaign entities

### Development Practices
- **Modular Architecture**: Separated concerns with dedicated entity classes
- **Code Reusability**: Generic methods for common operations
- **Error Handling**: Robust input validation and error management

## 📁 Project Structure

LeadManagementCRM/
├── src/
│ ├── LeadManagementCRM.java # Main application class with business logic
│ ├── Customer.java # Customer entity with lead management
│ ├── ProductLine.java # Product catalog management
│ ├── ServiceOffering.java # Service offerings and pricing
│ └── MarketingCampaign.java # Marketing campaign tracking
├── database/
│ └── crm_database_schema.sql # Complete SQL database schema
├── docs/
│ └── FEATURES.md # Detailed feature documentation
├── README.md # Project documentation (this file)
└── .gitignore # Git exclusion rules
text


## 🏗 System Architecture

### Entity Relationships

Customer (1) ←---→ (1) ProductLine
↑ ↑
| |
↓ ↓
MarketingCampaign → ServiceOffering
text


### Key Entities
- **Customer**: Central entity storing lead information, preferences, and engagement history
- **ProductLine**: Product catalog with pricing, inventory, and descriptions
- **ServiceOffering**: Service catalog with types, locations, and pricing
- **MarketingCampaign**: Campaign tracking with budgets, timelines, and targets

## 💻 Installation & Usage

### Prerequisites
- Java JDK 8 or higher
- Git (for version control)
- SQL Database (MySQL/SQL Server for full implementation)

### Quick Start
1. **Clone the repository**:
   ```bash
   git clone https://github.com/smangeldarr990/LeadManagementCRM.git
   cd LeadManagementCRM

Compile all Java files:
bash

javac src/*.java

Run the application:
bash

java -cp src LeadManagementCRM
