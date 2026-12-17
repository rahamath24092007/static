
class Login {

    String username;
    int attempts = 0;
    boolean locked = false;

    static int maxAttempts;

    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded");
    }

    Login(String username) {
        this.username = username;
    }

    void login(boolean correctPassword) {

        if (locked) {
            System.out.println(username + " Account Locked");
        }
        else if (correctPassword) {
            System.out.println(username + " Login Successful");
            attempts = 0;
        }
        else {
            attempts++;

            System.out.println(username + " Wrong Password");

            if (attempts >= maxAttempts) {
                locked = true;
                System.out.println(username + " Account Locked");
            }
        }
    }

    static boolean canLogin(Login user) {
        return !user.locked;
    }

    public static void main(String[] args) {

        Login u1 = new Login("Arun");
        Login u2 = new Login("Priya");
        Login u3 = new Login("Ravi");

        u1.login(true);

        u2.login(false);
        u2.login(false);
        u2.login(false);
        u2.login(true);

        u3.login(false);

        System.out.println("Arun Can Login: " + canLogin(u1));
        System.out.println("Priya Can Login: " + canLogin(u2));
        System.out.println("Ravi Can Login: " + canLogin(u3));
    }
}

