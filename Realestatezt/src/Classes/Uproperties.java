package Classes;
	
	public class Uproperties{			
		private int pid;
		private int prid;
		private String title;
		private int uid;
		private double area;
		private double price;
		private String country;
		private int cid;
		private String street;
		private String postcode;
		private int room;
		private int bathroom;
		private int balcony;
		private int pool;
		private int garage;
		private int fireplace;
		private int kitchen;
		private int sid;
		private int age;
		private String listing_date;
		private String description;
		private String category;	
		
		public Uproperties() {
		
		}
		public Uproperties(int pid, String title) {
			this.pid= pid;
			this.title = title;
		}

		
		public Uproperties(int pid, int prid, String title, int uid, double area,  double price, String country, int cid,
				String street, String postcode, int room, int bathroom, int balcony, int pool, int garage, int fireplace,
				int kitchen, int sid, int age, String listing_date, String description, String category) {
			this.pid= pid;
			this.prid= prid;
			this.title = title;
			this.uid = uid;
			this.area= area;
			this.price = price;
			this.country = country;
			this.cid = cid;
			this.street = street;
			this.postcode = postcode;
			this.room = room;
			this.bathroom = bathroom;
			this.balcony = balcony;
			this.pool = pool;
			this.garage = garage;
			this.fireplace = fireplace;
			this.kitchen = kitchen;
			this.sid = sid;
			this.age = age;
			this.listing_date = listing_date;
			this.description = description;
			this.category = category;

}
		public int getPid() {
			return pid;
		}

		public void setPid(int pid) {
			this.pid = pid;
		}
		public int getPrid() {
			return prid;
		}

		public void setPrid(int prid) {
			this.prid = prid;
		}
		public String  getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}
		
		public int getUid() {
			return uid;
		}

		public void setUid(int uid) {
			this.uid = uid;
		}
		
		public double getArea() {
			return area;
		}

		public void setArea(double area) {
			this.area = area;
		}
		public double getPrice() {
			return price;
		}

		public void setPrice(double price) {
			this.price = price;
		}
		public String  getCountry() {
			return country;
		}

		public void setCountry(String country) {
			this.country = country;
		}
		public int  getCid() {
			return cid;
		}

		public void setCid(int cid) {
			this.cid = cid;
		}
		public String  getStreet() {
			return street;
		}

		public void setStreet(String street) {
			this.street = street;
		}
		public String  getPostcode() {
			return postcode;
		}

		public void setPostcode(String postcode) {
			this.postcode = postcode;
		}
		
		public int getRoom() {
			return room;
		}

		public void setRoom(int room) {
			this.room = room;
		}
		public int getBathroom() {
			return bathroom;
		}

		public void setBathroom(int bathroom) {
			this.bathroom = bathroom;
		}
		public int getBalcony() {
			return balcony;
		}

		public void setBalcony(int balcony) {
			this.balcony = balcony;
		}
		public int getPool() {
			return pool;
		}

		public void setPool(int pool) {
			this.pool = pool;
		}
		public int getGarage() {
			return garage;
		}

		public void setGarage(int garagel) {
			this.garage = garage;
		}
		public int getFireplace() {
			return fireplace;
		}

		public void setFireplace(int fireplace) {
			this.fireplace = fireplace;
		}
		public int getKitchen() {
			return kitchen;
		}

		public void setKitchen(int kitchen) {
			this.kitchen = kitchen;
		}
		public int getSid() {
			return sid;
		}

		public void setSid(int sid) {
			this.sid = sid;
		}
		public int getAge() {
			return age;
		}

		public void setAge(int age) {
			this.age = age;
		}
		public String getListing_date() {
			return listing_date;
		}

		public void setListing_date(String isting_date) {
			this.listing_date = listing_date;
		}
		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}
		
		public String getCategory() {
			return category;
		}

		public void setCategory(String category) {
			this.category = category;
		}
		  @Override
		  public String toString() 
		  { 	
		     	return title;
		  } 
}	

