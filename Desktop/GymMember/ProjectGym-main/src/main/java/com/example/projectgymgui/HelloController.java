package com.example.projectgymgui;

import com.example.projectgymgui.UI.FitnessClass;
import com.example.projectgymgui.UI.GymSystem;
import com.example.projectgymgui.UI.MemberRecord;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class HelloController {

    // --- TAB 1: DOOR ACCESS SCANNER ---
    @FXML private TextField txtScanFob;
    @FXML private Label lblScanResult;

    // --- TAB 2: MEMBER REGISTRATION ---
    @FXML private TextField txtMemberName;
    @FXML private TextField txtFobID;
    @FXML private ComboBox<String> cmbPlan;
    @FXML private TableView<MemberRecord> tblMembers;
    @FXML private TableColumn<MemberRecord, Integer> colId;
    @FXML private TableColumn<MemberRecord, String> colName;
    @FXML private TableColumn<MemberRecord, String> colFob;
    @FXML private TableColumn<MemberRecord, String> colStatus;

    // --- TAB 3: CLASS BOOKINGS ---
    @FXML private ListView<String> listAvailableClasses;
    @FXML private ComboBox<String> cmbSelectMember;
    @FXML private ListView<String> listBookingReceipts;

    // --- TAB 4: SYSTEM AUDIT LOGS ---
    @FXML private ListView<String> listActivityLogs;

    @FXML
    public void initialize() {
        // Setup Plan dropdown options
        if (cmbPlan != null) {
            cmbPlan.getItems().addAll("Monthly", "Annual", "VIP");
            cmbPlan.getSelectionModel().selectFirst();
        }

        // Setup Member Table View
        if (colId != null) colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        if (colName != null) colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        if (colFob != null) colFob.setCellValueFactory(new PropertyValueFactory<>("fobID"));
        if (colStatus != null) colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        if (tblMembers != null) tblMembers.setItems(GymSystem.getMembers());
        if (listActivityLogs != null) listActivityLogs.setItems(GymSystem.getActivityLog());

        refreshClassList();
        refreshMemberDropdown();
    }

    private void refreshClassList() {
        if (listAvailableClasses != null) {
            listAvailableClasses.getItems().clear();
            for (FitnessClass fc : GymSystem.getClasses()) {
                String availability = fc.isFull() ? " [FULL]" : " (" + (fc.getMaxCapacity() - fc.getCurrentBookings()) + " slots left)";
                listAvailableClasses.getItems().add(fc.getClassID() + " - " + fc.getClassName() + " (" + fc.getTrainerName() + ")" + availability);
            }
        }
    }

    private void refreshMemberDropdown() {
        if (cmbSelectMember != null) {
            cmbSelectMember.getItems().clear();
            for (MemberRecord mr : GymSystem.getMembers()) {
                cmbSelectMember.getItems().add(mr.getId() + " - " + mr.getName() + " [" + mr.getStatus() + "]");
            }
        }
    }

    // Action: Simulate scanning key fob at the gym entrance
    @FXML
    protected void onScanFobClick() {
        String inputFob = txtScanFob.getText().trim();
        if (inputFob.isEmpty()) {
            lblScanResult.setText("ERROR: No Fob Detected.");
            lblScanResult.setStyle("-fx-text-fill: #E53935; -fx-font-weight: bold;");
            return;
        }

        MemberRecord member = null;
        for (MemberRecord mr : GymSystem.getMembers()) {
            if (mr.getFobID().equalsIgnoreCase(inputFob)) {
                member = mr;
                break;
            }
        }

        if (member == null) {
            lblScanResult.setText("ACCESS DENIED: Untracked Key Fob!");
            lblScanResult.setStyle("-fx-text-fill: #E53935; -fx-font-weight: bold;");
            GymSystem.logActivity("Access Denied: Unregistered fob [" + inputFob + "]");
        } else if (!"Active".equalsIgnoreCase(member.getStatus())) {
            lblScanResult.setText("DENIED: Status is " + member.getStatus().toUpperCase());
            lblScanResult.setStyle("-fx-text-fill: #FB8C00; -fx-font-weight: bold;");
            GymSystem.logActivity("Access Denied: " + member.getName() + " (Fob Status: " + member.getStatus() + ")");
        } else {
            lblScanResult.setText("ACCESS GRANTED: Welcome, " + member.getName() + "!");
            lblScanResult.setStyle("-fx-text-fill: #43A047; -fx-font-weight: bold;");
            GymSystem.logActivity("Access Granted: " + member.getName() + " entered the gym.");

            Usersession session = new Usersession(member.getName(), "Member");
            SessionManager.saveSession(session);
        }
        txtScanFob.clear();
    }

    // Action: Register new members
    @FXML
    protected void onRegisterMemberClick() {
        String name = txtMemberName.getText().trim();
        String fob = txtFobID.getText().trim();
        String plan = cmbPlan.getValue();

        if (name.isEmpty() || fob.isEmpty()) {
            showAlert("Error", "Please fill in all registration fields.");
            return;
        }

        GymSystem.addMember(name, fob, plan);
        GymSystem.logActivity("System: Registered new member " + name + " with Fob ID " + fob);
        txtMemberName.clear();
        txtFobID.clear();
        tblMembers.refresh();
        refreshMemberDropdown();
    }

    // Action: Book a slot in a gym session
    @FXML
    protected void onBookClassClick() {
        String selectedClass = listAvailableClasses.getSelectionModel().getSelectedItem();
        String selectedMember = cmbSelectMember.getValue();

        if (selectedClass == null || selectedMember == null) {
            showAlert("Required", "Please choose both a member and a fitness class.");
            return;
        }

        int classId = Integer.parseInt(selectedClass.split(" - ")[0]);
        int memberId = Integer.parseInt(selectedMember.split(" - ")[0]);

        FitnessClass fcTarget = null;
        for (FitnessClass fc : GymSystem.getClasses()) {
            if (fc.getClassID() == classId) { fcTarget = fc; break; }
        }

        MemberRecord mrTarget = null;
        for (MemberRecord mr : GymSystem.getMembers()) {
            if (mr.getId() == memberId) { mrTarget = mr; break; }
        }

        if (fcTarget != null && mrTarget != null) {
            if (!"Active".equalsIgnoreCase(mrTarget.getStatus())) {
                showAlert("Access Blocked", "Inactive or expired members cannot book classes.");
                return;
            }
            if (fcTarget.isFull()) {
                showAlert("Fully Booked", "No open slots left in this fitness class!");
                return;
            }

            fcTarget.incrementBookings();

            String ticket = "==============================\n" +
                    "       ANYTIME FITNESS         \n" +
                    "       CLASS RESERVATION       \n" +
                    "==============================\n" +
                    "Member:     " + mrTarget.getName() + "\n" +
                    "Fob Key:    " + mrTarget.getFobID() + "\n" +
                    "Plan:       " + mrTarget.getCurrentPlan() + "\n" +
                    "Session:    " + fcTarget.getClassName() + "\n" +
                    "Coach:      " + fcTarget.getTrainerName() + "\n" +
                    "==============================\n" +
                    "BOOKING CONFIRMED!\n";

            listBookingReceipts.getItems().add(0, mrTarget.getName() + " enrolled in " + fcTarget.getClassName());
            GymSystem.logActivity("Class Booked: " + mrTarget.getName() + " registered for " + fcTarget.getClassName());

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Receipt");
            alert.setHeaderText("Booking Confirmation Slip");
            alert.setContentText(ticket);
            alert.getDialogPane().setStyle("-fx-font-family: 'Courier New';");
            alert.showAndWait();

            refreshClassList();
        }
    }

    private void showAlert(String title, String text) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(text);
        alert.showAndWait();
    }
}
