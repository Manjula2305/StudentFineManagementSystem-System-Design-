package student;

public class Admin {
      private int Admin_id;
      private String Email_Address;
      private long phone_No;
	public Admin(int admin_id, String Email_Address, long phone_No) {
		Admin_id = admin_id;
		Email_Address = Email_Address;
		this.phone_No = phone_No;
	}
	public int getAdmin_id() {
		return Admin_id;
	}
	public void setAdmin_id(int admin_id) {
		Admin_id = admin_id;
	}
	public String getEmail_Address() {
		return Email_Address;
	}
	public void setAdmin_name(String Email_Address) {
		Email_Address = Email_Address;
	}
	public long getPhone_No() {
		return phone_No;
	}
	public void setPhone_No(long phone_No) {
		this.phone_No = phone_No;
	}
	@Override
	public String toString() {
		return "Admin [Admin_id=" + Admin_id + ", Email_Address=" + Email_Address + ", phone_No=" + phone_No + "]";
	}
}
