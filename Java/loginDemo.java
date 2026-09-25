import java.awt.*;
import java.awt.event.*;

public class LoginDemo extends Frame implements ActionListener{

    Label use, pass;
    TextField us, pas;
    Button log, reg;

    LoginDemo() {
        super("Login");

        setLayout(null);

        // User label and textbox
        use = new Label("User");
        use.setBounds(30, 65, 70, 25);

        us = new TextField();
        us.setBounds(125, 60, 168, 32);

        // Password label and textbox
        pass = new Label("Password");
        pass.setBounds(30, 105, 80, 25);

        pas = new TextField();
        pas.setEchoChar('*');
        pas.setBounds(125, 100, 168, 32);

        // Buttons
        log = new Button("login");
        log.setBounds(30, 150, 86, 35);
	log.addActionListener(this);

        reg = new Button("register");
        reg.setBounds(212, 150, 86, 35);
	reg.addActionListener(this);

        // Add components
        add(use);
        add(us);
        add(pass);
        add(pas);
        add(log);
        add(reg);

        setSize(340, 220);
        setVisible(true);
    }

	public void actionPerformed(ActionEvent e){
		if(e.getSource()==log){
			if(us.getText().equals("rg7535@gmail.com") && pas.getText().equals("R@j0708")){
				System.out.println("Correct !!");
			}else{
				System.out.println("Incorrect !!");
			}
		}else{
			System.out.println("Registratioin required !!");
		}
	}
	
    public static void main(String args[]) {
        new LoginDemo();
    }
}
