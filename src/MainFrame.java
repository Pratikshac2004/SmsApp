import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class MainFrame extends JFrame{

	Container c;
	JButton btnAdd, btnView;
	
	MainFrame(){

		c = getContentPane();
		c.setLayout(new FlowLayout());

		btnAdd = new JButton("Add Student");
		btnView = new JButton("View Student");

		Font f = new Font("Times New Roman",Font.BOLD,30);
		btnAdd.setFont(f);
		btnView.setFont(f);

		c.add(btnAdd);
		c.add(btnView);




		ActionListener a1 = (ae) -> {
			AddFrame aw = new AddFrame();
			dispose();

		};
		btnAdd.addActionListener(a1);


		ActionListener a2 = (ae) -> {
			ViewFrame vw = new ViewFrame();
			dispose();

		};
		btnView.addActionListener(a2);




	
		setSize(500,500);
		setTitle("Student Management System");
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}


}