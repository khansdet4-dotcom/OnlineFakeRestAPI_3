package pojo;

public class Geolocation {

	private String lati;
	private String longi;
	public Geolocation(String lati,String longi) {
		this.lati=lati;
		this.longi=longi;
	}
	public String getLati() {
		return lati;
	}
	public void setLati(String lati) {
		this.lati = lati;
	}
	public String getLongi() {
		return longi;
	}
	public void setLongi(String longi) {
		this.longi = longi;
	}
	
}
