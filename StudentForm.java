import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class StudentForm extends JFrame implements ActionListener{
    JLabel l1,l2;
    JTextField t1,t2;
    JButton b1,b2;
    JTextArea ta;
    Connection con;
    Statement st;
    StudentForm(){
        l1=new JLabel("Student ID");
        l2=new JLabel("Name");
        t1=new JTextField();
        t2=new JTextField();
        b1=new JButton("Insert");
        b2=new JButton("Display");
        ta=new JTextArea();
        l1.setBounds(50,50,100,30);
        l2.setBounds(50,100,100,30);
        t1.setBounds(150,50,150,30);
        t2.setBounds(150,100,150,30);
        b1.setBounds(50,150,100,30);
        b2.setBounds(200,150,100,30);
        ta.setBounds(50,200,300,150);
        add(l1);
        add(l2);
        add(t1);
        add(t2);
        add(b1);
        add(b2);
        add(ta);
        b1.addActionListener(this);
        b2.addActionListener(this);
        setSize(400,400);
        setLayout(null);
        setVisible(true);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb","root","Aditya@2004");
            st=con.createStatement();       
        }
         catch (Exception e) {
            System.out.println(e);
         }
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==b1){
            try {
                String id=t1.getText();
                String name=t2.getText();
                st.executeUpdate("insert into student values('"+id+"','"+name+"')");
                JOptionPane.showMessageDialog(this,"Record Inserted");
            }
             catch (Exception ex)
             {
                System.out.println(ex);
            }
        }
        if(e.getSource()==b2){
            try {
                ResultSet rs=st.executeQuery("select*from student");
                ta.setText("");
                while(rs.next()){
                    ta.append(rs.getInt(1)+""+rs.getString(2)+"\n");
                }
            }
            catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }
    public static void main(String[] args){
        new StudentForm();
    }
}