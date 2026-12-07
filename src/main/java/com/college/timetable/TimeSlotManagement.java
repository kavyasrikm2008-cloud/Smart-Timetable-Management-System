/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.college.timetable;

import java.util.List;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.sql.Time;

public class TimeSlotManagement extends javax.swing.JFrame {

    /**
     * Creates new form TimeSlotManagement
     */
    public TimeSlotManagement() {
        initComponents();
        loadTimeSlots();
    }
    
    private void loadTimeSlots()
    {
        TimeSlotDAO dao = new TimeSlotDAO();
        List<TimeSlot>list = dao.getAllTimeSlots();
        
        DefaultTableModel model = (DefaultTableModel) tblTimeSlots.getModel();
        
        model.setRowCount(0);
        
        for(TimeSlot slot:list)
        {
            model.addRow(new Object[]{
                slot.getSlotID(),
                slot.getDayOfWeek(),
                slot.getPeriodNo(),
                slot.getStartTime(),
                slot.getEndTime()
            });
            
        }
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        pnlSlot = new javax.swing.JPanel();
        lblSlotId = new javax.swing.JLabel();
        txtSlotId = new javax.swing.JTextField();
        lblDay = new javax.swing.JLabel();
        cmbDay = new javax.swing.JComboBox<>();
        lblPeriodNo = new javax.swing.JLabel();
        txtPeriodNo = new javax.swing.JTextField();
        lblStartTime = new javax.swing.JLabel();
        txtStartTime = new javax.swing.JTextField();
        lblEndTime = new javax.swing.JLabel();
        txtEndTime = new javax.swing.JTextField();
        btnAddSlot = new javax.swing.JButton();
        btnUpdateSlot = new javax.swing.JButton();
        btnDeleteSlot = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        lblList = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTimeSlots = new javax.swing.JTable();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblTitle.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(34, 59, 83));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("TimeSlot Management");

        pnlSlot.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));

        lblSlotId.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblSlotId.setForeground(new java.awt.Color(34, 59, 83));
        lblSlotId.setText("Time Slot ID");

        txtSlotId.setEditable(false);

        lblDay.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblDay.setForeground(new java.awt.Color(34, 59, 83));
        lblDay.setText("Day");

        cmbDay.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Monday", "Tuesday", "wednesday", "Thursday", "Friday", "Saturday" }));

        lblPeriodNo.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblPeriodNo.setForeground(new java.awt.Color(34, 59, 83));
        lblPeriodNo.setText("Period Number");

        lblStartTime.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblStartTime.setForeground(new java.awt.Color(34, 59, 83));
        lblStartTime.setText("Start Time");

        lblEndTime.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblEndTime.setForeground(new java.awt.Color(34, 59, 83));
        lblEndTime.setText("End Time");

        btnAddSlot.setBackground(new java.awt.Color(34, 59, 83));
        btnAddSlot.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnAddSlot.setForeground(new java.awt.Color(255, 255, 255));
        btnAddSlot.setText("Add Time Slot");
        btnAddSlot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddSlotActionPerformed(evt);
            }
        });

        btnUpdateSlot.setBackground(new java.awt.Color(34, 59, 83));
        btnUpdateSlot.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnUpdateSlot.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdateSlot.setText("Update Time Slot");
        btnUpdateSlot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateSlotActionPerformed(evt);
            }
        });

        btnDeleteSlot.setBackground(new java.awt.Color(34, 59, 83));
        btnDeleteSlot.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnDeleteSlot.setForeground(new java.awt.Color(255, 255, 255));
        btnDeleteSlot.setText("Delete Time Slot");
        btnDeleteSlot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteSlotActionPerformed(evt);
            }
        });

        btnClear.setBackground(new java.awt.Color(34, 59, 83));
        btnClear.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnClear.setForeground(new java.awt.Color(255, 255, 255));
        btnClear.setText("Clear");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlSlotLayout = new javax.swing.GroupLayout(pnlSlot);
        pnlSlot.setLayout(pnlSlotLayout);
        pnlSlotLayout.setHorizontalGroup(
            pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlSlotLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblEndTime, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblStartTime, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblPeriodNo, javax.swing.GroupLayout.DEFAULT_SIZE, 140, Short.MAX_VALUE)
                    .addComponent(lblDay, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSlotId, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(99, 99, 99)
                .addGroup(pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtSlotId)
                    .addComponent(cmbDay, 0, 141, Short.MAX_VALUE)
                    .addComponent(txtPeriodNo)
                    .addComponent(txtStartTime)
                    .addComponent(txtEndTime))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 227, Short.MAX_VALUE)
                .addGroup(pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnClear, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(btnAddSlot, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnUpdateSlot, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDeleteSlot, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(95, 95, 95))
        );
        pnlSlotLayout.setVerticalGroup(
            pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSlotLayout.createSequentialGroup()
                .addGroup(pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlSlotLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addGroup(pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblSlotId)
                            .addComponent(txtSlotId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlSlotLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnAddSlot)
                        .addGap(7, 7, 7)))
                .addGroup(pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlSlotLayout.createSequentialGroup()
                        .addGroup(pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblDay)
                            .addComponent(cmbDay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(28, 28, 28))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlSlotLayout.createSequentialGroup()
                        .addComponent(btnUpdateSlot)
                        .addGap(7, 7, 7)))
                .addGroup(pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPeriodNo)
                    .addComponent(txtPeriodNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addComponent(btnDeleteSlot)
                .addGap(2, 2, 2)
                .addGroup(pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStartTime)
                    .addComponent(txtStartTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlSlotLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnClear))
                    .addGroup(pnlSlotLayout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(pnlSlotLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtEndTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblEndTime))))
                .addContainerGap(48, Short.MAX_VALUE))
        );

        lblList.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblList.setForeground(new java.awt.Color(34, 59, 83));
        lblList.setText("Time Slot List");

        tblTimeSlots.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Slot ID", "Day", "Period No", "Start Time", "End Time"
            }
        ));
        tblTimeSlots.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTimeSlotsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblTimeSlots);

        btnBack.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnBack.setForeground(new java.awt.Color(34, 59, 83));
        btnBack.setText("Back");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pnlSlot, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblList, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(235, 235, 235)
                                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 633, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(13, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(lblTitle))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnBack)))
                .addGap(18, 18, 18)
                .addComponent(pnlSlot, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(lblList)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(118, 118, 118))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddSlotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddSlotActionPerformed
    
      String day = cmbDay.getSelectedItem().toString();
      String periodText = txtPeriodNo.getText();
      String startTime = txtStartTime.getText();
      String endTime = txtEndTime.getText();
      
      if(periodText.isEmpty() || startTime.isEmpty() || endTime.isEmpty())
      {
          JOptionPane.showMessageDialog(this, "Please fill all fields");
          return;
      }
      
      try
      {
          int period = Integer.parseInt(periodText);
          
         Time start = Time.valueOf(startTime);
          Time end = Time.valueOf(endTime);
          
          TimeSlot slot = new TimeSlot(0,day,period,start,end);
          
          TimeSlotDAO dao = new TimeSlotDAO();
          dao.addTimeSlot(slot);
          
          JOptionPane.showMessageDialog(this,"Time Slot added successfully");
          loadTimeSlots();
          
      }
      catch(NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Semester must be a number");
    }
        txtSlotId.setText("");
        cmbDay.setSelectedIndex(0);
        txtPeriodNo.setText("");
        txtStartTime.setText("");
        txtEndTime.setText("");

      
    }//GEN-LAST:event_btnAddSlotActionPerformed

    private void btnUpdateSlotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateSlotActionPerformed
        String idText = txtSlotId.getText();
String day = cmbDay.getSelectedItem().toString();
String periodText = txtPeriodNo.getText();
String startTime = txtStartTime.getText();
String endTime = txtEndTime.getText();

if (idText.isEmpty() || periodText.isEmpty()
        || startTime.isEmpty() || endTime.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Please select a time slot and fill all fields");
    return;
}

try {
    int slotId = Integer.parseInt(idText);
    int period = Integer.parseInt(periodText);
     Time start = Time.valueOf(startTime);
      Time end = Time.valueOf(endTime);

    TimeSlotDAO dao = new TimeSlotDAO();
    dao.updateSlot(slotId, day, period, start, end);

    JOptionPane.showMessageDialog(this, "Time slot updated successfully");
    loadTimeSlots();

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "Enter valid numeric values");
}
       txtSlotId.setText("");
        cmbDay.setSelectedIndex(0);
        txtPeriodNo.setText("");
        txtStartTime.setText("");
        txtEndTime.setText("");

    }//GEN-LAST:event_btnUpdateSlotActionPerformed

    private void btnDeleteSlotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteSlotActionPerformed
       String idText = txtSlotId.getText();

if (idText.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Please select a time slot");
    return;
           

}

int choice = JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to delete this time slot?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION
);

if (choice == JOptionPane.YES_OPTION) {
    try {
        int slotId = Integer.parseInt(idText);

        TimeSlotDAO dao = new TimeSlotDAO();
        dao.deleteTimeSlot(slotId);

        JOptionPane.showMessageDialog(this, "Time slot deleted successfully");
        loadTimeSlots();

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid time slot ID");
    }
           txtSlotId.setText("");
        cmbDay.setSelectedIndex(0);
        txtPeriodNo.setText("");
        txtStartTime.setText("");
        txtEndTime.setText("");

}
    }//GEN-LAST:event_btnDeleteSlotActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        txtSlotId.setText("");
        cmbDay.setSelectedIndex(0);
        txtPeriodNo.setText("");
        txtStartTime.setText("");
        txtEndTime.setText("");
    }//GEN-LAST:event_btnClearActionPerformed

    private void tblTimeSlotsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTimeSlotsMouseClicked
        int row = tblTimeSlots.getSelectedRow();

if (row >= 0) {

    txtSlotId.setText(
            tblTimeSlots.getValueAt(row, 0).toString());

    cmbDay.setSelectedItem(
            tblTimeSlots.getValueAt(row, 1).toString());

    txtPeriodNo.setText(
            tblTimeSlots.getValueAt(row, 2).toString());

    txtStartTime.setText(
            tblTimeSlots.getValueAt(row, 3).toString());

    txtEndTime.setText(
            tblTimeSlots.getValueAt(row, 4).toString());
}
    }//GEN-LAST:event_tblTimeSlotsMouseClicked

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
       new DashboardFrame().setVisible(true);
       this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TimeSlotManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TimeSlotManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TimeSlotManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TimeSlotManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TimeSlotManagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddSlot;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDeleteSlot;
    private javax.swing.JButton btnUpdateSlot;
    private javax.swing.JComboBox<String> cmbDay;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDay;
    private javax.swing.JLabel lblEndTime;
    private javax.swing.JLabel lblList;
    private javax.swing.JLabel lblPeriodNo;
    private javax.swing.JLabel lblSlotId;
    private javax.swing.JLabel lblStartTime;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlSlot;
    private javax.swing.JTable tblTimeSlots;
    private javax.swing.JTextField txtEndTime;
    private javax.swing.JTextField txtPeriodNo;
    private javax.swing.JTextField txtSlotId;
    private javax.swing.JTextField txtStartTime;
    // End of variables declaration//GEN-END:variables
}
