package array;
class Phone1 {
	void voicecall(){
		 System.out.println("make voicecalls");
		    }
    void sms(){
		 System.out.println("we can send SMS");
		    }
}
  interface camera{
	void click();
	void records();
}
  interface player{
	void play();
	// void pause();
	//void stop();
}
  class mobile extends Phone1 implements camera,player 
 {
	public void click() {
		System.out.println("you can make multiple click");
}
    public void records() {
		System.out.println("you can records videos");
}
    public void play() {
	    System.out.println("play the songs");
	}
		
	
 }
public  class phone{
    	public static void main(String[]args) {
    		mobile o=new mobile();
    		o.click();
    		o.records();
    		o.play();
    		o.voicecall();
    		o.sms();
    		
    	}
    }


     

     
