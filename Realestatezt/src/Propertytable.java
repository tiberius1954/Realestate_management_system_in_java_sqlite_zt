import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.plaf.ColorUIResource;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import Classes.Grlib;
import Classes.Hhelper;
import Classes.Uproperties;
import Classes.User;
import Databaseop.DatabaseHelper;
import Databaseop.Databaseop;
import Databaseop.Databaseop.Ptypes;
import Databaseop.Databaseop.Status;
import Databaseop.Databaseop.Cities;;

public class Propertytable extends JFrame {
	ResultSet rs;
	Connection con = null;
	Grlib gr = new Grlib();
	DatabaseHelper dh = new DatabaseHelper();
	Databaseop dd = new Databaseop();
	Hhelper hh = new Hhelper();
	String rowid = "";
	int myrow = 0;
	Uproperties upp;

	Propertytable() {
		init();
		hh.iconhere(this);
		dd.cmbptypecombofill(cmbptypes);
		dd.cmbstatuscombofill(cmbstatus);
		dd.cmbusercombofill(cmbusers,"");
		dd.cmbcitiescombofill(cmbcities);
		dd.ttable_update(ttable, "");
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

		setTitle("Table of properties");
		getContentPane().setBackground(hh.cian);
		setSize(1200, 690);
		setLayout(null);
		setLocationRelativeTo(null);

		lbheader = new JLabel("TABLE OF  PROPERTIES");
		lbheader.setBounds(30, 15, 290, 40);
		lbheader.setForeground(Color.yellow);
		lbheader.setFont(new Font("tahoma", Font.BOLD, 24));
		add(lbheader);

		tPanel = new JPanel(null);
		tPanel.setBounds(10, 60, 1160, 580);
		tPanel.setBorder(hh.ztroundborder(Color.yellow));
		tPanel.setBackground(hh.cian);
		add(tPanel);

		lbstitle = hh.clabel("Title");
		lbstitle.setBounds(140, 10, 70, 25);
		tPanel.add(lbstitle);

		lbsearch = hh.clabel("Search:");
		lbsearch.setBounds(10, 35, 70, 25);
		tPanel.add(lbsearch);

		txsearch = hh.cTextField(25);
		txsearch.setBounds(90, 35, 200, 25);
		tPanel.add(txsearch);

		lbsusers = hh.clabel("User");
		lbsusers.setBounds(350, 10, 70, 25);
		tPanel.add(lbsusers);

		cmbusers = hh.cbcombo();
		cmbusers.setFocusable(true);
		cmbusers.setBounds(295, 35, 200, 29);
		cmbusers.setFont(new java.awt.Font("Tahoma", 1, 16));
		cmbusers.setBorder(BorderFactory.createMatteBorder(1, 1, 3, 3, Color.DARK_GRAY));
		cmbusers.setBackground(Color.ORANGE);
		tPanel.add(cmbusers);

		lbstypes = hh.clabel("Type");
		lbstypes.setBounds(510, 10, 80, 25);
		tPanel.add(lbstypes);

		cmbptypes = hh.cbcombo();
		cmbptypes.setFocusable(true);
		cmbptypes.setBounds(500, 35, 140, 29);
		cmbptypes.setFont(new java.awt.Font("Tahoma", 1, 16));
		cmbptypes.setBorder(BorderFactory.createMatteBorder(1, 1, 3, 3, Color.DARK_GRAY));
		cmbptypes.setBackground(Color.ORANGE);
		tPanel.add(cmbptypes);

		lbstatus = hh.clabel("Status");
		lbstatus.setBounds(645, 10, 70, 25);
		tPanel.add(lbstatus);

		cmbstatus = hh.cbcombo();
		cmbstatus.setFocusable(true);
		cmbstatus.setName("status");
		cmbstatus.setBounds(645, 35, 110, 29);
		cmbstatus.setFont(new java.awt.Font("Tahoma", 1, 16));
		cmbstatus.setBorder(BorderFactory.createMatteBorder(1, 1, 3, 3, Color.DARK_GRAY));
		cmbstatus.setBackground(Color.ORANGE);
		tPanel.add(cmbstatus);

		lbscities = hh.clabel("City");
		lbscities.setBounds(800, 10, 70, 25);
		tPanel.add(lbscities);

		cmbcities = hh.cbcombo();
		cmbcities.setFocusable(true);
		cmbcities.setName("cities");
		cmbcities.setBounds(760, 35, 190, 29);
		cmbcities.setFont(new java.awt.Font("Tahoma", 1, 16));
		cmbcities.setBorder(BorderFactory.createMatteBorder(1, 1, 3, 3, Color.DARK_GRAY));
		cmbcities.setBackground(Color.ORANGE);
		tPanel.add(cmbcities);

		btnfilter = gr.sbcs("Filter");
		btnfilter.setForeground(Color.black);
		btnfilter.setBackground(Color.ORANGE);
		btnfilter.setBounds(955, 33, 90, 32);	
		tPanel.add(btnfilter);
		btnfilter.addActionListener(e -> sqlgyart());

		btnclear = gr.sbcs("Clear");	
		btnclear.setBackground(Color.ORANGE);
		btnclear.setBounds(1048, 33, 90, 32);
		tPanel.add(btnclear);
		btnclear.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				txsearch.setText("");
				txsearch.requestFocus();
				cmbptypes.setSelectedIndex(0);
				cmbcities.setSelectedIndex(0);			
				cmbstatus.setSelectedIndex(0);
				cmbusers.setSelectedIndex(0);
				dd.ttable_update(ttable, "");
			}
		});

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

		ttable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent event) {
				String mypid = dd.myidfv(ttable);
				if (!hh.zempty(mypid)) {
					moredata(mypid);
				}
			}
		});

		hh.madeheader(ttable);
		tPane = new JScrollPane(ttable, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

		ttable.setModel(new javax.swing.table.DefaultTableModel(
				new Object[][] { { null, null, null, null, null, null, null, null, null, null, null, null }, },
				new String[] { "pid", "Title", "Type", "Area", "Price", "User", "Status", "Listing date", "Country",
						"City", "Street", "Postcode" }));

		TableColumnModel cm = ttable.getColumnModel();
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

		tPane.setViewportView(ttable);
		tPane.setBounds(10, 80, 1130, 250);
		tPanel.add(tPane);

		lbroom = hh.clabel("Room:");
		lbroom.setBounds(10, 360, 100, 30);
		tPanel.add(lbroom);

		txroom = hh.eTextField(2);
		txroom.setBounds(115, 360, 30, 25);
		tPanel.add(txroom);

		lbbathroom = hh.clabel("Bathroom:");
		lbbathroom.setBounds(10, 400, 100, 30);
		tPanel.add(lbbathroom);

		txbathroom = hh.eTextField(2);
		txbathroom.setBounds(115, 400, 30, 25);
		tPanel.add(txbathroom);

		lbbalcony = hh.clabel("Balcony:");
		lbbalcony.setBounds(10, 440, 100, 30);
		tPanel.add(lbbalcony);

		txbalcony = hh.eTextField(2);
		txbalcony.setBounds(115, 440, 30, 25);
		tPanel.add(txbalcony);

		lbpool = hh.clabel("Pool:");
		lbpool.setBounds(10, 470, 100, 30);
		tPanel.add(lbpool);

		txpool = hh.eTextField(2);
		txpool.setBounds(115, 480, 30, 25);
		tPanel.add(txpool);

		lbfireplace = hh.clabel("Fireplace:");
		lbfireplace.setBounds(150, 360, 100, 30);
		tPanel.add(lbfireplace);

		txfireplace = hh.eTextField(2);
		txfireplace.setBounds(260, 360, 30, 25);
		tPanel.add(txfireplace);

		lbgarage = hh.clabel("Garage:");
		lbgarage.setBounds(150, 400, 100, 30);
		tPanel.add(lbgarage);

		txgarage = hh.eTextField(2);
		txgarage.setBounds(260, 400, 30, 25);
		tPanel.add(txgarage);

		lbkitchen = hh.clabel("Kitchen:");
		lbkitchen.setBounds(150, 440, 100, 30);
		tPanel.add(lbkitchen);

		txkitchen = hh.eTextField(2);
		txkitchen.setBounds(260, 440, 30, 25);
		tPanel.add(txkitchen);

		lbage = hh.clabel("Age:");
		lbage.setBounds(150, 480, 100, 30);
		tPanel.add(lbage);

		txage = hh.eTextField(2);
		txage.setBounds(260, 480, 30, 25);
		tPanel.add(txage);

		lbcategory = hh.clabel("Category:");
		lbcategory.setBounds(105, 520, 100, 30);
		tPanel.add(lbcategory);

		txcategory = hh.eTextField(2);
		txcategory.setBounds(212, 520, 50, 25);
		tPanel.add(txcategory);
		txcategory.setText("Sale");

		lbdescription = hh.clabel("Description");
		lbdescription.setBounds(450, 330, 120, 25);
		tPanel.add(lbdescription);

		tadescription = hh.cTextarea();
		tadescription.setBackground(hh.tcolor);
		tadescription.setEditable(false);
		jspn = new JScrollPane(tadescription, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
				JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		jspn.setBounds(320, 360, 432, 200);
		jspn.setViewportView(tadescription);

		jspn.setBorder(hh.borderf);
		tPanel.add(jspn);

		btnnew = gr.sbcs("New");
		btnnew.setBounds(880, 365, 145, 35);
		btnnew.setBackground(hh.vpiros);
		tPanel.add(btnnew);
		btnnew.addActionListener(e -> data_new());

		btnupdate = gr.sbcs("Update");
		btnupdate.setBounds(880, 405, 145, 35);
		btnupdate.setBackground(hh.vvzold);
		tPanel.add(btnupdate);
		btnupdate.addActionListener(e -> data_update());

		btndelete = gr.sbcs("Delete");
		btndelete.setBounds(880, 445, 145, 35);
		btndelete.setBackground(hh.sarga);
		tPanel.add(btndelete);
		btndelete.addActionListener(e -> data_delete());

		btnphotoes = gr.sbcs("Load photoes ");
		btnphotoes.setBounds(880, 485, 145, 35);
		btnphotoes.setBackground(hh.magenta);
		tPanel.add(btnphotoes);
		btnphotoes.addActionListener(e -> load_photo());

		btnphotoview = gr.sbcs("View photoes");
		btnphotoview.setBounds(880, 525, 145, 35);
		btnphotoview.setBackground(hh.vvlilla);
		tPanel.add(btnphotoview);
		btnphotoview.addActionListener(e -> photo_view());

		setVisible(true);
	}

	private void data_new() {
		rowid = "";
		int myrow = 0;
		Properties pr = new Properties(this, rowid, myrow);
		pr.setVisible(true);
	}

	private void data_update() {
		int row = ttable.getSelectedRow();
		if (row >= 0) {
			myrow = row;
			rowid = ttable.getValueAt(row, 0).toString();
			Properties pr = new Properties(this, rowid, myrow);
			pr.setVisible(true);
		}
	}

	private void moredata(String rowid) {
		int iid = hh.stoi(rowid);
		upp = dd.getRecord(iid);
		txroom.setText(hh.itos(upp.getRoom()));
		txbathroom.setText(hh.itos(upp.getBathroom()));
		txbalcony.setText(hh.itos(upp.getBalcony()));
		txpool.setText(hh.itos(upp.getPool()));
		txfireplace.setText(hh.itos(upp.getFireplace()));
		txgarage.setText(hh.itos(upp.getGarage()));
		txage.setText(hh.itos(upp.getAge()));
		txkitchen.setText(hh.itos(upp.getKitchen()));
		txcategory.setText(upp.getCategory());
		tadescription.setText(upp.getDescription());
	}

	public void insert_new_row(String pid, String title, String types, String area, String price, String name,
			String statuss, String listing_date, String country, String city, String street, String postcode) {

		DefaultTableModel d1 = (DefaultTableModel) ttable.getModel();
		d1.insertRow(d1.getRowCount(), new Object[] { pid, title, types, area, price, name, statuss, listing_date,
				country, city, street, postcode });
		hh.gotolastrow(ttable);
		moredata(pid);
	}

	public void update_row(int myrow, String title, String types, String area, String price, String name,
			String statuss, String listing_date, String country, String city, String street, String postcode) {
		DefaultTableModel d1 = (DefaultTableModel) ttable.getModel();
		d1.setValueAt(title, myrow, 1);
		d1.setValueAt(types, myrow, 2);
		d1.setValueAt(area, myrow, 3);
		d1.setValueAt(price, myrow, 4);
		d1.setValueAt(name, myrow, 5);
		d1.setValueAt(statuss, myrow, 6);
		d1.setValueAt(listing_date, myrow, 7);
		d1.setValueAt(country, myrow, 8);
		d1.setValueAt(city, myrow, 9);
		d1.setValueAt(street, myrow, 10);
		d1.setValueAt(postcode, myrow, 11);
		String mypid = d1.getValueAt(myrow, 0).toString();
		moredata(mypid);
	}

	private void data_delete() {
		int sIndex = ttable.getSelectedRow();
		if (sIndex < 0) {
			return;
		}
		DefaultTableModel d1 = (DefaultTableModel) ttable.getModel();
		String pid = d1.getValueAt(sIndex, 0).toString();
		if (pid.equals("")) {
			return;
		}
		int a = JOptionPane.showConfirmDialog(null, "Do you really want to delete ?");
		if (a == JOptionPane.YES_OPTION) {
			dd.rtable_delete(ttable, pid);
			clearFields();
		}
		try {
			int row = ttable.getSelectedRow();
			if (row > -1) {
				pid = d1.getValueAt(row, 0).toString();
				moredata(pid);
			}
		} catch (Exception e) {
			System.out.println("sql error!!!");
		}
	}

	private void clearFields() {
		txroom.setText("");
		txbathroom.setText("");
		txbalcony.setText("");
		txpool.setText("");
		txfireplace.setText("");
		txgarage.setText("");
		txage.setText("");
		txkitchen.setText("");
		txcategory.setText("");
		tadescription.setText("");
		rowid = "";
		myrow = 0;	
	}

	private void load_photo() {
		String mypid = dd.myidfv(ttable);
		if (!hh.zempty(mypid)) {
			Loadpictures lo = new Loadpictures(mypid, this);
			lo.setVisible(true);
		}
	}

	private void photo_view() {
		String mypid = dd.myidfv(ttable);
		if (!hh.zempty(mypid)) {
			Picture4view lo = new Picture4view(mypid, this);
			lo.setVisible(true);
		}
	}

	private void sqlgyart() {
		String sql = "";
		String txt = txsearch.getText();
		int cid = (int) ((Cities) cmbcities.getSelectedItem()).getCid(); // user uid (id)
		int uid = (int) ((User) cmbusers.getSelectedItem()).getUid(); // cities cid (id)
		int prid = (int) ((Ptypes) cmbptypes.getSelectedItem()).getPrid(); // property type flat or else
		int sid = (int) ((Status) cmbstatus.getSelectedItem()).getSid(); // status available or else

		if (hh.zempty(txt) && prid == 0 && sid == 0 && cid == 0 && uid == 0) {
			dd.ttable_update(ttable, "");
			return;
		}

		if (!hh.zempty(txt)) {
			sql = sql = "Title ='" + txt + "'";
		}
		if (cid > 0) {
			if (sql.length() > 0) {
				sql = sql + " and p.cid = " + cid;
		} else {
			sql = "p.cid =" + cid;
		}}

		if (uid > 0) {
			if (sql.length() > 0) {
				sql = sql + " and p.uid = " + uid;
		} else {
			sql = "p.uid =" + uid;
		}}
		if (prid > 0) {
			if (sql.length() > 0) {
				sql = sql + " and p.prid = " + prid;
		} else {
			sql = "p.prid =" + prid;
		}}
		if (sid > 0) {
			if (sql.length() > 0) {
				sql = sql + " and p.sid = " + sid;
		} else {
			sql = "p.sid =" + sid;
		}}
		dd.ttable_update(ttable, sql);
	}

	public static void main(String args[]) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					new Propertytable();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	JLabel lbheader, lbsearch;
	JLabel lbroom, lbbathroom, lbbalcony, lbpool, lbfireplace, lbgarage, lbage, lbkitchen, lbdescription, lbtypes;
	JLabel lbstatus, lbcategory, lbstitle, lbsusers, lbstypes, lbscities;
	JTextField txroom, txbathroom, txbalcony, txpool, txfireplace, txgarage, txage, txkitchen, txcategory;
	JTextField txsearch;
	JButton btnfilter, btnclear, btndelete, btnnew, btnupdate, btnphotoes, btnphotoview;
	JComboBox cmbptypes, cmbstatus, cmbusers, cmbcities;
	JPanel tPanel;
	JScrollPane tPane;
	JTable ttable;
	JTextArea tadescription;
	JScrollPane jspn;
}
