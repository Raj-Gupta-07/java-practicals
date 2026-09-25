import java.awt.*;

public class MyApp extends Frame{
	Label name,gender,Hobb,Fdbk;
	TextField tf;
	CheckboxGroup cbg=new CheckboxGroup();
	Checkbox cb1,cb2,cb3,rb1,rb2;
	TextArea ta;
	Button sub,can;
	Panel p1,p2,p3,p4,p5;
	GridLayout lay;
	MyApp(){
		super("My java AWT");
		lay=new GridLayout(5,1);
		setLayout(lay);
		setBackground(Color.decode("#FF5733"));
		p1=new Panel();
		p2=new Panel();
		p3=new Panel();
		p4=new Panel();
		p5=new Panel();
	
		name=new Label("Name:");
		tf=new TextField(10);
		p1.add(name);
		p1.add(tf);
		p1.setBackground(Color.BLUE);
	
		gender=new Label("Gender:");
		rb1=new Checkbox("Male",cbg,false);
		rb2=new Checkbox("Female",cbg,false);
		p2.add(gender);
		p2.add(rb1);
		p2.add(rb2);
	
		Hobb=new Label("Hobbies:");
		cb1=new Checkbox("Reading");
		cb2=new Checkbox("Gaming");
		cb3=new Checkbox("Chatting");
		p3.add(Hobb);
		p3.add(cb1);
		p3.add(cb2);
		p3.add(cb3);
	
		Fdbk=new Label("Feedback:");
		ta=new TextArea(4,20);
		p4.add(Fdbk);
		p4.add(ta);

		
		sub=new Button("Submit");
		can=new Button("Cancle");
		p5.add(sub);
		p5.add(can);
	
		add(p1);
		add(p2);
		add(p3);
		add(p4);
		add(p5);
	}
	
    public static void main(String args[]) {
        MyApp f = new MyApp();

        f.setSize(400, 400);
        f.setVisible(true);
    }
}