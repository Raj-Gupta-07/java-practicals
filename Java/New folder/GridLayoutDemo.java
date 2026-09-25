import java.awt.*;
import java.awt.event.*;

public class GridLayoutDemo extends Frame implements ActionListener{
	static int num1=0,num2=0,ans=0;
	TextField tf;
	Button[] bt=new Button[16];
	Panel p,p1,p2;
	boolean newNumber = true;
	boolean opppress=false;
	String op="";
	GridLayoutDemo(){
		tf=new TextField("0");
		p =new Panel();
		p1=new Panel();
		tf.setFont(new Font("Arial", Font.PLAIN, 45));

		p2=new Panel();
		p.setLayout(new GridLayout(1,4,10,0));
		p1.setLayout(new GridLayout(2,1,10,10));
		p1.add(tf);p1.add(p);

		bt[0]=new Button(""+7);
		bt[1]=new Button(""+8);
		bt[2]=new Button(""+9);
		bt[3]=new Button("/");

		bt[4]=new Button(""+4);
		bt[5]=new Button(""+5);
		bt[6]=new Button(""+6);
		bt[7]=new Button("*");

		bt[8]=new Button(""+1);
		bt[9]=new Button(""+2);
		bt[10]=new Button(""+3);
		bt[11]=new Button("-");

		bt[12]=new Button(""+0);
		bt[13]=new Button("C");
		bt[14]=new Button("+");
		bt[15]=new Button("=");
		p.add(bt[0]);
		p.add(bt[1]);
		p.add(bt[2]);
		p.add(bt[3]);
		
		for(int i=4;i<16;i++){
			p2.add(bt[i]);
		}
		for(int i=0;i<16;i++){
			bt[i].setFont(new Font("Arial", Font.BOLD, 25));
		}
		p1.setBackground(new Color(128, 128, 128));
		p2.setBackground(new Color(128, 128, 128));
		setBackground(new Color(128, 128, 128));
		bt[15].setBackground(new Color(255, 150, 40));
		setLayout(new GridLayout(2,1,10,10));
		p2.setLayout(new GridLayout(3,4,10,10));

		for(int i=0;i<16;i++){
			bt[i].addActionListener(this);
		}
		add(p1);
		add(p2);
	}
	
	public void actionPerformed(ActionEvent e) {
    	Object source = e.getSource();

    	if (source == bt[0] || source == bt[1] || source == bt[2] ||
        	source == bt[4] || source == bt[5] || source == bt[6] ||
        	source == bt[8] || source == bt[9] || source == bt[10]|| source == bt[12]
        	) {
		//if(opppress==true){op=tf.getText();}
		opppress=false;
        	if (newNumber) {
            	tf.setText(e.getActionCommand());
            	newNumber = false;
        	} else {
            	tf.setText(tf.getText() + e.getActionCommand());
        	}
	
    	}

	if(source == bt[3] || source == bt[7] ||source == bt[11]  || source == bt[14]){
			if(opppress==false){
				String val=tf.getText();
				num1=Integer.parseInt(val);
			}
			tf.setText(e.getActionCommand());
			op=e.getActionCommand();
			newNumber = true;
			opppress=true;
			
	}
	if(source == bt[15]){
		String val=tf.getText();
		num2=Integer.parseInt(val);

		if(op.equals("+")){
			ans=num1+num2;
			tf.setText(""+ans);
		}else if(op.equals("-")){
			ans=num1-num2;
			tf.setText(""+ans);
		}else if(op.equals("*")){
			ans=num1*num2;
			tf.setText(""+ans);
		}else if(op.equals("/")){
			if(num2!=0){
			ans=num1/num2;
			tf.setText(""+ans);
			}else{
			tf.setText("/ by zero not");
			}
		}
		newNumber=true;

	}
	if (source == bt[13]) {
    	num1 = 0;
    	num2 = 0;
    	ans = 0;
    	op = "";
    	tf.setText("0");
    	newNumber = true;
    	opppress = false;
	}


}
	public static void main(String arg[]){
		GridLayoutDemo c=new GridLayoutDemo();
		c.setSize(350,520);
		c.setVisible(true);
	}



}