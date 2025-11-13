package persistencia;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Collection;
import java.util.LinkedList;

import negocio.Cliente;
import negocio.Compra;
import negocio.Produto;

public class CompraDAO {
	private BancoDeDados objBanco = new BancoDeDados();
	private PreparedStatement objExecucao = null;
	private ResultSet objCursor = null;
	
	//metodos da classe//
	
	public Collection<Compra> getTodos() throws Exception{
		LinkedList<Compra> colecao = new LinkedList<Compra>();
		
		objBanco.conectar();
		
		objExecucao = objBanco.getObjConexao().prepareStatement(
				"SELECT * "+
				"FROM tb_compra , tb_produto , tb_cliente "+
				"WHERE tb_compra.id_produto = tb_produto.id_produto " +
				"AND tb_cliente.id_cliente = tb_compra.id_cliente "
				);
		
		objCursor = objExecucao.executeQuery();
		while(objCursor.next()) {
			colecao.add(new Compra(objCursor.getInt("id_compra"),
						new Produto(objCursor.getInt("id_produto"),
								objCursor.getString("nome_produto"),
								objCursor.getDouble("preco_produto")),
						new Cliente(objCursor.getInt("id_cliente"),
								objCursor.getString("nome_cliente"),
								objCursor.getString("cartao_cliente")),
						objCursor.getString("data_compra"),
						objCursor.getInt("quantidade")));
		}
		
		objBanco.desconectar();
		return colecao;
	}
	
	public void persistir(Compra objCompra) throws Exception{
		objBanco.conectar();
		
		if(objCompra.getId_compra()==0) {
			objExecucao = objBanco.getObjConexao().prepareStatement(
					"insert into tb_compra "+
					"(id_produto , id_cliente , data_compra , quantidade) " + 
					"values"+
					"(?,?,?,?)"
					);
		}else {
			objExecucao = objBanco.getObjConexao().prepareStatement(
					"update tb_compra"+
					"set id_produto = ?,"+
					"id_cliente = ?," + 
					"data_compra = ?,"+
					"quantidade = ? "+
					"where id_compra = ?"
					);
		}
		
		objExecucao.setInt(1, objCompra.getObjProduto().getId_produto());
		objExecucao.setInt(2, objCompra.getObjCliente().getId_cliente());
		objExecucao.setString(3, objCompra.getDataParaBanco());
		objExecucao.setInt(4, objCompra.getQuantidade());
		if(objCompra.getId_compra()>0) {
			objExecucao.setInt(5, objCompra.getId_compra());
		}
		
		objExecucao.executeUpdate();
		
		objBanco.desconectar();
	}
	
	public void despersistir(Compra objCompra) throws Exception{
		objBanco.conectar();
		
		objExecucao = objBanco.getObjConexao().prepareStatement(
				"delete * from tb_compra where id_compra = ?"
				);
		objExecucao.setInt(1, objCompra.getId_compra());
		
		objExecucao.executeUpdate();
		
		objBanco.desconectar();
				
	}
	
}
