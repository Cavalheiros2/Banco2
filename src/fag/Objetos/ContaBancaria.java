package fag.Objetos;
public class ContaBancaria {
	
	private String titular;
	private double  saldo;
	
	public ContaBancaria() {
		
	}
	public ContaBancaria(String titular, double saldo) {
		this.saldo=0;
		setTitular(titular);
	}
	
	public String getTitular() {return titular;}
	public double getSaldo() {return saldo;}
	
	public void setTitular(String titular) {
		if(titular!=null && !titular.isBlank()) {
			this.titular=titular;
		}
	}
	
	public void depositar(double saldo) {
		if(saldo>0){
			this.saldo+=saldo;
		}
	}
	
	public void sacar(double saldo) {
		
		if(saldo>0 && saldo<=this.saldo) {
			this.saldo-=saldo;
		}
	}
}
