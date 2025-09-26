package Vista;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;//esta linea se agrega al solucionar el problema de DefaultTableModel
import logica.Persona;

public class Formulario extends javax.swing.JFrame {

    private Persona[] registro;  //agregar esta linea y solucionar el problema en el foco 
    DefaultTableModel modelo = new DefaultTableModel(); //darle en el foco y agregar una libreria arriba
    //el modelo es el formato que se le va a dar a la tabla, osea sus cosas como columnas, filas y asi 

    public Formulario() {//metodo constructor de la clase 
        initComponents();

        this.setLocationRelativeTo(this);

        registro = new Persona[0];
        inicio();

        String[] encabezados = {"Documento", "Nombre", "Email", "Celular", "Edad"};  //los encabezados de la tabla para mostrar la info

        modelo.setColumnIdentifiers(encabezados);
        //un modelo que se le da cierto fotmato a la tabla 

        tblDatos.setModel(modelo);//en la tabla ponerle el modelo ya estipulado arriba
        

    }

    public void insertar(String documento, String nombre, int edad, String email, int celular) {
        registro = redimensionar();
        registro[registro.length - 1] = new Persona(documento, nombre, email, celular, edad); //ultima posicion de registro se crea un objeto de la clase persona con los vsalores

        JOptionPane.showMessageDialog(this, "registro exitoso, gracias " + nombre, "---CONFIRMACION---", JOptionPane.INFORMATION_MESSAGE);
        //THIS = la ventana centrada  / 2da posicion = mensaje / 3ra posicion = titulo de la ventana / 4ta posicion = se pone eso

        lblContador.setText(registro.length + "");  //para pasar un entero a string con +"" al final 

        limpiar();

        mostrar(); //mostar los datos de la tabla de lo del constructor de mostrar
    }

    public void mostrar() {//mostrar la info guardad en la tabla 

        if (registro != null) {  //un if para cuano no halla nada 

            modelo.setRowCount(0);//esto evita que se vuelvan a poner datos que ya estan en la tabla, limpia la tabla

            for (int i = 0; i < registro.length; i++) {  //este for reocorre el vector de la info para mostrarla en la tabla
                modelo.addRow(new Object[]{registro[i].getDocumento(),//añadir una fila 
                    registro[i].getNombre(),
                    registro[i].getEmail(), //todo estos son lo que estan guardados y se van a mostrar, en orden como esta el String de encabezado 
                    registro[i].getCelular(),
                    registro[i].getEdad()});

            }

        }

    }

    public void actualizar(String nombre, String email, int edad, int celular) {
        registro[tblDatos.getSelectedRow()].setNombre(nombre);
        registro[tblDatos.getSelectedRow()].setEmail(email);
        registro[tblDatos.getSelectedRow()].setCelular(celular);
        registro[tblDatos.getSelectedRow()].setEdad(edad);

        JOptionPane.showMessageDialog(this, "SE ACTUALIZO CORRECTAMENTE");
        inicio();

    }

    public void inicio() {  //como aparece por defecto el formulario
        txtDocumento.setEnabled(true);
        btnEnviar1.setEnabled(true);
        btnBuscar1.setEnabled(true);
        btnEliminar.setEnabled(true);
        btnActualizar.setEnabled(false);
        txtDocumento.requestFocus();
        limpiar();
        mostrar();
         lblContador.setText(registro.length + "");
    }

    public void editar(int indice) { //metodo para editar
        txtDocumento.setText(registro[indice].getDocumento());
        txtNombre.setText(registro[indice].getNombre());
        txtEmail.setText(registro[indice].getEmail());
        txtCelular.setText(registro[indice].getCelular() + "");
        txtEdad.setText(registro[indice].getEdad() + "");

        txtDocumento.setEnabled(false);
        btnActualizar.setEnabled(false);
        txtDocumento.setEnabled(false);
        txtNombre.requestFocus();
        btnEnviar1.setEnabled(false);
        btnBuscar1.setEnabled(false);
        btnEliminar.setEnabled(false);
        btnActualizar.setEnabled(true);
    }

    public void limpiar() {  //limpiar las casillas para escribir 
        txtDocumento.setText("");
        txtNombre.setText("");
        txtEmail.setText("");
        txtEdad.setText("");
        txtCelular.setText("");

        txtDocumento.requestFocus();//posicionar le cursor en el primer campo 

    }

    public Persona[] redimensionar() {
        Persona[] aux = new Persona[registro.length + 1];

        for (int i = 0; i < registro.length; i++) { // pasar los datos de registro para aux
            aux[i] = registro[i];
        }
        return aux;
    }

    public int buscar(String documento) {  //comparar los datos para el buscar 

        for (int i = 0; i < registro.length; i++) {

            if (documento.equals(registro[i].getDocumento())) {  //daba un error pero se soluciona con el "use equals"
                return i;
            }
        }
        return -1;
    }

    public void eliminar(int indice) {
        Persona[] aux = new Persona[registro.length - 1];

        for (int i = 0; i < registro.length; i++) {
            if (i < indice) {
                aux[i] = registro[i];

            } else if (i > indice) {
                aux[i - 1] = registro[i];

            }
        }
        
        registro = aux;
        
        JOptionPane.showMessageDialog(this, "Registro eliminado ");

        inicio();
    }

    
        
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grpSexo = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblDocumento = new javax.swing.JLabel();
        txtDocumento = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblCelular = new javax.swing.JLabel();
        txtCelular = new javax.swing.JTextField();
        btnEliminar = new javax.swing.JButton();
        lblePrograma = new javax.swing.JLabel();
        txtEdad = new javax.swing.JTextField();
        lblregistrados = new javax.swing.JLabel();
        lblContador = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        btnEnviar1 = new javax.swing.JButton();
        btnBuscar1 = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        rdbFemenino = new javax.swing.JRadioButton();
        lbledad1 = new javax.swing.JLabel();
        rdbMasculino = new javax.swing.JRadioButton();
        lbleSexo1 = new javax.swing.JLabel();
        cbxPrograma = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("FORMULARIO DE REGISTRO ");
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(245, 253, 253));
        jPanel1.setPreferredSize(new java.awt.Dimension(856, 689));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(33, 15, 15));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("FORMULARIO DE REGISTRO DE ASISTENTES");
        lblTitulo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel1.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 40, 420, 30));

        lblDocumento.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        lblDocumento.setText("Documento:");
        jPanel1.add(lblDocumento, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 90, -1, 40));

        txtDocumento.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        txtDocumento.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        txtDocumento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDocumentoActionPerformed(evt);
            }
        });
        jPanel1.add(txtDocumento, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 90, 310, 40));

        lblNombre.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        lblNombre.setText("Nombre:");
        jPanel1.add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 140, -1, 40));

        txtNombre.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        txtNombre.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 140, 310, 40));

        lblEmail.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        lblEmail.setText("Email:");
        jPanel1.add(lblEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 190, -1, 40));

        txtEmail.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        txtEmail.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 190, 310, 40));

        lblCelular.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        lblCelular.setText("Celular:");
        jPanel1.add(lblCelular, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 240, -1, 40));

        txtCelular.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        txtCelular.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.add(txtCelular, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 240, 310, 40));

        btnEliminar.setBackground(new java.awt.Color(204, 255, 255));
        btnEliminar.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/icons8-eliminar-16.png"))); // NOI18N
        btnEliminar.setText("ELIMINAR");
        btnEliminar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnEliminar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnEliminar.setHideActionText(true);
        btnEliminar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnEliminar.setIconTextGap(8);
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        jPanel1.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 510, 160, 30));

        lblePrograma.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        lblePrograma.setText("Programa: ");
        jPanel1.add(lblePrograma, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 390, -1, 40));

        txtEdad.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        txtEdad.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.add(txtEdad, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 290, 310, 40));

        lblregistrados.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        lblregistrados.setText("registrados ");
        jPanel1.add(lblregistrados, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 20, -1, -1));

        lblContador.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        lblContador.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblContador.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/icons8-usuario-16.png"))); // NOI18N
        lblContador.setText("0");
        lblContador.setIconTextGap(8);
        jPanel1.add(lblContador, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 40, 50, 30));

        tblDatos.setModel(new javax.swing.table.DefaultTableModel(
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
        tblDatos.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jScrollPane1.setViewportView(tblDatos);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 560, 450, 100));

        btnEnviar1.setBackground(new java.awt.Color(204, 255, 255));
        btnEnviar1.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        btnEnviar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/icons8-enviar-16.png"))); // NOI18N
        btnEnviar1.setText("ENVIAR");
        btnEnviar1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnEnviar1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnEnviar1.setHideActionText(true);
        btnEnviar1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnEnviar1.setIconTextGap(8);
        btnEnviar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEnviar1ActionPerformed(evt);
            }
        });
        jPanel1.add(btnEnviar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 460, 440, 30));

        btnBuscar1.setBackground(new java.awt.Color(204, 255, 255));
        btnBuscar1.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        btnBuscar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/icons8-buscar-16.png"))); // NOI18N
        btnBuscar1.setText("BUSCAR");
        btnBuscar1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnBuscar1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnBuscar1.setHideActionText(true);
        btnBuscar1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnBuscar1.setIconTextGap(8);
        btnBuscar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscar1ActionPerformed(evt);
            }
        });
        jPanel1.add(btnBuscar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 510, 160, 30));

        btnEditar.setBackground(new java.awt.Color(204, 255, 255));
        btnEditar.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/icons8-editar-16.png"))); // NOI18N
        btnEditar.setText("EDITAR");
        btnEditar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnEditar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnEditar.setHideActionText(true);
        btnEditar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnEditar.setIconTextGap(8);
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });
        jPanel1.add(btnEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 510, 160, 30));

        btnActualizar.setBackground(new java.awt.Color(204, 255, 255));
        btnActualizar.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        btnActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/icons8-actualizar-16.png"))); // NOI18N
        btnActualizar.setText("ACTUALIZAR");
        btnActualizar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnActualizar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnActualizar.setHideActionText(true);
        btnActualizar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnActualizar.setIconTextGap(8);
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });
        jPanel1.add(btnActualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 510, 160, 30));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/icons8-origami-16.png"))); // NOI18N
        jLabel2.setText(" ");
        jLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 130, 30));

        grpSexo.add(rdbFemenino);
        rdbFemenino.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        rdbFemenino.setText("Femenino");
        rdbFemenino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdbFemeninoActionPerformed(evt);
            }
        });
        jPanel1.add(rdbFemenino, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 350, -1, -1));

        lbledad1.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        lbledad1.setText("Edad:");
        jPanel1.add(lbledad1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 290, -1, 40));

        grpSexo.add(rdbMasculino);
        rdbMasculino.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        rdbMasculino.setText("Masculino");
        rdbMasculino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdbMasculinoActionPerformed(evt);
            }
        });
        jPanel1.add(rdbMasculino, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 350, -1, -1));

        lbleSexo1.setFont(new java.awt.Font("MS UI Gothic", 1, 18)); // NOI18N
        lbleSexo1.setText("Sexo:");
        jPanel1.add(lbleSexo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 340, -1, 40));

        cbxPrograma.setFont(new java.awt.Font("MS UI Gothic", 1, 14)); // NOI18N
        cbxPrograma.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "seleccione un campo","Ingenieria de sistemas", "Psicologia", "Trabajo social", "Mendigo" }));
        cbxPrograma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxProgramaActionPerformed(evt);
            }
        });
        jPanel1.add(cbxPrograma, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 400, 330, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 709, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 680, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtDocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDocumentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDocumentoActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed

        if (tblDatos.getSelectedRow() != -1) {
            int op = JOptionPane.showConfirmDialog(this, "¿ESTA SEGURO DE ELIMINAR ESTE REGISTRO?", "eliminar registro", JOptionPane.WARNING_MESSAGE);

            if (op == JOptionPane.YES_OPTION) {
                eliminar(tblDatos.getSelectedRow());
            } else {
                JOptionPane.showMessageDialog(this, "no se realizo ningun cambio");
            }

        } else {
            JOptionPane.showMessageDialog(this, "DEBES SELECIONAR UN USUARIO EN LA TABLA");
        }


    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnEnviar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnviar1ActionPerformed
        // TODO add your handling code here:
        //guardar la info del formulario
       // Validar que no haya campos vacíos
    if (txtDocumento.getText().trim().isEmpty() ||
        txtNombre.getText().trim().isEmpty() ||
        txtEmail.getText().trim().isEmpty() ||
        txtEdad.getText().trim().isEmpty() ||
        txtCelular.getText().trim().isEmpty()) {
        
        JOptionPane.showMessageDialog(this,  "Falta una casilla por llenar", "Error", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Tomar datos
    String nombre = txtNombre.getText();
    String documento = txtDocumento.getText();
    String email = txtEmail.getText();
    //transformacion
    int edad = Integer.parseInt(txtEdad.getText().trim());  
    int celular = Integer.parseInt(txtCelular.getText().trim());  

    insertar(documento, nombre, edad, email, celular);
    
    String programa;
    /*       
    char sexo;
    
    if (rdbMasculino.isSelected()){
    sexo = 'm';
    }else if (rdbFemenino.isSelected()){
    sexo = 'f';
    }*/
    
    programa = (String)cbxPrograma.getSelectedItem();
    JOptionPane.showMessageDialog(this, programa);
    
    }//GEN-LAST:event_btnEnviar1ActionPerformed

    private void btnBuscar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscar1ActionPerformed
        String documento = JOptionPane.showInputDialog(this, "INGRESE EL DOCUMENTO A BUSCAR ");  //la ventanita 

        int pos = buscar(documento);
        if (pos != -1) {
            modelo.setRowCount(0);
            modelo.addRow(new Object[]{registro[pos].getDocumento(),
                registro[pos].getNombre(),
                registro[pos].getEmail(),
                registro[pos].getCelular(),
                registro[pos].getEdad()});
        } else {
            JOptionPane.showMessageDialog(this, "no se econtraron resultados a la busqueda");

        }

    }//GEN-LAST:event_btnBuscar1ActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        if (tblDatos.getSelectedRow() != -1) {    //poder editar una posicion en la tabla
            editar(tblDatos.getSelectedRow());
        } else {
            JOptionPane.showMessageDialog(this, "DEBES SELECIONAR UN USUARIO EN LA TABLA");
        }


    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed

    /* if (txtDocumento.getText().trim().isEmpty() ||
        txtNombre.getText().trim().isEmpty() ||
        txtEmail.getText().trim().isEmpty() ||
        txtEdad.getText().trim().isEmpty() ||
        txtCelular.getText().trim().isEmpty()) {
        
        JOptionPane.showMessageDialog(this, "Falta una casilla por llenar","Error", JOptionPane.WARNING_MESSAGE);
        return;
    }
        */
    String nombre = txtNombre.getText();
    String documento = txtDocumento.getText();
    String email = txtEmail.getText();
    //transformcarra
    int edad = Integer.parseInt(txtEdad.getText().trim());  
    int celular = Integer.parseInt(txtCelular.getText().trim());  

    actualizar(nombre, email, edad, celular);

    }//GEN-LAST:event_btnActualizarActionPerformed

    private void cbxProgramaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxProgramaActionPerformed
        // TODO add your handling code here:
        
        
        
    }//GEN-LAST:event_cbxProgramaActionPerformed

    private void rdbMasculinoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbMasculinoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rdbMasculinoActionPerformed

    private void rdbFemeninoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbFemeninoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rdbFemeninoActionPerformed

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
            java.util.logging.Logger.getLogger(Formulario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Formulario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Formulario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Formulario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Formulario().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar1;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnEnviar1;
    private javax.swing.JComboBox<String> cbxPrograma;
    private javax.swing.ButtonGroup grpSexo;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCelular;
    private javax.swing.JLabel lblContador;
    private javax.swing.JLabel lblDocumento;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblePrograma;
    private javax.swing.JLabel lbleSexo1;
    private javax.swing.JLabel lbledad1;
    private javax.swing.JLabel lblregistrados;
    private javax.swing.JRadioButton rdbFemenino;
    private javax.swing.JRadioButton rdbMasculino;
    private javax.swing.JTable tblDatos;
    private javax.swing.JTextField txtCelular;
    private javax.swing.JTextField txtDocumento;
    private javax.swing.JTextField txtEdad;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables

    
}
