import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import Classes.Grlib;
import Classes.Hhelper;
import Classes.Uproperties;
import Databaseop.DatabaseHelper;
import Databaseop.Databaseop;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.plaf.ColorUIResource;
import javax.swing.table.DefaultTableModel;
import Databaseop.Databaseop.Ptypes;
import Databaseop.Databaseop.Status;
import Databaseop.Databaseop.Cities;
import Classes.User;

public class Properties extends JFrame {
	ResultSet rs;
	Connection con = null;
	Grlib gr = new Grlib();
	DatabaseHelper dh = new DatabaseHelper();
	Databaseop dd = new Databaseop();
	Hhelper hh = new Hhelper();
	String rowid = "";
	int myrow = 0;
	private String sfrom = "";
	private JFrame pframe;
	Uproperties upp;
	JFrame myframe = this;

	Properties() {
		init();
		hh.iconhere(this);
		dd.cmbptypecombofill(cmbptypes);
		dd.countrycombofill(cmbcountries);
		dd.cmbcitiescombofill(cmbcities);
		dd.cmbstatuscombofill(cmbstatus);
		dd.cmbusercombofill(cmbusers,"");
		setLocationRelativeTo(null);
	}

	Properties(JFrame parent, String rowid, int myrow) {
		pframe = parent;
		this.rowid = rowid;
		this.myrow = myrow;
		init();
		hh.iconhere(this);
		dd.cmbptypecombofill(cmbptypes);
		dd.countrycombofill(cmbcountries);
		dd.cmbcitiescombofill(cmbcities);
		dd.cmbstatuscombofill(cmbstatus);
		dd.cmbusercombofill(cmbusers,"");

		if (hh.zempty(rowid)) {
			clearFields();
		} else {
			update_task(rowid);
		}
		setLocation(pframe.getWidth() / 10, pframe.getHeight() / 17);
	}

	void init() {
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

		setTitle("Properties");
		getContentPane().setBackground(hh.cian);
		setSize(1200, 680);
		setLayout(null);
		// setLocationRelativeTo(null);

		lbheader = new JLabel("P R O P E R T I E S");
		lbheader.setBounds(30, 15, 240, 40);
		lbheader.setForeground(Color.yellow);
		lbheader.setFont(new Font("tahoma", Font.BOLD, 24));
		add(lbheader);
		txpid = new JTextField(10);
		txpid.setText("");

		lPanel = new JPanel(null);
		lPanel.setBounds(10, 60, 490, 570);
		lPanel.setBorder(hh.ztroundborder(Color.yellow));
		lPanel.setBackground(hh.cian);
		add(lPanel);

		cPanel = new JPanel(null);
		cPanel.setBounds(505, 60, 190, 570);
		cPanel.setBorder(hh.ztroundborder(Color.yellow));
		cPanel.setBackground(hh.cian);
		add(cPanel);

		rPanel = new JPanel(null);
		rPanel.setBounds(700, 60, 470, 570);
		rPanel.setBorder(hh.ztroundborder(Color.yellow));
		rPanel.setBackground(hh.cian);
		add(rPanel);

		lbtitle = hh.clabel("Name:");
		lbtitle.setBounds(10, 20, 120, 25);
		lPanel.add(lbtitle);

		txtitle = hh.cTextField(30);
		txtitle.setBounds(140, 20, 250, 25);
		lPanel.add(txtitle);
		txtitle.addKeyListener(hh.MUpper());

		lbptypes = hh.clabel("Type:");
		lbptypes.setBounds(10, 70, 120, 25);
		lPanel.add(lbptypes);

		cmbptypes = hh.cbcombo();
		cmbptypes.setFont(hh.textf);
		cmbptypes.setName("ptypes");
		cmbptypes.setBounds(135, 70, 255, 27);
		lPanel.add(cmbptypes);

		lbseller = hh.clabel("Seller/ lessor:");
		lbseller.setBounds(10, 120, 120, 25);
		lPanel.add(lbseller);

		cmbusers = hh.cbcombo();
		cmbusers.setName("users");
		cmbusers.setFont(hh.textf);
		cmbusers.setBounds(135, 120, 240, 27);
		lPanel.add(cmbusers);

		btnnewuser = hh.cbutton("New user");
		btnnewuser.setForeground(Color.black);
		btnnewuser.setBackground(Color.ORANGE);		
		btnnewuser.setBounds(381,120, 100, 30);	
		btnnewuser.setBorder(BorderFactory.createMatteBorder(1, 1, 3, 3, Color.DARK_GRAY));
		btnnewuser.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));	
		lPanel.add(btnnewuser);	
		
		btnnewuser.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent evt) {
				Users use = new Users(myframe,"properties");
			//	use.setSize(1200, 680);
				use.setLayout(null);
				use.setLocationRelativeTo(null);
				use.setVisible(true);
			}
		});

		lbarea = hh.clabel("Area:");
		lbarea.setBounds(10, 170, 120, 25);
		lPanel.add(lbarea);

		txarea = hh.cTextField(30);
		txarea.setBounds(140, 170, 250, 25);
		txarea.setHorizontalAlignment(JTextField.RIGHT);
		lPanel.add(txarea);
	
		txarea.addKeyListener(hh.Onlynum());
		
		lbaream2 = hh.clabel("m2");
		lbaream2.setBounds(395, 170, 30, 25);
		lPanel.add(lbaream2);

		lbprice = hh.clabel("Price:");
		lbprice.setBounds(10, 220, 120, 25);
		lPanel.add(lbprice);

		txprice = hh.cTextField(30);
		txprice.setBounds(140, 220, 250, 25);
		txprice.setHorizontalAlignment(JTextField.RIGHT);
		lPanel.add(txprice);
		txprice.addKeyListener(hh.Onlynum());		
		
		lbprice$ = hh.clabel("$");
		lbprice$.setBounds(395, 220, 20, 25);
		lPanel.add(lbprice$);

		lbcountry = hh.clabel("Country:");
		lbcountry.setBounds(10, 270, 120, 25);
		lPanel.add(lbcountry);

		cmbcountries = hh.cbcombo();
		cmbcountries.setFont(hh.textf);
		cmbcountries.setBounds(135, 270, 255, 27);
		lPanel.add(cmbcountries);

		lbcity = hh.clabel("City:");
		lbcity.setBounds(10, 320, 120, 25);
		lPanel.add(lbcity);

		cmbcities = hh.cbcombo();
		cmbcities.setFont(hh.textf);
		cmbcities.setName("cities");
		cmbcities.setBounds(135, 320, 240, 27);
		lPanel.add(cmbcities);		
		
		btnnewcity = hh.cbutton("New city");
		btnnewcity.setForeground(Color.black);
		btnnewcity.setBackground(Color.ORANGE);		
		btnnewcity.setBounds(381, 320, 100, 30);	
		btnnewcity.setBorder(BorderFactory.createMatteBorder(1, 1, 3, 3, Color.DARK_GRAY));
		btnnewcity.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));	
		lPanel.add(btnnewcity);	
		
		btnnewcity.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent evt) {
				Propcities pr = new Propcities(myframe,"properties");			
				pr.setLayout(null);
				pr.setLocationRelativeTo(null);
				pr.setVisible(true);
			}
		});


		lbstreet = hh.clabel("Street:");
		lbstreet.setBounds(10, 370, 120, 25);
		lPanel.add(lbstreet);

		txstreet = hh.cTextField(30);
		txstreet.setBounds(140, 370, 250, 25);
		lPanel.add(txstreet);
		txstreet.addKeyListener(hh.MUpper());

		lbpostcode = hh.clabel("Postcode:");
		lbpostcode.setBounds(10, 420, 120, 25);
		lPanel.add(lbpostcode);

		txpostcode = hh.cTextField(30);
		txpostcode.setBounds(140, 420, 250, 25);
		lPanel.add(txpostcode);

		lbstatus = hh.clabel("Status:");
		lbstatus.setBounds(10, 470, 120, 25);
		lPanel.add(lbstatus);

		cmbstatus = hh.cbcombo();
		cmbstatus.setName("status");
		cmbstatus.setFont(hh.textf);
		cmbstatus.setBounds(135, 470, 255, 27);
		lPanel.add(cmbstatus);

		lbcategory = hh.clabel("Category:");
		lbcategory.setBounds(10, 520, 120, 25);
		lPanel.add(lbcategory);

		cmbcategories = hh.cbcombo();
		cmbcategories.setModel(new DefaultComboBoxModel<>(new String[] { "Sale", "Rent" }));
		cmbcategories.setFont(hh.textf);
		cmbcategories.setBounds(135, 520, 255, 27);
		lPanel.add(cmbcategories);

		lbroom = hh.clabel("Room:");
		lbroom.setBounds(0, 20, 100, 30);
		cPanel.add(lbroom);

		jsproom = hh.cspinner();
		jsproom.setFocusable(false);
		jsproom.setBounds(120, 20, 50, 30);
		cPanel.add(jsproom);

		lbbathroom = hh.clabel("Bathroom:");
		lbbathroom.setBounds(0, 70, 100, 30);
		cPanel.add(lbbathroom);

		jspbathroom = hh.cspinner();
		jspbathroom.setFocusable(false);
		jspbathroom.setBounds(120, 70, 50, 30);
		cPanel.add(jspbathroom);

		lbbalcony = hh.clabel("Balcony:");
		lbbalcony.setBounds(0, 120, 100, 30);
		cPanel.add(lbbalcony);

		jspbalcony = hh.cspinner();
		jspbalcony.setFocusable(false);
		jspbalcony.setBounds(120, 120, 50, 30);
		cPanel.add(jspbalcony);

		lbpool = hh.clabel("Pool:");
		lbpool.setBounds(0, 170, 100, 30);
		cPanel.add(lbpool);

		jsppool = hh.cspinner();
		jsppool.setFocusable(false);
		jsppool.setBounds(120, 170, 50, 30);
		cPanel.add(jsppool);

		lbfireplace = hh.clabel("Fireplace:");
		lbfireplace.setBounds(0, 220, 100, 30);
		cPanel.add(lbfireplace);

		jspfireplace = hh.cspinner();
		jspfireplace.setFocusable(false);
		jspfireplace.setBounds(120, 220, 50, 30);
		cPanel.add(jspfireplace);

		lbgarage = hh.clabel("Garage:");
		lbgarage.setBounds(0, 270, 100, 30);
		cPanel.add(lbgarage);

		jspgarage = hh.cspinner();
		jspgarage.setFocusable(false);
		jspgarage.setBounds(120, 270, 50, 30);
		cPanel.add(jspgarage);

		lbage = hh.clabel("Age:");
		lbage.setBounds(0, 320, 100, 30);
		cPanel.add(lbage);

		jspage = hh.cspinner();
		jspage.setFocusable(false);
		jspage.setBounds(120, 320, 50, 30);
		cPanel.add(jspage);

		lbkitchen = hh.clabel("Kitchen:");
		lbkitchen.setBounds(0, 370, 100, 30);
		cPanel.add(lbkitchen);

		jspkitchen = hh.cspinner();
		jspkitchen.setFocusable(false);
		jspkitchen.setBounds(120, 370, 50, 30);
		cPanel.add(jspkitchen);

		lbldate = hh.clabel("Listing date:");
		lbldate.setBounds(90, 20, 120, 25);
		rPanel.add(lbldate);

		txldate = hh.cTextField(30);
		txldate.setBounds(220, 20, 150, 25);
		rPanel.add(txldate);
		txldate.addKeyListener(hh.Onlydate());

		lbdescription = hh.clabel("Description:");
		lbdescription.setBounds(170, 70, 120, 25);
		rPanel.add(lbdescription);

		tadescription = hh.cTextarea();
		tadescription.setBackground(hh.tcolor);
		jspn = new JScrollPane(tadescription, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
				JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		jspn.setBounds(20, 110, 432, 340);
		jspn.setViewportView(tadescription);
		jspn.setBorder(hh.borderf);
		rPanel.add(jspn);

		btnsave = gr.sbcs("Save");
		btnsave.setBounds(120, 490, 130, 35);
		btnsave.setBackground(hh.lpiros);
		rPanel.add(btnsave);
		btnsave.addActionListener(e -> data_save());

		btncancel = gr.sbcs("Cancel");
		btncancel.setBounds(255, 490, 130, 35);
		btncancel.setBackground(Color.green);
		rPanel.add(btncancel);
		btncancel.addActionListener(e -> cancelbutt());
		setVisible(true);
	}

	private void data_save() {
		String sql = "";
		String jel = "";
		String title = txtitle.getText();
		String area = txarea.getText();
		String price = txprice.getText();	
		int cid = (int) ((Cities) cmbcities.getSelectedItem()).getCid();
		String city = (String) ((Cities) cmbcities.getSelectedItem()).toString();		
		String street = txstreet.getText();
		String postcode = txpostcode.getText();
		String listing_date = txldate.getText();
		String country = "";
		if (cmbcountries.getSelectedItem() != null) {
			country = (String) cmbcountries.getSelectedItem();
		}
		int prid = (int) ((Ptypes) cmbptypes.getSelectedItem()).getPrid();
		String types = (String) ((Ptypes) cmbptypes.getSelectedItem()).toString();
		int sid = (int) ((Status) cmbstatus.getSelectedItem()).getSid();
		String statuss = (String) ((Status) cmbstatus.getSelectedItem()).toString();
		int uid = (int) ((User) cmbusers.getSelectedItem()).getUid();
		String fname = (String) ((User) cmbusers.getSelectedItem()).getFname();
		String lname = (String) ((User) cmbusers.getSelectedItem()).getLname();
		String name = fname + " " + lname;
		String category = "";
		if (cmbcategories.getSelectedItem() != null) {
			category = (String) cmbcategories.getSelectedItem();
		}

		if (hh.zempty(name) && hh.zempty(title) && hh.zempty(types) && hh.zempty(statuss)
				&& hh.zempty(listing_date) == true) {
			JOptionPane.showMessageDialog(null, "Please fill name, title,  type, status, listing date fields");
			return;
		}
		String room = jsproom.getValue().toString();
		String bathroom = jspbathroom.getValue().toString();
		String age = jspage.getValue().toString();
		String balcony = jspbalcony.getValue().toString();
		String pool = jsppool.getValue().toString();
		String fireplace = jspfireplace.getValue().toString();
		String garage = jspgarage.getValue().toString();
		String kitchen = jspkitchen.getValue().toString();
		String description = tadescription.getText();

		if (rowid != "") {
			sql = "update  properties set title= '" + title + "', prid= " + prid + ", uid = " + uid + ", area = '"
					+ area + "', price = '" + price + "', country ='" + country + "', cid=" + cid + ",  street= '"
					+ street + "', postcode= '" + postcode + "', room ='" + room + "', bathroom= '" + bathroom
					+ "', balcony ='" + balcony + "', pool='" + pool + "', garage='" + garage + "', fireplace = '"
					+ fireplace + "', kitchen='" + kitchen + "', sid= " + sid + ", age='" + age + "', listing_date='"
					+ listing_date + "', description = '" + description + "', category ='" + category + "' where pid =' "
					+ rowid + "'";
		} else {
			sql = "insert into properties (title, prid, uid, area, price, country, cid, street, postcode, room, bathroom, balcony, pool,"
					+ "garage, fireplace, kitchen, sid, age, listing_date, description, category) VALUES " + "( '"
					+ title + "'," + prid + "," + uid + ",'" + area + "','" + price + "','" + country + "'," + cid
					+ ",'" + street + "','" + postcode + "','" + room + "','" + bathroom + "','" + balcony + "','"
					+ pool + "','" + garage + "','" + fireplace + "','" + kitchen + "'," + sid + ",'" + age + "','"
					+ listing_date + "','" + description + "','" + category + "')";
		}
		try {
			int flag = dh.Insupdel(sql);
			if (flag == 1) {
				hh.ztmessage("Success", "Message");
				if (rowid == "") {
					int myid = dd.table_maxid("SELECT MAX(pid) AS max_id FROM properties");
					String pid = hh.itos(myid);
					((Propertytable) pframe).insert_new_row(pid, title, types, area, price, name, statuss, listing_date,
							country, city, street, postcode);
				} else {
					((Propertytable) pframe).update_row(myrow, title, types, area, price, name, statuss, listing_date,
							country, city, street, postcode);
				}
				pframe.setVisible(true);
				dispose();
			} else {
				JOptionPane.showMessageDialog(null, "sql error !");
			}
		} catch (Exception e) {
			System.err.println("SQLException: " + e.getMessage());
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "sql insert hiba");
		}
	}
	private void cancelbutt() {
		dispose();
	}

	private void clearFields() {
		txtitle.setText("");
		txpid.setText("");
		txarea.setText("");
		txprice.setText("");		
		txstreet.setText("");
		txpostcode.setText("");
		txldate.setText("");
		// cmbusers.setSelectedIndex(0);
		cmbptypes.setSelectedIndex(0);
		cmbcities.setSelectedIndex(0);
		cmbcountries.setSelectedIndex(0);
		cmbstatus.setSelectedIndex(0);
		cmbcategories.setSelectedIndex(0);
		jsproom.setValue(0);
		jspbathroom.setValue(0);
		jspage.setValue(0);
		jspbalcony.setValue(0);
		jsppool.setValue(0);
		jspfireplace.setValue(0);
		jspgarage.setValue(0);
		jspkitchen.setValue(0);
		tadescription.setText("");
		rowid = "";
		myrow = 0;
	}

	private void update_task(String rowid) {
		int iid = hh.stoi(rowid);
		upp = dd.getRecord(iid);
		txtitle.setText(upp.getTitle());
		double price = upp.getPrice();
		txprice.setText(hh.d(price));
		double area = upp.getArea();
		txarea.setText(hh.d(area));
		txldate.setText(upp.getListing_date());		
		txstreet.setText(upp.getStreet());
		txpostcode.setText(upp.getPostcode());
		tadescription.setText(upp.getDescription());
		int sid = upp.getSid();
		hh.setSelectedValue(cmbstatus, sid);
		int uid = upp.getUid();
		hh.setSelectedValue(cmbusers, uid);
		int prid = upp.getPrid();
		hh.setSelectedValue(cmbptypes, prid);		
		String country = upp.getCountry();
		cmbcountries.setSelectedItem(country);
		
		int cid = upp.getCid();
		hh.setSelectedValue(cmbcities, cid);			
		
		String category = upp.getCategory();
		cmbcategories.setSelectedItem(category);
		jsproom.setValue(upp.getRoom());
		jspbathroom.setValue(upp.getBathroom());
		jspage.setValue(upp.getAge());
		jspbalcony.setValue(upp.getBalcony());
		jsppool.setValue(upp.getPool());
		jspfireplace.setValue(upp.getFireplace());
		jspgarage.setValue(upp.getGarage());
		jspkitchen.setValue(upp.getKitchen());
	}
	
	public void passtocmbc(int number) {
		dd.cmbusercombofill(cmbusers,"");
		hh.setSelectedValue(cmbusers, number);
		cmbusers.updateUI();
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
					new Properties();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	JLabel lbheader, lbtitle, lbptypes, lbseller, lbarea, lbprice, lbcountry, lbcity, lbstreet, lbpostcode, lbstatus,
			lbcategory, lbaream2, lbprice$;
	JTextField txtitle, txpid, txarea, txprice, txstreet, txpostcode, txldate;
	JPanel lPanel, rPanel, cPanel;
	JComboBox cmbusers, cmbptypes, cmbcountries, cmbstatus, cmbcategories, cmbcities;
	JButton btnnewuser, btnnewcity, btnsave, btncancel, btndelete;
	private JSpinner jsproom, jspbathroom, jspage, jspbalcony, jsppool, jspfireplace, jspgarage, jspkitchen;
	JLabel lbroom, lbbathroom, lbage, lbbalcony, lbpool, lbfireplace, lbgarage, lbldate, lbdescription, lbkitchen;
	JTextArea tadescription;
	JScrollPane jspn;
}
