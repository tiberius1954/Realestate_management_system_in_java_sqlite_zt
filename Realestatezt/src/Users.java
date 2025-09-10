import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import Classes.Grlib;
import Classes.Hhelper;
import Classes.Uproperties;
import Databaseop.DatabaseHelper;
import Databaseop.Databaseop;
import Databaseop.Databaseop.Cities;
import javax.swing.plaf.ColorUIResource;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import Classes.User;

public class Users extends JFrame {
	ResultSet rs;
	Connection con = null;
	Grlib gr = new Grlib();
	DatabaseHelper dh = new DatabaseHelper();
	Databaseop dd = new Databaseop();
	Hhelper hh = new Hhelper();
	String rowid = "";
	int myrow = 0;
	protected String[] rolenames = dd.rolnames();
	JFrame pframe;
	String sfrom = "";
	User upp;
	JFrame myframe = this;

	Users() {
		init();
		txfname.requestFocus(true);		
		dd.countrycombofill(cmbcountries);
		dd.cmbcitiescombofill(cmbcities);
		cmbroles.setModel(new DefaultComboBoxModel(rolenames));
		dd.utable_update(utable, "");
		hh.iconhere(this);
	}
	Users(JFrame parent, String wfrom) {
		sfrom =wfrom;
		pframe = parent;
		init();
		txfname.requestFocus(true);		
		dd.countrycombofill(cmbcountries);
		cmbroles.setModel(new DefaultComboBoxModel(rolenames));
		dd.utable_update(utable, "");
		hh.iconhere(this);
	}

	private void init() {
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

		setTitle("Users");
		getContentPane().setBackground(hh.cian);
		setSize(1200, 680);
	//	setAlwaysOnTop( true );
		setLayout(null);
		setLocationRelativeTo(null);

		lbheader = new JLabel("U S E R S");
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
				dd.utable_update(utable, "");
			}
		});
		cmbsearch = hh.cbcombo();
		cmbsearch.setFocusable(true);
		cmbsearch.setBounds(860, 23, 150, 30);
		cmbsearch.setFont(new java.awt.Font("Tahoma", 1, 16));
		cmbsearch.setBorder(BorderFactory.createMatteBorder(1, 1, 3, 3, Color.DARK_GRAY));
		cmbsearch.setBackground(Color.ORANGE);
		cmbsearch.addItem("Name");
		cmbsearch.addItem("Phone");
		add(cmbsearch);

		btnsearch = hh.cbutton("");
		btnsearch.setForeground(Color.black);
		btnsearch.setBackground(Color.ORANGE);	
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
		lPanel.setBounds(10, 80, 460, 540);
		add(lPanel);

		lbfname = hh.clabel("First name");
		lbfname.setBounds(10, 20, 100, 25);
		lPanel.add(lbfname);

		txfname = hh.cTextField(30);
		txfname.setBounds(120, 20, 250, 25);
		txfname.requestFocus(true);
		lPanel.add(txfname);
		txfname.addKeyListener(hh.MUpper());

		lblname = hh.clabel("Last Name");
		lblname.setBounds(10, 70, 100, 25);
		lPanel.add(lblname);

		txlname = hh.cTextField(30);
		txlname.setBounds(120, 70, 250, 25);
		lPanel.add(txlname);
		txlname.addKeyListener(hh.MUpper());

		lbphone = hh.clabel("Phone");
		lbphone.setBounds(10, 120, 100, 25);
		lPanel.add(lbphone);

		txphone = hh.cTextField(30);
		txphone.setBounds(120, 120, 250, 25);
		lPanel.add(txphone);
		txphone.addKeyListener(hh.Onlyphone());

		lbemail = hh.clabel("Email");
		lbemail.setBounds(10, 170, 100, 25);
		lPanel.add(lbemail);

		txemail = hh.cTextField(30);
		txemail.setBounds(120, 170, 250, 25);
		lPanel.add(txemail);		

		lbcountry = hh.clabel("Countries");
		lbcountry.setBounds(10, 220, 100, 25);
		lPanel.add(lbcountry);

		cmbcountries = hh.cbcombo();
		cmbcountries.setBounds(120, 220, 250, 27);
		lPanel.add(cmbcountries);

		lbcity = hh.clabel("City");
		lbcity.setBounds(10, 270, 100, 25);
		lPanel.add(lbcity);
		
		cmbcities = hh.cbcombo();
		cmbcities.setFont(hh.textf);
		cmbcities.setName("cities");
		cmbcities.setBounds(120, 270, 225, 27);
		lPanel.add(cmbcities);	
		
		btnnewcity = hh.cbutton("New city");
		btnnewcity.setForeground(Color.black);
		btnnewcity.setBackground(Color.ORANGE);		
		btnnewcity.setBounds(350,270, 100, 30);	
		btnnewcity.setBorder(BorderFactory.createMatteBorder(1, 1, 3, 3, Color.DARK_GRAY));
		btnnewcity.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));	
		lPanel.add(btnnewcity);	
		
		btnnewcity.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent evt) {
				Propcities pr = new Propcities(myframe, "users");		
				pr.setLayout(null);
				pr.setLocationRelativeTo(null);
				pr.setVisible(true);
			}
		});


		lbstreet = hh.clabel("Street");
		lbstreet.setBounds(10, 320, 100, 25);
		lPanel.add(lbstreet);

		txstreet = hh.cTextField(30);
		txstreet.setBounds(120, 320, 250, 25);
		lPanel.add(txstreet);
		txstreet.addKeyListener(hh.MUpper());

		lbpostcode = hh.clabel("Postcode");
		lbpostcode.setBounds(10, 370, 100, 25);
		lPanel.add(lbpostcode);

		txpostcode = hh.cTextField(30);
		txpostcode.setBounds(120, 370, 250, 25);
		lPanel.add(txpostcode);

		lbrole = hh.clabel("Role");
		lbrole.setBounds(10, 420, 100, 25);
		lPanel.add(lbrole);

		cmbroles = hh.cbcombo();
		cmbroles.setFont(hh.textf);
		cmbroles.setBounds(120, 420, 250, 27);
		lPanel.add(cmbroles);

		btnsave = hh.cbutton("Save");
		btnsave.setBounds(70, 480, 110, 30);
		btnsave.setBackground(hh.vpiros);
		lPanel.add(btnsave);
		btnsave.addActionListener(e -> data_save());

		btncancel = hh.cbutton("Cancel");
		btncancel.setBounds(185, 480, 110, 30);
		btncancel.setBackground(hh.vvzold);
		lPanel.add(btncancel);
	    btncancel.addActionListener(e -> data_cancel());

		btndelete = hh.cbutton("Delete");
		btndelete.setBounds(300, 480, 110, 30);
		btndelete.setBackground(hh.sarga);
		lPanel.add(btndelete);
		btndelete.addActionListener(e -> data_delete());

		rPanel = new JPanel(null);
		rPanel.setBorder(hh.ztroundborder(Color.yellow));
		rPanel.setBackground(hh.cian);
		rPanel.setBounds(475, 80, 699, 540);
		add(rPanel);

		utable = hh.ztable();
		utable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		DefaultTableCellRenderer renderer = (DefaultTableCellRenderer) utable.getDefaultRenderer(Object.class);
		renderer.setHorizontalAlignment(SwingConstants.LEFT);
		utable.setTableHeader(new JTableHeader(utable.getColumnModel()) {
			@Override
			public Dimension getPreferredSize() {
				Dimension d = super.getPreferredSize();
				d.height = 25;
				return d;
			}
		});
		utable.addMouseListener(new java.awt.event.MouseAdapter() {
			public void mouseClicked(java.awt.event.MouseEvent evt) {
				tableMouseClicked(evt);
			}
		});	

		hh.madeheader(utable);
//		utable.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
		uPane = new JScrollPane(utable, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		

		utable.setModel(new javax.swing.table.DefaultTableModel(
				new Object[][] { { null, null, null, null, null, null, null, null, null, null, null }, },
				new String[] { "uid", "First name", "Last name", "Phone", "Role","Email", "Country","City","Street","Postcode" }));
	//	hh.setJTableColumnsWidth(utable, 675, 0, 30, 30, 20, 20, 0, 0, 0, 0, 0);
		TableColumnModel cm = utable.getColumnModel();	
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
		uPane.setViewportView(utable);
		uPane.setBounds(10, 20, 660, 450);
		rPanel.add(uPane);
		
		btnsendto = hh.cbutton("Send to properties");
		btnsendto.setBounds(240, 490, 200, 30);
		btnsendto.setBackground(hh.narancs);

		if (sfrom == "properties") {
			rPanel.add(btnsendto);
		}
		btnsendto.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent evt) {
				data_send();
			}
		});
		setVisible(true);
	}

	private void data_save() {
		String sql = "";
		String jel = "";
		DefaultTableModel d1 = (DefaultTableModel) utable.getModel();
		String fname = txfname.getText();
		String lname = txlname.getText();
		String phone = txphone.getText();
		String role = (String) cmbroles.getSelectedItem();
		String email = txemail.getText();
		String country = "";
		if (cmbcountries.getSelectedItem() != null) {
			country = (String) cmbcountries.getSelectedItem();
		}
		int cid = (int) ((Cities) cmbcities.getSelectedItem()).getCid();
		String city = (String) ((Cities) cmbcities.getSelectedItem()).toString();
		String street = txstreet.getText();
		String postcode = txpostcode.getText();

		if (hh.zempty(lname) && hh.zempty(fname) == true) {
			JOptionPane.showMessageDialog(null, "Please fill firstname, lastname,  phone fields");
			return;
		}
		if (rowid != "") {
			jel = "UP";
			sql = "update  users set fname= '" + fname + "', lname= '" + lname + "'," + "phone = '" + phone
					+ "' ,role = '" + role + "', email = '" + email + "', cid =" + cid + ", street='"
					+ street + "',  postcode= '" + postcode + "', email= '" + email + "', postcode ='" + postcode
					+ "' where uid = "+ rowid;
		} else {
			sql = "insert into users (fname, lname, phone, email, role, country, cid, street, postcode ) values ( "
					+ "'" + fname + "','" + lname + "','" + phone + "','" + email + "','" + role + "','" + country
					+ "'," + cid + ",'" + street + "','" + postcode + "')";
		}
		try {
			int flag = dh.Insupdel(sql);
			if (flag == 1) {
				hh.ztmessage("Success", "Message");
				if (rowid == "") {
					int myid = dd.table_maxid("SELECT MAX(uid) AS max_id FROM users");
					d1.insertRow(d1.getRowCount(),
							new Object[] { myid, fname, lname, phone, role, email, country, city, street, postcode });
					hh.gotolastrow(utable);
					rowid = hh.itos(myid);
				} else {
					d1.setValueAt(fname, myrow, 1);
					d1.setValueAt(lname, myrow, 2);
					d1.setValueAt(phone, myrow, 3);
					d1.setValueAt(role, myrow, 4);
					d1.setValueAt(email, myrow, 5);
					d1.setValueAt(country, myrow, 6);
					d1.setValueAt(city, myrow, 7);
					d1.setValueAt(street, myrow, 8);
					d1.setValueAt(postcode, myrow, 9);
				}
			} else {
				JOptionPane.showMessageDialog(null, "sql error !");
			}
		} catch (Exception e) {
			System.err.println("SQLException: " + e.getMessage());
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "sql insert hiba");
		}
		clearFields();
	}

	private void clearFields() {
		txfname.setText("");
		txlname.setText("");
		txphone.setText("");
		txemail.setText("");
		txstreet.setText("");
		txpostcode.setText("");
		cmbroles.setSelectedIndex(0);
		cmbcities.setSelectedIndex(0);
		cmbcountries.setSelectedIndex(0);
		rowid = "";
	    myrow = 0;
	}
	
	private void data_cancel() {
		clearFields();
		txfname.requestFocus(true);
	}
	private void data_delete() {
		String sql = "delete from users where uid=";
		dd.data_delete(utable, sql);
	}
	private void tableMouseClicked(java.awt.event.MouseEvent evt) {
		int row = utable.getSelectedRow();
		if (row >= 0) {
			rowid = utable.getValueAt(row, 0).toString();
			myrow = row;		
			 update_task( rowid);				 
		}
	}
	
	private void sqlgyart() {
		String sql = "";
		String ss = txsearch.getText().trim().toLowerCase();	
		if (hh.zempty(ss)) {			
			return;
		}			
		String scmbtxt = String.valueOf(cmbsearch.getSelectedItem());
		if (scmbtxt =="Name") {
			sql = " lower(lname) LIKE '%" + ss + "%' or lower(fname) LIKE '%" + ss + "%' order by lname "
					+ " COLLATE NOCASE ASC";
		} else {
			sql = " phone LIKE '%" + ss + "%' order by phone COLLATE NOCASE ASC";
		}
		dd.utable_update(utable,sql);
	}
	
	private void data_send() {
		DefaultTableModel d1 = (DefaultTableModel) utable.getModel();
		int row = utable.getSelectedRow();
		int number = 0;
		String cnum = "";
		if (row > -1) {
			cnum = d1.getValueAt(row, 0).toString();
			if (!hh.zempty(cnum)) {
				number = Integer.parseInt(cnum);
			}
			((Properties) pframe).passtocmbc(number);
			pframe.setVisible(true);	
			dispose();
		}
	}
	 private void update_task( String rowid) {
			int iid = hh.stoi(rowid);
			upp = dd.getUser(iid);		 
			txfname.setText(upp.getFname());
			txlname.setText(upp.getLname());
			txphone.setText(upp.getPhone());
			cmbroles.setSelectedItem(upp.getRole());		
			txemail.setText(upp.getEmail());	
			 cmbcountries.setSelectedItem(upp.getCountry());			
			 int cid = upp.getCid();
			 hh.setSelectedValue(cmbcities, cid);			 
			 txstreet.setText(upp.getStreet());
			 txpostcode.setText(upp.getPostcode());			 
	 }
	 public void passtocmbcity(int number){
			dd.cmbcitiescombofill(cmbcities);
			hh.setSelectedValue(cmbcities, number);
			cmbcities.updateUI();
		}

	public static void main(String args[]) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Users us = new Users();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	JTable utable;
	JComboBox cmbcountries, cmbsearch, cmbroles, cmbcities;
	JPanel lPanel, rPanel, mPanel;
	JButton btnsearch, btnclear, btnsave, btncancel, btndelete, btnsendto, btnnewcity;
	JTextField txsearch, txfname, txlname, txphone, txemail, txstreet, txpostcode;
	JLabel lbheader, lbsearch, lbfname, lblname, lbphone, lbemail, lbcity, lbcountry, lbstreet, lbpostcode, lbrole;
	JScrollPane uPane;
}
