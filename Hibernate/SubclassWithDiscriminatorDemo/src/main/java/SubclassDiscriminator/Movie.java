package SubclassDiscriminator;

public class Movie extends MovieSeries {

	private String entertainment;
	private String crime_thriller;
	
	public String getEntertainment() {
		return entertainment;
	}
	public void setEntertainment(String entertainment) {
		this.entertainment = entertainment;
	}
	
	public String getCrime_thriller() {
		return crime_thriller;
	}
	public void setCrime_thriller(String crime_thriller) {
		this.crime_thriller = crime_thriller;
	}
	
	
}
