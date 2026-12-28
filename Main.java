import java.util.Scanner;

/**
 * Digital Gym Console v0.1 — Phase 0, Section 1 applied.
 *
 * Every concept here comes from Section 1 (items 1-16) of the Java roadmap:
 * primitives, phone-as-String, money-in-cents, StringBuilder, String.format,
 * .equals(), scope, return, and pass-by-value.
 *
 * Run:  javac Main.java && java Main
 */
public class Main {

    // ---- CLASS SCOPE: fields live as long as the program runs ----
    static final int MAX = 100;
    static String[] names     = new String[MAX];   // names are Strings (item 6)
    static String[] phones    = new String[MAX];   // phone = String, keeps leading 0
    static long[]   feesCents = new long[MAX];     // money is NEVER double (item 5)
    static int      count     = 0;                 // how many members so far

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);       // controller room
        int choice = 0;                            // item 1: primitive for maths

        while (choice != 3) {
            printMenu();
            System.out.print("Choose: ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid choice — enter a number.");
                sc.nextLine();
                continue;
            }
            choice = sc.nextInt();
            sc.nextLine();                         // consume leftover newline

            if (choice == 1) {
                addMember(sc);
            } else if (choice == 2) {
                displayAll();
            } else if (choice == 3) {
                System.out.println("Bye — no more turning back.");
            } else if (choice == 4) {
                searchByName(sc);
            } else if (choice == 5) {
                editFee(sc);
            } else if (choice == 6) {
                passByValueDemo();
            } else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }

    // ---- MENU: item 9 (String methods) ----
    static void printMenu() {
        System.out.println("\n=== DIGITAL GYM v0.1 ===");
        System.out.println("1. Add member");
        System.out.println("2. Display all");
        System.out.println("3. Exit");
        System.out.println("4. Search by name");
        System.out.println("5. Edit fee");
        System.out.println("6. Pass-by-value demo");
    }

    // ---- ADD: scope, validation, money rule (item 5) ----
    static void addMember(Scanner sc) {
        if (count >= MAX) {
            System.out.println("Full — cannot add more members.");
            return;                                // return early = guard clause
        }

        System.out.print("Name: ");
        String name = sc.nextLine().trim();        // local: born here, dies at }
        if (name.isEmpty()) {
            System.out.println("Name required — nothing saved.");
            return;
        }

        System.out.print("Phone: ");
        String phone = sc.nextLine().trim();       // String keeps "0717..."
        if (phone.isEmpty()) {
            System.out.println("Phone required — nothing saved.");
            return;
        }

        System.out.print("Fee (KES, e.g. 2500.10): ");
        double feeKes = sc.nextDouble();           // input path touches double...
        sc.nextLine();
        if (feeKes < 0) {
            System.out.println("Fee cannot be negative — nothing saved.");
            return;
        }
        long feeCents = Math.round(feeKes * 100);  // ...stored as exact cents (2500.10 -> 250010)

        names[count]     = name;                   // field edit -> persists
        phones[count]    = phone;
        feesCents[count] = feeCents;
        count++;

        System.out.println("Added: " + name + " | " + phone + " | " + formatCents(feeCents));
    }

    // ---- FORMATTING: integer maths + String.format (items 5, 9) ----
    static String formatCents(long cents) {
        return String.format("KES %d.%02d", cents / 100, cents % 100);
    }

    // ---- DISPLAY: StringBuilder (item 8), scoped loop variable (item 4) ----
    static void displayAll() {
        StringBuilder sb = new StringBuilder();    // ONE object, not 100 throwaways
        sb.append(String.format("%-3s %-15s %-14s %s", "#", "NAME", "PHONE", "FEE"));
        sb.append("\n").append("-".repeat(45));

        for (int i = 0; i < count; i++) {          // i dies when the loop's } closes
            sb.append("\n").append(String.format("%-3d %-15s %-14s %s",
                i + 1, names[i], phones[i], formatCents(feesCents[i])));
        }
        if (count == 0) sb.append("\n(no members yet)");
        System.out.println(sb.toString());
    }

    // ---- SEARCH: .equals(), never == (items 11-14); RETURN (items 15-16) ----
    static int findMember(String[] arr, int n, String target) {
        for (int i = 0; i < n; i++) {
            if (arr[i] != null && arr[i].equals(target)) {
                return i;                          // answer handed back explicitly
            }
        }
        return -1;                                 // sentinel: "not found"
    }

    static void searchByName(Scanner sc) {
        System.out.print("Search name: ");
        String target = sc.nextLine();

        int found = findMember(names, count, target);  // argument -> parameter (copy)
        if (found == -1) {
            System.out.println("No member named " + target);
        } else {
            System.out.println("Found #" + (found + 1) + ": " + names[found]
                + " | " + phones[found] + " | " + formatCents(feesCents[found]));
        }
    }

    // ---- EDIT FEE: field edit through shared box (items 15-16) ----
    static void editFee(Scanner sc) {
        System.out.print("Member # (1-based): ");
        int idx = sc.nextInt() - 1;
        sc.nextLine();
        if (idx < 0 || idx >= count) {
            System.out.println("No such member.");
            return;
        }
        System.out.print("New fee (KES): ");
        double newKes = sc.nextDouble();
        sc.nextLine();
        applyFee(idx, Math.round(newKes * 100));
        System.out.println("Updated: " + names[idx] + " | " + formatCents(feesCents[idx]));
    }

    static void applyFee(int i, long cents) {
        feesCents[i] = cents;                      // field edit -> caller sees it (WANTED)
    }

    // ---- PASS-BY-VALUE DEMO (option 6) ----
    static void show(int x) {
        System.out.println("  inside show: x starts as " + x);
        x = 999;                                   // only the copy changes
        System.out.println("  inside show: x = " + x);
    }

    static void brokenApply(long cents) {
        cents = 0;                                 // reassigns the parameter itself
    }

    static void editBox(long[] box, long cents) {
        box[0] = cents;                            // edits the SHARED box
    }

    static void passByValueDemo() {
        System.out.println("\n--- Pass-by-value demo (items 15-16) ---");
        int a = 10;
        System.out.println("Before show(a): a = " + a);
        show(a);
        System.out.println("After  show(a): a = " + a + "  (unchanged: copy edited)");

        long fee = 250010;
        brokenApply(fee);
        System.out.println("brokenApply: fee still " + fee + " cents (parameter reassigned)");

        long[] box = { 250010 };
        editBox(box, 99900);
        System.out.println("editBox: box[0] now " + box[0] + " cents (same box edited)");

        System.out.println("Rule: new room -> copy inside -> work on copy -> room gone.");
        System.out.println("Only a field edit on a shared box or a return reaches the caller.");
    }
}
