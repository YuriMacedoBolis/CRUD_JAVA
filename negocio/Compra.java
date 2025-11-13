package negocio;

import java.util.Collection;

import persistencia.CompraDAO;

public class Compra {
	private int id_compra;
	private Produto objProduto = null;
	private Cliente objCliente = null;
	private String data = "";
	private int quantidade = 0;
	
	
	public int getId_compra() {
		return id_compra;
	}
	public void setId_compra(int id_compra) {
		this.id_compra = id_compra;
	}
	public Produto getObjProduto() {
		return objProduto;
	}
	public void setObjProduto(Produto objProduto) {
		this.objProduto = objProduto;
	}
	public Cliente getObjCliente() {
		return objCliente;
	}
	public void setObjCliente(Cliente objCliente) {
		this.objCliente = objCliente;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public int getQuantidade() {
		return quantidade;
	}
	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}
	public Compra() {
		super();
	}
	public Compra(int id_compra, Produto objProduto, Cliente objCliente, String data, int quantidade) {
		super();
		this.id_compra = id_compra;
		this.objProduto = objProduto;
		this.objCliente = objCliente;
		this.data = data;
		this.quantidade = quantidade;
	}
	
	public String getDataParaBanco() {
		return getData().substring(6,10) + "-" +
				getData().substring(3,5) + "-" + 
				getData().substring(0,2);
	}
	
	public static Collection<Compra> getTodos() throws Exception{
		return new CompraDAO().getTodos();
	}
	
	public void persistir()throws Exception{
		new CompraDAO().persistir(this);
	}
	
	public void despersistir()throws Exception{
		new CompraDAO().despersistir(this);
	}
}
