package entities;

public class Bill {
	public char gender;
	public int beer;
	public int barbecue;
	public int softDrink;

	public double cover() {
		return 4;
	}

	public double feeding() {
		return (beer * 5) + (barbecue * 7) + (softDrink * 3);
	}

	public double ticket() {
		if(gender == 'F') {
			return 8;
		}else if(gender =='M'){
			return 10;
		}else {
			return 0;
		}
	}
	
	public double total() {
		return feeding();
	}

	public String toString() { 
		if (total() > 30) {
			return " RELATORIO:"
					+ String.format("%n") 
					+" Consumo = R$ " 
					+ String.format("%.2f%n", total()) 
					+ " Insento de Couvert"
					+ String.format("%n") 
					+ " Ingresso = R$ "
					+ String.format("%.2f%n", ticket())
					+ " Valor a pagar = R$ "
					+ String.format("%.2f%n", total() + ticket());
		} else {
			return " RELATORIO:"
					+ String.format("%n") 
					+" Consumo = R$ " 
					+ String.format("%.2f%n", total()) 
					+ " Couvert = R$ " 
					+ String.format("%.2f%n", cover())
					+ " Ingresso = R$ "
					+ String.format("%.2f%n", ticket())
					+ " Valor a pagar = R$ " 
					+ String.format("%.2f", total() + cover() + ticket());
		}
	}
}
