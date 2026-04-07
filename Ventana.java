import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel panel1;
    private JTextField txtNumero;
    private JComboBox cboPlato;
    private JSpinner spiCANTIDAD;
    private JButton btnHACERPEDIDO;
    private JTextArea textPedidos;
    private JButton btnCulminar;
    private JTextArea textCulminados;
    private JScrollBar scrollBar1;
    private JButton btn3Realizado;
    Cola pedidos=new Cola();
    Cola culminados=new Cola();
    int contador=1;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public Ventana() {
        txtNumero.setText("SN:"+contador);
        btnHACERPEDIDO.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
              String plato=cboPlato.getSelectedItem().toString();
              int cantidad=Integer.parseInt(spiCANTIDAD.getValue().toString());
              pedidos.encolar(new Pedido(txtNumero.getText(),
                                                         plato,
                                                         cantidad));
              textPedidos.setText(pedidos.listarElementos());
              JOptionPane.showMessageDialog(null,
                                       "Se encoló el pedido");

            txtNumero.setText("SN:"+(++contador));
            }
        });
        btnCulminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Pedido culminado = pedidos.desencolar();
                    culminados.encolar(culminado);
                    textPedidos.setText(pedidos.listarElementos());
                    textCulminados.setText(culminados.listarElementos());

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,
                            ex.getMessage());
                }
            }
        });

        btn3Realizado.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{


                }catch (Exception ex)


            }
        });
    }
}
