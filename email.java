package array;

public class EmailDomain {
public static void main(String[] args) {
	String email="rani@gmail.com";
	String domain=email.substring(email.indexOf("@")+1);
	System.out.println("domain:"+domain);
}
}
