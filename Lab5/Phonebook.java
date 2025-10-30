
    

import java.util.*;

public class Phonebook {
    private List<PhonebookEntry> entries;

    public Phonebook() {
        this.entries = new ArrayList<>();
    }

    public void addEntry(String name, String phoneNumber) {
        String normalizedName = normalizeName(name);
        String normalizedPhoneNumber = normalizePhoneNumber(phoneNumber);
        PhonebookEntry newEntry = new PhonebookEntry(normalizedName, normalizedPhoneNumber);
        if (!entries.contains(newEntry)) {
            entries.add(newEntry);
        } else {
            System.out.println("Entry already exists in the phonebook.");
        }
    }

    public List<PhonebookEntry> searchEntries(String searchQuery) {
        List<PhonebookEntry> matchedEntries = new ArrayList<>();
        String normalizedQuery = normalizeName(searchQuery);
        for (PhonebookEntry entry : entries) {
            if (entry.getName().contains(normalizedQuery)) {
                matchedEntries.add(entry);
            }
        }
        Collections.sort(matchedEntries, Comparator.comparing(PhonebookEntry::getName));
        return matchedEntries;
    }

    public void printEntries(List<PhonebookEntry> entries) {
        for (PhonebookEntry entry : entries) {
            System.out.println(entry.getName() + " " + entry.getPhoneNumber());
        }
    }

    private String normalizeName(String name) {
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

    private String normalizePhoneNumber(String phoneNumber) {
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

    static class PhonebookEntry {
        private String name;
        private String phoneNumber;

        public PhonebookEntry(String name, String phoneNumber) {
            this.name = name;
            this.phoneNumber = phoneNumber;
        }

        public String getName() {
            return name;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            PhonebookEntry other = (PhonebookEntry) obj;
            return Objects.equals(name, other.name) && Objects.equals(phoneNumber, other.phoneNumber);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, phoneNumber);
        }
    }

    public static void main(String[] args) {
        Phonebook phonebook = new Phonebook();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of entries: ");
        int K = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 0; i < K; i++) {
            System.out.print("Enter name: ");
            String name = scanner.nextLine().trim();

            System.out.print("Enter phone number: ");
            String phoneNumber = scanner.nextLine().trim();

            phonebook.addEntry(name, phoneNumber);
        }

        System.out.print("Enter search query: ");
        String searchQuery = scanner.nextLine().trim();

        List<PhonebookEntry> matchedEntries = phonebook.searchEntries(searchQuery);
        phonebook.printEntries(matchedEntries);

        scanner.close();
    }
}
