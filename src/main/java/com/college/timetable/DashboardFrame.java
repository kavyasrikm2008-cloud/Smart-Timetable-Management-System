/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.college.timetable;



import javax.swing.*;


public class DashboardFrame extends javax.swing.JFrame {

    /**
     * Creates new form DashboardFrame
     */
    public DashboardFrame() {
        initComponents();
        setSize(1100,700);
        setLocationRelativeTo(null);
        
        loadDashboardCounts();
        loadTimetable();
        
       
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton6 = new javax.swing.JButton();
        pnlSideBar = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnTeachers = new javax.swing.JButton();
        btnSubjects = new javax.swing.JButton();
        btnClass = new javax.swing.JButton();
        btnRooms = new javax.swing.JButton();
        btnTimeSlots = new javax.swing.JButton();
        btnDashboard = new javax.swing.JButton();
        btnTimetable = new javax.swing.JButton();
        btnViewTimetable = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        pnlMain = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblTotalTeachers = new javax.swing.JLabel();
        lblTeacherCount = new javax.swing.JLabel();
        pnlSubjectCard = new javax.swing.JPanel();
        lblTotalSubjects = new javax.swing.JLabel();
        lblSubjectCount = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        lblTotalClasses = new javax.swing.JLabel();
        lblClassCount = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        lblTotalRoom = new javax.swing.JLabel();
        lblRoomCount = new javax.swing.JLabel();
        lblTimetableoverview = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTimetable = new javax.swing.JTable();

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jButton6.setText("jButton6");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Smart Timetabe Management System");

        pnlSideBar.setBackground(new java.awt.Color(36, 59, 83));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Smart Timetable");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("   Management  System");

        btnTeachers.setBackground(new java.awt.Color(245, 248, 252));
        btnTeachers.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnTeachers.setForeground(new java.awt.Color(36, 59, 83));
        btnTeachers.setIcon(new javax.swing.ImageIcon("C:\\Users\\kmkav\\Documents\\NetBeansProjects\\SmartTimeTableManagementSystem\\src\\main\\java\\com\\college\\timetable\\icons8-teacher-24.png")); // NOI18N
        btnTeachers.setText("Teachers");
        btnTeachers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTeachersActionPerformed(evt);
            }
        });

        btnSubjects.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSubjects.setForeground(new java.awt.Color(36, 59, 83));
        btnSubjects.setIcon(new javax.swing.ImageIcon("C:\\Users\\kmkav\\Documents\\NetBeansProjects\\SmartTimeTableManagementSystem\\src\\main\\java\\com\\college\\timetable\\icons8-books-24.png")); // NOI18N
        btnSubjects.setText("Subjects");
        btnSubjects.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubjectsActionPerformed(evt);
            }
        });

        btnClass.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnClass.setForeground(new java.awt.Color(36, 59, 83));
        btnClass.setIcon(new javax.swing.ImageIcon("C:\\Users\\kmkav\\Documents\\NetBeansProjects\\SmartTimeTableManagementSystem\\src\\main\\java\\com\\college\\timetable\\icons8-classroom-24.png")); // NOI18N
        btnClass.setText("Classes");
        btnClass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClassActionPerformed(evt);
            }
        });

        btnRooms.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnRooms.setForeground(new java.awt.Color(36, 59, 83));
        btnRooms.setIcon(new javax.swing.ImageIcon("C:\\Users\\kmkav\\Documents\\NetBeansProjects\\SmartTimeTableManagementSystem\\src\\main\\java\\com\\college\\timetable\\icons8-office-24.png")); // NOI18N
        btnRooms.setText("Rooms");
        btnRooms.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRoomsActionPerformed(evt);
            }
        });

        btnTimeSlots.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnTimeSlots.setForeground(new java.awt.Color(36, 59, 83));
        btnTimeSlots.setIcon(new javax.swing.ImageIcon("C:\\Users\\kmkav\\Documents\\NetBeansProjects\\SmartTimeTableManagementSystem\\src\\main\\java\\com\\college\\timetable\\icons8-time-24.png")); // NOI18N
        btnTimeSlots.setText("Time Slots");
        btnTimeSlots.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimeSlotsActionPerformed(evt);
            }
        });

        btnDashboard.setBackground(new java.awt.Color(96, 165, 250));
        btnDashboard.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnDashboard.setForeground(new java.awt.Color(36, 59, 83));
        btnDashboard.setIcon(new javax.swing.ImageIcon("C:\\Users\\kmkav\\Documents\\NetBeansProjects\\SmartTimeTableManagementSystem\\src\\main\\java\\com\\college\\timetable\\dash.png")); // NOI18N
        btnDashboard.setText("Dashboard");
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });

        btnTimetable.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnTimetable.setForeground(new java.awt.Color(36, 59, 83));
        btnTimetable.setIcon(new javax.swing.ImageIcon("C:\\Users\\kmkav\\Documents\\NetBeansProjects\\SmartTimeTableManagementSystem\\src\\main\\java\\com\\college\\timetable\\icons8-timetable-24.png")); // NOI18N
        btnTimetable.setText("Manage Timetable");
        btnTimetable.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimetableActionPerformed(evt);
            }
        });

        btnViewTimetable.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnViewTimetable.setForeground(new java.awt.Color(34, 59, 83));
        btnViewTimetable.setIcon(new javax.swing.ImageIcon("C:\\Users\\kmkav\\Documents\\NetBeansProjects\\SmartTimeTableManagementSystem\\src\\main\\java\\com\\college\\timetable\\icons8-timetable-32.png")); // NOI18N
        btnViewTimetable.setText("   View Timetable");
        btnViewTimetable.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewTimetableActionPerformed(evt);
            }
        });

        btnLogout.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(36, 59, 83));
        btnLogout.setIcon(new javax.swing.ImageIcon("C:\\Users\\kmkav\\Documents\\NetBeansProjects\\SmartTimeTableManagementSystem\\src\\main\\java\\com\\college\\timetable\\icons8-logout-24.png")); // NOI18N
        btnLogout.setText("LogOut");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlSideBarLayout = new javax.swing.GroupLayout(pnlSideBar);
        pnlSideBar.setLayout(pnlSideBarLayout);
        pnlSideBarLayout.setHorizontalGroup(
            pnlSideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSideBarLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlSideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlSideBarLayout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlSideBarLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlSideBarLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlSideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnTimeSlots, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(btnRooms, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(btnClass, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(btnSubjects, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(btnTeachers, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(btnTimetable, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(btnDashboard, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(btnViewTimetable, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        pnlSideBarLayout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnClass, btnDashboard, btnLogout, btnRooms, btnSubjects, btnTeachers, btnTimeSlots, btnTimetable});

        pnlSideBarLayout.setVerticalGroup(
            pnlSideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSideBarLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(35, 35, 35)
                .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnTeachers, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(btnSubjects, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(btnClass, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnRooms, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnTimeSlots, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(btnTimetable, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(btnViewTimetable, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(32, Short.MAX_VALUE))
        );

        pnlSideBarLayout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnClass, btnLogout, btnRooms, btnSubjects, btnTeachers, btnTimeSlots, btnTimetable});

        pnlMain.setBackground(new java.awt.Color(245, 248, 252));

        lblWelcome.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblWelcome.setText("WELCOME TO SMART TIMETABLE MANAGEMENT SYSTEM");

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));

        lblTotalTeachers.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblTotalTeachers.setForeground(new java.awt.Color(36, 59, 83));
        lblTotalTeachers.setText("Total Teachers");

        lblTeacherCount.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblTeacherCount.setForeground(new java.awt.Color(36, 59, 83));
        lblTeacherCount.setText("0");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(70, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblTotalTeachers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblTeacherCount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblTotalTeachers)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTeacherCount)
                .addContainerGap(45, Short.MAX_VALUE))
        );

        pnlSubjectCard.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));

        lblTotalSubjects.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblTotalSubjects.setForeground(new java.awt.Color(36, 59, 83));
        lblTotalSubjects.setText("Total Subjects");

        lblSubjectCount.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblSubjectCount.setForeground(new java.awt.Color(36, 59, 83));
        lblSubjectCount.setText("0");

        javax.swing.GroupLayout pnlSubjectCardLayout = new javax.swing.GroupLayout(pnlSubjectCard);
        pnlSubjectCard.setLayout(pnlSubjectCardLayout);
        pnlSubjectCardLayout.setHorizontalGroup(
            pnlSubjectCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlSubjectCardLayout.createSequentialGroup()
                .addContainerGap(73, Short.MAX_VALUE)
                .addGroup(pnlSubjectCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalSubjects, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSubjectCount, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        pnlSubjectCardLayout.setVerticalGroup(
            pnlSubjectCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSubjectCardLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(lblTotalSubjects)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubjectCount)
                .addContainerGap(48, Short.MAX_VALUE))
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));

        lblTotalClasses.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblTotalClasses.setForeground(new java.awt.Color(36, 59, 83));
        lblTotalClasses.setText("Total Classes");

        lblClassCount.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblClassCount.setForeground(new java.awt.Color(36, 59, 83));
        lblClassCount.setText("0");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(79, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(lblClassCount, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblTotalClasses))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(lblTotalClasses)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblClassCount)
                .addContainerGap(46, Short.MAX_VALUE))
        );

        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));

        lblTotalRoom.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblTotalRoom.setForeground(new java.awt.Color(36, 59, 83));
        lblTotalRoom.setText("Total Rooms");

        lblRoomCount.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblRoomCount.setForeground(new java.awt.Color(36, 59, 83));
        lblRoomCount.setText("0");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(76, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalRoom, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRoomCount, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(lblTotalRoom)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblRoomCount)
                .addContainerGap(45, Short.MAX_VALUE))
        );

        lblTimetableoverview.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblTimetableoverview.setForeground(new java.awt.Color(36, 59, 83));
        lblTimetableoverview.setText("Timetable OverView");

        tblTimetable.setForeground(new java.awt.Color(36, 59, 83));
        tblTimetable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Day", "Period", "Subject", "Teacher", "Room"
            }
        ));
        jScrollPane1.setViewportView(tblTimetable);

        javax.swing.GroupLayout pnlMainLayout = new javax.swing.GroupLayout(pnlMain);
        pnlMain.setLayout(pnlMainLayout);
        pnlMainLayout.setHorizontalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlMainLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 557, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlMainLayout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTimetableoverview)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 698, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlMainLayout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(pnlSubjectCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(177, Short.MAX_VALUE))
        );

        pnlMainLayout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {jPanel2, jPanel3, jPanel4, pnlSubjectCard});

        pnlMainLayout.setVerticalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlSubjectCard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(27, 27, 27)
                .addComponent(lblTimetableoverview)
                .addGap(32, 32, 32)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(204, Short.MAX_VALUE))
        );

        pnlMainLayout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {jPanel2, jPanel3, jPanel4, pnlSubjectCard});

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlSideBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(pnlMain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlSideBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnRoomsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRoomsActionPerformed
        RoomManagement rm = new RoomManagement();
        rm.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnRoomsActionPerformed

    private void btnTimetableActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimetableActionPerformed
           TimetableManagement tm = new TimetableManagement();
        tm.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnTimetableActionPerformed

    private void btnTeachersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTeachersActionPerformed
       TeacherManagement tm = new TeacherManagement();
        tm.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnTeachersActionPerformed

    private void btnSubjectsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubjectsActionPerformed
        SubjectManagement sm = new SubjectManagement();
        sm.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnSubjectsActionPerformed

    private void btnClassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClassActionPerformed
        ClassManagement cm = new ClassManagement();
        cm.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnClassActionPerformed

    private void btnTimeSlotsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimeSlotsActionPerformed
        TimeSlotManagement tm = new TimeSlotManagement();
        tm.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnTimeSlotsActionPerformed

    private void btnViewTimetableActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewTimetableActionPerformed
          ViewTimetable vt = new ViewTimetable();
        vt.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnViewTimetableActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        LoginFrame login = new LoginFrame();
        login.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void loadDashboardCounts()
    {
        DashboardDAO dao = new DashboardDAO();
        lblTeacherCount.setText(String.valueOf(dao.getTeacherCount()));
        
        lblSubjectCount.setText(String.valueOf(dao.getSubjectCount()));
        
        lblClassCount.setText(String.valueOf(dao.getClassCount()));
        
        lblRoomCount.setText(String.valueOf(dao.getRoomCount()));
        
        
                
                
    }
    
    private void loadTimetable()
    {
        TimeTableViewDAO dao = new TimeTableViewDAO();
        
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel)tblTimetable.getModel();
        dao.displayDashboardTimetable(model);
    }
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
            java.util.logging.Logger.getLogger(DashboardFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DashboardFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DashboardFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DashboardFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DashboardFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClass;
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnRooms;
    private javax.swing.JButton btnSubjects;
    private javax.swing.JButton btnTeachers;
    private javax.swing.JButton btnTimeSlots;
    private javax.swing.JButton btnTimetable;
    private javax.swing.JButton btnViewTimetable;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblClassCount;
    private javax.swing.JLabel lblRoomCount;
    private javax.swing.JLabel lblSubjectCount;
    private javax.swing.JLabel lblTeacherCount;
    private javax.swing.JLabel lblTimetableoverview;
    private javax.swing.JLabel lblTotalClasses;
    private javax.swing.JLabel lblTotalRoom;
    private javax.swing.JLabel lblTotalSubjects;
    private javax.swing.JLabel lblTotalTeachers;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel pnlMain;
    private javax.swing.JPanel pnlSideBar;
    private javax.swing.JPanel pnlSubjectCard;
    private javax.swing.JTable tblTimetable;
    // End of variables declaration//GEN-END:variables
}

