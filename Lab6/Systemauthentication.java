import java.util.Scanner;

class FirstNameAbsence extends Exception {
    public FirstNameAbsence(String message) {
        super(message);
    }
}

class LastNameAbsence extends Exception {
    public LastNameAbsence(String message) {
        super(message);
    }
}

class NoNamePresent extends Exception {
    public NoNamePresent(String message) {
        super(message);
    }
}

class BlankEmailField extends Exception {
    public BlankEmailField(String message) {
        super(message);
    }
}

class AbsenceofGmailSuffix extends Exception {
    public AbsenceofGmailSuffix(String message) {
        super(message);
    }
}

class NotProperlyFormatedEmailPrefix extends Exception {
    public NotProperlyFormatedEmailPrefix(String message) {
        super(message);
    }
}

class BlankNIDPassportField extends Exception {
    public BlankNIDPassportField(String message) {
        super(message);
    }
}

class UnexpectedNIDFormat extends Exception {
    public UnexpectedNIDFormat(String message) {
        super(message);
    }
}

class UnexpectedPassportFormat extends Exception {
    public UnexpectedPassportFormat(String message) {
        super(message);
    }
}

class WrongBirthdateFormat extends Exception {
    public WrongBirthdateFormat(String message) {
        super(message);
    }
}

class BirthdateBlank extends Exception {
    public BirthdateBlank(String message) {
        super(message);
    }
}

class AddressValidationException extends Exception {
    public AddressValidationException(String message) {
        super(message);
    }
}

class UserInfo {
    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private String NID;
    private String passport;
    private String birthdate;
    private String address;

    public UserInfo(String firstName, String middleName, String lastName, String email, String NID, String passport, String birthdate, String address) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.email = email;
        this.NID = NID;
        this.passport = passport;
        this.birthdate = birthdate;
        this.address = address;
    }

    public void validateInput() throws FirstNameAbsence, LastNameAbsence, NoNamePresent, BlankEmailField, AbsenceofGmailSuffix, NotProperlyFormatedEmailPrefix,
            BlankNIDPassportField, UnexpectedNIDFormat, UnexpectedPassportFormat, WrongBirthdateFormat, BirthdateBlank, AddressValidationException {
        if (firstName.isEmpty() && lastName.isEmpty()) {
            throw new NoNamePresent("First name and last name are both absent.");
        } else if (firstName.isEmpty()) {
            throw new FirstNameAbsence("First name is absent.");
        } else if (lastName.isEmpty()) {
            throw new LastNameAbsence("Last name is absent.");
        }

        if (email.isEmpty()) {
            throw new BlankEmailField("Email address is blank.");
        } else if (!email.contains("@gmail.com")) {
            throw new AbsenceofGmailSuffix("Email address does not contain '@gmail.com'.");
        } else if (!email.matches("[a-z0-9]+@gmail.com")) {
            throw new NotProperlyFormatedEmailPrefix("Email address prefix should consist of lowercase letters and digits.");
        }

        if (NID.isEmpty() && passport.isEmpty()) {
            throw new BlankNIDPassportField("Both NID and Passport are absent.");
        } else if (!NID.isEmpty() && !NID.matches("\\d{11}")) {
            throw new UnexpectedNIDFormat("NID format is unexpected. It should be 11 digits.");
        } else if (!passport.isEmpty() && !passport.matches("[A-Z]{2}\\d{7}")) {
            throw new UnexpectedPassportFormat("Passport format is unexpected. It should start with 2 uppercase letters followed by 7 digits.");
        }

        if (birthdate.isEmpty()) {
            throw new BirthdateBlank("Birthdate is blank.");
        } else if (!birthdate.matches("\\d{1,2} [a-zA-Z]+ \\d{4}")) {
            throw new WrongBirthdateFormat("Birthdate format is wrong. It should be in the format 'Date Month Year'.");
        }

        String[] addressParts = address.split(" ");
        if (addressParts.length != 3) {
            throw new AddressValidationException("Address should consist of three parts: P1, P2, and P3.");
        }
    }
}


public class Systemauthentication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first name:");
        String firstName = scanner.nextLine();
        System.out.println("Enter middle name:");
        String middleName = scanner.nextLine();
        System.out.println("Enter last name:");
        String lastName = scanner.nextLine();
        System.out.println("Enter email address:");
        String email = scanner.nextLine();
        System.out.println("Enter NID:");
        String NID = scanner.nextLine();
        System.out.println("Enter passport:");
        String passport = scanner.nextLine();
        System.out.println("Enter birthdate (e.g., 12 January 2023):");
        String birthdate = scanner.nextLine();
        System.out.println("Enter address (P1 P2 P3):");
        String address = scanner.nextLine();

        UserInfo userInfo = new UserInfo(firstName, middleName, lastName, email, NID, passport, birthdate, address);

        try {
            userInfo.validateInput();
            System.out.println("User input is valid.");
        } catch (FirstNameAbsence | LastNameAbsence | NoNamePresent | BlankEmailField | AbsenceofGmailSuffix |
                NotProperlyFormatedEmailPrefix | BlankNIDPassportField | UnexpectedNIDFormat | UnexpectedPassportFormat |
                WrongBirthdateFormat | BirthdateBlank | AddressValidationException e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
