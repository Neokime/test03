package Exercise;

import java.util.Scanner;


public class PhoneManager {
	
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("인원수>>");
        int num=sc.nextInt();
        Phone[] phones = new Phone[num];
        

        for (int i = 0; i < phones.length; i++) {
            System.out.print("이름과 전화번호를 입력하세요 >> ");
            String name = sc.next();
            String tel = sc.next();
            phones[i] = new Phone(name, tel);
        }

            System.out.println("저장이 되었습니다.");
            
            while(true) {
            	System.out.println("검색할 이름>>");
            	String name=sc.next();
            	if(name.equals("exit")) {
            		break;
            	}
            	boolean flag=false;
            	for(Phone p:phones) {
            		if(p.getName().equals(name)) {
            			System.out.println(p.getName()+"의 전화번호는 "+p.getTel()+"입니다");
            			flag=true;
            			break;
            	
            		}
            	}
            	if(!flag) {
            		System.out.println(name+"이 없습니다.");
            	}
        }
            System.out.println("프로그램이 종료 되었습니다");

        
    }
}
