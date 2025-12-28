import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
class AddFrame extends JFrame{

	Container c;
	JLabel labRno, labName;
	JTextField txtRno, txtName;
	JButton btnSave, btnBack;
	
	AddFrame(){

		c = getContentPane();
		c.setLayout(new FlowLayout());


		labRno = new JLabel("Enter Rno");
		txtRno = new JTextField(15);
		labName = new JLabel("Enter Name");
		txtName = new JTextField(15);
	
		btnSave = new JButton("Save Student");
		btnBack = new JButton("Back to Main");

		Font f = new Font("Times New Roman",Font.BOLD,30);
		labRno.setFont(f);
		txtRno.setFont(f);
		labName.setFont(f);
		txtName.setFont(f);
		btnSave.setFont(f);
		btnBack.setFont(f);


		c.add(labRno);
		c.add(txtRno);
		c.add(labName);
		c.add(txtName);
		c.add(btnSave);
		c.add(btnBack);



		ActionListener save = (ae) -> {
			
			String rno = txtRno.getText();
			if(rno.equals("")){
				JOptionPane.showMessageDialog(c,"Please enter rno");
				txtRno.requestFocus();
				return;
			}
			
			String name = txtName.getText();
			if(name.equals("")){
				JOptionPane.showMessageDialog(c,"Please enter name");
				txtName.requestFocus();
				return;
			}

			try{
				DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

				String url = "jdbc:mysql://localhost:3306/sms_db";
				Connection con = DriverManager.getConnection(url,"Username","Password");
				
				String sql = "insert into student values(?,?)";
				PreparedStatement pst = con.prepareStatement(sql);
				pst.setInt(1,Integer.parseInt(rno));
				pst.setString(2,name);

				pst.executeUpdate();
				JOptionPane.showMessageDialog(c,"Saved successfully");
				txtRno.setText("");
				txtName.setText("");
				txtRno.requestFocus();


				con.close();

			}
			catch(SQLException e){
				JOptionPane.showMessageDialog(c,"issue " + e);
			}
			




		};
		btnSave.addActionListener(save);

		ActionListener aw_to_mw = (ae) -> {
			MainFrame mw = new MainFrame();
			dispose();

		};
		btnBack.addActionListener(aw_to_mw);




	
		setSize(500,500);
		setTitle("Add Student");
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}


}