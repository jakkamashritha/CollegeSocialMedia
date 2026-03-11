package com.collegesocialmedia.gui;

import java.awt.*;
import java.awt.event.*;
import com.collegesocialmedia.dao.*;

public class LoginRegisterFrame extends Frame {

    TextField tfUsername, tfEmail, tfPassword;
    Button btnLogin, btnRegister;

    public LoginRegisterFrame() {
        setTitle("College Social Media - Login/Register");
        setSize(400, 300);
        setLayout(new GridLayout(5, 2, 10, 10));

        // Username field
        add(new Label("Username:"));
        tfUsername = new TextField();
        add(tfUsername);

        // Email field (only needed for registration)
        add(new Label("Email (for register):"));
        tfEmail = new TextField();
        add(tfEmail);

        // Password field
        add(new Label("Password:"));
        tfPassword = new TextField();
        tfPassword.setEchoChar('*');
        add(tfPassword);

        // Buttons
        btnLogin = new Button("Login");
        btnRegister = new Button("Register");
        add(btnLogin);
        add(btnRegister);

        // ---------------- LOGIN ----------------
        btnLogin.addActionListener(e -> {
            String username = tfUsername.getText().trim();
            String password = tfPassword.getText().trim();

            if (username.isEmpty() || password.isEmpty()) {
                showMessage("Please enter username and password!");
                return;
            }

            int userId = UserDAO.login(username, password);
            if (userId != -1) {
                // Login successful → open dashboard
                new UserDashboardFrame(userId);
                dispose();
            } else {
                showMessage("Invalid username or password!");
            }
        });

        // ---------------- REGISTER ----------------
        btnRegister.addActionListener(e -> {
            String username = tfUsername.getText().trim();
            String email = tfEmail.getText().trim();
            String password = tfPassword.getText().trim();

            if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                showMessage("Please fill all fields for registration!");
                return;
            }

            boolean success = UserDAO.register(username, email, password);
            if (success) {
                showMessage("Registration successful! You can now login.");
                tfUsername.setText("");
                tfEmail.setText("");
                tfPassword.setText("");
            } else {
                showMessage("Registration failed! Try a different username/email.");
            }
        });

        // Close window properly
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    // Helper method to show messages
    private void showMessage(String msg) {
        Dialog d = new Dialog(this, "Message", true);
        d.setLayout(new FlowLayout());
        d.add(new Label(msg));

        Button b = new Button("OK");
        b.addActionListener(e -> d.dispose());
        d.add(b);

        d.setSize(300, 150);
        d.setVisible(true);
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {
        new LoginRegisterFrame();
    }
}
