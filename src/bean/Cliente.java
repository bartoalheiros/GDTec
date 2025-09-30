package bean;

public class Cliente {

	private String nome;
	private String endereco;
	private String contato;
	private String complemento;
	
	public Cliente() {
		
	}
	
	public Cliente(String nome,String endereco,String contato,String complemento) {
		this.nome = nome;
		this.endereco = endereco;
		this.contato = contato;
		this.complemento = complemento;
	}
	

	public String getNome() {
		return nome;
	}



	public void setNome(String nome) {
		this.nome = nome;
	}



	public String getEndereco() {
		return endereco;
	}



	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}



	public String getContato() {
		return contato;
	}



	public void setContato(String contato) {
		this.contato = contato;
	}

	public String getComplemento() {
		return complemento;
	}

	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}

	@Override
	public String toString() {
		return "Cliente [nome=" + nome + ", endereco=" + endereco + ", contato=" + contato + ", complemento="
				+ complemento + "]";
	}


}
