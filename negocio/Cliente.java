package negocio;

import java.util.Collection;

import persistencia.ClienteDAO;

public class Cliente {
	private int id_cliente = 0;
	private String nome_cliente = "";
	private String cartao_cliente = "";
	
	
	public Cliente(int id_cliente, String nome_cliente, String cartao_cliente) {
		super();
		this.id_cliente = id_cliente;
		this.nome_cliente = nome_cliente;
		this.cartao_cliente = cartao_cliente;
	}
	public Cliente() {
		super();
	}
	public int getId_cliente() {
		return id_cliente;
	}
	public void setId_cliente(int id_cliente) {
		this.id_cliente = id_cliente;
	}
	public String getNome_cliente() {
		return nome_cliente;
	}
	public void setNome_cliente(String nome_cliente) {
		this.nome_cliente = nome_cliente;
	}
	public String getCartao_cliente() {
		return cartao_cliente;
	}
	public void setCartao_cliente(String cartao_cliente) {
		this.cartao_cliente = cartao_cliente;
	}
	
	public static Collection<Cliente> getTodos() throws Exception{
		return new ClienteDAO().getTodos();
	}
}
