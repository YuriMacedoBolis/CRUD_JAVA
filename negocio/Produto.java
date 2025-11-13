package negocio;

import java.util.Collection;

import persistencia.ProdutoDAO;

public class Produto {
	private int id_produto = 0;
	private String nome_produto = "";
	private double preco = 0;
	
	public Produto(int id_produto, String nome_produto, double preco) {
		super();
		this.id_produto = id_produto;
		this.nome_produto = nome_produto;
		this.preco = preco;
	}
	public Produto() {
		super();
	}
	public int getId_produto() {
		return id_produto;
	}
	public void setId_produto(int id_produto) {
		this.id_produto = id_produto;
	}
	public String getNome_produto() {
		return nome_produto;
	}
	public void setNome_produto(String nome_produto) {
		this.nome_produto = nome_produto;
	}
	public double getPreco() {
		return preco;
	}
	public void setPreco(double preco) {
		this.preco = preco;
	}
	
	//metodos da classe//
	
	public static Collection<Produto> getTodos() throws Exception{
		return new ProdutoDAO().getTodos();
	}
	
}
