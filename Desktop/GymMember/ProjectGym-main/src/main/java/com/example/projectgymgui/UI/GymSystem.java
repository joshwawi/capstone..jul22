package com.example.projectgymgui.UI;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class GymSystem {
    private static final ObservableList<MemberRecord> members = FXCollections.observableArrayList();
    private static final ObservableList<FitnessClass> classes = FXCollections.observableArrayList();
    private static final ObservableList<String> activityLog = FXCollections.observableArrayList();
    private static int nextMemberId = 1;

    static {
        // Seed some sample data so the app isn't blank when you open it
        members.add(new MemberRecord(nextMemberId++, "Joshua Salvador", "bigboy", "Active"));
        members.add(new MemberRecord(nextMemberId++, "Ij Serrano", "pickle", "Monthly")); // Let's make Bob expired to test the scanner!
        members.add(new MemberRecord(nextMemberId++, "Gian Cortez", "takas", "VIP"));
        members.add(new MemberRecord(nextMemberId++, "Derk Reyes", "rides", "Active"));
        members.add(new MemberRecord(nextMemberId++, "Jawie Manguilimuotan", "kuwang", "Monthly"));

        classes.add(new FitnessClass(1, "Military Training", "Coach Wawii", 8));
        classes.add(new FitnessClass(2, "Abs and Chest", "Coach Boboy", 20));
        classes.add(new FitnessClass(3, "MWF Core Exercise", "Coach Kolas", 10));
    }

    public static ObservableList<MemberRecord> getMembers() { return members; }
    public static ObservableList<FitnessClass> getClasses() { return classes; }
    public static ObservableList<String> getActivityLog() { return activityLog; }

    public static void addMember(String name, String fobID, String plan) {
        members.add(new MemberRecord(nextMemberId++, name, fobID, plan));
    }

    public static void logActivity(String message) {
        activityLog.add(0, message); // Put the newest logs at the top
    }
}