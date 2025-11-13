package apresentacao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import negocio.Cliente;
import negocio.Compra;
import negocio.Produto;

public class ControladorGravar implements ActionListener {

	private JComboBox<String> cboProduto = null;
	private JComboBox<String> cboCliente = null;
	private JTextField txtData = null;
	private JTextField txtQuantidade = null;
	
	public ControladorGravar(JComboBox<String> cboProduto, JComboBox<String> cboCliente, JTextField txtData,
			JTextField txtQuantidade) {
		super();
		this.cboProduto = cboProduto;
		this.cboCliente = cboCliente;
		this.txtData = txtData;
		this.txtQuantidade = txtQuantidade;
	}

	public void actionPerformed(ActionEvent e) {
		try {
			Compra objCompra = new Compra();
			
			objCompra.setObjProduto((Produto) Produto.getTodos().toArray()[cboProduto.getSelectedIndex()-1]);
			objCompra.setObjCliente((Cliente) Cliente.getTodos().toArray()[cboCliente.getSelectedIndex()-1]);
			objCompra.setData(txtData.getText());
			objCompra.setQuantidade(Integer.parseInt(txtQuantidade.getText()));
			
			
			objCompra.persistir();
			
			JOptionPane.showMessageDialog(null, "Deu certo viado");
			
		}catch(Exception erro) {
			JOptionPane.showMessageDialog(null, e);
		}
	}

}
