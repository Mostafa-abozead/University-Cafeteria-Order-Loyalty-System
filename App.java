package cafeteria;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class App {

    // Services need to be accessible by multiple methods
    private static StudentRepository sRepo;
    private static MenuItemRepository mRepo;
    private static OrderRepository oRepo;
    private static RewardRepository rRepo;
    private static LoyaltyManager loyalty;
    private static OrderManager orderManager;
    private static MenuManager menu;
    private static NotificationService notify;
    private static AuthenticationService auth;
    private static ReportGenerator reports;

    // To generate unique student IDs for registration
    private static final AtomicInteger studentIdCounter = new AtomicInteger(10); // Start after initial seed data

    public static void main(String[] args) {
        // --- 1. Infrastructure and Service Initialization ---
        initializeServices();

        // --- 2. Seed Initial Data ---
        seedData();

        Scanner scanner = new Scanner(System.in);
        AtomicReference<Student> currentUser = new AtomicReference<>();

        // --- 3. Main Application Loop ---
        while (true) {
            if (currentUser.get() == null) {
                // If no one is logged in, show the Welcome Menu
                showWelcomeMenu(scanner, currentUser);
            } else {
                // If a user is logged in, show the Main Cafeteria Menu
                showCafeteriaMenu(scanner, currentUser);
            }
        }
    }

    /**
     * Initializes all the repository and service classes.
     */
    private static void initializeServices() {
        sRepo = new InMemoryStudentRepository();
        mRepo = new InMemoryMenuItemRepository();
        oRepo = new InMemoryOrderRepository();
        rRepo = new InMemoryRewardRepository();
        loyalty = new LoyaltyManager(sRepo, rRepo);
        orderManager = new OrderManager(oRepo, sRepo, loyalty);
        menu = new MenuManager(mRepo);
        notify = new NotificationService("Email");
        auth = new AuthenticationService(sRepo);
        reports = new ReportGenerator(oRepo, sRepo);
    }

    /**
     * Populates the system with some initial data for demonstration.
     */
    private static void seedData() {
        auth.register(Map.of("studentId", 1, "name", "Mostafa", "email", "mostafa@mail.com", "phone", "0100", "password", "pass"));
        auth.register(Map.of("studentId", 2, "name", "Ahmed", "email", "ahmed@mail.com", "phone", "0122", "password", "123"));
        mRepo.save(new MenuItem(101, "Burger", "Tasty beef burger", 50, Category.MAIN, true, 10));
        mRepo.save(new MenuItem(102, "Fries", "Crispy golden fries", 20, Category.SIDE, true, 5));
        mRepo.save(new MenuItem(103, "Cola", "Refreshing beverage", 15, Category.DRINK, true, 0));
        rRepo.save(new Reward(201, "10 EGP OFF", "Fixed discount", 80, 10, true));
        rRepo.save(new Reward(202, "10% OFF", "Percentage discount", 120, 0, true));
    }

    /**
     * Displays the initial menu for users who are not logged in.
     */
    private static void showWelcomeMenu(Scanner scanner, AtomicReference<Student> currentUser) {
        System.out.println("\n--- Welcome to the Cafeteria System ---");
        System.out.println("1. Login");
        System.out.println("2. Register New Account");
        System.out.println("3. Exit");
        System.out.print("Please select an option: ");

        int choice = getNumericInput(scanner);

        switch (choice) {
            case 1:
                login(scanner, currentUser);
                break;
            case 2:
                register(scanner);
                break;
            case 3:
                System.out.println("Thank you for using the Cafeteria App. Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option, please try again.");
        }
    }

    /**
     * Handles the user login process.
     */
    private static void login(Scanner scanner, AtomicReference<Student> currentUser) {
        System.out.println("\n--- Login ---");
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        Optional<Student> student = auth.login(email, password);
        student.ifPresentOrElse(
            loggedInUser -> {
                currentUser.set(loggedInUser);
                System.out.println("\nLogin successful! Welcome, " + loggedInUser.getName() + "!");
            },
            () -> System.out.println("Login failed. Invalid email or password.")
        );
    }

    /**
     * Handles the new user registration process.
     */
    private static void register(Scanner scanner) {
        System.out.println("\n--- New Student Registration ---");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();

        // Check if email is already in use
        if (sRepo.findByEmail(email).isPresent()) {
            System.out.println("This email is already registered. Please try to login or use a different email.");
            return;
        }

        System.out.print("Enter your phone number: ");
        String phone = scanner.nextLine();
        System.out.print("Create a password: ");
        String password = scanner.nextLine();

        Map<String, Object> details = new HashMap<>();
        details.put("studentId", studentIdCounter.getAndIncrement());
        details.put("name", name);
        details.put("email", email);
        details.put("phone", phone);
        details.put("password", password);

        auth.register(details);
        System.out.println("Registration successful! You can now log in with your email and password.");
    }


    /**
     * Displays the main cafeteria menu for logged-in users.
     */
    private static void showCafeteriaMenu(Scanner scanner, AtomicReference<Student> currentUser) {
        System.out.println("\n----------- Cafeteria Menu -----------");
        System.out.println("1. Browse Menu by Category");
        System.out.println("2. Search for a Menu Item");
        System.out.println("3. Create a New Order");
        System.out.println("4. Apply Discount to an Order");
        System.out.println("5. Track an Order");
        System.out.println("6. Check Points Balance");
        System.out.println("7. Logout");
        System.out.print("Please select an option: ");

        int choice = getNumericInput(scanner);

        switch (choice) {
            case 1:
                System.out.print("Enter Category (MAIN, SIDE, DRINK, DESSERT): ");
                String category = scanner.nextLine().toUpperCase();
                System.out.println("--- Menu for " + category + " ---");
                List<MenuItem> itemsByCategory = menu.browseMenu(category);
                if (itemsByCategory.isEmpty()) {
                    System.out.println("No items found in this category or invalid category.");
                } else {
                    itemsByCategory.forEach(System.out::println);
                }
                break;
            case 2:
                System.out.print("Enter search keyword: ");
                String keyword = scanner.nextLine();
                System.out.println("--- Search results for '" + keyword + "' ---");
                List<MenuItem> searchResults = menu.searchMenu(keyword);
                 if (searchResults.isEmpty()) {
                    System.out.println("No items found.");
                } else {
                    searchResults.forEach(System.out::println);
                }
                break;
            case 3:
                createOrder(scanner, currentUser.get());
                break;
            case 4:
                 System.out.print("Enter Order ID to apply discount to: ");
                 int orderIdForDiscount = getNumericInput(scanner);
                 System.out.print("Enter Discount Code: ");
                 String discountCode = scanner.nextLine();
                 orderManager.applyDiscount(orderIdForDiscount, discountCode);
                 System.out.println("Discount applied. New total: " + orderManager.calculateTotal(orderIdForDiscount) + " EGP");
                break;
            case 5:
                System.out.print("Enter Order ID to track: ");
                int orderIdToTrack = getNumericInput(scanner);
                orderManager.updateStatus(orderIdToTrack, "PREPARING"); // Simulate status update for demo
                System.out.println("Track Order #" + orderIdToTrack + ": " + orderManager.trackOrder(orderIdToTrack));
                orderManager.updateStatus(orderIdToTrack, "READY");
                System.out.println("Track Order #" + orderIdToTrack + ": " + orderManager.trackOrder(orderIdToTrack));
                notify.sendOrderReadyNotification(orderIdToTrack);
                break;
            case 6:
                 System.out.println("Current points balance for " + currentUser.get().getName() + ": " + loyalty.getPointsBalance(currentUser.get().getStudentId()));
                break;
            case 7:
                System.out.println("Logging out. Goodbye, " + currentUser.get().getName() + "!");
                currentUser.set(null); // Clear the current user to logout
                break;
            default:
                System.out.println("Invalid option, please try again.");
        }
    }

    /**
     * Handles the logic for creating a new order.
     */
    private static void createOrder(Scanner scanner, Student student) {
        List<OrderItem> orderItems = new ArrayList<>();
        while(true) {
            System.out.print("Enter Menu Item ID to add (or type 'done' to finish): ");
            String itemIdInput = scanner.nextLine();
            if ("done".equalsIgnoreCase(itemIdInput)) {
                break;
            }
            try {
                int itemId = Integer.parseInt(itemIdInput);
                Optional<MenuItem> itemOpt = mRepo.findById(itemId);
                if(itemOpt.isPresent()) {
                    MenuItem item = itemOpt.get();
                    System.out.print("Enter quantity for " + item.getName() + ": ");
                    int quantity = getNumericInput(scanner);
                    System.out.print("Any special notes? (optional): ");
                    String notes = scanner.nextLine();

                    orderItems.add(new OrderItem(orderItems.size() + 1, item, quantity, item.getPrice(), notes));
                    System.out.println("--> " + quantity + " x " + item.getName() + " added to order.");
                } else {
                    System.out.println("Menu Item with ID " + itemId + " not found.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number or 'done'.");
            }
        }

        if (!orderItems.isEmpty()) {
            System.out.print("Any extra notes for the whole order? (optional): ");
            String orderNotes = scanner.nextLine();
            Order newOrder = orderManager.createOrder(student.getStudentId(), orderItems, orderNotes);
            notify.sendOrderConfirmation(newOrder.getOrderId());
            System.out.println("Order #" + newOrder.getOrderId() + " created successfully. Total: " + newOrder.getPayableTotal() + " EGP");
        } else {
            System.out.println("Order creation cancelled as no items were added.");
        }
    }

    /**
     * Safely reads a numeric input from the scanner, handling errors.
     */
    private static int getNumericInput(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}
