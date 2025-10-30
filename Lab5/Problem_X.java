import java.util.*;

public class Problem_X {
    static class PhonebookEntry {
        String name;
        String phoneNumber;

        PhonebookEntry(String name, String phoneNumber) {
            this.name = name;
            this.phoneNumber = phoneNumber;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int K = Integer.parseInt(scanner.nextLine().trim());
        List<PhonebookEntry> phonebook = new ArrayList<>();

        for (int i = 0; i < K; i++) {
            String name = normalizeName(scanner.nextLine().trim());
            String phoneNumber = normalizePhoneNumber(scanner.nextLine().trim());
            phonebook.add(new PhonebookEntry(name, phoneNumber));
        }

        String searchQuery = normalizeName(scanner.nextLine().trim());

        List<PhonebookEntry> matchedEntries = searchEntries(phonebook, searchQuery);
        printEntries(matchedEntries);
    }

    static String normalizeName(String name) {
        StringBuilder sb = new StringBuilder();
        boolean spaceFlag = true;
        for (char c : name.toCharArray()) {
            if (Character.isLetter(c)) {
                if (spaceFlag) {
                    sb.append(Character.toUpperCase(c));
                    spaceFlag = false;
                } else {
                    sb.append(Character.toLowerCase(c));
                }
            } else if (c == ' ') {
                spaceFlag = true;
            }
        }
        return sb.toString();
    }

    static String normalizePhoneNumber(String phoneNumber) {
        if (!phoneNumber.startsWith("+880")) {
            phoneNumber = "+880" + phoneNumber;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(phoneNumber.substring(0, 5));
        sb.append(" ");
        sb.append(phoneNumber.substring(5, 8));
        sb.append("-");
        sb.append(phoneNumber.substring(8, 11));
        return sb.toString();
    }

    static List<PhonebookEntry> searchEntries(List<PhonebookEntry> phonebook, String searchQuery) {
        List<PhonebookEntry> matchedEntries = new ArrayList<>();
        for (PhonebookEntry entry : phonebook) {
            if (entry.name.contains(searchQuery)) {
                matchedEntries.add(entry);
            }
        }
        Collections.sort(matchedEntries, Comparator.comparing(entry -> entry.name));
        return matchedEntries;
    }

    static void printEntries(List<PhonebookEntry> entries) {
        for (PhonebookEntry entry : entries) {
            System.out.println(entry.name + " " + entry.phoneNumber);
        }
    }
}
