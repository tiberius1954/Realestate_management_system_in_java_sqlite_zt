import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import javax.swing.JPanel;
import Classes.Grlib;

public class Mainframe extends JFrame {
	static double zoom = 0.0;
	BufferedImage img;
	private MyPanel panel;
	private JPanel gpanel;
	JButton btnview, btnuser, btntable, btnproptype, btnaction, btncities, btnexit;
	Container con = getContentPane();
	Grlib gr = new Grlib();

	public static void main(String[] args) throws InterruptedException {
		Mainframe frame = new Mainframe();
		while (zoom < 1.0) {
			zoom += 0.01;
			frame.getPanel().repaint();
			try {
				Thread.sleep(12);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	public Mainframe() {
	   setSize(1200, 680);	
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setUndecorated(true);
		try {
			img = ImageIO.read(getClass().getResource("images/key.png"));
		} catch (IOException ex) {
			ex.printStackTrace();
		}
		panel = new MyPanel();
		panel.setLayout(null);
		add(panel);

		btnview = gr.sbcs("Property view");
		btnview.setBackground(Color.yellow);
		btnview.setBounds(80, 170, 200, 40);
		btnview.addActionListener(e -> view_call());

		btnuser = gr.sbcs("Users");
		btnuser.setBackground(Color.yellow);
		btnuser.setBounds(80, 230, 200, 40);
		btnuser.addActionListener(e -> user_call());

		btntable = gr.sbcs("Property table");
		btntable.setBackground(Color.yellow);
		btntable.setBounds(80, 290, 200, 40);
		btntable.addActionListener(e -> proptable_call());

		btnproptype = gr.sbcs("Property types");
		btnproptype.setBackground(Color.yellow);
		btnproptype.setBounds(80, 350, 200, 40);
		btnproptype.addActionListener(e -> proptype_call());

		btnaction = gr.sbcs("Transactions");
		btnaction.setBackground(Color.yellow);
		btnaction.setBounds(80, 410, 200, 40);
		btnaction.addActionListener(e -> transaction_call());

		btncities = gr.sbcs("Cities");
		btncities.setBackground(Color.yellow);
		btncities.setBounds(80, 470, 200, 40);
		btncities.addActionListener(e -> cities_call());

		btnexit = gr.sbcs("Exit");
		btnexit.setBackground(Color.yellow);
		btnexit.setBounds(80, 530, 200, 40);
		btnexit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int x, y, d;
				x = 800;
				y = 500;
				d = 10;
				while (x > 0 && y > 0) {
					setSize(x, y);
					x = x - 2 * d;
					y = y - d;
					setVisible(true);
					try {
						Thread.sleep(10);
					} catch (Exception e1) {
						System.out.println("Error:" + e1);
					}
				}
				dispose();
			}
		});	
		this.setVisible(true);
		Timer timer = new Timer();
		timer.schedule(new TimerTask() {
			public void run() {
				panel.add(btnview);
				panel.add(btnuser);
				panel.add(btntable);
				panel.add(btnproptype);
				panel.add(btnaction);
				panel.add(btncities);
				panel.add(btnexit);
			}
		}, 1200);

	}

	public MyPanel getPanel() {
		return panel;
	}

	public class MyPanel extends JPanel {
		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			Graphics2D g2d = (Graphics2D) g.create();
			double width = getWidth();
			double height = getHeight();
			double zoomWidth = width * zoom;
			double zoomHeight = height * zoom;
			double anchorx = (width - zoomWidth) / 2;
			double anchory = (height - zoomHeight) / 2;
			AffineTransform at = new AffineTransform();
			at.translate(anchorx, anchory);
			at.scale(zoom, zoom);
			at.translate(0, 0);
			g2d.setTransform(at);
			g2d.drawImage(img, 0, 0, this);
			g2d.dispose();
		}
	}

	private void ifdirectory() {
		String basePath = new File("").getAbsolutePath();
		String dirName = basePath + "\\photoes\\";
		File theDir = new File(dirName);
		if (!theDir.exists())
			theDir.mkdirs();
	}

	private void user_call() {
		Users us = new Users();
		us.setVisible(true);
	}

	private void view_call() {
		Inputscreen ip = new Inputscreen();
		ip.setVisible(true);
	}

	private void proptable_call() {
		Propertytable pt = new Propertytable();
		pt.setVisible(true);
	}

	private void proptype_call() {
		Proptypes py = new Proptypes();
		py.setVisible(true);
	}

	private void transaction_call() {
		Transaction tr = new Transaction();
		tr.setVisible(true);
	}

	private void cities_call() {
		Propcities ct = new Propcities();
		ct.setVisible(true);
	}
}