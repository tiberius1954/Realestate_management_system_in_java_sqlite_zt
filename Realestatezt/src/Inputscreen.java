import java.sql.Connection;
import java.sql.ResultSet;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.geom.RoundRectangle2D;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.plaf.ColorUIResource;

import Classes.Grahelper;
import Classes.Grlib;
import Classes.Hhelper;
import Databaseop.DatabaseHelper;
import Databaseop.Databaseop;
import Databaseop.Databaseop.Cities;
import Databaseop.Databaseop.Ptypes;

public class Inputscreen extends JFrame {
	ResultSet rs;
	Connection con = null;
	Grlib gr = new Grlib();
	DatabaseHelper dh = new DatabaseHelper();
	Databaseop dd = new Databaseop();
	Hhelper hh = new Hhelper();
	Grahelper gh = new Grahelper();
	Color sszin = new Color(255, 255, 51);
   int Index = 0;

	Inputscreen() {
		init();
		hh.iconhere(this);
		dd.cmbptypecombofill(cmbproptype1);
		dd.cmbptypecombofill(cmbproptype2);
		dd.cmbcitiescombofill(cmbcities1);
		dd.cmbcitiescombofill(cmbcities2);
	}

	private void init() {
		UIManager.put("ComboBox.selectionBackground", hh.piros);
		UIManager.put("ComboBox.selectionForeground", hh.feher);
		UIManager.put("ComboBox.background", new ColorUIResource(hh.homok));
		UIManager.put("ComboBox.foreground", Color.BLACK);
		UIManager.put("ComboBox.border", new LineBorder(Color.green, 1));
		UIManager.put("ComboBox.disabledForeground", Color.magenta);
		UIManager.put("TabbedPane.selected", hh.lpiros);

		Insets insets = UIManager.getInsets("TabbedPane.contentBorderInsets");
		insets.top = -1;
		insets.bottom = -1;
		insets.left = -1;
		insets.right = -1;
		UIManager.put("TabbedPane.contentBorderInsets", insets);
		
		JPanel mpanel = new JPanel(null);
		mpanel.setBounds(419,13,25, 25);
		exitbutton = gr.xbutton("X");
		exitbutton.setBounds(0, 0, 25, 25);
		mpanel.add(exitbutton);
		exitbutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {			
				 dispose();						
			}
		});

		add(mpanel);

		setTitle("Searching property");
		setSize(450, 402);
		setLayout(null);
		 setUndecorated(true);
		setLocationRelativeTo(null);
		getContentPane().setBackground(hh.cian);
		 tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBackground(Color.yellow);
		tabbedPane.setForeground(Color.black);
		tabbedPane.setBounds(10, 10, 430, 380);
		Font font = new Font("Arial", Font.CENTER_BASELINE, 20);
		tabbedPane.setFocusable(false);
		tabbedPane.setFont(font);
		tabbedPane.addTab("           Sale       ", createsale());
		tabbedPane.addTab("           Rent    ", createrent());
		add(tabbedPane);

		JLabel tablab1 = new JLabel("Sale", JLabel.CENTER);
		tablab1.setPreferredSize(new Dimension(180, 25));
		tablab1.setFont(font);
		tabbedPane.setTabComponentAt(0, tablab1);
		JLabel tablab2 = new JLabel("Rent", JLabel.CENTER);
		tablab2.setPreferredSize(new Dimension(180, 25));
		tablab2.setFont(font);
		tabbedPane.setTabComponentAt(1, tablab2);
		setVisible(true);

	}

	JPanel createsale() {
		JPanel salepanel = new JPanel(null);
		salepanel.setBounds(10, 70, 325, 330);
		salepanel.setBorder(hh.ztroundborder(Color.YELLOW));
		salepanel.setBackground(hh.cian);

		lbproptype1 = hh.clabel("Type");
		lbproptype1.setBounds(30, 20, 60, 25);
		salepanel.add(lbproptype1);

		cmbproptype1 = hh.cbcombo();
		cmbproptype1.setFont(hh.textf);
		cmbproptype1.setBounds(100, 20, 260, 27);
		salepanel.add(cmbproptype1);

		lbcity1 = hh.clabel("City");
		lbcity1.setBounds(30, 70, 60, 25);
		salepanel.add(lbcity1);
		
		cmbcities1 = hh.cbcombo();	
		cmbcities1.setFont(hh.textf);
		cmbcities1.setBounds(100, 70, 260, 27);
		salepanel.add(cmbcities1);
		
		lbprice1 = hh.clabel("Price");
		lbprice1.setBounds(30, 120, 60, 25);
		salepanel.add(lbprice1);
		
		lbmin = hh.clabel("Min");
		lbmin.setBounds(50, 95, 115, 27);
		lbmin.setFont(hh.textf1);
		salepanel.add(lbmin);		

		txminprice = hh.cTextField(200);
		txminprice.setBounds(100, 120, 115, 27);
		 txminprice.setHorizontalAlignment(JTextField.RIGHT);
		salepanel.add(txminprice);
		txminprice.addKeyListener(hh.Onlynum());
		
		lbm1 = hh.clabel(" - ");
		lbm1.setBounds(215, 120, 20, 25);
		salepanel.add(lbm1);
		
		lbmax = hh.clabel("Max");
		lbmax.setBounds(190, 95, 115, 27);
		lbmax.setFont(hh.textf1);
		salepanel.add(lbmax);		
		 
		txmaxprice = hh.cTextField(200);
		txmaxprice.setBounds(240, 120, 120, 27);
		 txmaxprice.setHorizontalAlignment(JTextField.RIGHT);
		salepanel.add(txmaxprice);
		txmaxprice.addKeyListener(hh.Onlynum());
		
		lbarea1 = hh.clabel("Area");
		lbarea1.setBounds(30, 170, 60, 25);
		salepanel.add(lbarea1);
		
		txminarea = hh.cTextField(200);
		txminarea.setBounds(100, 170, 115, 27);
		txminarea.setHorizontalAlignment(JTextField.RIGHT);

		salepanel.add(txminarea);
		txminarea.addKeyListener(hh.Onlynum());
		
		lbm2 = hh.clabel(" - ");
		lbm2.setBounds(215, 170, 20, 25);
		salepanel.add(lbm2);
		
		txmaxarea = hh.cTextField(200);
		txmaxarea.setBounds(240, 170, 120, 27);
		 txmaxarea.setHorizontalAlignment(JTextField.RIGHT);

		salepanel.add(txmaxarea);
		txmaxarea.addKeyListener(hh.Onlynum());
		
		lbcm1 = hh.clabel(" m2");
		lbcm1.setBounds(365, 170, 35, 25);
		salepanel.add(lbcm1);
		
		lbroomnum1 = hh.clabel(" Number of rooms");
		lbroomnum1.setBounds(120, 220, 145, 25);		
		salepanel.add(lbroomnum1);
		
		txroomnum1 = hh.cTextField(200);
		txroomnum1.setBounds(275, 220, 60, 27);
		 txroomnum1.setHorizontalAlignment(JTextField.RIGHT);
		salepanel.add(txroomnum1);
		txroomnum1.addKeyListener(hh.Onlynum());
		

		btnsearch1 = gr.sbcs("Search");
		btnsearch1.setBounds(180, 280, 90, 35);
		btnsearch1.setBackground(hh.lpiros);
		salepanel.add(btnsearch1);
		btnsearch1.addActionListener(e -> search1());
		return salepanel;
	}

	JPanel createrent() {
		JPanel rentpanel = new JPanel(null);
		rentpanel.setBounds(10, 70, 325, 330);
		rentpanel.setBackground(hh.cian);
		rentpanel.setBorder(hh.ztroundborder(Color.YELLOW));		

		lbproptype2 = hh.clabel("Type");
		lbproptype2.setBounds(30, 20, 60, 25);
		rentpanel.add(lbproptype2);

		cmbproptype2 = hh.cbcombo();
		cmbproptype2.setFont(hh.textf);
		cmbproptype2.setBounds(100, 20, 260, 27);
		rentpanel.add(cmbproptype2);
		
		lbcity2 = hh.clabel("City");
		lbcity2.setBounds(30, 70, 60, 25);
		rentpanel.add(lbcity2);
		
		cmbcities2 = hh.cbcombo();	
		cmbcities2.setFont(hh.textf);
		cmbcities2.setBounds(100, 70, 260, 27);
		rentpanel.add(cmbcities2);
		
		lbprice2 = hh.clabel("Price");
		lbprice2.setBounds(30, 120, 60, 25);
		rentpanel.add(lbprice2);

		txprice = hh.cTextField(20);
		txprice.setBounds(100, 120, 115, 27);
		txprice.setHorizontalAlignment(JTextField.RIGHT);
		rentpanel.add(txprice);
		txprice.addKeyListener(hh.Onlynum());
		
		lbrentperm = hh.clabel(" $ rent/month");
		lbrentperm.setBounds(215,120,125,25);
		rentpanel.add(lbrentperm);
		
		lbarea2 = hh.clabel("Area");
		lbarea2.setBounds(30, 170, 60, 25);
		rentpanel.add(lbarea2);
		
		txarea = hh.cTextField(200);
		txarea.setBounds(100, 170, 115, 27);
		txarea.setHorizontalAlignment(JTextField.RIGHT);
		rentpanel.add(txarea);
		txarea.addKeyListener(hh.Onlynum());
		
		lbcm2 = hh.clabel(" m2");
		lbcm2.setBounds(220, 170, 35, 25);
		rentpanel.add(lbcm2);
		
		lbroomnum2 = hh.clabel(" Number of rooms");
		lbroomnum2.setBounds(95, 220, 145, 25);
		rentpanel.add(lbroomnum2);
		
		txroomnum2 = hh.cTextField(200);
		txroomnum2.setBounds(255, 220, 60, 27);
		txroomnum2.setHorizontalAlignment(JTextField.RIGHT);
		rentpanel.add(txroomnum2);
		txroomnum2.addKeyListener(hh.Onlynum());
		
		btnsearch2 = gr.sbcs("Search");
		btnsearch2.setBounds(180, 280, 90, 35);
		btnsearch2.setBackground(hh.lpiros);
		rentpanel.add(btnsearch2);
       btnsearch2.addActionListener(e -> search2());
		return rentpanel;
	}
	
	private void search1() {
		int which =1;
	
		int prid = (int) ((Ptypes) cmbproptype1.getSelectedItem()).getPrid();
		String propname = cmbproptype1.getSelectedItem().toString();
		int cid = (int) ((Cities) cmbcities1.getSelectedItem()).getCid();
		String cityname = cmbcities1.getSelectedItem().toString();
		int minprice = validintfv(txminprice.getText());
		int maxprice = validintfv(txmaxprice.getText());
	    int minarea = validintfv(txminarea.getText());
		int maxarea = validintfv(txmaxarea.getText());	
		 int roomnum =validintfv(txroomnum1.getText());	
		 int sid = 1; //available
		 String category = "Sale";
		 String sql = Sqlmake();	
		 
		 	sql = sql	+ " where p.category='Sale' and p.sid =1 ";
				 if (prid >0) {
		 	      	    sql = sql + "and p.prid =" + prid +" ";		 	      			
				 }
				 if (cid>0) {				  
				       sql = sql +" and p.cid =" + cid +" ";
				 }
				 if (maxprice >= minprice  && maxprice != 0) {
					 sql= sql + " and p.price  BETWEEN " + minprice +" AND " +  maxprice;
				 }
				 if (maxarea >= minarea  && maxarea != 0) {
					 sql= sql + " and p.area  BETWEEN " + minarea +" AND " +  maxarea;
				 }
				 if(roomnum != 0) {
					 sql = sql + 	" and p.room = " + roomnum;
				 }
			    Propertiesview pw = new Propertiesview(sql, 1, propname);			
			    pw.setVisible(true);
			    dispose();				 
		}
	private void search2() {
		int which =2;	
		int prid = (int) ((Ptypes) cmbproptype2.getSelectedItem()).getPrid();
		String propname = cmbproptype2.getSelectedItem().toString();
		int cid = (int) ((Cities) cmbcities2.getSelectedItem()).getCid();
		String cityname = cmbcities2.getSelectedItem().toString();
		int price = validintfv(txprice.getText());	
	    int area = validintfv(txarea.getText());	
		 int roomnum =validintfv(txroomnum2.getText());	
		 int sid = 1; //available
		 String category = "Rent";	
		 String sql = Sqlmake();		
				 
		 sql = sql + " where p.category='Rent' and p.sid =1 ";
				 if (prid >0) {
		 	      	    sql = sql + "and p.prid =" + prid +"";		 	      			
				 }
				 if ( cid > 0) {				   
				       sql = sql +" and p.cid=" + cid +" " ;
				 }
				 if (price > 0 ) {
					 sql= sql + " and p.price <= " + price;
				 }
				 if (area >0 ) {
					 sql= sql + " and p.area  = " + area;
				 }
				 if(roomnum != 0) {
					 sql = sql + 	" and p.room = " + roomnum;
				 }
			    Propertiesview pw = new Propertiesview(sql, 2, propname);			
			    pw.setVisible(true);
			    dispose();				 
		}
	private int validintfv(String value) {
		int ret = 0;
		if (!hh.zempty(value)) {
			   ret = hh.stoi(value);
		}		
		return ret;		
	}
	private String Sqlmake() {
		 String sql= "select p.pid,p.title, t.name as pridname, p.area, p.price, "
				    + " s.name as status, p.listing_date, p.country, c.name as city , p.street, p.postcode, "
				    + "p.prid, p.cid, p.uid, p.sid, p.area, p.price, p.room, p.balcony, p.bathroom, p.fireplace,"
				    + "p.kitchen,p.garage, p.pool, p.age, p.description  "
				    + " from properties p "			
				   + "left join propertytype t on p.prid = t.prid  left join cities c on p.cid = c.cid "
				   + " left join users u on p.uid = u.uid left join status s on p.sid = s.sid ";	
				return sql;	
	}	

	public static void main(String args[]) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Inputscreen frame = new Inputscreen();					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	JPanel exitPanel, mpanel;
	JLabel lbproptype1, lbcity1, lbprice1, lbarea1;
	JLabel lbproptype2, lbcity2, lbprice2, lbarea2;
	JLabel lbmax, lbmin;
	JLabel lbm1,lbm2, lbroomnum1, lbroomnum2, lbcm1, lbcm2, lbrentperm;
	JTextField txminprice, txmaxprice, txminarea, txmaxarea;
	JTextField txprice, txarea, txroomnum1, txroomnum2;
	JButton btnsearch1, btnsearch2, exitbutton;
	JComboBox cmbproptype1, cmbproptype2,	cmbcities1, cmbcities2;
	JTabbedPane tabbedPane;

}
