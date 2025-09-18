package student;

public class Cashier {
      private int Cashier_id;
      private String Cashier_name;
      private long Cashier_phone_no;
      private String Details;
	public Cashier(int cashier_id, String cashier_name, long cashier_phone_no, String details) {
		Cashier_id = cashier_id;
		Cashier_name = cashier_name;
		Cashier_phone_no = cashier_phone_no;
		Details = details;
	}
	public int getCashier_id() {
		return Cashier_id;
	}
	public void setCashier_id(int cashier_id) {
		Cashier_id = cashier_id;
	}
	public String getCashier_name() {
		return Cashier_name;
	}
	public void setCashier_name(String cashier_name) {
		Cashier_name = cashier_name;
	}
	public long getCashier_phone_no() {
		return Cashier_phone_no;
	}
	public void setCashier_phone_no(long cashier_phone_no) {
		Cashier_phone_no = cashier_phone_no;
	}
	public String getDetails() {
		return Details;
	}
	public void setDetails(String details) {
		Details = details;
	}
	@Override
	public String toString() {
		return "Cashier [Cashier_id=" + Cashier_id + ", Cashier_name=" + Cashier_name + ", Cashier_phone_no="
				+ Cashier_phone_no + ", Details=" + Details + "]";
	}
}
