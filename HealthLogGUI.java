package main.view;

import main.model.HealthData;
import main.chart.HealthChart;
import org.jfree.chart.ChartPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class HealthLogGUI extends JFrame {
    private final HealthData data = new HealthData();
    private JTextField dateField, weightField, stepsField, sleepField;
    private JComboBox<String> metricBox;
    private JPanel chartPanelContainer;

    public HealthLogGUI() {
        setTitle("Personal Health Logbook");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Health Entry"));

        dateField = new JTextField("2025-11-10");
        weightField = new JTextField();
        stepsField = new JTextField();
        sleepField = new JTextField();

        inputPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        inputPanel.add(dateField);
        inputPanel.add(new JLabel("Weight (kg):"));
        inputPanel.add(weightField);
        inputPanel.add(new JLabel("Steps:"));
        inputPanel.add(stepsField);
        inputPanel.add(new JLabel("Sleep (hours):"));
        inputPanel.add(sleepField);

        JButton addButton = new JButton("Add Entry");
        addButton.addActionListener(this::addEntry);
        inputPanel.add(addButton);

        metricBox = new JComboBox<>(new String[]{"Weight", "Steps", "Sleep"});
        JButton refreshButton = new JButton("Show Graph");
        refreshButton.addActionListener(e -> refreshChart());
        inputPanel.add(new JLabel("Select Metric:"));
        inputPanel.add(metricBox);
        inputPanel.add(refreshButton);

        add(inputPanel, BorderLayout.WEST);

        chartPanelContainer = new JPanel(new BorderLayout());
        add(chartPanelContainer, BorderLayout.CENTER);
    }

    private void addEntry(ActionEvent e) {
        try {
            String date = dateField.getText();
            double weight = Double.parseDouble(weightField.getText());
            int steps = Integer.parseInt(stepsField.getText());
            double sleep = Double.parseDouble(sleepField.getText());

            data.addEntry(date, weight, steps, sleep);
            JOptionPane.showMessageDialog(this, "Entry added successfully!");
            refreshChart();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input. Please check your data.");
        }
    }

    private void refreshChart() {
        String metric = (String) metricBox.getSelectedItem();
        chartPanelContainer.removeAll();
        ChartPanel chartPanel = HealthChart.createChart(data, metric);
        chartPanelContainer.add(chartPanel, BorderLayout.CENTER);
        chartPanelContainer.revalidate();
    }
}
