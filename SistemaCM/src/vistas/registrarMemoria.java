package vistas;

import controller.registroMemoriasController;
import data.alumnosData;
import data.docentesData;
import data.registroMemoriasData;
import java.io.File;
import java.io.FileNotFoundException;
import java.sql.SQLException;
import java.util.*;
import java.util.logging.*;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class registrarMemoria extends javax.swing.JFrame {

    private String matricula;
    private boolean lostFocus = false;
    registroMemoriasController controller = new registroMemoriasController();
    boolean flagComboTecnico = false;
    String ruta = null;

    public registrarMemoria() {
//        jbtRegistrar.setEnabled(true);
        initComponents();
        cargarCombos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jtfMemoria = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jtfMatricula = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jtfNombre = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jtfaPaterno = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jtfaMaterno = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jtfGeneracion = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jtfGrado = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jtfEmpresa = new javax.swing.JTextField();
        calendario = new com.toedter.calendar.JDateChooser();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jcomboTecnico = new javax.swing.JComboBox<>();
        jLabel13 = new javax.swing.JLabel();
        comboAcademico = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        jComboAbstract = new javax.swing.JComboBox<>();
        jLabel15 = new javax.swing.JLabel();
        jftEmpresarial = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jbtRegistrar = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(24, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(17, 17, 17))
        );

        jLabel2.setFont(new java.awt.Font("Arial", 1, 25)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 108, 77));
        jLabel2.setText("REGISTRAR MEMORIA");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jLabel3.setText("Título de Memoria:");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jLabel4.setText("Matrícula:");

        jtfMatricula.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jtfMatriculaFocusLost(evt);
            }
        });
        jtfMatricula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtfMatriculaActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jLabel5.setText("Nombre(s):");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jLabel6.setText("Apellido Paterno:");

        jtfaPaterno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtfaPaternoActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jLabel7.setText("Apellido Materno:");

        jLabel8.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jLabel8.setText("Grado:");

        jtfGeneracion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtfGeneracionActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jLabel9.setText("Generación:");

        jtfGrado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtfGradoActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jLabel10.setText("Nombre de la Empresa:");

        jtfEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtfEmpresaActionPerformed(evt);
            }
        });

        calendario.setToolTipText("");

        jLabel11.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jLabel11.setText("Fecha de Terminación:");

        jLabel12.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jLabel12.setText("Asesor(a) Académico(a):");

        jcomboTecnico.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jcomboTecnico.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione..." }));
        jcomboTecnico.setToolTipText("");
        jcomboTecnico.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                jcomboTecnicoFocusGained(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jLabel13.setText("Revisor(a) Técnico(a):");

        comboAcademico.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        comboAcademico.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione..." }));
        comboAcademico.setToolTipText("");
        comboAcademico.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                comboAcademicoItemStateChanged(evt);
            }
        });

        jLabel14.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jLabel14.setText("Revisor(a) de Abstract:");

        jComboAbstract.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jComboAbstract.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione..." }));
        jComboAbstract.setToolTipText("");

        jLabel15.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jLabel15.setText("Asesor(a) Empresarial:");

        jftEmpresarial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jftEmpresarialActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(0, 108, 77));
        jButton1.setFont(new java.awt.Font("Arial", 3, 15)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Adjuntar PDF");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jbtRegistrar.setBackground(new java.awt.Color(0, 108, 77));
        jbtRegistrar.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jbtRegistrar.setForeground(new java.awt.Color(255, 255, 255));
        jbtRegistrar.setText("Registar Memoria");
        jbtRegistrar.setEnabled(false);
        jbtRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtRegistrarActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(0, 108, 77));
        jButton3.setFont(new java.awt.Font("Arial", 1, 15)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Generar Documentos");
        jButton3.setEnabled(false);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(70, 70, 70)
                                .addComponent(jButton1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jbtRegistrar)
                                .addGap(140, 140, 140)
                                .addComponent(jButton3))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(comboAcademico, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel12))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jcomboTecnico, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel13))
                                .addGap(52, 52, 52)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel14)
                                    .addComponent(jComboAbstract, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jftEmpresarial, javax.swing.GroupLayout.PREFERRED_SIZE, 684, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(101, 101, 101)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jtfGrado, javax.swing.GroupLayout.DEFAULT_SIZE, 323, Short.MAX_VALUE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(36, 36, 36)
                                        .addComponent(jLabel8))
                                    .addComponent(jtfNombre)
                                    .addComponent(jtfMatricula)
                                    .addComponent(jLabel5)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(114, 114, 114)
                                .addComponent(jLabel4)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jtfGeneracion, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel6)
                                        .addComponent(jtfaPaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(38, 38, 38)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(jtfaMaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel9)
                            .addComponent(calendario, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(50, 50, 50)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jtfMemoria, javax.swing.GroupLayout.PREFERRED_SIZE, 683, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(205, 205, 205)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(28, 28, 28)
                                .addComponent(jLabel10)
                                .addGap(18, 18, 18)
                                .addComponent(jtfEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 683, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(44, 44, 44))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jLabel2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jtfMemoria, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel11))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jtfMatricula, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(calendario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(jLabel6))
                        .addGap(5, 5, 5))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jtfaMaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jtfaPaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jtfNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jtfGeneracion, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jtfGrado, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(jtfEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(jLabel13)
                    .addComponent(jLabel14))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboAcademico, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jcomboTecnico, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboAbstract, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jftEmpresarial, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15))
                .addGap(66, 66, 66)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jbtRegistrar)
                    .addComponent(jButton3))
                .addGap(72, 72, 72))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jtfMatriculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtfMatriculaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtfMatriculaActionPerformed

    private void jtfGeneracionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtfGeneracionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtfGeneracionActionPerformed

    private void jtfGradoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtfGradoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtfGradoActionPerformed

    private void jtfEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtfEmpresaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtfEmpresaActionPerformed

    private void jftEmpresarialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jftEmpresarialActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jftEmpresarialActionPerformed

    //Perder el foco del campo de matricula
    private void jtfMatriculaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jtfMatriculaFocusLost
        // TODO add your handling code here:

        lostFocus = false;
        matricula = jtfMatricula.getText();

//        try {
//            lostFocus = controller.lostFocus(matricula);
//            matricula = "";
//
//            if (!lostFocus) {
//                JOptionPane.showMessageDialog(registrarMemoria.this, "No hay registro con la matrícula ingresada " + "" + "!");
//                jtfMatricula.setText("");
//
//            } else {
//                JOptionPane.showMessageDialog(registrarMemoria.this, "Ya existe la matrícula " + "" + "!");
//                jtfMatricula.setText("");
//
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(registrarMemoria.class.getName()).log(Level.SEVERE, null, ex);
//        }

    }//GEN-LAST:event_jtfMatriculaFocusLost

    private void jcomboTecnicoFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jcomboTecnicoFocusGained

        if (comboAcademico.getSelectedIndex() == 0) {
            this.comboAcademico.requestFocus(true);
            JOptionPane.showMessageDialog(registrarMemoria.this, "Seleccione primero un asesor académico");
        } else {
            if (jcomboTecnico.getSelectedIndex() == 0) {
                docentesData dataSelect = (docentesData) comboAcademico.getSelectedItem();
                cargarCombos(dataSelect.getIdDocente());
            }

        }

    }//GEN-LAST:event_jcomboTecnicoFocusGained

    private void comboAcademicoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_comboAcademicoItemStateChanged
        this.jcomboTecnico.requestFocus(true);
        if (comboAcademico.getItemCount() > 0) {
            docentesData dataSelect = (docentesData) comboAcademico.getSelectedItem();
        }
    }//GEN-LAST:event_comboAcademicoItemStateChanged

    private void jbtRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtRegistrarActionPerformed

        alumnosData dataAlumnos = new alumnosData(
                jtfMatricula.getText(),
                jtfNombre.getText(),
                jtfaPaterno.getText(),
                jtfaMaterno.getText(),
                jtfGrado.getText(),
                "TIC",
                jtfGeneracion.getText());

        Date date = calendario.getDate();
        long d = date.getTime();
        java.sql.Date fecha = new java.sql.Date(d);

        docentesData academico = (docentesData) comboAcademico.getSelectedItem();
        docentesData tecnico = (docentesData) jcomboTecnico.getSelectedItem();
        docentesData Aabstract = (docentesData) jComboAbstract.getSelectedItem();

        registroMemoriasData dataMemoria = new registroMemoriasData(
                dataAlumnos.getMatricula(),
                jtfMemoria.getText(),
                fecha,
                jtfEmpresa.getText(),
                academico.getIdDocente(),
                jftEmpresarial.getText(),
                tecnico.getIdDocente(),
                Aabstract.getIdDocente(),
                ruta);

        try {
            controller.agregarAlumno(dataAlumnos);
            controller.agregarMemoria(dataMemoria, ruta);

        } catch (FileNotFoundException ex) {
            Logger.getLogger(registrarMemoria.class.getName()).log(Level.SEVERE, null, ex);
        }


    }//GEN-LAST:event_jbtRegistrarActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
//        JFileChooser fileChooser = new JFileChooser();
//        int opcion = fileChooser.showOpenDialog(null);

//        if (opcion == JFileChooser.APPROVE_OPTION) {
//            File archivoSeleccionado = fileChooser.getSelectedFile();
//            ruta = archivoSeleccionado.getAbsolutePath();
//            System.out.println("Ruta seleccionada: " + ruta);
//        }
        if (!jtfMemoria.getText().equals("") & !jtfMatricula.getText().equals("") & !jtfNombre.getText().equals("")
                & !jtfaPaterno.getText().equals("") & !jtfaMaterno.getText().equals("") & !jtfGrado.getText().equals("")
                & !jtfGeneracion.getText().equals("") & !jtfEmpresa.getText().equals("") & calendario.getDate() != null
                & comboAcademico.getSelectedIndex() != 0 & jcomboTecnico.getSelectedIndex() != 0 & jComboAbstract.getSelectedIndex() != 0 & !jftEmpresarial.getText().equals("")) {
            System.out.println("diferente de null ");
            JFileChooser fileChooser = new JFileChooser();
            int opcion = fileChooser.showOpenDialog(null);

            if (opcion == JFileChooser.APPROVE_OPTION) {
                File archivoSeleccionado = fileChooser.getSelectedFile();
                ruta = archivoSeleccionado.getAbsolutePath();
                System.out.println("Ruta seleccionada: " + ruta);
                jbtRegistrar.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(null, "Seleccionar un archivo ");
                System.out.println("Es nulo ");
                return;
            }

        } else {
            JOptionPane.showMessageDialog(null, "Favor de llenar todos los campos");
            System.out.println("Es nulo ");
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jtfaPaternoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtfaPaternoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtfaPaternoActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    public void cargarCombos() {
        ArrayList<docentesData> data = new ArrayList<>(controller.consAsesorAcad(0));
        for (int x = 0; x < data.size(); x++) {
            if (data.get(x).getEsAbstract() == 0) {
                this.comboAcademico.addItem(data.get(x));
            } else {
                this.jComboAbstract.addItem(data.get(x));
            }
        }
    }

    public void cargarCombos(int id) {
        ArrayList<docentesData> data = new ArrayList<>(controller.consAsesorAcad(id));
        for (int x = 0; x < data.size(); x++) {
            if (data.get(x).getEsAbstract() == 0) {
                this.jcomboTecnico.addItem(data.get(x));
            }
        }
    }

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
            java.util.logging.Logger.getLogger(registrarMemoria.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(registrarMemoria.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(registrarMemoria.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(registrarMemoria.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new registrarMemoria().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser calendario;
    private javax.swing.JComboBox<Object> comboAcademico;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    public javax.swing.JComboBox<Object> jComboAbstract;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton jbtRegistrar;
    private javax.swing.JComboBox<Object> jcomboTecnico;
    private javax.swing.JTextField jftEmpresarial;
    private javax.swing.JTextField jtfEmpresa;
    public javax.swing.JTextField jtfGeneracion;
    public javax.swing.JTextField jtfGrado;
    public javax.swing.JTextField jtfMatricula;
    private javax.swing.JTextField jtfMemoria;
    public javax.swing.JTextField jtfNombre;
    public javax.swing.JTextField jtfaMaterno;
    public javax.swing.JTextField jtfaPaterno;
    // End of variables declaration//GEN-END:variables
}
