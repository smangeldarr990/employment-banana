import java.util.*;
import java.text.SimpleDateFormat;

public class LeadManagementCRM {
    // Simple in-memory database using ArrayLists
    private static ArrayList<Customer> customers = new ArrayList<>();
    private static ArrayList<ProductLine> products = new ArrayList<>();
    private static ArrayList<ServiceOffering> services = new ArrayList<>();
    private static ArrayList<MarketingCampaign> campaigns = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        initializeSampleData();
        showMainMenu();
    }
    
    public static void showMainMenu() {
        while (true) {
            System.out.println("\n=== LEAD MANAGEMENT CRM ===");
            System.out.println("1. Add New Lead");
            System.out.println("2. View All Leads");
            System.out.println("3. Update Lead Status");
            System.out.println("4. View Products/Services");
            System.out.println("5. View Marketing Campaigns");
            System.out.println("6. Generate Report");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1: addNewLead(); break;
                case 2: viewAllLeads(); break;
                case 3: updateLeadStatus(); break;
                case 4: viewProductsServices(); break;
                case 5: viewCampaigns(); break;
                case 6: generateReport(); break;
                case 7: 
                    System.out.println("Thank you for using CRM!");
                    return;
                default: 
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
    
    public static void addNewLead() {
        System.out.println("\n=== ADD NEW LEAD ===");
        
        System.out.print("Customer Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        
        System.out.print("Location: ");
        String location = scanner.nextLine();
        
        System.out.println("Available Products:");
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i).name);
        }
        System.out.print("Choose product (1-" + products.size() + "): ");
        int productChoice = scanner.nextInt() - 1;
        
        System.out.println("Available Services:");
        for (int i = 0; i < services.size(); i++) {
            System.out.println((i + 1) + ". " + services.get(i).name);
        }
        System.out.print("Choose service (1-" + services.size() + "): ");
        int serviceChoice = scanner.nextInt() - 1;
        scanner.nextLine();
        
        System.out.println("Lead Sources:");
        System.out.println("1. Telemarketing");
        System.out.println("2. Social Media");
        System.out.println("3. Conference");
        System.out.print("Choose lead source (1-3): ");
        int sourceChoice = scanner.nextInt();
        String leadSource = getLeadSource(sourceChoice);
        
        System.out.print("Lead Score (1-100): ");
        int leadScore = scanner.nextInt();
        scanner.nextLine();
        
        Customer newCustomer = new Customer(
            name, email, phone, location,
            products.get(productChoice),
            services.get(serviceChoice),
            leadSource, leadScore
        );
        
        customers.add(newCustomer);
        System.out.println("✓ Lead added successfully! ID: " + newCustomer.id);
    }
    
    public static void viewAllLeads() {
        System.out.println("\n=== ALL LEADS ===");
        if (customers.isEmpty()) {
            System.out.println("No leads found.");
            return;
        }
        
        for (Customer customer : customers) {
            System.out.println("ID: " + customer.id);
            System.out.println("Name: " + customer.name);
            System.out.println("Email: " + customer.email);
            System.out.println("Status: " + customer.status);
            System.out.println("Lead Score: " + customer.leadScore);
            System.out.println("Source: " + customer.leadSource);
            System.out.println("Product: " + customer.interestedProduct.name);
            System.out.println("Service: " + customer.interestedService.name);
            System.out.println("Date Created: " + customer.dateCreated);
            System.out.println("------------------------");
        }
    }
    
    public static void updateLeadStatus() {
        System.out.println("\n=== UPDATE LEAD STATUS ===");
        viewAllLeads();
        
        if (customers.isEmpty()) return;
        
        System.out.print("Enter Lead ID to update: ");
        int leadId = scanner.nextInt();
        scanner.nextLine();
        
        Customer customer = findCustomerById(leadId);
        if (customer == null) {
            System.out.println("Lead not found!");
            return;
        }
        
        System.out.println("Current Status: " + customer.status);
        System.out.println("New Status Options:");
        System.out.println("1. New");
        System.out.println("2. Contacted");
        System.out.println("3. Converted");
        System.out.println("4. Lost");
        System.out.print("Choose new status (1-4): ");
        int statusChoice = scanner.nextInt();
        
        switch (statusChoice) {
            case 1: customer.status = "New"; break;
            case 2: customer.status = "Contacted"; break;
            case 3: customer.status = "Converted"; break;
            case 4: customer.status = "Lost"; break;
            default: 
                System.out.println("Invalid status!");
                return;
        }
        
        System.out.println("✓ Lead status updated successfully!");
    }
    
    public static void viewProductsServices() {
        System.out.println("\n=== PRODUCTS ===");
        for (ProductLine product : products) {
            System.out.println(product.code + " - " + product.name);
            System.out.println("  Description: " + product.description);
            System.out.println("  Price: R" + product.price);
            System.out.println("  Quantity: " + product.quantity);
            System.out.println();
        }
        
        System.out.println("=== SERVICES ===");
        for (ServiceOffering service : services) {
            System.out.println(service.name + " (" + service.type + ")");
            System.out.println("  Location: " + service.location);
            System.out.println("  Price: R" + service.price);
            System.out.println();
        }
    }
    
    public static void viewCampaigns() {
        System.out.println("\n=== MARKETING CAMPAIGNS ===");
        for (MarketingCampaign campaign : campaigns) {
            System.out.println(campaign.name);
            System.out.println("  Location: " + campaign.location);
            System.out.println("  Target: " + campaign.targetAudience);
            System.out.println("  Dates: " + campaign.startDate + " to " + campaign.endDate);
            System.out.println("  Budget: R" + campaign.budget);
            System.out.println();
        }
    }
    
    public static void generateReport() {
        System.out.println("\n=== CRM REPORT ===");
        System.out.println("Total Leads: " + customers.size());
        
        Map<String, Integer> statusCount = new HashMap<>();
        Map<String, Integer> sourceCount = new HashMap<>();
        
        for (Customer customer : customers) {
            statusCount.put(customer.status, statusCount.getOrDefault(customer.status, 0) + 1);
            sourceCount.put(customer.leadSource, sourceCount.getOrDefault(customer.leadSource, 0) + 1);
        }
        
        System.out.println("\nLeads by Status:");
        for (Map.Entry<String, Integer> entry : statusCount.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
        
        System.out.println("\nLeads by Source:");
        for (Map.Entry<String, Integer> entry : sourceCount.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
        
        // Calculate conversion rate
        int converted = statusCount.getOrDefault("Converted", 0);
        double conversionRate = customers.size() > 0 ? (converted * 100.0 / customers.size()) : 0;
        System.out.printf("\nConversion Rate: %.2f%%\n", conversionRate);
    }
    
    // Helper methods
    private static String getLeadSource(int choice) {
        switch (choice) {
            case 1: return "Telemarketing";
            case 2: return "Social Media";
            case 3: return "Conference";
            default: return "Telemarketing";
        }
    }
    
    private static Customer findCustomerById(int id) {
        for (Customer customer : customers) {
            if (customer.id == id) {
                return customer;
            }
        }
        return null;
    }
    
    public static void initializeSampleData() {
        // Initialize products
        products.add(new ProductLine("PL001", "Enterprise Software", 
            "Comprehensive business management software", 50000.00, 10));
        products.add(new ProductLine("PL002", "Cloud Storage", 
            "Secure cloud storage solutions", 7500.00, 50));
        products.add(new ProductLine("PL003", "Cybersecurity Suite", 
            "Advanced security protection suite", 25000.00, 20));
        
        // Initialize services
        services.add(new ServiceOffering("IT Consulting", "Consulting", 
            "Johannesburg", 15000.00));
        services.add(new ServiceOffering("System Implementation", "Implementation", 
            "Pretoria", 8500.00));
        services.add(new ServiceOffering("24/7 Support", "Support", 
            "Durban", 30000.00));
        
        // Initialize campaigns
        campaigns.add(new MarketingCampaign("Tech Conference 2024", 
            "Johannesburg", "Enterprise Clients", "2024-03-01", "2024-03-03", 
            "Digital Transformation", 50000.00));
        campaigns.add(new MarketingCampaign("Social Media Campaign", 
            "Online", "SMEs", "2024-02-15", "2024-03-15", 
            "Cloud Solutions", 15000.00));
        
        // Add sample customers
        customers.add(new Customer("TSHEHLA T", "TSHEHLA.T@EMAIL.COM", 
            "071-123-4567", "JOHANNESBURG", products.get(0), services.get(0), 
            "Conference", 85));
        customers.add(new Customer("MASUBI T", "MASUBI.T@EMAIL.COM", 
            "072-234-5678", "PRETORIA", products.get(1), services.get(1), 
            "Social Media", 75));
    }
}

// Entity Classes
class Customer {
    static int nextId = 1;
    int id;
    String name;
    String email;
    String phone;
    String location;
    ProductLine interestedProduct;
    ServiceOffering interestedService;
    String leadSource;
    int leadScore;
    String status;
    String dateCreated;
    
    public Customer(String name, String email, String phone, String location,
                   ProductLine product, ServiceOffering service, 
                   String leadSource, int leadScore) {
        this.id = nextId++;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.location = location;
        this.interestedProduct = product;
        this.interestedService = service;
        this.leadSource = leadSource;
        this.leadScore = leadScore;
        this.status = "New";
        this.dateCreated = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    }
}

class ProductLine {
    String code;
    String name;
    String description;
    double price;
    int quantity;
    
    public ProductLine(String code, String name, String description, 
                      double price, int quantity) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }
}

class ServiceOffering {
    String name;
    String type;
    String location;
    double price;
    
    public ServiceOffering(String name, String type, String location, double price) {
        this.name = name;
        this.type = type;
        this.location = location;
        this.price = price;
    }
}

class MarketingCampaign {
    String name;
    String location;
    String targetAudience;
    String startDate;
    String endDate;
    String theme;
    double budget;
    
    public MarketingCampaign(String name, String location, String targetAudience,
                           String startDate, String endDate, String theme, double budget) {
        this.name = name;
        this.location = location;
        this.targetAudience = targetAudience;
        this.startDate = startDate;
        this.endDate = endDate;
        this.theme = theme;
        this.budget = budget;
    }
}