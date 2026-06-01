package com.mycompany.bayalanfinalproject;

import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class BayalanFinalProject extends JFrame implements ActionListener {

    JTextField nameField, newSlotField;
    JComboBox<String> timeSlotBox;
    JButton bookBtn, showBtn, addBtn, removeBtn;
    JTextArea outputArea;

    ArrayList<String> slots = new ArrayList<>();
    ArrayList<String> bookings = new ArrayList<>();

    public BayalanFinalProject() {

        setTitle("Appointment System");
        setSize(420, 520);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // PANGALAN
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 100, 20);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(120, 20, 200, 20);
        add(nameField);

        // ORAS
        slots.add("8:00 - 9:00 AM");
        slots.add("9:00 - 10:00 AM");
        slots.add("10:00 - 11:00 AM");
        slots.add("11:00 - 12:00 NN");
        slots.add("1:00 - 2:00 PM");
        slots.add("2:00 - 3:00 PM");
        slots.add("3:00 - 4:00 PM");

        timeSlotBox = new JComboBox<>(slots.toArray(new String[0]));
        timeSlotBox.setBounds(120, 60, 200, 20);
        add(timeSlotBox);

        // BUTTON PARA MAG BOOK
        bookBtn = new JButton("Book");
        bookBtn.setBounds(120, 100, 200, 25);
        bookBtn.addActionListener(this);
        add(bookBtn);

        // BUTTON PARA SA BOOKING
        showBtn = new JButton("Show Bookings");
        showBtn.setBounds(120, 130, 200, 25);
        showBtn.addActionListener(this);
        add(showBtn);

        // DAGDAG TIME
        newSlotField = new JTextField();
        newSlotField.setBounds(20, 180, 200, 25);
        add(newSlotField);

        addBtn = new JButton("Add Slot");
        addBtn.setBounds(230, 180, 150, 25);
        addBtn.addActionListener(this);
        add(addBtn);

        // TANGGAL ORAS
        removeBtn = new JButton("Remove Slot");
        removeBtn.setBounds(120, 220, 200, 25);
        removeBtn.addActionListener(this);
        add(removeBtn);

        // RESULT
        outputArea = new JTextArea();
        outputArea.setBounds(20, 270, 360, 200);
        add(outputArea);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // BOOKING (automatic mawala ang time slot)
        if (e.getSource() == bookBtn) {

            String name = nameField.getText();
            String slot = (String) timeSlotBox.getSelectedItem();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter your name!");
                return;
            }

            bookings.add(name + " - " + slot);
            slots.remove(slot); // tanggalin ang na-book na oras

            updateComboBox();

            JOptionPane.showMessageDialog(this, "Booked successfully!");
            nameField.setText("");
        }

        // IPAKITA ANG MGA BOOKINGS
        if (e.getSource() == showBtn) {

            outputArea.setText("BOOKINGS:\n");

            for (String b : bookings) {
                outputArea.append(b + "\n");
            }
        }

        // MAGDAGDAG UG ORAS (sunod sunod)
        if (e.getSource() == addBtn) {

            String newSlot = newSlotField.getText();

            if (newSlot.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter time slot!");
                return;
            }

            insertInOrder(newSlot);
            updateComboBox();

            newSlotField.setText("");
            JOptionPane.showMessageDialog(this, "Slot added!");
        }

        // MAGTANGGAL UG ORAS
        if (e.getSource() == removeBtn) {

            String slot = (String) timeSlotBox.getSelectedItem();

            if (slot != null) {
                slots.remove(slot);
                updateComboBox();
                JOptionPane.showMessageDialog(this, "Slot removed!");
            }
        }
    }

    // DAPAT TAMA ANG ORAS
    private void insertInOrder(String newSlot) {

        int newHour = extractHour(newSlot);

        int index = 0;

        for (String s : slots) {
            if (newHour < extractHour(s)) {
                break;
            }
            index++;
        }

        slots.add(index, newSlot);
    }

    // FIRST NUMBER
    private int extractHour(String slot) {
        try {
            return Integer.parseInt(slot.split(":")[0]);
        } catch (Exception e) {
            return 99;  
        }
    }

    // i refresh ang dropdown
    private void updateComboBox() {
        timeSlotBox.setModel(new DefaultComboBoxModel<>(
                slots.toArray(new String[0])
        ));
    }

    public static void main(String[] args) {
        new BayalanFinalProject();
    }
}
