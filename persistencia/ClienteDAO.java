package persistencia;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Collection;
import java.util.LinkedList;

import negocio.Cliente;

public class ClienteDAO {
	private BancoDeDados objBanco = new BancoDeDados();
	private PreparedStatement objExecucao = null;
	private ResultSet objCursor = null;
	
	
	public Collection<Cliente> getTodos() throws Exception{
		LinkedList<Cliente> colecao = new LinkedList<Cliente>();
		
		objBanco.conectar();
		
		objExecucao = objBanco.getObjConexao().prepareStatement("select * from tb_cliente");
		objCursor = objExecucao.executeQuery();
		while (objCursor.next()) {
			colecao.add(new Cliente(objCursor.getInt("id_cliente"), objCursor.getString("nome_cliente") , objCursor.getString("cartao_cliente")));
		}
		
		
		objBanco.desconectar();
		
		return colecao;
	}
}
