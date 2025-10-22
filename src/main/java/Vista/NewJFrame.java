
package Vista;

import Cliente.Registro;
import Cliente.RegistroControler;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


import Cliente.Estudiante;


import Cliente.ClienteCotroller;

/**
 *
 * @author saimo
 */
public class NewJFrame extends javax.swing.JFrame {

    private ClienteCotroller clienteController;
    private RegistroControler registroController;
    private DefaultTableModel modeloTablaCliente;
    private DefaultTableModel modeloTablaRegistro;
    private DefaultListModel<String> modeloListaCliente;
    private DefaultListModel<String> modeloListaProducto;
    
    /**
     * Creates new form NewJFrame
     */
    public NewJFrame() {
        initComponents();
        clienteController = new ClienteCotroller();
        registroController = new RegistroControler();
        inicializarTablas();
        inicializarListas();
        cargarDatosIniciales();
    }

    // Métodos auxiliares
    private void inicializarTablas() {
        // Configurar tabla de clientes
        modeloTablaCliente = new DefaultTableModel(
            new String[]{"Cédula", "Nombre"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTCliente.setModel(modeloTablaCliente);
        
        // Configurar tabla de registros
        modeloTablaRegistro = new DefaultTableModel(
            new String[]{"ID", "Producto", "Cédula Cliente"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTRegistro.setModel(modeloTablaRegistro);
    }
    
    private void inicializarListas() {
        modeloListaCliente = new DefaultListModel<>();
        jListaCliente.setModel(modeloListaCliente);
        
        modeloListaProducto = new DefaultListModel<>();
        jListaProducto.setModel(modeloListaProducto);
    }
    
    private void cargarDatosIniciales() {
        cargarClientes();
        cargarRegistros();
        cargarComboClientes();
        configurarEventosTablas();
    }
    
    private void configurarEventosTablas() {
        // Evento para seleccionar cliente de la tabla
        JTCliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = JTCliente.getSelectedRow();
                if (fila != -1) {
                    Txcedula.setText(modeloTablaCliente.getValueAt(fila, 0).toString());
                    TxNombre.setText(modeloTablaCliente.getValueAt(fila, 1).toString());
                }
            }
        });
        
        // Evento para seleccionar registro de la tabla
        JTRegistro.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = JTRegistro.getSelectedRow();
                if (fila != -1) {
                    JTProducto.setText(modeloTablaRegistro.getValueAt(fila, 1).toString());
                    String cedulaCliente = modeloTablaRegistro.getValueAt(fila, 2).toString();
                    
                    // Buscar y seleccionar el cliente en el combo
                    for (int i = 0; i < jboxCliente.getItemCount(); i++) {
                        if (jboxCliente.getItemAt(i).startsWith(cedulaCliente)) {
                            jboxCliente.setSelectedIndex(i);
                            break;
                        }
                    }
                }
            }
        });
    }
    
    private void cargarClientes() {
        ArrayList<Estudiante> clientes = clienteController.obtenerClientes();
        modeloTablaCliente.setRowCount(0);
        modeloListaCliente.clear();
        
        if (clientes != null) {
            for (Estudiante cliente : clientes) {
                modeloTablaCliente.addRow(new Object[]{
                    cliente.getCedula(),
                    cliente.getNombre()
                });
                modeloListaCliente.addElement(cliente.getCedula() + " - " + cliente.getNombre());
            }
        }
    }
    
    private void cargarRegistros() {
        ArrayList<Registro> registros = registroController.obtenerRegistros();
        modeloTablaRegistro.setRowCount(0);
        modeloListaProducto.clear();
        
        if (registros != null) {
            for (Registro registro : registros) {
                modeloTablaRegistro.addRow(new Object[]{
                    registro.getId(),
                    registro.getNombreProducto(),
                    registro.getCedula()
                });
                modeloListaProducto.addElement(registro.getId() + " - " + registro.getNombreProducto());
            }
        }
    }
    
    private void cargarComboClientes() {
        ArrayList<Estudiante> clientes = clienteController.obtenerClientes();
        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        
        if (clientes != null) {
            for (Estudiante cliente : clientes) {
                modelo.addElement(cliente.getCedula() + " - " + cliente.getNombre());
            }
        }
        jboxCliente.setModel(modelo);
    }
    
    private void limpiarCamposCliente() {
        Txcedula.setText("");
        TxNombre.setText("");
        TxBuscarCliente.setText("");
    }
    
    private void limpiarCamposRegistro() {
        JTProducto.setText("");
        TxBuscarRegistro.setText("");
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        JTCliente = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        Txcedula = new javax.swing.JTextPane();
        jScrollPane4 = new javax.swing.JScrollPane();
        TxNombre = new javax.swing.JTextPane();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        TxBuscarCliente = new javax.swing.JTextPane();
        jbtnGuardarCliente = new javax.swing.JButton();
        jbtnEditarCliente = new javax.swing.JButton();
        jbtnBuscarCliente = new javax.swing.JButton();
        jbtnBorrarCliente = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jboxCliente = new javax.swing.JComboBox<>();
        jbtnBorrarRegistro = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jbtnGuardarRegistro = new javax.swing.JButton();
        jbtnEditarRegistro = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        JTProducto = new javax.swing.JTextPane();
        jScrollPane6 = new javax.swing.JScrollPane();
        JTRegistro = new javax.swing.JTable();
        jScrollPane7 = new javax.swing.JScrollPane();
        jListaCliente = new javax.swing.JList<>();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane8 = new javax.swing.JScrollPane();
        jListaProducto = new javax.swing.JList<>();
        jScrollPane9 = new javax.swing.JScrollPane();
        TxBuscarRegistro = new javax.swing.JTextPane();
        jbtnBuscarRegistro = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel2.setText("Cedula:");

        JTCliente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(JTCliente);

        jLabel1.setText("Clientes");

        jLabel3.setText("Nombre");

        jScrollPane3.setViewportView(Txcedula);

        jScrollPane4.setViewportView(TxNombre);

        jLabel4.setText("Buscar:");

        jScrollPane5.setViewportView(TxBuscarCliente);

        jbtnGuardarCliente.setText("Guardar");
        jbtnGuardarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnGuardarClienteActionPerformed(evt);
            }
        });

        jbtnEditarCliente.setText("Editar");
        jbtnEditarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnEditarClienteActionPerformed(evt);
            }
        });

        jbtnBuscarCliente.setText("Buscar");
        jbtnBuscarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnBuscarClienteActionPerformed(evt);
            }
        });

        jbtnBorrarCliente.setText("Borrar");
        jbtnBorrarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnBorrarClienteActionPerformed(evt);
            }
        });

        jButton5.setText("Limpiar");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(74, 74, 74)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane3))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane5, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jScrollPane4))))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jbtnEditarCliente)
                            .addComponent(jbtnBorrarCliente)
                            .addComponent(jButton5)
                            .addComponent(jbtnBuscarCliente))
                        .addGap(18, 18, 18)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jbtnGuardarCliente)
                .addGap(24, 24, 24))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(jbtnGuardarCliente))
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jbtnEditarCliente)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jbtnBorrarCliente)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton5))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jbtnBuscarCliente)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel5.setText("Registro");

        jLabel6.setText("Cliente:");

        jLabel7.setText("Producto:");

        jboxCliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jboxCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jboxClienteActionPerformed(evt);
            }
        });

        jbtnBorrarRegistro.setText("Borrar");
        jbtnBorrarRegistro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnBorrarRegistroActionPerformed(evt);
            }
        });

        jButton8.setText("Limpiar");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jbtnGuardarRegistro.setText("Guardar");
        jbtnGuardarRegistro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnGuardarRegistroActionPerformed(evt);
            }
        });

        jbtnEditarRegistro.setText("Editar");
        jbtnEditarRegistro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnEditarRegistroActionPerformed(evt);
            }
        });

        jScrollPane2.setViewportView(JTProducto);

        JTRegistro.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane6.setViewportView(JTRegistro);

        jListaCliente.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane7.setViewportView(jListaCliente);

        jLabel8.setText("Lista Cliente");

        jLabel9.setText("Lista Producto");

        jListaProducto.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane8.setViewportView(jListaProducto);

        jScrollPane9.setViewportView(TxBuscarRegistro);

        jbtnBuscarRegistro.setText("Buscar");
        jbtnBuscarRegistro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnBuscarRegistroActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane8)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 14, Short.MAX_VALUE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jboxCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(28, 28, 28))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addComponent(jScrollPane9)
                                .addGap(18, 18, 18)
                                .addComponent(jbtnBuscarRegistro)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jbtnEditarRegistro)
                            .addComponent(jbtnBorrarRegistro)
                            .addComponent(jButton8)
                            .addComponent(jbtnGuardarRegistro)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(129, 129, 129)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(12, 12, 12))
                    .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 467, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(38, 38, 38)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel6)
                                    .addComponent(jboxCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(22, 22, 22)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jbtnBuscarRegistro)
                                    .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(9, 9, 9)
                                .addComponent(jbtnGuardarRegistro)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jbtnEditarRegistro)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jbtnBorrarRegistro)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton8))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(12, 12, 12)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jboxClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jboxClienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jboxClienteActionPerformed

    private void jbtnGuardarClienteActionPerformed(java.awt.event.ActionEvent evt) {                                                   
        String cedula = Txcedula.getText().trim();
        String nombre = TxNombre.getText().trim();
        System.out.println(cedula + nombre);
        if (cedula.isEmpty() || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Estudiante cliente = new Estudiante(cedula, nombre);
        if (clienteController.registrarCliente(cliente)) {
            JOptionPane.showMessageDialog(this, "Cliente registrado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCamposCliente();
            cargarClientes();
            cargarComboClientes();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar cliente", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void jbtnBorrarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnBorrarClienteActionPerformed
int filaSeleccionada = JTCliente.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor seleccione un cliente de la tabla", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String cedula = modeloTablaCliente.getValueAt(filaSeleccionada, 0).toString();
        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar este cliente?", "Confirmar", JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            if (clienteController.eliminarCliente(cedula)) {
                JOptionPane.showMessageDialog(this, "Cliente eliminado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCamposCliente();
                cargarClientes();
                cargarComboClientes();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar cliente", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_jbtnBorrarClienteActionPerformed

    private void jbtnEditarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnEditarClienteActionPerformed
        String cedula = Txcedula.getText().trim();
        String nombre = TxNombre.getText().trim();
        
        if (cedula.isEmpty() || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Estudiante cliente = new Estudiante(cedula, nombre);
        if (clienteController.editarCliente(cliente)) {
            JOptionPane.showMessageDialog(this, "Cliente editado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCamposCliente();
            cargarClientes();
            cargarComboClientes();
        } else {
            JOptionPane.showMessageDialog(this, "Error al editar cliente", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jbtnEditarClienteActionPerformed

    private void jbtnGuardarRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnGuardarRegistroActionPerformed
       String nombreProducto = JTProducto.getText().trim();
        String clienteSeleccionado = (String) jboxCliente.getSelectedItem();
        
        if (nombreProducto.isEmpty() || clienteSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Por favor complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String cedula = clienteSeleccionado.split(" - ")[0];
        Registro registro = new Registro(0, nombreProducto, cedula);
        
        if (registroController.registrarRegistro(registro)) {
            JOptionPane.showMessageDialog(this, "Registro guardado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCamposRegistro();
            cargarRegistros();
        } else {
            JOptionPane.showMessageDialog(this, "Error al guardar registro", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jbtnGuardarRegistroActionPerformed

    private void jbtnEditarRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnEditarRegistroActionPerformed
        int filaSeleccionada = JTRegistro.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor seleccione un registro de la tabla", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String nombreProducto = JTProducto.getText().trim();
        String clienteSeleccionado = (String) jboxCliente.getSelectedItem();
        
        if (nombreProducto.isEmpty() || clienteSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Por favor complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int id = Integer.parseInt(modeloTablaRegistro.getValueAt(filaSeleccionada, 0).toString());
        String cedula = clienteSeleccionado.split(" - ")[0];
        Registro registro = new Registro(id, nombreProducto, cedula);
        
        if (registroController.editarRegistro(registro)) {
            JOptionPane.showMessageDialog(this, "Registro editado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCamposRegistro();
            cargarRegistros();
        } else {
            JOptionPane.showMessageDialog(this, "Error al editar registro", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jbtnEditarRegistroActionPerformed

    private void jbtnBorrarRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnBorrarRegistroActionPerformed
         int filaSeleccionada = JTRegistro.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor seleccione un registro de la tabla", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int id = Integer.parseInt(modeloTablaRegistro.getValueAt(filaSeleccionada, 0).toString());
        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar este registro?", "Confirmar", JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            if (registroController.eliminarRegistro(id)) {
                JOptionPane.showMessageDialog(this, "Registro eliminado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCamposRegistro();
                cargarRegistros();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar registro", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_jbtnBorrarRegistroActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
          limpiarCamposRegistro();
        cargarRegistros();
    }//GEN-LAST:event_jButton8ActionPerformed


    private void jbtnBuscarClienteActionPerformed(java.awt.event.ActionEvent evt) {
        String cedula = TxBuscarCliente.getText().trim();
        
        if (cedula.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese una cédula", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        ArrayList<Estudiante> clientes = clienteController.buscarClientes(cedula);
        modeloTablaCliente.setRowCount(0);
        
        if (clientes != null && !clientes.isEmpty()) {
            for (Estudiante cliente : clientes) {
                modeloTablaCliente.addRow(new Object[]{
                    cliente.getCedula(),
                    cliente.getNombre()
                });
            }
        } else {
            JOptionPane.showMessageDialog(this, "No se encontraron clientes", "Información", JOptionPane.INFORMATION_MESSAGE);
            cargarClientes();
        }
    }

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {
        limpiarCamposCliente();
        cargarClientes();
    }



  

    private void jbtnBuscarRegistroActionPerformed(java.awt.event.ActionEvent evt) {
        String cedula = TxBuscarRegistro.getText().trim();
        
        if (cedula.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese una cédula", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        ArrayList<Registro> registros = registroController.buscarRegistros(cedula);
        modeloTablaRegistro.setRowCount(0);
        
        if (registros != null && !registros.isEmpty()) {
            for (Registro registro : registros) {
                modeloTablaRegistro.addRow(new Object[]{
                    registro.getId(),
                    registro.getNombreProducto(),
                    registro.getCedula()
                });
            }
        } else {
            JOptionPane.showMessageDialog(this, "No se encontraron registros", "Información", JOptionPane.INFORMATION_MESSAGE);
            cargarRegistros();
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
            java.util.logging.Logger.getLogger(NewJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(NewJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(NewJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(NewJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new NewJFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable JTCliente;
    private javax.swing.JTextPane JTProducto;
    private javax.swing.JTable JTRegistro;
    private javax.swing.JTextPane TxBuscarCliente;
    private javax.swing.JTextPane TxBuscarRegistro;
    private javax.swing.JTextPane TxNombre;
    private javax.swing.JTextPane Txcedula;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JList<String> jListaCliente;
    private javax.swing.JList<String> jListaProducto;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JComboBox<String> jboxCliente;
    private javax.swing.JButton jbtnBorrarCliente;
    private javax.swing.JButton jbtnBorrarRegistro;
    private javax.swing.JButton jbtnBuscarCliente;
    private javax.swing.JButton jbtnBuscarRegistro;
    private javax.swing.JButton jbtnEditarCliente;
    private javax.swing.JButton jbtnEditarRegistro;
    private javax.swing.JButton jbtnGuardarCliente;
    private javax.swing.JButton jbtnGuardarRegistro;
    // End of variables declaration//GEN-END:variables
}
