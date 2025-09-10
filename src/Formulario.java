import javax.swing.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Formulario extends JFrame{
    private JPanel contentPane;
    private JComboBox cmbCategorias;
    private JList lstProductos;

    private DefaultListModel<String> modeloLista = new DefaultListModel<>();

    private List<Producto> catalogo = new ArrayList<>(Arrays.asList(
            new Producto("Cuaderno A4 Raya", "Cuadernos"),
            new Producto("Cuaderno A5 Cuadros", "Cuadernos"),
            new Producto("Agenda Semana", "Cuadernos"),
            new Producto("Lápiz HB", "Lápices"),
            new Producto("Portaminas 0.5", "Lápices"),
            new Producto("Goma de borrar", "Lápices"),
            new Producto("Marker Negro", "Marcadores"),
            new Producto("Resaltador Amarillo", "Marcadores"),
            new Producto("Set 4 Colores", "Marcadores")
    ));


    public Formulario(){
        setContentPane(contentPane);
        setSize(500,600);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        DefaultComboBoxModel<String> modeloCombo = new DefaultComboBoxModel<>();
        modeloCombo.addElement("Cuadernos");
        modeloCombo.addElement("Lápices");
        modeloCombo.addElement("Marcadores");
        cmbCategorias.setModel(modeloCombo);


        cmbCategorias.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                String categoria = cmbCategorias.getSelectedItem().toString();
                agregarAlista(categoria);
            }
        });
    }


    void agregarAlista(String cat){
        modeloLista.clear();

        for (Producto producto : catalogo){
            if(producto.getCategoria().equals(cat)){
                modeloLista.addElement(producto.getNombre());
            }
        }

        lstProductos.setModel(modeloLista);

    }


    public static void main(String[] args) {
        Formulario frame = new Formulario();
    }

}
