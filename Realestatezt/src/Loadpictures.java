import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.ColorUIResource;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import Classes.Grahelper;
import Classes.Grlib;
import Classes.Hhelper;
import Databaseop.DatabaseHelper;
import Databaseop.Databaseop;

public class Loadpictures extends JFrame {
	ResultSet rs;
	Connection con = null;
	Grlib gr = new Grlib();
	DatabaseHelper dh = new DatabaseHelper();
	Databaseop dd = new Databaseop();
	Hhelper hh = new Hhelper();
	Grahelper gh = new Grahelper();
	File lastDirectory = new File(System.getProperty("user.home"));
	String Abspath = "";
	String basePath = new File("").getAbsolutePath();
	File SOURCEFILE = null;
	String newdir = "";
	JFrame pframe;

	Loadpictures() {
		init();
		hh.iconhere(this);
		setLocationRelativeTo(null);	
	}
	Loadpictures(String mypid, JFrame parent) {
		pframe = parent;
		init();
		hh.iconhere(this);	
		newdir = "dir"+ mypid;
		setLocationRelativeTo(null);
	}

	private void init() {
		UIManager.put("ComboBox.selectionBackground", hh.piros);
		UIManager.put("ComboBox.selectionForeground", hh.feher);
		UIManager.put("ComboBox.background", new ColorUIResource(hh.homok));
		UIManager.put("ComboBox.foreground", Color.BLACK);
		UIManager.put("ComboBox.border", new LineBorder(Color.green, 1));
		UIManager.put("ComboBox.disabledForeground", Color.magenta);
		setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent windowEvent) {
				dispose();
			}
		});
		setTitle("Load up images");
		setSize(1020, 690);
		setLayout(null);
		setLocationRelativeTo(null);
		getContentPane().setBackground(hh.cian);
		mPanel = new JPanel(null);
		mPanel.setBounds(0, 1, 1000, 650);
		mPanel.setBackground(hh.cian);
		add(mPanel);
		lbheader = hh.fflabel("L O A D  UP  I M A G E S");
		lbheader.setForeground(Color.yellow);
		lbheader.setFont(new Font("tahoma", Font.BOLD, 24));
		lbheader.setBounds(30, 20, 310, 40);
		mPanel.add(lbheader);

		lPanel = new JPanel(null);
		lPanel.setBounds(10, 80, 980, 560);
		lPanel.setBackground(hh.cian);
		lPanel.setBorder(hh.ztroundborder(Color.yellow));
		mPanel.add(lPanel);

		btnchoose = gr.sbcs("Choose photoes");
		btnchoose.setBackground(Color.green);
		btnchoose.setToolTipText("Choose files from any directory");
		btnchoose.setBounds(30, 28, 165, 35);
		lPanel.add(btnchoose);
		btnchoose.addActionListener(e -> photochoose());

		btninsert = gr.sbcs("Insert");
		btninsert.setBounds(200, 28, 165, 35);
		btninsert.setBackground(hh.piros);
		btninsert.setToolTipText("Pictures load up");
		lPanel.add(btninsert);
				btninsert.addActionListener(e -> {photoconvert();
				});
		
		ptable = hh.ztable();
		ptable.setRowHeight(105);
		ptable.setTableHeader(new JTableHeader(ptable.getColumnModel()) {
			@Override
			public Dimension getPreferredSize() {
				Dimension d = super.getPreferredSize();
				d.height = 25;
				return d;
			}
		});
		
		String[] columnNames = { "Filename", "Path", "Mark", "Image" };
		Object[][] data = { { null, null, null, null }, { null, null, null, null }, { null, null, null, null },
				{ null, null, null, null } };
		model = new DefaultTableModel(data, columnNames) {
			@Override
			public Class getColumnClass(int column) {
				switch (column) {
				case 0:
					return String.class;
				case 1:
					return String.class;
				case 2:
					return Boolean.class;
				case 3:
					return Icon.class;
				default:
					return String.class;
				}
			}
		};

		ptable.setModel(model);
		ptable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent event) {
					}			
		});

		hh.madeheader(ptable);
		ptable.addComponentListener(new ComponentAdapter() {
			public void componentResized(ComponentEvent e) {
				ptable.scrollRectToVisible(ptable.getCellRect(ptable.getRowCount() - 1, 0, true));
			}
		});

		jScrollPane = new JScrollPane(ptable, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
				JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		hh.setJTableColumnsWidth(ptable, 950, 40, 40, 7, 13);
		jScrollPane.setViewportView(ptable);
		jScrollPane.setBounds(20, 90, 950, 450);
		jScrollPane.getViewport().setBackground(hh.skek);
		jScrollPane.setBorder(hh.lineo);
		lPanel.add(jScrollPane);

		setVisible(true);
	}
	private void photochoose() {
		Boolean mark = Boolean.FALSE;
		JFileChooser fc = new JFileChooser();
		fc.setDialogTitle("Select an Image");
		fc.setCurrentDirectory(lastDirectory);
		FileNameExtensionFilter filter = new FileNameExtensionFilter("Image Files", "jpg", "png");
		fc.setFileFilter(filter);
		fc.setMultiSelectionEnabled(true);
		int retVal = fc.showOpenDialog(this);
		try {
			if (retVal == JFileChooser.APPROVE_OPTION) {
				File[] selectedfiles = fc.getSelectedFiles();
				SOURCEFILE = selectedfiles[0];
				model.setRowCount(0);
				JDialog dialog = hh.makedialog(this);
				SwingWorker<String, Void> worker = new SwingWorker<String, Void>() {
					@Override
					protected String doInBackground() throws Exception {
					//	System.out.println("working");
						for (int i = 0; i < selectedfiles.length; i++) {
							File file = selectedfiles[i];
							String filename = file.getName();
							String path = file.getAbsolutePath();
							if (i == 0) {
								File lastDirectory = file.getParentFile();
							}
							BufferedImage image = ImageIO.read(file);
							BufferedImage img = gh.createThumbnail(image, 100, 100);
						    image.flush();
						    image=null;
							Icon icon = new ImageIcon(img);						
							model.addRow(new Object[] { filename, path, mark, icon });							
						}
						return null;
					}
					@Override
					protected void done() {
						dialog.dispose();
			//			System.out.println("end");
					}
				};
				worker.execute();
				dialog.setVisible(true);
				try {
					worker.get();
				} catch (Exception e1) {
					e1.printStackTrace();
				}
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}	
	
	private void photoconvert() {		
		int rowCount = model.getRowCount();	
		ifdirectory(newdir);
			JDialog dialog = hh.makedialog(this);		    
		    SwingWorker<String, Void> worker = new SwingWorker<String, Void>() {
		        @Override
		        protected String doInBackground() throws Exception {
		            System.out.println("working");
		        	for (int row = 0; row < rowCount; row++) {		        	
		        		Boolean bb = ((Boolean) model.getValueAt(row, 2));	
		    			if (model.getValueAt(row, 0) != null && bb==true ) {
		    				String filename = model.getValueAt(row, 0).toString();
		    				String path = model.getValueAt(row, 1).toString();
		    		  	convertfile(filename, path);	
		    		//	insertfile(filename, path);
		    				}			    		
		    			}		    
		           return null;
		        }
		        @Override
		        protected void done() {
		            dialog.dispose();
		            hh.ztmessage("Success", "Message");
		            System.out.println("End");
		        }
		    };
		    worker.execute();
		    dialog.setVisible(true);
		    try {
		        worker.get();
		    } catch (Exception e1) {
		        e1.printStackTrace();
		    }	
			model.setRowCount(0);
	}
	private  void convertfile(String inputFile, String path) {	
		BufferedImage bImage=null;
		BufferedImage img=null;
		ImageIcon icon=null;
		try {			
			bImage = ImageIO.read(new File(path));	
			String outfile = inputFile.substring(0,inputFile.lastIndexOf("."));		
			String outputFile = basePath + "/photoes/"+  newdir +"/" +outfile+".png" ;	
			ImageIO.write(bImage, "png", new File(outputFile));
			bImage.flush();		
		} catch (IOException e) {		
			e.printStackTrace();
		}	
		return;
	}	
	private  void insertfile(String inputFile, String inputpath) {
		try {	
			String outfile = inputFile.substring(0,inputFile.lastIndexOf("."));		
			String outputpath = basePath + "/photoes/"+  newdir +"/" +outfile+".png" ;	
			gh.fresizeImage(inputpath, outputpath, 500, 300);			
		} catch (IOException e) {		
			e.printStackTrace();
		}	
		return;	
		
	}	
	
	private void ifdirectory(String newdir) {
		String basePath = new File("").getAbsolutePath();
		String dirName = basePath + "\\photoes\\"+ newdir+ "\\";
		File theDir = new File(dirName);
		if (!theDir.exists())
			theDir.mkdirs();	
	}
	
	public static void main(String args[]) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Loadpictures frame = new Loadpictures();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	JLabel lbheader;
	JPanel mPanel, lPanel;
	JButton btnchoose, btninsert;
	JTable ptable;
	JScrollPane jScrollPane;
	DefaultTableModel model;
}
