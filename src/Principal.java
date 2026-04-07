import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Principal {
    private JPanel panel;
    private JTextField txtNumero;
    private JComboBox cboPlato;
    private JButton btnRegistrar;
    private JTextArea txtPedidos;
    private JSpinner spiCantidad;
    private JLabel Cantidad;
    private JButton btnFinalizar;
    private JTextArea txtConcluir;
    private Cola pedidos=new Cola();
    private Cola culminados=new Cola();
    private int contador=1;

    public Principal() {
        txtNumero.setText("Orden No. "+ contador);
        SpinnerNumberModel snm=new SpinnerNumberModel(1,1,20,1);
        spiCantidad.setModel(snm);

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String plato=cboPlato.getSelectedItem().toString();
                int cantidad = Integer.parseInt(spiCantidad.getValue().toString());
                Pedido obj = new Pedido(txtNumero.getText(), plato, cantidad);
                pedidos.encolar(obj);
                JOptionPane.showMessageDialog(null, "Pedido Registrado");
                txtPedidos.setText(pedidos.mostrarElementos());
                txtNumero.setText("Orden No. " + (++contador));
            }
        });
        btnFinalizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try{
                    Pedido atendido = pedidos.desencolar();
                    culminados.encolar(atendido);
                    txtPedidos.setText(pedidos.mostrarElementos());
                    txtConcluir.setText(culminados.mostrarElementos());
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }

            }
        });
    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("Principal");
        frame.setContentPane(new Principal().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}