package day1;

public class DataTypesAndVariables {
	public static void main(String[] args) {
		String a = "Hello World!";//biến cục bộ - local variable, vế trái: String a -> khai báo biến tên là a, kiểu dữ liệu là String
		String b = "++++++\r\n"
				+ "\r\n"
				+ "@@@@@@\r\n"
				+ "\r\n"
				+ "******\r\n"
				+ "\r\n"
				+ "######\r\n"
				+ "";
		
		//Excercise1
//		doExercise1();//Sử dụng hàm
		doExcercise(a);
		 
		//Excercise2
		doExcercise2();
	}
	
	//Tạo hàm - Khai báo hàm - Method declaration
	//Ex1
	private static void doExercise1() { //String chuoi: parameter - Tham số truyền vào
		System.out.println("Hello World!");  //dữ liệu hardcode
	}
	
	//Ex2
	private static void doExcercise2() {
		System.out.println("++++++\r\n"
				+ "\r\n"
				+ "@@@@@@\r\n"
				+ "\r\n"
				+ "******\r\n"
				+ "\r\n"
				+ "######\r\n"
				+ "");

	}
	
	private static void doExcercise(String chuoi) {
		System.out.println(chuoi);
	}
	
}
