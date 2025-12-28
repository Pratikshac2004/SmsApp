import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
class ViewFrame extends JFrame{

	Container c;
	JTextArea taData;
	JButton btnBack;
	
	ViewFrame(){

		c = getContentPane();
		c.setLayout(new FlowLayout());

		taData = new JTextArea(10,20);
		btnBack = new JButton("Back to Main");


		JScrollPane sp = new JScrollPane(taData);
		c.add(sp);


		Font f = new Font("Times New Roman",Font.BOLD,30);
		taData.setFont(f);
		btnBack.setFont(f);
	
		c.add(btnBack);




		
			try{
				DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

				String url = "jdbc:mysql://localhost:3306/sms_db";
				Connection con = DriverManager.getConnection(url,"Username","Password");
				
				String sql = "select * from student";
				PreparedStatement pst = con.prepareStatement(sql);
				
				ResultSet rs = pst.executeQuery();
				
				taData.setText("");
				while(rs.next()){
					int i = rs.getInt(1);
					String n = rs.getString(2);
					taData.append("rno: " + i + " name: " + n + "\n");
		
				}

				con.close();

			}
			catch(SQLException e){
				JOptionPane.showMessageDialog(c,"issue " + e);
			}


		ActionListener vw_to_mw = (ae) -> {
			MainFrame vw = new MainFrame();
			dispose();

		};
		btnBack.addActionListener(vw_to_mw);




	
		setSize(500,500);
		setTitle("View Student");
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}


}