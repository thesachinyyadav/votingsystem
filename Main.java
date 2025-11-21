import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Start the LoginForm on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Create an instance of LoginForm
                LoginForm loginForm = new LoginForm();
                // Make the login form visible
                loginForm.frame.setVisible(true);
            }
        });
    }
}
