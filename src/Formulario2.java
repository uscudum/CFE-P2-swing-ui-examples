import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Formulario2 extends JFrame{
    private JPanel contentPane;
    private JList lstProductos;
    private JSpinner spnCantidad;
    private JTable tablaSubTotal;
    private JButton btnAgregar;

    private DefaultTableModel modeloTabla = new DefaultTableModel();


    public Formulario2(){
        setContentPane(contentPane);
        setSize(500,600);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        modeloTabla.addColumn("Producto");
        modeloTabla.addColumn("Precio");
        tablaSubTotal.setModel(modeloTabla);


        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String prodcuto = lstProductos.getSelectedValue().toString();
                int cantidad = (int) spnCantidad.getValue();

                if (prodcuto != null && cantidad > 0){
                    modeloTabla.addRow(new Object[]{prodcuto, cantidad});
                }else{
                    JOptionPane.showMessageDialog(null, "Error");
                }

            }
        });
    }


    public static void main(String[] args) {
        Formulario2 frame = new Formulario2();
    }
}
