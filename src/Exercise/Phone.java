package Exercise;

import java.util.Scanner;

public class Phone {
	private String name, tel;
	public Phone(String name, String tel) {
		this.name = name;
		this.tel = tel;
	}
	public String getName() {return name;}
	public String getTel() {return tel;}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Phone []phone = new Phone[2];
        
        Scanner sc = new Scanner(System.in);
        
        for(int i=0; i<phone.length; i++) {
        	System.out.println("이름과 전화번호 입력>>");
        	String name = sc.next();
        	String tel = sc.next();
        	phone[i] = new Phone(name,tel);
        }
        for(int i=0;i<phone.length; i++)
        	System.out.println(phone[i].name + "의 번호 " + phone[i].tel );
        
        
	}
     
}
