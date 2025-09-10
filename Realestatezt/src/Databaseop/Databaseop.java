package Databaseop;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.lang.reflect.Array;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumnModel;
import Classes.Uproperties;
import Classes.Hhelper;
import Classes.User;

public class Databaseop {
	Connection con;
	Statement stmt;
	PreparedStatement pst;
	ResultSet rs;
	DatabaseHelper dh = new DatabaseHelper();
	Hhelper hh = new Hhelper();
	//Uproperties uu =new Uproperties();
	
	private String[]  rolenames   = { "Owner", "Buyer", "Agent", "Tenant","Lessor"};
	 public String[] rolnames() {
			return rolenames;
		}
public String myidfv(JTable dtable) {
String retid ="";
try {
	DefaultTableModel model = (DefaultTableModel) dtable.getModel();		
	int row = dtable.getSelectedRow();
	if (row > -1) {
	 retid = model.getValueAt(row, 0).toString();	
	}
} catch (Exception e) {
	System.out.println("sql error!!!");		
}
return retid;
}

	public int data_delete(JTable dtable, String sql) {
		int flag = 0;
		DefaultTableModel d1 = (DefaultTableModel) dtable.getModel();
		int sIndex = dtable.getSelectedRow();
		if (sIndex < 0) {
			return flag;
		}
		String iid = d1.getValueAt(sIndex, 0).toString();
		if (iid.equals("")) {
			return flag;
		}
		int a = JOptionPane.showConfirmDialog(null, "Do you really want to delete ?");
		if (a == JOptionPane.YES_OPTION) {
			String vsql = sql + iid;
			flag = dh.Insupdel(vsql);
			if (flag > 0) {
				d1.removeRow(sIndex);
			}
		}
		return flag;
	}

	public void rtable_delete(JTable dtable, String pid) {
		DefaultTableModel d1 = (DefaultTableModel) dtable.getModel();
		String sql;
		int flag = 0;
		int sIndex = dtable.getSelectedRow();
		int selections[] = dtable.getSelectedRows();
		int lastIndex = selections[0];
		sql = "delete from properties where pid='" + pid + "'";
		try {
			flag = dh.Insupdel(sql);
			d1.removeRow(sIndex);
			if (dtable.getRowCount() > 0) {
				dtable.setRowSelectionInterval(lastIndex - 1, lastIndex - 1);
			}
		} catch (Exception e1) {
			if (dtable.getRowCount() > 0)
				dtable.setRowSelectionInterval(0, 0);
		}	
	}

	public int tdata_delete(JTable dtable, String sql, int row) {
		int flag = 0;
		DefaultTableModel d1 = (DefaultTableModel) dtable.getModel();
		flag = dh.Insupdel(sql);
		if (flag == 1) {
			d1.removeRow(row);
		}
		return flag;
	}

	public int table_maxid(String sql) {
		int myid = 0;
		try {
			rs = dh.GetData(sql);
			if (!rs.next()) {
				System.out.println("Error.");
			} else {
				myid = rs.getInt("max_id");
			}
			dh.CloseConnection();
		} catch (SQLException ex) {
			System.err.println("SQLException: " + ex.getMessage());
			ex.printStackTrace();
		}
		return myid;
	}

	public Boolean cannotdelete(String sql) {
		Boolean found = false;
		rs = dh.GetData(sql);
		try {
			if (rs.next()) {
				found = true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		dh.CloseConnection();
		return found;
	}
	
	public void propertiescombofill(JComboBox mycombo) {	
		mycombo.removeAllItems();	
		Uproperties  A = new Uproperties (0, "");
		mycombo.addItem(A);
		String sql = "select pid, title  from properties where sid = 1 order by title";
		ResultSet rs = dh.GetData(sql);
		try {
			while (rs.next()) {
				A = new Uproperties(rs.getInt("pid"), rs.getString("title"));
				mycombo.addItem(A);
			}
		} catch (SQLException e) {			
			e.printStackTrace();
		}
		dh.CloseConnection();
	}

	public void countrycombofill(JComboBox ccombo) {
		String Sql = " select countryname from countries order by  countryname";
		ccombo.removeAllItems();
		ccombo.addItem("");
		
		try {
			ResultSet res = dh.GetData(Sql);
			while (res.next()) {
				ccombo.addItem(res.getString("countryname"));
			}
			dh.CloseConnection();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	public void cmbstatuscombofill(JComboBox mycombo) {
		mycombo.removeAllItems();
		Status  A = new Status (0, "");
		mycombo.addItem(A);
		String sql = "select sid, name  from status order by name";
		ResultSet rs = dh.GetData(sql);
		try {
			while (rs.next()) {
				A = new Status(rs.getInt("sid"), rs.getString("name"));
				mycombo.addItem(A);
			}
		} catch (SQLException e) {			
			e.printStackTrace();
		}
		dh.CloseConnection();		
	}
	
	public class Status {
		  int sid;	
		  String name;	
		  public Status() {			  
		  }
		  public Status (int sid, String name) {
		    this.sid = sid;
		    this.name = name;		  
		  }
		  @Override
		  public String toString() 
		  { 	
		     	return name; 	 
		  } 
		 public int getSid() {
			  return sid;
		  }
		}
	
	public class Cities {
		  int cid;	
		  String name;	
		  public Cities() {			  
		  }
		  public Cities (int cid, String name) {
		    this.cid = cid;
		    this.name = name;		  
		  }
		  @Override
		  public String toString() 
		  { 	
		     	return name; 	 
		  } 
		 public int getCid() {
			  return cid;
		  }
		 public String getName() {
			  return name;
		  }
		}
	public void cmbcitiescombofill(JComboBox mycombo)  {
		mycombo.removeAllItems();
		Cities  A = new Cities (0, "");
		mycombo.addItem(A);
		String sql = "select cid, name  from cities order by name";
		ResultSet rs = dh.GetData(sql);
		try {
			while (rs.next()) {
				A = new Cities(rs.getInt("cid"), rs.getString("name"));
				mycombo.addItem(A);
			}
		} catch (SQLException e) {			
			e.printStackTrace();
		}
		dh.CloseConnection();
	}
	
	public void cmbptypecombofill(JComboBox mycombo)  {
		mycombo.removeAllItems();
		Ptypes  A = new Ptypes (0, "");
		mycombo.addItem(A);
		String sql = "select prid, name  from propertytype order by name";
		ResultSet rs = dh.GetData(sql);
		try {
			while (rs.next()) {
				A = new Ptypes(rs.getInt("prid"), rs.getString("name"));
				mycombo.addItem(A);
			}
		} catch (SQLException e) {			
			e.printStackTrace();
		}
		dh.CloseConnection();
	}
	
	public class Ptypes {
		  int prid;	
		  String name;	
		  public Ptypes() {			  
		  }
		  public Ptypes (int prid, String name) {
		    this.prid = prid;
		    this.name = name;		  
		  }
		  @Override
		  public String toString() 
		  { 	
		     	return name; 	 
		  } 
		 public int getPrid() {
			  return prid;
		  }
		}
	
	public void cmbusercombofill(JComboBox mycombo, String sswich) {
		String sql;
		mycombo.removeAllItems();
		User  A = new User (0, "","","");
		mycombo.addItem(A);
		if (sswich=="b") {
			sql= "select uid, fname, lname, role from users where role IN ('Buyer', 'Tenant') order by lname";
		}else if (sswich=="s") {
			sql= "select uid, fname, lname, role from users  where role IN ('Owner', 'Lessor', 'Agent') order by lname";
		}else {
			sql= "select uid, fname, lname, role from users order by lname, fname";
		}
	
		ResultSet rs = dh.GetData(sql);
		try {
			while (rs.next()) {
				A = new User(rs.getInt("uid"), rs.getString("fname"), rs.getString("lname"),rs.getString("role"));
				mycombo.addItem(A);
			}
			dh.CloseConnection();	
		} catch (SQLException e) {			
			e.printStackTrace();
		}			
	}	
	
	public void utable_update(JTable dtable, String what) {
		DefaultTableModel m1 = (DefaultTableModel) dtable.getModel();
		m1.setRowCount(0);
		String Sql = "";	
		if (what == "") {
			Sql = "select  u.uid, u.fname, u.lname, u.phone, u.role, u.email, u.country, c.name as city,"
					+ " u.street, u.postcode from users u left join cities c on u.cid = c.cid";
		} else {
			Sql = "select  u.uid, u.fname, u.lname, u.phone, u.role, u.email, u.country, c.name as city, u.street, u.postcode"
					+ "  from users u left join cities c on u.cid = c.cid  where " + what;
		}		
		try {
			rs = dh.GetData(Sql);
			while (rs.next()) {
				String uid = rs.getString("uid");
				String fname = rs.getString("fname");
				String lname = rs.getString("lname");
				String phone = rs.getString("phone");
				String role = rs.getString("role");
				String email = rs.getString("email");
				String country= rs.getString("country");
				String city = rs.getString("city");
				String street = rs.getString("street");
				String postcode = rs.getString("postcode");				
				m1.addRow(new Object[] { uid, fname, lname, phone, role, email,country, city, street, postcode });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			dh.CloseConnection();
		}
		String[] fej = { "Uid", "First name", "Last name", "Phone","Role","Email","Country" ,"City","Street","Postcode" };
		((DefaultTableModel) dtable.getModel()).setColumnIdentifiers(fej);	
	//	hh.setJTableColumnsWidth(dtable, 675, 0, 30, 30, 20, 20,0,0,0,0,0);
		TableColumnModel cm = dtable.getColumnModel();	
		cm.getColumn(0).setWidth(0);
		cm.getColumn(0).setMinWidth(0);
		cm.getColumn(0).setMaxWidth(0);
		cm.getColumn(1).setPreferredWidth(200);
		cm.getColumn(2).setPreferredWidth(200);
		cm.getColumn(3).setPreferredWidth(150);
		cm.getColumn(4).setPreferredWidth(150);
		cm.getColumn(5).setPreferredWidth(250);
		cm.getColumn(6).setPreferredWidth(250);
		cm.getColumn(7).setPreferredWidth(250);
		cm.getColumn(8).setPreferredWidth(250);
		cm.getColumn(9).setPreferredWidth(100);	
		dtable.addComponentListener(new ComponentAdapter() {
			public void componentResized(ComponentEvent e) {
				dtable.scrollRectToVisible(dtable.getCellRect(dtable.getRowCount() - 1, 0, true));
			}
		});
		if (dtable.getRowCount() > 0) {
			int row = dtable.getRowCount() - 1;
			dtable.setRowSelectionInterval(row, row);
		}
	}
	public void ttable_update(JTable dtable, String what) {
		DefaultTableModel m1 = (DefaultTableModel) dtable.getModel();
		m1.setRowCount(0);
		String sql = "";	
		if (what == "") {			
			sql= "select p.pid,p.title, t.name as typename, p.area, p.price, u.fname || ' ' || u.lname as username, "
			    + " s.name as status, p.listing_date, p.country, c.name as city, p.street, p.postcode, p.prid, p.cid, p.uid, p.sid "
			    + " from properties p "			
			   + "left  join propertytype t on p.prid = t.prid   left join cities c on p.cid = c.cid "
			   + " left join users u on p.uid = u.uid left join  status s on p.sid = s.sid ";			
		} else {
			sql= "select p.pid,p.title, t.name as typename, p.area, p.price, u.fname || ' ' || u.lname as username, "
				    + " s.name as status, p.listing_date, p.country, c.name as city , p.street, p.postcode, p.prid, p.cid, p.uid, p.sid "
				    + " from properties p "			
				   + "left join propertytype t on p.prid = t.prid  left join cities c on p.cid = c.cid "
				   + " left join users u on p.uid = u.uid left join status s on p.sid = s.sid where " + what;
		}		
		try {
			rs = dh.GetData(sql);
			while (rs.next()) {
				String pid = rs.getString("pid");
				String title = rs.getString("title");
				String typename = rs.getString("typename");
				String price = rs.getString("price");
				String area = rs.getString("area");
				String username = rs.getString("username");
				String status = rs.getString("status");
				String ldate = rs.getString("listing_date");
				String country= rs.getString("country");
				String city = rs.getString("city");
				String street = rs.getString("street");
				String postcode = rs.getString("postcode");				
				m1.addRow(new Object[] { pid, title, typename, area, price, username, status,ldate, country, city, street, postcode });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			dh.CloseConnection();
		}
		String[] fej = { "pid", "title", "Type", "Area", "Price","User","Status","Listing date","Country","City",
				"Street","Postcode" };		
		
		((DefaultTableModel) dtable.getModel()).setColumnIdentifiers(fej);	
	//	hh.setJTableColumnsWidth(dtable, 675, 0, 30, 30, 20, 20,0,0,0,0,0);
		TableColumnModel cm = dtable.getColumnModel();	
		cm.getColumn(0).setWidth(0);
		cm.getColumn(0).setMinWidth(0);
		cm.getColumn(0).setMaxWidth(0);	
		cm.getColumn(1).setPreferredWidth(250);
		cm.getColumn(2).setPreferredWidth(200);
		cm.getColumn(3).setPreferredWidth(80);
		cm.getColumn(4).setPreferredWidth(80);
		cm.getColumn(5).setPreferredWidth(235);
		cm.getColumn(6).setPreferredWidth(100);
		cm.getColumn(7).setPreferredWidth(100);
		cm.getColumn(8).setPreferredWidth(200);
		cm.getColumn(9).setPreferredWidth(200);
		cm.getColumn(10).setPreferredWidth(200);
		cm.getColumn(11).setPreferredWidth(100);		
		dtable.addComponentListener(new ComponentAdapter() {
			public void componentResized(ComponentEvent e) {
				dtable.scrollRectToVisible(dtable.getCellRect(dtable.getRowCount() - 1, 0, true));
			}
		});
		if (dtable.getRowCount() > 0) {
			int row = dtable.getRowCount() - 1;
			dtable.setRowSelectionInterval(row, row);
		}
	}	
	
	public Uproperties getRecord(int ppid ){
		String sql = "select * from properties where pid ='" + ppid + "'";	
		Uproperties uu = new Uproperties();
		try{
			rs = dh.GetData(sql);
			while (rs.next()){
			int pid = rs.getInt("pid");
			String title = rs.getString("title");
			int prid = rs.getInt("prid");
			double area = rs.getDouble("Area");
			double price = rs.getDouble("price");
			int uid = rs.getInt("uid");
			int sid = rs.getInt("sid");
			String listing_date = rs.getString("listing_date");
			String country= rs.getString("country");
			int cid = rs.getInt("cid");
			String street = rs.getString("street");
			String postcode = rs.getString("postcode");
			String category = rs.getString("category");
			String description = rs.getString("description");	
			int room =  rs.getInt("room");
			int bathroom = rs.getInt("bathroom");
			int balcony = rs.getInt("balcony");
			int pool = rs.getInt("pool");
			int garage = rs.getInt("garage");
			int fireplace = rs.getInt("fireplace");
			int kitchen = rs.getInt("kitchen");
			int age = rs.getInt("age");			
			uu = new Uproperties (pid, prid, title, uid, area,  price, country, cid,
						street, postcode, room, bathroom, balcony, pool, garage,  fireplace,
						kitchen, sid, age, listing_date,  description, category); 				
			}		
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			dh.CloseConnection();
		}
		return uu;	
		}
	public String getname(String sql ){
		String name="";					
		try{
			rs = dh.GetData(sql);
			while (rs.next()){
			 name= rs.getString("name");
			}		
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			dh.CloseConnection();
		}
		return name;	
	}		
					
	
	public User getUser(int puid ){
		String sql = "select * from users where uid =" + puid;	
		User uu = new User();
		try{
			rs = dh.GetData(sql);
			while (rs.next()){
			int uid = rs.getInt("uid");
			String fname = rs.getString("fname");
			String lname = rs.getString("lname");
			String phone = rs.getString("phone");
			String email = rs.getString("email");
			String role = rs.getString("role");		
			String country= rs.getString("country");	
			int cid = rs.getInt("cid");
			String street = rs.getString("street");
			String postcode = rs.getString("postcode");
			
			uu = new User (uid, fname, lname, role, phone, email, country, cid, street, postcode); 				
			}		
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			dh.CloseConnection();
		}
		return uu;	
		}	
	}
