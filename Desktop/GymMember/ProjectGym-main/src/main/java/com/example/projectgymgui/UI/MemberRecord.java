package com.example.projectgymgui.UI;

public class MemberRecord {
    private final int id;
    private final String name;
    private final String fobID;
    private String status; // "Active", "Expired", "Suspended"
    private String currentPlan; // "Monthly", "Annual", "VIP"

    public MemberRecord(int id, String name, String fobID, String currentPlan) {
        this.id = id;
        this.name = name;
        this.fobID = fobID;
        this.status = "Active";
        this.currentPlan = currentPlan;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getFobID() { return fobID; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCurrentPlan() { return currentPlan; }
    public void setCurrentPlan(String plan) { this.currentPlan = plan; }
}