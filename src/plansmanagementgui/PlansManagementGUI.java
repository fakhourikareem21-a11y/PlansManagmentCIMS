package plansmanagementgui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// الكلاس الرئيسي للخطة
class Plan {

    private int planId;
    private String planName;
    private double price;
    private int internetGB;
    private int callMinutes;
    private String planType;

    public Plan(int planId, String planName, double price, int internetGB, int callMinutes, String planType) {
        this.planId = planId;
        this.planName = planName;
        this.price = price;
        this.internetGB = internetGB;
        this.callMinutes = callMinutes;
        this.planType = planType;
    }

    // Getters and Setters
    public int getPlanId() {
        return planId;
    }

    public void setPlanId(int planId) {
        this.planId = planId;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getInternetGB() {
        return internetGB;
    }

    public void setInternetGB(int internetGB) {
        this.internetGB = internetGB;
    }

    public int getCallMinutes() {
        return callMinutes;
    }

    public void setCallMinutes(int callMinutes) {
        this.callMinutes = callMinutes;
    }

    public String getPlanType() {
        return planType;
    }

    public void setPlanType(String planType) {
        this.planType = planType;
    }

    public Object[] toTableRow() {
        return new Object[]{planId, planName, price + " JD", internetGB + " GB", callMinutes, planType};
    }
}

// كلاس لخطة الأساسية مع المزيد من الخصائص
class BasicPlan extends Plan {

    private boolean hasSocialMedia;
    private int smsCount;

    public BasicPlan(int planId, String planName, double price, int internetGB,
            int callMinutes, boolean hasSocialMedia, int smsCount) {
        super(planId, planName, price, internetGB, callMinutes, "Basic");
        this.hasSocialMedia = hasSocialMedia;
        this.smsCount = smsCount;
    }

    public boolean isHasSocialMedia() {
        return hasSocialMedia;
    }

    public void setHasSocialMedia(boolean hasSocialMedia) {
        this.hasSocialMedia = hasSocialMedia;
    }

    public int getSmsCount() {
        return smsCount;
    }

    public void setSmsCount(int smsCount) {
        this.smsCount = smsCount;
    }

    @Override
    public Object[] toTableRow() {
        Object[] parentData = super.toTableRow();
        return new Object[]{
            parentData[0], parentData[1], parentData[2], parentData[3],
            parentData[4], parentData[5], hasSocialMedia ? "Yes" : "No", smsCount
        };
    }
}

// كلاس للخطة المميزة مع ميزات إضافية
class PremiumPlan extends Plan {

    private boolean hasInternationalCalls;
    private boolean hasRoaming;
    private int streamingHours;

    public PremiumPlan(int planId, String planName, double price, int internetGB,
            int callMinutes, boolean hasInternationalCalls,
            boolean hasRoaming, int streamingHours) {
        super(planId, planName, price, internetGB, callMinutes, "Premium");
        this.hasInternationalCalls = hasInternationalCalls;
        this.hasRoaming = hasRoaming;
        this.streamingHours = streamingHours;
    }

    public boolean isHasInternationalCalls() {
        return hasInternationalCalls;
    }

    public void setHasInternationalCalls(boolean hasInternationalCalls) {
        this.hasInternationalCalls = hasInternationalCalls;
    }

    public boolean isHasRoaming() {
        return hasRoaming;
    }

    public void setHasRoaming(boolean hasRoaming) {
        this.hasRoaming = hasRoaming;
    }

    public int getStreamingHours() {
        return streamingHours;
    }

    public void setStreamingHours(int streamingHours) {
        this.streamingHours = streamingHours;
    }

    @Override
    public Object[] toTableRow() {
        Object[] parentData = super.toTableRow();
        return new Object[]{
            parentData[0], parentData[1], parentData[2], parentData[3],
            parentData[4], parentData[5], hasInternationalCalls ? "Yes" : "No",
            hasRoaming ? "Yes" : "No", streamingHours + " hours"
        };
    }
}

// كلاس لإدارة الخطط باستخدام ArrayList
class PlanManager {

    private ArrayList<Plan> plans;
    private static final String[] BASIC_COLUMNS = {"ID", "Name", "Price", "Internet", "Minutes", "Type", "Social Media", "SMS"};
    private static final String[] PREMIUM_COLUMNS = {"ID", "Name", "Price", "Internet", "Minutes", "Type", "Int'l Calls", "Roaming", "Streaming"};
    private static final String[] ALL_COLUMNS = {"ID", "Name", "Price", "Internet", "Minutes", "Type"};

    public PlanManager() {
        plans = new ArrayList<>();
        initializeSampleData();
    }

    private void initializeSampleData() {
        plans.add(new BasicPlan(1, "Starter", 10.0, 5, 100, true, 50));
        plans.add(new BasicPlan(2, "Social", 15.0, 10, 200, true, 100));
        plans.add(new PremiumPlan(3, "Traveler", 25.0, 20, 500, true, true, 10));
        plans.add(new PremiumPlan(4, "Unlimited", 35.0, 50, 1000, true, true, 20));
    }

    public void addPlan(Plan plan) {
        plans.add(plan);
    }

    public boolean updatePlan(int planId, Plan updatedPlan) {
        for (int i = 0; i < plans.size(); i++) {
            if (plans.get(i).getPlanId() == planId) {
                plans.set(i, updatedPlan);
                return true;
            }
        }
        return false;
    }

    public boolean deletePlan(int planId) {
        return plans.removeIf(plan -> plan.getPlanId() == planId);
    }

    public Plan searchPlan(int planId) {
        for (Plan plan : plans) {
            if (plan.getPlanId() == planId) {
                return plan;
            }
        }
        return null;
    }

    public ArrayList<Plan> getAllPlans() {
        return new ArrayList<>(plans);
    }

    public ArrayList<Plan> getPlansByType(String type) {
        ArrayList<Plan> filtered = new ArrayList<>();
        for (Plan plan : plans) {
            if (plan.getPlanType().equalsIgnoreCase(type)) {
                filtered.add(plan);
            }
        }
        return filtered;
    }

    public String[] getBasicColumns() {
        return BASIC_COLUMNS;
    }

    public String[] getPremiumColumns() {
        return PREMIUM_COLUMNS;
    }

    public String[] getAllColumns() {
        return ALL_COLUMNS;
    }

    public Object[][] getBasicPlansData() {
        ArrayList<Plan> basicPlans = getPlansByType("Basic");
        Object[][] data = new Object[basicPlans.size()][];
        for (int i = 0; i < basicPlans.size(); i++) {
            data[i] = basicPlans.get(i).toTableRow();
        }
        return data;
    }

    public Object[][] getPremiumPlansData() {
        ArrayList<Plan> premiumPlans = getPlansByType("Premium");
        Object[][] data = new Object[premiumPlans.size()][];
        for (int i = 0; i < premiumPlans.size(); i++) {
            data[i] = premiumPlans.get(i).toTableRow();
        }
        return data;
    }

    public Object[][] getAllPlansData() {
        Object[][] data = new Object[plans.size()][];
        for (int i = 0; i < plans.size(); i++) {
            Plan plan = plans.get(i);
            data[i] = new Object[]{
                plan.getPlanId(),
                plan.getPlanName(),
                plan.getPrice() + " JD",
                plan.getInternetGB() + " GB",
                plan.getCallMinutes(),
                plan.getPlanType()
            };
        }
        return data;
    }
}

// الواجهة الرئيسية للنظام
public class PlansManagementGUI extends JFrame {

    private PlanManager planManager;
    private JTable plansTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JComboBox<String> filterCombo;

    public PlansManagementGUI() {
        planManager = new PlanManager();
        initializeUI();
        loadAllPlans();
    }

    private void initializeUI() {
        setTitle("Zain Plans Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create Menu Bar
        createMenuBar();

        // Create Toolbar
        createToolbar();

        // Create Table
        createTable();

        // Create Bottom Panel
        createBottomPanel();

        // Center window
        setLocationRelativeTo(null);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // File Menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        // Plans Menu
        JMenu plansMenu = new JMenu("Plans");
        JMenuItem addBasicItem = new JMenuItem("Add Basic Plan");
        JMenuItem addPremiumItem = new JMenuItem("Add Premium Plan");
        JMenuItem viewAllItem = new JMenuItem("View All Plans");
        JMenuItem viewBasicItem = new JMenuItem("View Basic Plans");
        JMenuItem viewPremiumItem = new JMenuItem("View Premium Plans");

        addBasicItem.addActionListener(e -> showAddPlanDialog("Basic"));
        addPremiumItem.addActionListener(e -> showAddPlanDialog("Premium"));
        viewAllItem.addActionListener(e -> loadAllPlans());
        viewBasicItem.addActionListener(e -> loadBasicPlans());
        viewPremiumItem.addActionListener(e -> loadPremiumPlans());

        plansMenu.add(addBasicItem);
        plansMenu.add(addPremiumItem);
        plansMenu.addSeparator();
        plansMenu.add(viewAllItem);
        plansMenu.add(viewBasicItem);
        plansMenu.add(viewPremiumItem);

        // Help Menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Zain Plans Management System\nVersion 1.0", "About", JOptionPane.INFORMATION_MESSAGE));
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(plansMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }

    private void createToolbar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);

        JButton addBtn = new JButton("Add Plan");
        JButton editBtn = new JButton("Edit Plan");
        JButton deleteBtn = new JButton("Delete Plan");
        JButton refreshBtn = new JButton("Refresh");

        addBtn.addActionListener(e -> showAddPlanDialog("Basic"));
        editBtn.addActionListener(e -> editSelectedPlan());
        deleteBtn.addActionListener(e -> deleteSelectedPlan());
        refreshBtn.addActionListener(e -> loadAllPlans());

        toolBar.add(addBtn);
        toolBar.add(editBtn);
        toolBar.add(deleteBtn);
        toolBar.addSeparator();
        toolBar.add(refreshBtn);

        add(toolBar, BorderLayout.NORTH);
    }

    private void createTable() {
        tableModel = new DefaultTableModel();
        plansTable = new JTable(tableModel);
        plansTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(plansTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void createBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        // Search Panel
        JPanel searchPanel = new JPanel();
        searchPanel.add(new JLabel("Search ID:"));
        searchField = new JTextField(10);
        searchPanel.add(searchField);

        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(e -> searchPlan());
        searchPanel.add(searchBtn);

        // Filter Panel
        JPanel filterPanel = new JPanel();
        filterPanel.add(new JLabel("Filter by:"));
        filterCombo = new JComboBox<>(new String[]{"All", "Basic", "Premium"});
        filterCombo.addActionListener(e -> filterPlans());
        filterPanel.add(filterCombo);

        bottomPanel.add(searchPanel);
        bottomPanel.add(filterPanel);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadAllPlans() {
        String[] columns = planManager.getAllColumns();
        Object[][] data = planManager.getAllPlansData();
        updateTable(columns, data);
    }

    private void loadBasicPlans() {
        String[] columns = planManager.getBasicColumns();
        Object[][] data = planManager.getBasicPlansData();
        updateTable(columns, data);
    }

    private void loadPremiumPlans() {
        String[] columns = planManager.getPremiumColumns();
        Object[][] data = planManager.getPremiumPlansData();
        updateTable(columns, data);
    }

    private void updateTable(String[] columns, Object[][] data) {
        tableModel.setDataVector(data, columns);
        plansTable.setModel(tableModel);
    }

    private void showAddPlanDialog(String planType) {
        AddPlanDialog dialog = new AddPlanDialog(this, planManager, planType);
        dialog.setVisible(true);
        if (dialog.isPlanAdded()) {
            loadAllPlans();
        }
    }

    private void editSelectedPlan() {
        int selectedRow = plansTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a plan to edit", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int planId = (int) plansTable.getValueAt(selectedRow, 0);
        Plan plan = planManager.searchPlan(planId);
        if (plan != null) {
            EditPlanDialog dialog = new EditPlanDialog(this, planManager, plan);
            dialog.setVisible(true);
            if (dialog.isPlanUpdated()) {
                loadAllPlans();
            }
        }
    }

    private void deleteSelectedPlan() {
        int selectedRow = plansTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a plan to delete", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int planId = (int) plansTable.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete plan ID: " + planId + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (planManager.deletePlan(planId)) {
                JOptionPane.showMessageDialog(this, "Plan deleted successfully!");
                loadAllPlans();
            } else {
                JOptionPane.showMessageDialog(this, "Plan not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void searchPlan() {
        try {
            int planId = Integer.parseInt(searchField.getText());
            Plan plan = planManager.searchPlan(planId);
            if (plan != null) {
                String[] columns = planManager.getAllColumns();
                Object[][] data = {{plan.getPlanId(), plan.getPlanName(), plan.getPrice() + " JD",
                    plan.getInternetGB() + " GB", plan.getCallMinutes(), plan.getPlanType()}};
                updateTable(columns, data);
            } else {
                JOptionPane.showMessageDialog(this, "Plan not found!", "Search Result", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid Plan ID", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void filterPlans() {
        String filter = (String) filterCombo.getSelectedItem();
        switch (filter) {
            case "Basic":
                loadBasicPlans();
                break;
            case "Premium":
                loadPremiumPlans();
                break;
            default:
                loadAllPlans();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PlansManagementGUI gui = new PlansManagementGUI();
            gui.setVisible(true);
        });
    }
}

// Dialog for adding new plans
class AddPlanDialog extends JDialog {

    private PlanManager planManager;
    private String planType;
    private boolean planAdded = false;

    private JTextField idField, nameField, priceField, internetField, minutesField;
    private JCheckBox socialMediaCheck, intlCallsCheck, roamingCheck;
    private JTextField smsField, streamingField;

    public AddPlanDialog(Frame parent, PlanManager planManager, String planType) {
        super(parent, "Add " + planType + " Plan", true);
        this.planManager = planManager;
        this.planType = planType;
        initializeDialog();
    }

    private void initializeDialog() {
        setSize(400, 500);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));

        // Common fields
        idField = new JTextField();
        nameField = new JTextField();
        priceField = new JTextField();
        internetField = new JTextField();
        minutesField = new JTextField();

        formPanel.add(new JLabel("Plan ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Plan Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Price (JD):"));
        formPanel.add(priceField);
        formPanel.add(new JLabel("Internet (GB):"));
        formPanel.add(internetField);
        formPanel.add(new JLabel("Call Minutes:"));
        formPanel.add(minutesField);

        // Type-specific fields
        if (planType.equals("Basic")) {
            socialMediaCheck = new JCheckBox("Social Media Free");
            smsField = new JTextField();
            formPanel.add(new JLabel("Social Media:"));
            formPanel.add(socialMediaCheck);
            formPanel.add(new JLabel("SMS Count:"));
            formPanel.add(smsField);
        } else {
            intlCallsCheck = new JCheckBox("International Calls");
            roamingCheck = new JCheckBox("Roaming");
            streamingField = new JTextField();
            formPanel.add(new JLabel("International Calls:"));
            formPanel.add(intlCallsCheck);
            formPanel.add(new JLabel("Roaming:"));
            formPanel.add(roamingCheck);
            formPanel.add(new JLabel("Streaming Hours:"));
            formPanel.add(streamingField);
        }

        // Button Panel
        JPanel buttonPanel = new JPanel();
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");

        saveBtn.addActionListener(e -> savePlan());
        cancelBtn.addActionListener(e -> dispose());

        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        setLocationRelativeTo(getParent());
    }

    private void savePlan() {
        try {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            int internet = Integer.parseInt(internetField.getText());
            int minutes = Integer.parseInt(minutesField.getText());

            Plan plan;
            if (planType.equals("Basic")) {
                boolean socialMedia = socialMediaCheck.isSelected();
                int sms = Integer.parseInt(smsField.getText());
                plan = new BasicPlan(id, name, price, internet, minutes, socialMedia, sms);
            } else {
                boolean intlCalls = intlCallsCheck.isSelected();
                boolean roaming = roamingCheck.isSelected();
                int streaming = Integer.parseInt(streamingField.getText());
                plan = new PremiumPlan(id, name, price, internet, minutes, intlCalls, roaming, streaming);
            }

            planManager.addPlan(plan);
            planAdded = true;
            JOptionPane.showMessageDialog(this, "Plan added successfully!");
            dispose();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers in all fields", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isPlanAdded() {
        return planAdded;
    }
}

// Dialog for editing existing plans
class EditPlanDialog extends JDialog {

    private PlanManager planManager;
    private Plan plan;
    private boolean planUpdated = false;

    private JTextField nameField, priceField, internetField, minutesField;

    public EditPlanDialog(Frame parent, PlanManager planManager, Plan plan) {
        super(parent, "Edit Plan", true);
        this.planManager = planManager;
        this.plan = plan;
        initializeDialog();
    }

    private void initializeDialog() {
        setSize(400, 300);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));

        nameField = new JTextField(plan.getPlanName());
        priceField = new JTextField(String.valueOf(plan.getPrice()));
        internetField = new JTextField(String.valueOf(plan.getInternetGB()));
        minutesField = new JTextField(String.valueOf(plan.getCallMinutes()));

        formPanel.add(new JLabel("Plan ID:"));
        formPanel.add(new JLabel(String.valueOf(plan.getPlanId())));
        formPanel.add(new JLabel("Plan Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Price (JD):"));
        formPanel.add(priceField);
        formPanel.add(new JLabel("Internet (GB):"));
        formPanel.add(internetField);
        formPanel.add(new JLabel("Call Minutes:"));
        formPanel.add(minutesField);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        JButton updateBtn = new JButton("Update");
        JButton cancelBtn = new JButton("Cancel");

        updateBtn.addActionListener(e -> updatePlan());
        cancelBtn.addActionListener(e -> dispose());

        buttonPanel.add(updateBtn);
        buttonPanel.add(cancelBtn);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        setLocationRelativeTo(getParent());
    }

    private void updatePlan() {
        try {
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            int internet = Integer.parseInt(internetField.getText());
            int minutes = Integer.parseInt(minutesField.getText());

            Plan updatedPlan;
            if (plan instanceof BasicPlan) {
                BasicPlan basicPlan = (BasicPlan) plan;
                updatedPlan = new BasicPlan(plan.getPlanId(), name, price, internet, minutes,
                        basicPlan.isHasSocialMedia(), basicPlan.getSmsCount());
            } else if (plan instanceof PremiumPlan) {
                PremiumPlan premiumPlan = (PremiumPlan) plan;
                updatedPlan = new PremiumPlan(plan.getPlanId(), name, price, internet, minutes,
                        premiumPlan.isHasInternationalCalls(), premiumPlan.isHasRoaming(),
                        premiumPlan.getStreamingHours());
            } else {
                updatedPlan = new Plan(plan.getPlanId(), name, price, internet, minutes, plan.getPlanType());
            }

            if (planManager.updatePlan(plan.getPlanId(), updatedPlan)) {
                planUpdated = true;
                JOptionPane.showMessageDialog(this, "Plan updated successfully!");
                dispose();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isPlanUpdated() {
        return planUpdated;
    }
}
