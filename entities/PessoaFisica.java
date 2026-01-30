package entities;

public class PessoaFisica extends Cliente{
	
	private String cpf;

	public PessoaFisica(String nome, String endereco, String telefone, String cpf) {
		super(nome, endereco, telefone);
		this.cpf = cpf;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	@Override
	public String toString() {
		return "Nome: "+ getNome() + "\nEndereço: " + getEndereco() + "\nTelefone: " + getTelefone() + "\nCpf=" + cpf;
	}

}
