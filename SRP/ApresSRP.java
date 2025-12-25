package SRP;

class User {
    String name;
}

class UserRepository {
    public void save(User user) {
        System.out.println("Saving user");
    }
}

class EmailService {
    public void sendEmail(User user) {
        System.out.println("Sending email");
    }
}
