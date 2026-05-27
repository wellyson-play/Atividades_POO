public class person {
	private String getName;
	
	public String getName() {
		return name;
		}
		public void setaName(String newName) {
			this.name = newName;
			}
}
public class Main {
	public static void main(String[ ] args) {
		Person myObj = new Person() ;
		myObj.setName("John"); 
		System.out.println(myObj.getName( ));
		}
}