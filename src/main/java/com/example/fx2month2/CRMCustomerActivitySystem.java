package com.example.fx2month2;

import java.io.*;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CRMCustomerActivitySystem {
    private HashMap<String, Customer> customers;
    private LinkedList<Activity<?>> recentActivities;
    private final String DATA_FILE = "crm_data.ser";
    private final int MAX_RECENT_ACTIVITIES = 10;

    public CRMCustomerActivitySystem() {
        customers = new HashMap<>();
        recentActivities = new LinkedList<>();
        loadDataFromFile();
    }

    public <T extends Customer> void addCustomer(T customer) throws InvalidActivityException {
        if (customer.getCustomerId() == null || customer.getCustomerId().trim().isEmpty()) {
            throw new InvalidActivityException("Müştəri ID-si boş ola bilməz!");
        }
        customers.put(customer.getCustomerId(), customer);
        saveDataToFile();
        System.out.println("Müştəri uğurla əlavə edildi: " + customer.getName());
    }

    public <T> void addActivity(String customerId, ActivityType type, String description, T details)
            throws CustomerNotFoundException, InvalidActivityException {

        Customer customer = customers.get(customerId);

        if (customer == null) {
            throw new CustomerNotFoundException("ID-si " + customerId + " olan müştəri tapılmadı!");
        }

        if (description == null || description.trim().isEmpty()) {
            throw new InvalidActivityException("Fəaliyyət təsviri boş ola bilməz!");
        }

        Activity<T> activity = new Activity<>(type, description, details, customerId);
        customer.addActivity(activity);

        recentActivities.addFirst(activity);
        if (recentActivities.size() > MAX_RECENT_ACTIVITIES) {
            recentActivities.removeLast();
        }

        saveDataToFile();
        System.out.println("Fəaliyyət əlavə edildi: " + type.getDescription());
    }

    public List<Activity<?>> getCustomerActivitiesByType(String customerId, ActivityType type)
            throws CustomerNotFoundException {

        Customer customer = customers.get(customerId);
        if (customer == null) {
            throw new CustomerNotFoundException("Müştəri tapılmadı: " + customerId);
        }

        return customer.getActivities().stream()
                .filter(activity -> activity.getType() == type)
                .collect(Collectors.toList());
    }

    public List<Activity<?>> getLastNActivities(String customerId, int n)
            throws CustomerNotFoundException {

        Customer customer = customers.get(customerId);
        if (customer == null) {
            throw new CustomerNotFoundException("Müştəri tapılmadı: " + customerId);
        }

        return customer.getActivities().stream()
                .sorted((a1, a2) -> a2.getTimestamp().compareTo(a1.getTimestamp()))
                .limit(n)
                .collect(Collectors.toList());
    }

    public void displayCustomerActivities(String customerId) throws CustomerNotFoundException {
        Customer customer = customers.get(customerId);
        if (customer == null) {
            throw new CustomerNotFoundException("Müştəri tapılmadı: " + customerId);
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println(customer);
        System.out.println("=".repeat(60));

        if (customer.getActivities().isEmpty()) {
            System.out.println("Bu müştəri üçün heç bir fəaliyyət qeydə alınmamışdır.");
            return;
        }

        System.out.println("\nFəaliyyətlər (xronoloji ardıcıllıqla):");
        customer.getActivities().forEach(System.out::println);
    }

    public void displayAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("Heç bir müştəri qeydiyyatda deyil.");
            return;
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.println("BÜTÜN MÜŞTƏRİLƏR");
        System.out.println("=".repeat(50));

        customers.values().forEach(customer -> {
            System.out.println(customer);
            System.out.println("-".repeat(30));
        });
    }

    public void displayRecentActivities() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("SON FƏALİYYƏTLƏR");
        System.out.println("=".repeat(50));

        if (recentActivities.isEmpty()) {
            System.out.println("Heç bir fəaliyyət qeydə alınmamışdır.");
            return;
        }

        recentActivities.forEach(System.out::println);
    }

    private void saveDataToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(customers);
            oos.writeObject(recentActivities);
        } catch (IOException e) {
            System.err.println("Məlumatları fayla yazarkən xəta baş verdi: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadDataFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            customers = (HashMap<String, Customer>) ois.readObject();
            recentActivities = (LinkedList<Activity<?>>) ois.readObject();
            System.out.println("Məlumatlar fayldan uğurla yükləndi.");
        } catch (FileNotFoundException e) {
            System.out.println("Məlumat faylı tapılmadı. Yeni sistem başladılır.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Məlumatları oxuyarkən xəta: " + e.getMessage());
            customers = new HashMap<>();
            recentActivities = new LinkedList<>();
        }
    }

    public void displayStatistics() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("SİSTEM STATİSTİKALARI");
        System.out.println("=".repeat(50));

        int totalCustomers = customers.size();
        long totalActivities = customers.values().stream()
                .mapToInt(customer -> customer.getActivities().size())
                .sum();

        Map<ActivityType, Long> activityTypeStats = customers.values().stream()
                .flatMap(customer -> customer.getActivities().stream())
                .collect(Collectors.groupingBy(Activity::getType, Collectors.counting()));

        System.out.println("Ümumi müştəri sayı: " + totalCustomers);
        System.out.println("Ümumi fəaliyyət sayı: " + totalActivities);
        System.out.println("\nFəaliyyət növləri üzrə statistika:");

        activityTypeStats.forEach((type, count) ->
                System.out.println("  " + type.getDescription() + ": " + count)
        );
    }

    public Customer getAllCustomers() {
        return null;
    }

    public Map<Object, Object> getCustomerActivities(String customerId) {
        return null;
    }

    public String getStatistics() {
        return null;
    }
}