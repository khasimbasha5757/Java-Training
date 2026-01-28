package tyres1uestion;

public class Car {
			private String color;
			
			public void setColor(String color) {
				this.color=color;
			}
			public String getColor() {
				return color;
			}		
			private Tyre[] tyres= {new Tyre("MRF"),new Tyre("Apollo"),new Tyre("BMX"),new Tyre("Ceat")};
			public Tyre[] getTyres() {
				return tyres;
			}
			
}
