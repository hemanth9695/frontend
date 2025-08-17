package com.example.Registration;
	import javax.swing.*;
	import java.awt.event.*;

	public class StudentRegistrationForm {
	    public static void main(String[] args) {
	       
	        JFrame frame = new JFrame("Student Registration Form");

	        
	        JLabel nameLabel = new JLabel("Name:");
	        JLabel rollLabel = new JLabel("Roll No:");
	        JLabel emailLabel = new JLabel("Email:");
	        JLabel courseLabel = new JLabel("Course:");

	        
	        JTextField nameField = new JTextField();
	        JTextField rollField = new JTextField();
	        JTextField emailField = new JTextField();
	        JTextField courseField = new JTextField();

	        
	        JButton submitButton = new JButton("Submit");
	        JButton clearButton = new JButton("Clear");

	        
	        nameLabel.setBounds(50, 50, 100, 30);
	        rollLabel.setBounds(50, 100, 100, 30);
	        emailLabel.setBounds(50, 150, 100, 30);
	        courseLabel.setBounds(50, 200, 100, 30);

	        nameField.setBounds(150, 50, 150, 30);
	        rollField.setBounds(150, 100, 150, 30);
	        emailField.setBounds(150, 150, 150, 30);
	        courseField.setBounds(150, 200, 150, 30);

	        submitButton.setBounds(50, 250, 100, 30);
	        clearButton.setBounds(200, 250, 100, 30);

	        
	        submitButton.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                String name = nameField.getText();
	                String roll = rollField.getText();
	                String email = emailField.getText();
	                String course = courseField.getText();

	                JOptionPane.showMessageDialog(frame,
	                    "Name: " + name + "\nRoll: " + roll +
	                    "\nEmail: " + email + "\nCourse: " + course,
	                    "Student Details",
	                    JOptionPane.INFORMATION_MESSAGE);
	            }
	        });

	        
	        clearButton.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                nameField.setText("");
	                rollField.setText("");
	                emailField.setText("");
	                courseField.setText("");
	                
	            }
	        });

	        
	        frame.add(nameLabel); frame.add(rollLabel); frame.add(emailLabel); frame.add(courseLabel);
	        frame.add(nameField); frame.add(rollField); frame.add(emailField); frame.add(courseField);
	        frame.add(submitButton); frame.add(clearButton);

	       
	        frame.setSize(400, 400);
	        frame.setLayout(null);
	        frame.setVisible(true);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    }
	}

