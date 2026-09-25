import java.awt.*;
import java.awt.event.*;
public class MyApplication extends Frame
{
	Button b1;
	TextField t1;
   	Panel p1;
	MyApplication()
	
	{
		b1=new Button("Display");
		t1=new TextField(20);
		p1=new Panel();
		b1.addMouseListener(new HandleEvent());
		p1.add(b1);
		add(p1,BorderLayout.NORTH);
		add(t1,BorderLayout.SOUTH);
		setSize(400,400);
		setVisible(true);
	}
   	public class HandleEvent extends MouseAdapter{
		public void mouseEntered(MouseEvent e){
			b1.setBackground(Color.RED);
		}		
		public void mouseClicked(MouseEvent e){
			t1.setText("Hiii");
		}
		public void mouseExited(MouseEvent e){
			b1.setBackground(Color.BLUE);
		}

	}
	public static void main(String s[])
	{
		new MyApplication();
	}
}

