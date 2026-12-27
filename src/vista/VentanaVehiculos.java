package vista;
import dao.MarcaDAO;
import dao.VehiculoDAO;
import java.awt.PageAttributes;
import modelos.marca;
import modelos.Vehiculo;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class VentanaVehiculos extends javax.swing.JFrame {
private void cargarMarcas() {

    MarcaDAO dao = new MarcaDAO();

    List<marca> lista = dao.listar();

    DefaultComboBoxModel<String> modelo =
            new DefaultComboBoxModel<>();

    for (marca marca : lista) {
        modelo.addElement(marca.getNombre());
    }

    cbMarca.setModel(modelo);
}
    /**
     * Creates new form VentanaVehiculos
     */

private void cargarVehiculos() {

    DefaultTableModel modelo = new DefaultTableModel();

    modelo.addColumn("ID");
    modelo.addColumn("Modelo");
    modelo.addColumn("Versión");
    modelo.addColumn("Año");
    modelo.addColumn("Kilometraje");
    modelo.addColumn("Precio");
    modelo.addColumn("Estado");
    modelo.addColumn("Marca");

    VehiculoDAO dao = new VehiculoDAO();

    List<Object[]> lista = dao.listarConMarca();

    for (Object[] fila : lista) {
        modelo.addRow(fila);
    }

    tablaVehiculos.setModel(modelo);
    tablaVehiculos.getColumnModel().getColumn(0).setPreferredWidth(40);  // ID
    tablaVehiculos.getColumnModel().getColumn(1).setPreferredWidth(120); // Modelo
    tablaVehiculos.getColumnModel().getColumn(2).setPreferredWidth(100); // Versión
    tablaVehiculos.getColumnModel().getColumn(3).setPreferredWidth(50);  // Año
    tablaVehiculos.getColumnModel().getColumn(4).setPreferredWidth(90); // Kilometraje
    tablaVehiculos.getColumnModel().getColumn(5).setPreferredWidth(110); // Precio
    tablaVehiculos.getColumnModel().getColumn(6).setPreferredWidth(100); // Estado
    tablaVehiculos.getColumnModel().getColumn(7).setPreferredWidth(100); // Marca
}

private void buscarVehiculos() {

    DefaultTableModel modelo = new DefaultTableModel();

    modelo.addColumn("ID");
    modelo.addColumn("Modelo");
    modelo.addColumn("Versión");
    modelo.addColumn("Año");
    modelo.addColumn("Kilometraje");
    modelo.addColumn("Precio");
    modelo.addColumn("Estado");
    modelo.addColumn("Marca");

    VehiculoDAO dao = new VehiculoDAO();

    String texto = txtBuscar.getText().trim();
    String marca = cbFiltroMarca.getSelectedItem().toString();
    List<Object[]> lista = dao.buscar(texto, marca);
    for (Object[] fila : lista) {
        modelo.addRow(fila);
    }

    tablaVehiculos.setModel(modelo);
    tablaVehiculos.setModel(modelo);

// Ajustar ancho de las columnas
tablaVehiculos.getColumnModel().getColumn(0).setPreferredWidth(40);
tablaVehiculos.getColumnModel().getColumn(1).setPreferredWidth(120);
tablaVehiculos.getColumnModel().getColumn(2).setPreferredWidth(100);
tablaVehiculos.getColumnModel().getColumn(3).setPreferredWidth(50);
tablaVehiculos.getColumnModel().getColumn(4).setPreferredWidth(90);
tablaVehiculos.getColumnModel().getColumn(5).setPreferredWidth(110);
tablaVehiculos.getColumnModel().getColumn(6).setPreferredWidth(100);
tablaVehiculos.getColumnModel().getColumn(7).setPreferredWidth(100);
}

    public VentanaVehiculos() {
        initComponents();
        configurarInicio();
        
        // Personalizar ComboBox de marcas
javax.swing.plaf.basic.BasicComboBoxUI estiloCombo =
        new javax.swing.plaf.basic.BasicComboBoxUI() {

    @Override
    protected javax.swing.JButton createArrowButton() {

        javax.swing.JButton boton = new javax.swing.JButton("▼");

        boton.setBackground(new java.awt.Color(23, 37, 84));
        boton.setForeground(java.awt.Color.WHITE);

        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setFont(new java.awt.Font(
                "Arial", java.awt.Font.BOLD, 10
        ));

        return boton;
    }
};

cbMarca.setUI(estiloCombo);

// fin ESTILO cbMarca

// Estilo para el ComboBox del filtro
javax.swing.plaf.basic.BasicComboBoxUI estiloFiltro =
        new javax.swing.plaf.basic.BasicComboBoxUI() {

    @Override
    protected javax.swing.JButton createArrowButton() {
        javax.swing.JButton boton = new javax.swing.JButton("▼");

        boton.setBackground(new java.awt.Color(23, 37, 84));
        boton.setForeground(java.awt.Color.WHITE);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 10));

        return boton;
    }
};

cbFiltroMarca.setUI(estiloFiltro);

// FIN ESTILO comboBox del filtro
        
       tablaVehiculos.getTableHeader().setDefaultRenderer(
    new javax.swing.table.DefaultTableCellRenderer() {

        @Override
        public java.awt.Component getTableCellRendererComponent(
                javax.swing.JTable table,
                Object value,
                boolean isSelected,
                boolean hasFocus,
                int row,
                int column) {

            javax.swing.JLabel label = (javax.swing.JLabel)
                super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column
                );

            label.setOpaque(true);
            label.setBackground(new java.awt.Color(23, 37, 84));
            label.setForeground(java.awt.Color.WHITE);
            label.setFont(new java.awt.Font(
                "Arial", java.awt.Font.BOLD, 12
            ));
            label.setHorizontalAlignment(
    javax.swing.SwingConstants.LEFT
);

label.setBorder(
    javax.swing.BorderFactory.createEmptyBorder(0, 8, 0, 0)
);

            return label;
        }
    }
);
        
        // Personalizar encabezado de la tabla
tablaVehiculos.getTableHeader().setBackground(
    new java.awt.Color(23, 37, 84)
);

tablaVehiculos.getTableHeader().setForeground(
    java.awt.Color.WHITE
);

tablaVehiculos.getTableHeader().setFont(
    new java.awt.Font("Arial", java.awt.Font.BOLD, 12)
);

// FIN Personalizar encabezado de la tabla
        
         txtBuscar.getDocument().addDocumentListener(new DocumentListener() {

        @Override
        public void insertUpdate(DocumentEvent e) {
            buscarVehiculos();
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            buscarVehiculos();
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            buscarVehiculos();
        }
    });
        
        ((javax.swing.text.AbstractDocument) txtAnio.getDocument())
            .setDocumentFilter(new SoloNumeros());
        
        ((javax.swing.text.AbstractDocument) txtKilometraje.getDocument())
            .setDocumentFilter(new SoloNumeros());
        
        ((javax.swing.text.AbstractDocument) txtPrecio.getDocument())
        .setDocumentFilter(new SoloDecimales());
        
        cargarMarcas();
        cargarFiltroMarcas();
        cargarVehiculos();
        
    }
    
        private void configurarInicio(){
            this.setTitle("Ventana de 'Gestion de vehiculos'");
            this.setLocationRelativeTo(null);
        }
    
    private void cargarFiltroMarcas() {

    MarcaDAO dao = new MarcaDAO();
    List<marca> lista = dao.listar();

    cbFiltroMarca.removeAllItems();

    cbFiltroMarca.addItem("Todas las marcas");

    for (marca marca : lista) {
        cbFiltroMarca.addItem(marca.getNombre());
    }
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
        jLabel3 = new javax.swing.JLabel();
        btnVolver = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        lblModelo = new javax.swing.JLabel();
        txtModelo = new javax.swing.JTextField();
        txtAnio = new javax.swing.JTextField();
        txtPrecio = new javax.swing.JTextField();
        lblPrecio = new javax.swing.JLabel();
        lblAnio = new javax.swing.JLabel();
        lblVersion = new javax.swing.JLabel();
        txtVersion = new javax.swing.JTextField();
        lblKilometraje = new javax.swing.JLabel();
        txtKilometraje = new javax.swing.JTextField();
        lblMarca = new javax.swing.JLabel();
        cbMarca = new javax.swing.JComboBox<>();
        btnAgregar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        cbFiltroMarca = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaVehiculos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(153, 153, 153));
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(0, 0, 255));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("GESTION DE VEHICULOS ");

        btnVolver.setBackground(new java.awt.Color(0, 0, 255));
        btnVolver.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnVolver.setForeground(new java.awt.Color(255, 255, 255));
        btnVolver.setText("← Regresar al menu");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnVolver)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 51, Short.MAX_VALUE)
                    .addComponent(btnVolver, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblModelo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblModelo.setText("Modelo");

        txtModelo.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        txtModelo.setForeground(new java.awt.Color(51, 51, 51));
        txtModelo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));

        txtAnio.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        txtAnio.setForeground(new java.awt.Color(51, 51, 51));
        txtAnio.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        txtAnio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAnioActionPerformed(evt);
            }
        });

        txtPrecio.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        txtPrecio.setForeground(new java.awt.Color(51, 51, 51));
        txtPrecio.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));

        lblPrecio.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblPrecio.setText("Precio");

        lblAnio.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblAnio.setText("Año");

        lblVersion.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblVersion.setText("Versión");

        txtVersion.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        txtVersion.setForeground(new java.awt.Color(51, 51, 51));
        txtVersion.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));

        lblKilometraje.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblKilometraje.setText("Kilometraje");

        txtKilometraje.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        txtKilometraje.setForeground(new java.awt.Color(51, 51, 51));
        txtKilometraje.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));

        lblMarca.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lblMarca.setText("Marca");

        cbMarca.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        cbMarca.setForeground(new java.awt.Color(51, 51, 51));
        cbMarca.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbMarca.setToolTipText("hola");
        cbMarca.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(102, 102, 102)), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(102, 102, 102))); // NOI18N

        btnAgregar.setBackground(new java.awt.Color(51, 204, 0));
        btnAgregar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        btnModificar.setBackground(new java.awt.Color(0, 102, 255));
        btnModificar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnModificar.setForeground(new java.awt.Color(255, 255, 255));
        btnModificar.setText("Modificar");
        btnModificar.setPreferredSize(new java.awt.Dimension(71, 23));
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnEliminar.setBackground(new java.awt.Color(255, 0, 0));
        btnEliminar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.setPreferredSize(new java.awt.Dimension(71, 23));
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setText("Buscar:");

        txtBuscar.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        txtBuscar.setForeground(new java.awt.Color(51, 51, 51));
        txtBuscar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        txtBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscarActionPerformed(evt);
            }
        });

        cbFiltroMarca.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        cbFiltroMarca.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbFiltroMarca.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(102, 102, 102))); // NOI18N
        cbFiltroMarca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbFiltroMarcaActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel2.setText("Marca:");

        tablaVehiculos.setForeground(new java.awt.Color(102, 102, 102));
        tablaVehiculos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Modelo", "Año", "Marca"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaVehiculos.setSelectionForeground(new java.awt.Color(51, 0, 153));
        tablaVehiculos.getTableHeader().setReorderingAllowed(false);
        tablaVehiculos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaVehiculosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaVehiculos);
        if (tablaVehiculos.getColumnModel().getColumnCount() > 0) {
            tablaVehiculos.getColumnModel().getColumn(0).setResizable(false);
            tablaVehiculos.getColumnModel().getColumn(1).setResizable(false);
            tablaVehiculos.getColumnModel().getColumn(2).setResizable(false);
        }

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtPrecio, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtAnio)
                            .addComponent(txtModelo)
                            .addComponent(lblModelo, javax.swing.GroupLayout.DEFAULT_SIZE, 245, Short.MAX_VALUE)
                            .addComponent(lblAnio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblPrecio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(79, 79, 79)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblVersion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblMarca, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtVersion)
                            .addComponent(txtKilometraje)
                            .addComponent(cbMarca, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblKilometraje, javax.swing.GroupLayout.DEFAULT_SIZE, 245, Short.MAX_VALUE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(105, 105, 105)
                        .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 104, Short.MAX_VALUE)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cbFiltroMarca, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(4, 4, 4))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 575, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblVersion, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtModelo)
                    .addComponent(txtVersion, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKilometraje, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAnio, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtKilometraje)
                    .addComponent(txtAnio, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtPrecio)
                    .addComponent(cbMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbFiltroMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(92, 92, 92))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 762, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtAnioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAnioActionPerformed
        
    }//GEN-LAST:event_txtAnioActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        
        
    try {

        String modelo = txtModelo.getText().trim();
        String version = txtVersion.getText().trim();
int anio = Integer.parseInt(txtAnio.getText());

        if (anio < 1900 || anio > 2026) {
    javax.swing.JOptionPane.showMessageDialog(
        this, "El año debe estar entre 1900 y 2026"
    );
    return;
}
        int kilometraje = Integer.parseInt(txtKilometraje.getText());
        if (kilometraje < 0) {
    javax.swing.JOptionPane.showMessageDialog(
        this, "El kilometraje no puede ser negativo"
    );
    return;
}
        double precio = Double.parseDouble(txtPrecio.getText());
        if (precio <= 0) {
    javax.swing.JOptionPane.showMessageDialog(
        this, "El precio debe ser mayor que cero"
    );
    return;
}

        String marcaNombre = cbMarca.getSelectedItem().toString();

        if (modelo.isEmpty() || version.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Completá los campos del vehículo"
            );
            return;
        }

        MarcaDAO marcaDAO = new MarcaDAO();

        int marcaId = marcaDAO.obtenerIdPorNombre(marcaNombre);

        if (marcaId == -1) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "No se encontró la marca seleccionada"
            );
            return;
        }

        Vehiculo vehiculo = new Vehiculo(
            0,
            modelo,
            version,
            anio,
            kilometraje,
            precio,
            "DISPONIBLE",
            marcaId
        );

        VehiculoDAO dao = new VehiculoDAO();

        if (dao.registrar(vehiculo)) {

            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Vehículo registrado correctamente"
            );

            txtModelo.setText("");
            txtVersion.setText("");
            txtAnio.setText("");
            txtKilometraje.setText("");
            txtPrecio.setText("");
            
            cargarVehiculos();

        } else {

            javax.swing.JOptionPane.showMessageDialog(
                this,
                "No se pudo registrar el vehículo"
            );
        }

    } catch (NumberFormatException e) {

        javax.swing.JOptionPane.showMessageDialog(
            this,
            "El año, kilometraje y precio deben ser números"
        );
    }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void tablaVehiculosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaVehiculosMouseClicked
        int fila = tablaVehiculos.getSelectedRow();

if (fila != -1) {

    txtModelo.setText(
        tablaVehiculos.getValueAt(fila, 1).toString()
    );

    txtVersion.setText(
        tablaVehiculos.getValueAt(fila, 2).toString()
    );

    txtAnio.setText(
        tablaVehiculos.getValueAt(fila, 3).toString()
    );

    txtKilometraje.setText(
        tablaVehiculos.getValueAt(fila, 4).toString()
    );

    txtPrecio.setText(
        tablaVehiculos.getValueAt(fila, 5).toString()
    );

    String marca = tablaVehiculos.getValueAt(fila, 7).toString();

    cbMarca.setSelectedItem(marca);
}
    }//GEN-LAST:event_tablaVehiculosMouseClicked

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        int fila = tablaVehiculos.getSelectedRow();

    if (fila == -1) {
        javax.swing.JOptionPane.showMessageDialog(
            this, "Seleccioná un vehículo de la tabla"
        );
        return;
    }

    try {
        int id = Integer.parseInt(
            tablaVehiculos.getValueAt(fila, 0).toString()
        );

        String modelo = txtModelo.getText().trim();
        String version = txtVersion.getText().trim();

        if (modelo.isEmpty() || version.isEmpty()
                || txtAnio.getText().trim().isEmpty()
                || txtKilometraje.getText().trim().isEmpty()
                || txtPrecio.getText().trim().isEmpty()) {

            javax.swing.JOptionPane.showMessageDialog(
                this, "Completá todos los campos"
            );
            return;
        }

        int anio = Integer.parseInt(txtAnio.getText());
        if (anio < 1900 || anio > 2026) {
    javax.swing.JOptionPane.showMessageDialog(
        this, "El año debe estar entre 1900 y 2026"
    );
    return;
}
        int kilometraje = Integer.parseInt(txtKilometraje.getText());
        double precio = Double.parseDouble(txtPrecio.getText());

        String marcaNombre = cbMarca.getSelectedItem().toString();

        MarcaDAO marcaDAO = new MarcaDAO();
        int marcaId = marcaDAO.obtenerIdPorNombre(marcaNombre);

        if (marcaId == -1) {
            javax.swing.JOptionPane.showMessageDialog(
                this, "No se encontró la marca seleccionada"
            );
            return;
        }

        String estado = tablaVehiculos.getValueAt(fila, 6).toString();

        Vehiculo vehiculo = new Vehiculo(
            id, modelo, version, anio, kilometraje,
            precio, estado, marcaId
        );

        VehiculoDAO dao = new VehiculoDAO();

        if (dao.actualizar(vehiculo)) {
            javax.swing.JOptionPane.showMessageDialog(
                this, "Vehículo modificado correctamente"
            );

            txtModelo.setText("");
            txtVersion.setText("");
            txtAnio.setText("");
            txtKilometraje.setText("");
            txtPrecio.setText("");

            cargarVehiculos();

        } else {
            javax.swing.JOptionPane.showMessageDialog(
                this, "No se pudo modificar el vehículo"
            );
        }

    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(
            this, "El año, kilometraje y precio deben ser números válidos"
        );
    }
    
    
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        int fila = tablaVehiculos.getSelectedRow();

    if (fila == -1) {
        javax.swing.JOptionPane.showMessageDialog(
            this, "Seleccioná un vehículo de la tabla"
        );
        return;
    }

    int id = Integer.parseInt(
        tablaVehiculos.getValueAt(fila, 0).toString()
    );

    int respuesta = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "¿Estás seguro de que querés eliminar este vehículo?",
        "Confirmar eliminación",
        javax.swing.JOptionPane.YES_NO_OPTION
    );

    if (respuesta == javax.swing.JOptionPane.YES_OPTION) {

        VehiculoDAO dao = new VehiculoDAO();

        if (dao.eliminar(id)) {
            javax.swing.JOptionPane.showMessageDialog(
                this, "Vehículo eliminado correctamente"
            );

            txtModelo.setText("");
            txtVersion.setText("");
            txtAnio.setText("");
            txtKilometraje.setText("");
            txtPrecio.setText("");

            cargarVehiculos();

        } else {
            javax.swing.JOptionPane.showMessageDialog(
                this, "No se pudo eliminar el vehículo"
            );
        }
        
        
    }

    }//GEN-LAST:event_btnEliminarActionPerformed

    private void txtBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarActionPerformed

    private void cbFiltroMarcaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbFiltroMarcaActionPerformed
        cbFiltroMarca.addActionListener(new java.awt.event.ActionListener() {
    @Override
    public void actionPerformed(java.awt.event.ActionEvent evt) {
        buscarVehiculos();
    }
});
    }//GEN-LAST:event_cbFiltroMarcaActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        // BOTON REGRESAR

        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    
    /**
     * @param args the command line arguments
     */
    public void main(String args[]) {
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
            java.util.logging.Logger.getLogger(VentanaVehiculos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VentanaVehiculos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VentanaVehiculos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VentanaVehiculos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentanaVehiculos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<String> cbFiltroMarca;
    private javax.swing.JComboBox<String> cbMarca;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAnio;
    private javax.swing.JLabel lblKilometraje;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblModelo;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblVersion;
    private javax.swing.JTable tablaVehiculos;
    private javax.swing.JTextField txtAnio;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtKilometraje;
    private javax.swing.JTextField txtModelo;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtVersion;
    // End of variables declaration//GEN-END:variables
}
