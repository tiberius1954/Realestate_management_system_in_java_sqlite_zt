import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import javax.swing.plaf.ColorUIResource;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import Classes.Grahelper;
import Classes.Grlib;
import Classes.Hhelper;
import Classes.Uproperties;
import Classes.User;
import Databaseop.DatabaseHelper;
import Databaseop.Databaseop;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Propertiesview extends JFrame {
	ResultSet rs;
	Connection con = null;
	Grlib gr = new Grlib();
	Grahelper gh = new Grahelper();
	DatabaseHelper dh = new DatabaseHelper();
	Databaseop dd = new Databaseop();
	Hhelper hh = new Hhelper();
	String rowid = "";
	int myrow = 0;
	private String sfrom = "";
	private JFrame pframe;
	Uproperties upp;
	JFrame myframe = this;
	String basePath = new File("").getAbsolutePath();
	private ArrayList<String> pictures = new ArrayList<>();
	private ArrayList<String> fpictures = new ArrayList<>();	
	String nl = System.lineSeparator();
	User uur;
	int Index = 0;
	String mypid="";
	String actpath = "";
	String pridname="";

	Propertiesview() {
		init();
		hh.iconhere(this);
		ptable_update("select * from properties ");
	}
	Propertiesview(String mysql, int nwhich, String name) {
		init();
		hh.iconhere(this);
		pridname = name;
		if ( nwhich==1) {
	     	lbheader.setText(pridname + " for  sale");			
		} else {
			lbheader.setText(pridname + " for rent");
		}
		ptable_update(mysql);
	}

	private void init() {
		UIManager.put("ComboBox.selectionBackground", hh.lpiros);
		UIManager.put("ComboBox.selectionForeground", hh.feher);
		UIManager.put("ComboBox.background", new ColorUIResource(hh.homok));
		UIManager.put("ComboBox.foreground", Color.BLACK);
		UIManager.put("ComboBox.border", new LineBorder(Color.green, 1));
		UIManager.put("ToolTip.background", Color.ORANGE);
		UIManager.put("ToolTip.foreground", Color.BLACK);
		UIManager.put("ToolTip.font", new Font("Arial", Font.BOLD, 14));
		
		setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent windowEvent) {
				if (hh.whichpanel(cardPanel) == "table") {
					dispose();
				} else if (hh.whichpanel(cardPanel) == "picture") {
					cards.show(cardPanel, "table");
				} else {
					dispose();
				}
			}
		});

		setTitle("Properties view");
		getContentPane().setBackground(hh.cian);
		setSize(1060, 720);
		cards = new CardLayout();
		cardPanel = new JPanel();
		cardPanel.setBorder(hh.line);
		cardPanel.setLayout(cards);
		cardPanel.setBounds(10, 10, 1050, 630);
		tPanel = maketpanel();
		tPanel.setName("table");
		ePanel = makeepanel();
		ePanel.setName("picture");
		cardPanel.add(tPanel, "table");
		cardPanel.add(ePanel, "picture");
		add(cardPanel);
		cards.show(cardPanel, "table");
	//	cards.show(cardPanel, "picture");
		setVisible(true);
	}

	private JPanel maketpanel() {
		JPanel ttpanel = new JPanel(null);	
		ttpanel.setBorder(hh.ztroundborder(Color.yellow));
		ttpanel.setBackground(hh.cian);
		lbheader = new JLabel();
		lbheader.setForeground(Color.yellow);
		lbheader.setFont(new Font("tahoma", Font.BOLD, 24));
		lbheader.setBounds(30, 5, 250, 30);
		ttpanel.add(lbheader);
		
		btnnewsearch = gr.sbcs("New search");
		btnnewsearch.setBounds(870, 8, 130, 30);
		btnnewsearch.setBackground(Color.green);
		ttpanel.add(btnnewsearch);
		btnnewsearch.addActionListener(e -> newsearch());

		ptable = hh.ztable();
		DefaultTableCellRenderer frenderer = (DefaultTableCellRenderer) ptable.getDefaultRenderer(Object.class);
		frenderer.setHorizontalAlignment(SwingConstants.LEFT);
		ptable.setTableHeader(new JTableHeader(ptable.getColumnModel()) {
			@Override
			public Dimension getPreferredSize() {
				Dimension d = super.getPreferredSize();
				d.height = 25;
				return d;
			}
		});
		hh.madeheader(ptable);
		
		ptable.addMouseListener(new java.awt.event.MouseAdapter() {
		    @Override
		    public void mouseClicked(java.awt.event.MouseEvent evt) {
		        int row = ptable.rowAtPoint(evt.getPoint());
		        int col = ptable.columnAtPoint(evt.getPoint());
		        if (row >= 0 && col == 1) {		    	
		        	mypid = ptable.getValueAt(row, 0).toString();
		        	cards.show(cardPanel, "picture");
		        	startshow(); 	
		        }
		    }
		});
	

		String[] columns = { "Pid", "Picture", "Description" };
		model = new DefaultTableModel(columns, 0) {
			@Override
			public Class getColumnClass(int column) {
				return (column == 1) ? Icon.class : Object.class;
			}
		};
	
            JTableHeader header = ptable.getTableHeader();
            header.setToolTipText(" Click mouse for more pictures !");    
          
		ptable.setModel(model);
		ptable.setRowHeight(300);
		ptable.getColumnModel().getColumn(2).setCellRenderer(new CustomCellRenderer());			

		fjPane = new JScrollPane(ptable, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		fjPane.getVerticalScrollBar().setPreferredSize(new Dimension(10, 0));		
		hh.setJTableColumnsWidth(ptable, 1000, 0, 500, 500);
		fjPane.setViewportView(ptable);
		fjPane.setBounds(10, 40, 1020, 630);	
		ttpanel.add(fjPane);
		return ttpanel;
	}

	private JPanel makeepanel() {
		JPanel eepanel = new JPanel(null);	
		eepanel.setBorder(hh.ztroundborder(Color.yellow));
		eepanel.setBackground(hh.cian);
		picPanel = new JPanel();
		picPanel.setBounds(200, 70, 650, 450);
		picPanel.setBackground(hh.cian);
		picPanel.setBorder(hh.ztroundborder(Color.yellow));
		picPanel.setLayout(new BorderLayout());
		lbimage = new JLabel();
		lbimage.setPreferredSize(new Dimension(600, 400));
	//	lbimage.setBorder(hh.linesz);
		lbimage.setHorizontalAlignment(JLabel.CENTER);
		lbimage.setVerticalAlignment(JLabel.CENTER);
		picPanel.add(lbimage, BorderLayout.CENTER);
		
		btnprev = gr.sbcs("Previous");
		btnprev.setBounds(400, 560, 120, 35);
		btnprev.setBackground(Color.green);
		eepanel.add(btnprev);
		btnprev.addActionListener(e -> previous());

		btnnext = gr.sbcs("Next");
		btnnext.setBounds(530, 560, 120, 35);
		btnnext.setBackground(Color.green);
		eepanel.add(btnnext);
    	btnnext.addActionListener(e -> next());
	    eepanel.add(picPanel);		
		return eepanel;
	}

	private void ptable_update(String insql) {	
		try {
			rs = dh.GetData(insql);
			while (rs.next()) {
			    String pid = rs.getString("pid");
				int uid = rs.getInt("uid");
				String title = rs.getString("title");
				String area = rs.getString("area");
				String price = rs.getString("price");	
				String pridname = rs.getString("pridname");	
				String city ="";
			     city = rs.getString("city");
				String street = rs.getString("street");
				String room = rs.getString("room");
				String bathroom = rs.getString("bathroom");
				String kitchen = rs.getString("kitchen");
				String balcony = rs.getString("balcony");
				String fireplace = rs.getString("fireplace");
				String garage = rs.getString("garage");
				String pool = rs.getString("pool");
				String age = rs.getString("age");
				uur = dd.getUser(uid);				
				String description = rs.getString("description");
				
				String summa = title + "  " + pridname + nl;
				summa = summa+	"Area: " + area + " m2 , price: " + price +" $" +nl;
				summa = summa + "City: " + city +" Street: " + street + nl;
				summa = summa + "Room: " + room + ",  bathroom: " + bathroom + ", kitchen: " + kitchen + ", balcony: "
						+ balcony + nl;
				summa = summa + "Fireplace: " + fireplace + ", garage: " + garage + ", pool: " + pool + ", age: " + age +" years"
						+ nl + nl;
				summa = summa + description +nl+nl;
				summa = summa +"Seller/Lessor:" + uur.getFname() +" " + uur.getLname() + " " + uur.getRole()+ nl;
			    summa = summa +	"Phone: "+ uur.getPhone() + "  email: " + uur.getEmail() +nl;				
				dir = basePath + "\\photoes\\dir" + pid;
				String filename = firstpic(dir);
				if (filename != "") {
					dir = dir + "\\" + filename;
					icon = null;
					image = null;
					image = ImageIO.read(new File(dir));
					image = image.getScaledInstance(500, 300, Image.SCALE_SMOOTH);
					BufferedImage img = gh.toBufferedImage(image);
					icon = new ImageIcon(img);
				} else {
					image = ImageIO.read(getClass().getResource("images/noimage.png"));
					icon = new ImageIcon(image);
				}
				Object[] row = new Object[3];
				row[0] = pid;
				row[1] = icon;
				row[2] = summa;
				model.addRow(row);
			}

		} catch (SQLException | IOException e) {
			e.printStackTrace();
		} finally {
			dh.CloseConnection();
		}
	}

	private String firstpic(String path) {
		String picname = "";
		if (!hh.zempty(path)) {
			hh.readimages(dir, fpictures);
			if (fpictures.size() != 0) {
				picname = fpictures.get(0);
			}
		}
		return picname;
	}
	

	class CustomCellRenderer extends DefaultTableCellRenderer {
		private JTextArea textArea;
		private JScrollPane scrollPane;

		public CustomCellRenderer() {
			textArea = new JTextArea();
			Border border = BorderFactory.createLineBorder(Color.BLACK);
			textArea.setBorder(
					BorderFactory.createCompoundBorder(border, BorderFactory.createEmptyBorder(10, 10, 10, 10)));
			textArea.setFont(hh.textf3);
			textArea.setLineWrap(true);
			textArea.setWrapStyleWord(true);
			textArea.setEditable(false);
			scrollPane = new JScrollPane(textArea);
		}

		@Override
		public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus,
				int row, int column) {
			if (null != value)
				textArea.setText(value.toString());
			return scrollPane;
		}		
	}
	private void next() {
		int n = pictures.size();
		if (!pictures.isEmpty()) {					
			if (Index >= n-1) {
				Index = 0;
			}else {
				Index += 1;
			}
			Showpict(pictures.get(Index));		
		}
	}

	private void previous() {
		int n = pictures.size();
		if (!pictures.isEmpty()) {		
			if (Index >0) {
				Index--;
			} else {
				Index = n - 1;
			}
			Showpict(pictures.get(Index));
		}
	}	
	
	private void startshow() {
		Index = 0;
		if (!hh.zempty(mypid)) {			
			String dir = basePath + "\\photoes\\dir" +mypid;			
			actpath = dir;
			hh.readimages(dir, pictures);
			if (pictures.size() == 0) {
				return;
			}
			Showpict(pictures.get(Index));
			Index++;
		}
	}
	void Showpict(String filename) {
		File pctFile = new File(actpath + "\\" + filename);
		BufferedImage img;
		try {
			img = ImageIO.read(pctFile);
			int width = img.getWidth();
			int height = img.getHeight();
			if (width < 601 && height < 401) {
				hh.showImage(img, lbimage);
			} else {
				BufferedImage newimg = gh.resizeImage(img, 600, 400);
				hh.showImage(newimg, lbimage);
			}
		} catch (IOException e) {
			System.out.println("Picture do not load !");
			e.printStackTrace();
		}		
	}	
	
	private void newsearch() {
		Inputscreen ip = new Inputscreen();
		ip.setVisible(true);
		dispose();
	}
	public String citynamefv(int cid) {
		String name= "";
		String sql = " select name from cities where cid =" +cid;
		try {
			rs = dh.GetData(sql);
			if (!rs.next()) {
				System.out.println("Error.");
			} else {
			   name  = rs.getString("name");
			}
			dh.CloseConnection();
		} catch (SQLException ex) {
			System.err.println("SQLException: " + ex.getMessage());
			ex.printStackTrace();
		}
		return name;
	}
	
	public static void main(String args[]) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					new Propertiesview();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	JPanel cardPanel, tPanel, ePanel, picPanel;
	CardLayout cards;
	JTable ptable;
	JScrollPane fjPane;
	ImageIcon icon;
	String dir;
	DefaultTableModel model;
	Image image;
	JLabel lbimage, lbheader;
	JButton btnprev, btnnext, btnnewsearch;
}
