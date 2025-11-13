package persistencia;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Collection;
import java.util.LinkedList;

import negocio.Produto;

	public class ProdutoDAO {
	private BancoDeDados objBanco = new BancoDeDados();
	private PreparedStatement objExecucao = null;
	private ResultSet objCursor = null;
	
	
	public Collection<Produto> getTodos() throws Exception{
		LinkedList<Produto> colecao = new LinkedList<Produto>();
		
		objBanco.conectar();
		
		objExecucao = objBanco.getObjConexao().prepareStatement("select * from tb_produto");
		objCursor = objExecucao.executeQuery();
		while (objCursor.next()) {
			colecao.add(new Produto(objCursor.getInt("id_produto"), objCursor.getString("nome_produto") , objCursor.getDouble("preco_produto")));
		}
		
		
		objBanco.desconectar();
		
		return colecao;
	}
}
