package SubclassDiscriminator;

public class Series extends MovieSeries {
	
	private String romance;
	private String horror;
	private String documentary;
	
	public String getRomance() {
		return romance;
	}
	public void setRomance(String romance) {
		this.romance = romance;
	}
	
	public String getHorror() {
		return horror;
	}
	public void setHorror(String horror) {
		this.horror = horror;
	}
	
	public String getDocumentary() {
		return documentary;
	}
	public void setDocumentary(String documentary) {
		this.documentary = documentary;
	}
	
	

}
