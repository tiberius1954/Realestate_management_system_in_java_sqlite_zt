import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.plaf.ColorUIResource;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import Classes.Grlib;
import Classes.Hhelper;
import Classes.User;
import Classes.Uproperties;
import Databaseop.DatabaseHelper;
import Databaseop.Databaseop;
import com.toedter.calendar.JDateChooser;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class Transaction extends JFrame{
	ResultSet rs;
	Connection con = null;
	Grlib gr = new Grlib();
	DatabaseHelper dh = new DatabaseHelper();
	Databaseop dd = new Databaseop();
	Hhelper hh = new Hhelper();
	Uproperties upp;
	String rowid = "";
	int myrow = 0;	
	JFrame pframe;
	String sfrom = "";
	JDateChooser	 tdate = new JDateChooser(new Date());
	
	Transaction() {
		init();
		dd.propertiescombofill(cmbproperties);			
		dd.cmbusercombofill(cmbsellers, "s");	
		dd.cmbusercombofill(cmbbuyers, "b");	
		ttable_update(ttable, "");
		hh.iconhere(this);
	}
	
	private void init(){
		UIManager.put("ComboBox.selectionBackground", hh.lpiros);
		UIManager.put("ComboBox.selectionForeground", hh.feher);
		UIManager.put("ComboBox.background", new ColorUIResource(hh.homok));
		UIManager.put("ComboBox.foreground", Color.BLACK);
		UIManager.put("ComboBox.border", new LineBorder(Color.green, 1));
		setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent windowEvent) {
				dispose();
			}
		});

		setTitle("Transactions");
		getContentPane().setBackground(hh.cian);
		setSize(1200, 680);
		setLayout(null);
		setLocationRelativeTo(null);

		lbheader = new JLabel("TRANSACTIONS");
		lbheader.setBounds(30, 15, 200, 40);
		lbheader.setForeground(Color.yellow);
		lbheader.setFont(new Font("tahoma", Font.BOLD, 24));
		add(lbheader);
		lbsearch = hh.clabel("Search:");
		lbsearch.setBounds(550, 25, 70, 25);
		add(lbsearch);

		txsearch = hh.cTextField(25);
		txsearch.setBounds(630, 25, 200, 25);
		txsearch.requestFocus(false);
		add(txsearch);

		btnclear = new JButton();
		btnclear.setFont(new java.awt.Font("Tahoma", 1, 16));
		btnclear.setMargin(new Insets(0, 0, 0, 0));
		btnclear.setBounds(830, 25, 25, 25);
		btnclear.setBorder(hh.borderf);
		btnclear.setText("x");
		add(btnclear);
		btnclear.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				txsearch.setText("");
				txsearch.requestFocus(true);
				ttable_update(ttable, "");
			}
		});
		cmbsearch = hh.cbcombo();
		cmbsearch.setFocusable(true);
		cmbsearch.setBounds(860, 23, 150, 30);
		cmbsearch.setFont(new java.awt.Font("Tahoma", 1, 16));
		cmbsearch.setBorder(BorderFactory.createMatteBorder(1, 1, 3, 3, Color.DARK_GRAY));
		cmbsearch.setBackground(Color.ORANGE);
		cmbsearch.addItem("Title");
		cmbsearch.addItem("City");
		cmbsearch.addItem("Seller");
		cmbsearch.addItem("Buyer");
		add(cmbsearch);

		btnsearch = hh.cbutton("");
		btnsearch.setForeground(Color.black);
		btnsearch.setBackground(Color.ORANGE);
		// btnsearch.setBorder(BorderFactory.createEmptyBorder());
		btnsearch.setIcon(new ImageIcon(getClass().getResource("images/search5.png")));
		btnsearch.setBounds(1015, 23, 50, 30);
		btnsearch.setMargin(new Insets(0, 0, 0, 0));
		btnsearch.setBorder(BorderFactory.createMatteBorder(1, 1, 3, 3, Color.DARK_GRAY));
		btnsearch.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
		btnsearch.setToolTipText("Searching in addresses.");
		add(btnsearch);
		btnsearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				sqlgyart();
			}
		});
		lPanel = new JPanel(null);
		lPanel.setBorder(hh.ztroundborder(Color.yellow));
		lPanel.setBackground(hh.cian);
		lPanel.setBounds(10, 80, 480, 540);
		add(lPanel);
		
		rPanel = new JPanel(null);
		rPanel.setBorder(hh.ztroundborder(Color.yellow));
		rPanel.setBackground(hh.cian);
		rPanel.setBounds(496, 80, 670, 540);
		add(rPanel);
		
		lbtdate = hh.clabel("Date");
		lbtdate.setBounds(10, 30, 130, 25);
		lPanel.add(lbtdate);

		tdate.setBorder(BorderFactory.createMatteBorder(1, 1, 1, 1, Color.DARK_GRAY));
		tdate.setDateFormatString("yyyy-MM-dd");
		tdate.setFont(new Font("Arial", Font.BOLD, 16));
		tdate.setBounds(150, 30, 200, 25);
		lPanel.add(tdate);
		tdate.getDateEditor().addPropertyChangeListener(new PropertyChangeListener() {
			@Override
			public void propertyChange(PropertyChangeEvent e) {
				if ("date".equals(e.getPropertyName())) {
					// countd();
				}
			}
		});
		
		lbproperties = hh.clabel("Properties");
		lbproperties.setBounds(10, 80, 130, 30);
		lPanel.add(lbproperties);
		
		cmbproperties = hh.cbcombo();
		cmbproperties.setBounds(150,80,300,30);
		cmbproperties.setName("properties");
		lPanel.add(cmbproperties);	
		
		lbseller = hh.clabel("Seller/Lessor");
		lbseller.setBounds(10, 130, 130, 30);
		lPanel.add(lbseller);
		
		cmbsellers = hh.cbcombo();
		cmbsellers.setName("sellers");
		cmbsellers.setBounds(150,130,200,30);
		lPanel.add(cmbsellers);		
		
		lbbuyer = hh.clabel("Buyer/Tenant");
		lbbuyer.setBounds(10, 180, 130, 30);
		lPanel.add(lbbuyer);
		
		cmbbuyers = hh.cbcombo();
		cmbbuyers.setBounds(150,180,200,30);
		cmbbuyers.setName("buyers");
		lPanel.add(cmbbuyers);				
		
		lbtype = hh.clabel("Type");
		lbtype.setBounds(10, 230, 130, 30);
		lPanel.add(lbtype);
		
		cmbtranstypes = hh.cbcombo();
		cmbtranstypes.setModel(new DefaultComboBoxModel<>(new String[] { "Sold", "Rented" }));
		cmbtranstypes.setBounds(150, 230, 200, 30);		
		lPanel.add(cmbtranstypes);
		
		lbprice = hh.clabel("Price");
		lbprice.setBounds(10, 280, 130, 30);
		lPanel.add(lbprice);

		txprice = hh.cTextField(20);
		txprice.setBounds(150, 280,200,25);
		txprice.setHorizontalAlignment(JTextField.RIGHT);
		lPanel.add(txprice);
		txprice.addKeyListener(hh.Onlynum());
		
		lbdollar = hh.clabel("$");
		lbdollar.setBounds(355, 280, 15, 30);
		lPanel.add(lbdollar);
		
		
		btnsave = hh.cbutton("Save");
		btnsave.setBounds(90, 360, 110, 30);
		btnsave.setBackground(hh.vpiros);
		lPanel.add(btnsave);
	   btnsave.addActionListener(e -> data_save());

		btncancel = hh.cbutton("Cancel");
		btncancel.setBounds(205, 360, 110, 30);
		btncancel.setBackground(hh.vvzold);
		lPanel.add(btncancel);
	 btncancel.addActionListener(e -> data_cancel());

		btndelete = hh.cbutton("Delete");
		btndelete.setBounds(320, 360, 110, 30);
		btndelete.setBackground(hh.sarga);
		lPanel.add(btndelete);
    	btndelete.addActionListener(e -> data_delete());
		
		ttable = hh.ztable();
		ttable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		DefaultTableCellRenderer renderer = (DefaultTableCellRenderer) ttable.getDefaultRenderer(Object.class);
		renderer.setHorizontalAlignment(SwingConstants.LEFT);
		ttable.setTableHeader(new JTableHeader(ttable.getColumnModel()) {
			@Override
			public Dimension getPreferredSize() {
				Dimension d = super.getPreferredSize();
				d.height = 25;
				return d;
			}
		});
		ttable.addMouseListener(new java.awt.event.MouseAdapter() {
			public void mouseClicked(java.awt.event.MouseEvent evt) {
			tableMouseClicked(evt);
			}
		});	

		hh.madeheader(ttable);
//		utable.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
		tPane = new JScrollPane(ttable, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		
		ttable.setModel(new javax.swing.table.DefaultTableModel(
				new Object[][] { { null, null, null, null, null, null, null, null, null, null, null }, },
				new String[] { "tid", "Title","Property type", "Seller", "Buyer", "Date","Price","Type", "Country",
						"City","Street","Postcode" }));

		TableColumnModel cm = ttable.getColumnModel();	
		cm.getColumn(0).setWidth(0);
		cm.getColumn(0).setMinWidth(0);
		cm.getColumn(0).setMaxWidth(0);
		cm.getColumn(1).setPreferredWidth(200);
		cm.getColumn(2).setPreferredWidth(100);
		cm.getColumn(3).setPreferredWidth(200);
		cm.getColumn(4).setPreferredWidth(200);
		cm.getColumn(5).setPreferredWidth(120);
		cm.getColumn(6).setPreferredWidth(80);
		cm.getColumn(7).setPreferredWidth(80);
		cm.getColumn(8).setPreferredWidth(200);
		cm.getColumn(9).setPreferredWidth(200);
		cm.getColumn(10).setPreferredWidth(250);
		cm.getColumn(11).setPreferredWidth(80);
		
		tPane.setViewportView(ttable);
		tPane.setBounds(10, 20, 650, 450);
		rPanel.add(tPane);		
		setVisible(true);
	}	
	
	private void data_save() {
		String sql = "";
		String jel = "";
		DefaultTableModel d1 = (DefaultTableModel) ttable.getModel();
	     String date = ((JTextField) tdate.getDateEditor().getUiComponent()).getText();
		String price  = txprice.getText();
		String trans_type = (String) cmbtranstypes.getSelectedItem();	
		int uids = (int) ((User) cmbsellers.getSelectedItem()).getUid();
		String seller = (String) ((User) cmbsellers.getSelectedItem()).getFname() +
				 " " +(String) ((User) cmbsellers.getSelectedItem()).getLname();
		int uidb = (int) ((User) cmbbuyers.getSelectedItem()).getUid();
		String buyer = (String) ((User) cmbbuyers.getSelectedItem()).getFname() +
				 " " +(String) ((User) cmbbuyers.getSelectedItem()).getLname();
		int pid = (int) ((Uproperties) cmbproperties.getSelectedItem()).getPid();	
		String title, country,city,  street, postcode, proptypname;
		int cid, prid, myid;		

		if (hh.zempty(trans_type) || hh.zempty(price) || uids==0 || uidb==0 ||pid==0 || hh.zempty(date)) {
			JOptionPane.showMessageDialog(null, "Please fill the fields !");
			return;
		}
		if (rowid != "") {
			jel = "UP";
			sql = "update  transactions set date= '" + date + "', pid= " + pid + "," + " trans_type = '" + trans_type 
					+ "' , uidb= " + uidb + ", uids = " + uids + ",  price='" + price + "' where tid = "+ rowid;
		} else {
			sql = "insert into transactions (date, pid, trans_type, uidb, uids, price) values ( "
					+ "'" + date + "'," + pid + ",'" + trans_type + "'," + uidb + "," + uids + ",'" + price +"')";
		}
		try {
			int flag = dh.Insupdel(sql);
			if (flag == 1) {
				hh.ztmessage("Success", "Message");
				if (rowid == "") {
					myid = dd.table_maxid("SELECT MAX(tid) AS max_id FROM transactions");
					upp = dd.getRecord(pid);
					title = upp.getTitle();
					country = upp.getCountry();
					street = upp.getStreet();
					postcode = upp.getPostcode();
					cid = upp.getCid();
					sql = "select * from cities where cid =" + cid;
					city = dd.getname("select * from cities where cid =" + cid);
					prid = upp.getPrid();
					proptypname = dd.getname("select * from propertytype where prid =" + prid);
		    		d1.insertRow(d1.getRowCount(),
	  			    new Object[] { myid, title, proptypname, seller, buyer, date, price, trans_type, country, city, street, postcode });
					  hh.gotolastrow(ttable);						    
				} else {
					myid = hh.stoi(rowid);
					upp = dd.getRecord(myid);
					title = upp.getTitle();
					country = upp.getCountry();
					street = upp.getStreet();
					postcode = upp.getPostcode();
					cid = upp.getCid();
					sql = "select * from cities where cid =" + cid;
					city = dd.getname("select * from cities where cid =" + cid);
					prid = upp.getPrid();
					proptypname = dd.getname("select * from propertytype where prid =" + prid);					
					d1.setValueAt(title, myrow, 1);
					d1.setValueAt(proptypname, myrow, 2);
					d1.setValueAt(seller, myrow, 3);
					d1.setValueAt(buyer, myrow, 4);
					d1.setValueAt(date, myrow, 5);
					d1.setValueAt(price, myrow, 6);
					d1.setValueAt(trans_type, myrow, 7);
					d1.setValueAt(country, myrow, 8);
					d1.setValueAt(city, myrow, 9);
					d1.setValueAt(street, myrow, 10);
					d1.setValueAt(postcode, myrow, 11);
				}
			} else {
				JOptionPane.showMessageDialog(null, "sql if  error !");
			}
		} catch (Exception e) {
			System.err.println("SQLException: " + e.getMessage());
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "sql insert hiba");
		}
	  setstatus(pid, trans_type);
	  dd.propertiescombofill(cmbproperties);		
	   clearFields();
	}
	private void tableMouseClicked(java.awt.event.MouseEvent evt) {
		int row = ttable.getSelectedRow();
		if (row >= 0) {
			rowid = ttable.getValueAt(row, 0).toString();
			myrow = row;		
			update_task( rowid);				 
		}
	}
	 private void update_task( String rowid) {
			int tid = hh.stoi(rowid);
			String sql = "select * from transactions where tid ='" + tid + "'";			
			try{
				rs = dh.GetData(sql);
				while (rs.next()){
				int pid = rs.getInt("pid");		
				hh.setSelectedValue(cmbproperties, pid);				
				String dd = rs.getString("date");	
				Date ddate;
				ddate = new SimpleDateFormat("yyyy-MM-dd").parse(dd);
				tdate.setDate(ddate);
				txprice.setText(rs.getString("price"));
				String trans_type = rs.getString("trans_type");			
				cmbtranstypes.setSelectedItem(trans_type);					
				int uidb= rs.getInt("uidb");			
				hh.setSelectedValue(cmbbuyers, uidb);				
				int uids= rs.getInt("uids");
				hh.setSelectedValue(cmbsellers, uids);
				}		
			}catch(Exception e){
				e.printStackTrace();
			}finally {
				dh.CloseConnection();
			}			 
	 }	
			private void data_delete() {
				String sql = "delete from transactions where tid=";
				dd.data_delete(ttable, sql);
				clearFields();
			}
			private void data_cancel() {
				clearFields();
			}

	private void clearFields() {
		txprice.setText("");
		cmbproperties.setSelectedIndex(0); 
		cmbsellers.setSelectedIndex(0);
		cmbbuyers.setSelectedIndex(0);
		cmbtranstypes.setSelectedIndex(0);
		rowid = "";
		myrow = 0;
	}
	
		private void ttable_update(JTable dtable, String what) {
			DefaultTableModel m1 = (DefaultTableModel) dtable.getModel();
			m1.setRowCount(0);
			String sql = "";	
			if (what == "") {			
				sql= "select t.tid, p.title, pt.name as ptypename, us.fname || ' ' || us.lname as seller, "
						+ " ub.fname || ' ' || ub.lname as buyer, "
						+ "t.date, t.price, t.trans_type, p.country, c.name as city, p.street, p.postcode "
						+ " from transactions t "
						   + "left join properties p on t.pid = p.pid "
						   +  "left join propertytype pt on p.prid = pt.prid "
						   + "left join users us on t.uids = us.uid "
						   + "left join users ub on t.uidb = ub.uid "
						   + " left join cities c on p.cid = c.cid ";  
				} else {
					sql= "select t.tid, p.title, pt.name as ptypename, us.fname || ' ' || us.lname as seller, "
							+ " ub.fname || ' ' || ub.lname as buyer, "
							+ "t.date, t.price, t.trans_type, p.country, c.name as city, p.street, p.postcode "
							+ " from transactions t "
							   + "left join properties p on t.pid = p.pid "
							   +  "left join propertytype pt on p.prid = pt.prid "
							   + "left join users us on t.uids = us.uid "
							   + "left join users ub on t.uidb = ub.uid "
							   + " left join cities c on p.cid = c.cid where " + what;
			}		
			try {
				rs = dh.GetData(sql);
				while (rs.next()) {
					int tid = rs.getInt("tid");					
					String title = rs.getString("title");
           			String ptypename = rs.getString("ptypename");
					String seller = rs.getString("seller");
					String  buyer = rs.getString("buyer");								
					String date = rs.getString("date");
					String price = rs.getString("price");
					String  transtype= rs.getString("trans_type");				
					String country= rs.getString("country");
					String city = rs.getString("city");
					String street = rs.getString("street");
					String postcode = rs.getString("postcode");  
			       m1.addRow(new Object[] { tid, title, ptypename, seller, buyer, date, price, transtype, country,
			    		   city, street, postcode });
				}
			} catch (SQLException e) {
				e.printStackTrace();
			} finally {
				dh.CloseConnection();
			}		
			String[]  fej ={ "tid", "Title","Property type", "Seller", "Buyer", "Date","Price","Type", "Country",
					"City","Street","Postcode" };			
			((DefaultTableModel) dtable.getModel()).setColumnIdentifiers(fej);		
			TableColumnModel cm = ttable.getColumnModel();	
			cm.getColumn(0).setWidth(0);
			cm.getColumn(0).setMinWidth(0);
			cm.getColumn(0).setMaxWidth(0);
			cm.getColumn(1).setPreferredWidth(200);
			cm.getColumn(2).setPreferredWidth(100);
			cm.getColumn(3).setPreferredWidth(150);
			cm.getColumn(4).setPreferredWidth(150);
			cm.getColumn(5).setPreferredWidth(90);
			cm.getColumn(6).setPreferredWidth(80);
			cm.getColumn(7).setPreferredWidth(80);
			cm.getColumn(8).setPreferredWidth(150);
			cm.getColumn(9).setPreferredWidth(150);
			cm.getColumn(10).setPreferredWidth(250);
			cm.getColumn(11).setPreferredWidth(80);	
			DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
			rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
			dtable.getColumnModel().getColumn(6).setCellRenderer(rightRenderer);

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
		private void sqlgyart() {
			String sql = "";
			String ss = txsearch.getText().trim().toLowerCase();	
			if (hh.zempty(ss)) {				
				return;
			}			
			String scmbtxt = String.valueOf(cmbsearch.getSelectedItem());
			if (scmbtxt =="Title") {
				sql = " lower(p.title) LIKE '%" + ss + "%' order by p.title "
						+ " COLLATE NOCASE ASC";
			} else if (scmbtxt =="City") {
				sql = " city LIKE '%" + ss + "%' order by city COLLATE NOCASE ASC";
			}else if (scmbtxt =="Seller") {
				sql = " seller LIKE '%" + ss + "%' order by seller COLLATE NOCASE ASC";
			}
			 if (scmbtxt =="Buyer") {
					sql = " buyer LIKE '%" + ss + "%' order by buyer COLLATE NOCASE ASC";
				}
			ttable_update(ttable,sql);			
		}	
		
		 private void setstatus( int pid, String  trans_type) {
			 int sstatus;
			 if (trans_type =="Sold") {
				 sstatus = 2;
			 }else {
				sstatus = 3;
			 }
			 String sql = "update  properties  set sid = " + sstatus +" where pid = "+ pid;		
	      	int flag = dh.Insupdel(sql);	  
				if (flag == 1) {
		      }
		 }
	
	public static void main(String args[]) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
				Transaction us = new Transaction();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
JLabel lbheader, lbsearch, lbtdate, lbtype, lbproperties, lbseller, lbbuyer, lbprice, lbdollar;
JTable ttable;
JButton btnsearch, btnclear, btnproperty, btnsave, btncancel, btndelete;
JComboBox cmbsearch, cmbproperties, cmbsellers, cmbbuyers,cmbtranstypes;
JTextField txsearch, txprice;
JPanel lPanel, rPanel;
JScrollPane tPane;
}
