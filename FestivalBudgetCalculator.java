import java.util.*;

class FestivalProfile {
    private String festivalId;
    private String festivalName;
    private double totalBudget;
    private String[] expenseCategories;
    private double[] plannedExpenses;
    private double[] actualExpenses;

    public FestivalProfile(String id, String name, double budget,
                           String[] categories, double[] planned) {

        festivalId = id;
        festivalName = name;
        totalBudget = budget;

        if (categories != null && planned != null
                && categories.length == planned.length) {

            expenseCategories = new String[categories.length];
            plannedExpenses = new double[planned.length];
            actualExpenses = new double[planned.length];

            for (int i = 0; i < categories.length; i++) {
                expenseCategories[i] = categories[i].trim();
                plannedExpenses[i] = planned[i];
                actualExpenses[i] = 0.0;
            }
        } else {
            expenseCategories = new String[0];
            plannedExpenses = new double[0];
            actualExpenses = new double[0];
        }
    }

    public String getFestivalId() {
        return festivalId;
    }

    public void setFestivalId(String id) {
        if (id != null && !id.trim().isEmpty()) {
            festivalId = id.trim();
        }
    }

    public String getFestivalName() {
        return festivalName;
    }

    public void setFestivalName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            festivalName = name.trim();
        }
    }

    public double getTotalBudget() {
        return totalBudget;
    }

    public void setTotalBudget(double budget) {
        if (budget >= 0) {
            totalBudget = budget;
        }
    }

    public String[] getExpenseCategories() {
        return expenseCategories.clone();
    }

    public double[] getPlannedExpenses() {
        return plannedExpenses.clone();
    }

    public double[] getActualExpenses() {
        return actualExpenses.clone();
    }

    public void setActualExpense(int index, double amount) {
        if (index >= 0 && index < actualExpenses.length
                && amount >= 0) {
            actualExpenses[index] = amount;
        }
    }

    public double getTotalSpent() {
        double total = 0;

        for (int i = 0; i < actualExpenses.length; i++) {
            total += actualExpenses[i];
        }

        return total;
    }

    public double getRemainingBudget() {
        return totalBudget - getTotalSpent();
    }
}


class BudgetCriteria {
    private double maximumBudget;
    private double warningPercentage;

    public BudgetCriteria(double maxBudget, double warning) {
        maximumBudget = maxBudget;
        warningPercentage = warning;
    }

    public double getMaximumBudget() {
        return maximumBudget;
    }

    public void setMaximumBudget(double budget) {
        if (budget >= 0) {
            maximumBudget = budget;
        }
    }

    public double getWarningPercentage() {
        return warningPercentage;
    }

    public void setWarningPercentage(double percentage) {
        if (percentage >= 0 && percentage <= 100) {
            warningPercentage = percentage;
        }
    }

    public boolean isBudgetExceeded(double spent) {
        return spent > maximumBudget;
    }

    public boolean isBudgetWarning(double spent) {
        return spent >= maximumBudget * warningPercentage / 100
                && spent <= maximumBudget;
    }
}


class Festival {
    private String name;
    private BudgetCriteria criteria;

    public Festival(String festivalName, BudgetCriteria budgetCriteria) {
        name = festivalName;
        criteria = budgetCriteria;
    }

    public String getName() {
        return name;
    }

    public void setName(String festivalName) {
        if (festivalName != null && !festivalName.trim().isEmpty()) {
            name = festivalName.trim();
        }
    }

    public BudgetCriteria getCriteria() {
        return criteria;
    }

    public void setCriteria(BudgetCriteria budgetCriteria) {
        if (budgetCriteria != null) {
            criteria = budgetCriteria;
        }
    }
}


class BudgetResult {
    private FestivalProfile festival;
    private boolean withinBudget;
    private String[] overspendingCategories;
    private int categoryCount;
    private double totalSpent;
    private double remainingBudget;

    public BudgetResult(FestivalProfile festivalObj) {
        festival = festivalObj;
        withinBudget = true;
        overspendingCategories = new String[20];
        categoryCount = 0;

        totalSpent = festival.getTotalSpent();
        remainingBudget = festival.getRemainingBudget();
    }

    public FestivalProfile getFestival() {
        return festival;
    }

    public boolean isWithinBudget() {
        return withinBudget;
    }

    public void setWithinBudget(boolean status) {
        withinBudget = status;
    }

    public double getTotalSpent() {
        return totalSpent;
    }

    public double getRemainingBudget() {
        return remainingBudget;
    }

    public void addOverspendingCategory(String category) {
        if (categoryCount < overspendingCategories.length) {
            overspendingCategories[categoryCount] = category;
            categoryCount++;
        }
    }

    public String[] getOverspendingCategories() {
        String[] activeCategories = new String[categoryCount];

        for (int i = 0; i < categoryCount; i++) {
            activeCategories[i] = overspendingCategories[i];
        }

        return activeCategories;
    }
}


class BudgetAnalyzer {

    public BudgetResult analyzeBudget(FestivalProfile festival,
                                      BudgetCriteria criteria) {

        BudgetResult result = new BudgetResult(festival);

        if (festival.getTotalSpent() > criteria.getMaximumBudget()) {
            result.setWithinBudget(false);
        }

        String[] categories = festival.getExpenseCategories();
        double[] planned = festival.getPlannedExpenses();
        double[] actual = festival.getActualExpenses();

        for (int i = 0; i < categories.length; i++) {
            if (actual[i] > planned[i]) {
                result.addOverspendingCategory(categories[i]);
            }
        }

        return result;
    }

    public String[] findOverspending(FestivalProfile festival) {

        String[] categories = festival.getExpenseCategories();
        double[] planned = festival.getPlannedExpenses();
        double[] actual = festival.getActualExpenses();

        String[] temp = new String[categories.length];
        int count = 0;

        for (int i = 0; i < categories.length; i++) {
            if (actual[i] > planned[i]) {
                temp[count++] = categories[i];
            }
        }

        String[] finalResult = new String[count];

        for (int i = 0; i < count; i++) {
            finalResult[i] = temp[i];
        }

        return finalResult;
    }

    public String[] getRecommendations(FestivalProfile festival) {

        String[] gaps = findOverspending(festival);

        if (gaps.length == 0) {
            return new String[]{
                "Your expenses are under control.",
                "Continue maintaining your budget."
            };
        }

        String[] recommendations = new String[gaps.length * 2];
        int count = 0;

        for (int i = 0; i < gaps.length; i++) {

            String category = gaps[i];

            if (category.equalsIgnoreCase("Decoration")) {
                recommendations[count++] =
                        "Use reusable and affordable decorations.";
                recommendations[count++] =
                        "Avoid unnecessary decoration purchases.";

            } else if (category.equalsIgnoreCase("Food")) {
                recommendations[count++] =
                        "Plan food quantities according to guests.";
                recommendations[count++] =
                        "Compare prices from different vendors.";

            } else if (category.equalsIgnoreCase("Lighting")) {
                recommendations[count++] =
                        "Use energy-efficient lighting.";
                recommendations[count++] =
                        "Reduce unnecessary lighting expenses.";

            } else {
                recommendations[count++] =
                        "Find affordable options for " + category + ".";
                recommendations[count++] =
                        "Compare prices before spending on " + category + ".";
            }
        }

        String[] finalRecommendations = new String[count];

        for (int i = 0; i < count; i++) {
            finalRecommendations[i] = recommendations[i];
        }

        return finalRecommendations;
    }
}


class BudgetReport {

    public void showFestivalDetails(FestivalProfile festival) {

        System.out.println("\n--- Festival Details ---");

        System.out.println("Festival ID: " + festival.getFestivalId());
        System.out.println("Festival Name: " + festival.getFestivalName());
        System.out.println("Total Budget: Rs. " + festival.getTotalBudget());
        System.out.println("Total Spent: Rs. " + festival.getTotalSpent());
        System.out.println("Remaining Budget: Rs. "
                + festival.getRemainingBudget());
    }

    public void showExpenseCategories(FestivalProfile festival) {

        System.out.println("\n--- Expense Categories ---");

        String[] categories = festival.getExpenseCategories();
        double[] planned = festival.getPlannedExpenses();

        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
            System.out.println("   Planned Amount: Rs. " + planned[i]);
        }
    }

    public void showExpenseBreakdown(FestivalProfile festival) {

        System.out.println("\n--- Expense Breakdown ---");

        String[] categories = festival.getExpenseCategories();
        double[] planned = festival.getPlannedExpenses();
        double[] actual = festival.getActualExpenses();

        for (int i = 0; i < categories.length; i++) {
            System.out.println(categories[i]);
            System.out.println("   Planned: Rs. " + planned[i]);
            System.out.println("   Actual: Rs. " + actual[i]);
        }

        System.out.println("Total Spent: Rs. " + festival.getTotalSpent());
    }

    public void showBudgetStatus(BudgetResult result) {

        System.out.println("\n--- Budget Status ---");

        System.out.println("Total Budget: Rs. "
                + result.getFestival().getTotalBudget());

        System.out.println("Total Spent: Rs. " + result.getTotalSpent());

        System.out.println("Remaining Budget: Rs. "
                + result.getRemainingBudget());

        if (result.isWithinBudget()) {
            System.out.println("Status: Within Budget");
        } else {
            System.out.println("Status: Budget Exceeded");
        }
    }

    public void showRemainingBudget(FestivalProfile festival) {

        System.out.println("\n--- Remaining Budget ---");

        double remaining = festival.getRemainingBudget();

        System.out.println("Total Budget: Rs. " + festival.getTotalBudget());
        System.out.println("Total Spent: Rs. " + festival.getTotalSpent());
        System.out.println("Remaining: Rs. " + remaining);

        if (remaining >= 0) {
            System.out.println("You have money remaining.");
        } else {
            System.out.println("You have exceeded your budget.");
        }
    }

    public void showOverspending(String[] categories) {

        System.out.println("\n--- Overspending Categories ---");

        if (categories.length == 0) {
            System.out.println("No overspending detected.");
        } else {
            for (int i = 0; i < categories.length; i++) {
                System.out.println("- " + categories[i]);
            }
        }
    }

    public void showRecommendations(String[] recommendations) {

        System.out.println("\n--- Budget Saving Recommendations ---");

        for (int i = 0; i < recommendations.length; i++) {
            System.out.println("- " + recommendations[i]);
        }
    }

    public void showCompleteReport(FestivalProfile festival,
                                   BudgetResult result,
                                   String[] overspending,
                                   String[] recommendations) {

        System.out.println("\n========================================");
        System.out.println("FESTIVAL BUDGET COMPLETE REPORT");
        System.out.println("========================================");

        showFestivalDetails(festival);
        showExpenseBreakdown(festival);
        showBudgetStatus(result);
        showOverspending(overspending);
        showRecommendations(recommendations);

        System.out.println("========================================");
    }
}


public class FestivalBudgetCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        FestivalProfile[] festivals = createSampleFestivals();

        BudgetCriteria[] criteria = createSampleCriteria();

        FestivalProfile currentFestival = festivals[0];

        int currentIndex = 0;

        BudgetAnalyzer analyzer = new BudgetAnalyzer();
        BudgetReport report = new BudgetReport();

        while (true) {

            printMenu(currentFestival);

            int choice = getValidChoice(scanner, 1, 9);

            if (choice == 1) {

                report.showFestivalDetails(currentFestival);

            } else if (choice == 2) {

                report.showExpenseCategories(currentFestival);

            } else if (choice == 3) {

                updateExpenses(scanner, currentFestival);

            } else if (choice == 4) {

                report.showExpenseBreakdown(currentFestival);

            } else if (choice == 5) {

                BudgetResult result = analyzer.analyzeBudget(
                        currentFestival,
                        criteria[currentIndex]);

                report.showBudgetStatus(result);

            } else if (choice == 6) {

                report.showRemainingBudget(currentFestival);

            } else if (choice == 7) {

                String[] overspending =
                        analyzer.findOverspending(currentFestival);

                report.showOverspending(overspending);

            } else if (choice == 8) {

                BudgetResult result = analyzer.analyzeBudget(
                        currentFestival,
                        criteria[currentIndex]);

                String[] overspending =
                        analyzer.findOverspending(currentFestival);

                String[] recommendations =
                        analyzer.getRecommendations(currentFestival);

                report.showCompleteReport(
                        currentFestival,
                        result,
                        overspending,
                        recommendations);

            } else if (choice == 9) {

                System.out.println("Thank you! Exiting program.");
                break;
            }

            System.out.print("\nDo you want to switch festival? (y/n): ");

            String ans = scanner.nextLine().trim();

            if (ans.equalsIgnoreCase("y")) {

                currentIndex = chooseFestival(scanner, festivals);

                currentFestival = festivals[currentIndex];
            }
        }

        scanner.close();
    }


    private static void printMenu(FestivalProfile festival) {

        System.out.println("\n===== FESTIVAL BUDGET CALCULATOR =====");

        System.out.println("Current Festival: "
                + festival.getFestivalName());

        System.out.println("1. View Festival Details");
        System.out.println("2. View Expense Categories");
        System.out.println("3. Add or Update Expenses");
        System.out.println("4. View Expense Breakdown");
        System.out.println("5. Check Budget Status");
        System.out.println("6. View Remaining Budget");
        System.out.println("7. Analyze Overspending");
        System.out.println("8. View Complete Budget Report");
        System.out.println("9. Exit");
    }


    private static void updateExpenses(Scanner scanner,
                                       FestivalProfile festival) {

        String[] categories = festival.getExpenseCategories();

        System.out.println("\n--- Update Festival Expenses ---");

        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }

        int choice = getValidChoice(scanner, 1, categories.length);

        System.out.print("Enter actual expense amount: ");

        double amount = getValidAmount(scanner);

        festival.setActualExpense(choice - 1, amount);

        System.out.println("Expense updated successfully!");
    }


    private static int getValidChoice(Scanner scanner,
                                      int min, int max) {

        while (true) {

            System.out.print("Enter choice (" + min + "-" + max + "): ");

            String input = scanner.nextLine().trim();

            try {

                int num = Integer.parseInt(input);

                if (num >= min && num <= max) {
                    return num;
                }

                System.out.println("Enter a number between "
                        + min + " and " + max + ".");

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Enter a valid number.");
            }
        }
    }


    private static double getValidAmount(Scanner scanner) {

        while (true) {

            String input = scanner.nextLine().trim();

            try {

                double amount = Double.parseDouble(input);

                if (Double.isFinite(amount) && amount >= 0) {
                    return amount;
                }

                System.out.println("Amount must be a valid non-negative number.");

            } catch (NumberFormatException e) {

                System.out.println("Invalid amount! Try again.");
            }

            System.out.print("Enter amount again: ");
        }
    }


    private static int chooseFestival(Scanner scanner,
                                      FestivalProfile[] festivals) {

        System.out.println("\nSelect a Festival:");

        for (int i = 0; i < festivals.length; i++) {

            FestivalProfile f = festivals[i];

            System.out.println((i + 1) + ". "
                    + f.getFestivalName()
                    + " (Budget: Rs. " + f.getTotalBudget() + ")");
        }

        return getValidChoice(scanner, 1, festivals.length) - 1;
    }


    private static FestivalProfile[] createSampleFestivals() {

        FestivalProfile[] list = new FestivalProfile[2];

        list[0] = new FestivalProfile(
                "FEST-101",
                "Diwali",
                50000,
                new String[]{
                    "Decoration", "Food", "Lighting",
                    "Gifts", "Entertainment"
                },
                new double[]{10000, 15000, 8000, 10000, 7000}
        );

        list[1] = new FestivalProfile(
                "FEST-102",
                "Holi",
                30000,
                new String[]{
                    "Colors", "Food", "Decoration",
                    "Music", "Refreshments"
                },
                new double[]{5000, 8000, 4000, 6000, 7000}
        );

        return list;
    }


    private static BudgetCriteria[] createSampleCriteria() {

        BudgetCriteria[] list = new BudgetCriteria[2];

        list[0] = new BudgetCriteria(50000, 80);

        list[1] = new BudgetCriteria(30000, 80);

        return list;
    }
}

