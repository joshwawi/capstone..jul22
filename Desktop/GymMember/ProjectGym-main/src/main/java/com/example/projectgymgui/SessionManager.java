package com.example.projectgymgui;

import java.io.*;

public class SessionManager {
    private static final String FILE_NAME = "session.dat";

    // 1. Creates and saves the session file on login
    public static void saveSession(Usersession session) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(session);
            System.out.println("Session created successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 2. Reads the session file to check if user is logged in
    public static Usersession loadSession() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (Usersession) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    // 3. Deletes the session file on logout
    public static void clearSession() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("Session file deleted successfully.");
            }
        }
    }
}