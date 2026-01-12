public class App {

    public static void main(String[] args) {
        // 1️⃣ Start the server in a separate thread
        new Thread(() -> {
            Server.main(null); // starts the server
        }).start();

        // 2️⃣ Show the login frame
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginFrame(); // LoginFrame will handle username input and opening MainScreenFrame
        });
    }
}
