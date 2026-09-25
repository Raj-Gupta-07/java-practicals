import java.awt.*;

class Demo extends Frame{
	Button btn[]=new Button[15];
	Demo(){
		for(int i=0;i<15;i++){
			btn[i]=new Button(""+i);
			add(btn[i]);
		}
		GridLayout flo=new GridLayout(3,5,10,10);
		setLayout(flo);
	}	
	
	public static void main(String arg[]){
		Demo d=new Demo();
		d.setSize(400,400);
		d.setVisible(true);
	}
}