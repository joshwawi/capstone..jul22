package com.example.projectgymgui.UI;

public class FitnessClass {
    private final int classID;
    private final String className;
    private final String trainerName;
    private final int maxCapacity;
    private int currentBookings;

    public FitnessClass(int classID, String className, String trainerName, int maxCapacity) {
        this.classID = classID;
        this.className = className;
        this.trainerName = trainerName;
        this.maxCapacity = maxCapacity;
        this.currentBookings = 0;
    }

    public int getClassID() { return classID; }
    public String getClassName() { return className; }
    public String getTrainerName() { return trainerName; }
    public int getMaxCapacity() { return maxCapacity; }
    public int getCurrentBookings() { return currentBookings; }
    public void incrementBookings() { this.currentBookings++; }
    public boolean isFull() { return currentBookings >= maxCapacity; }
}