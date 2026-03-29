package agsmenu;


import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JTabbedPane;
import javax.swing.ImageIcon;
import java.awt.Toolkit;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.SQLException;

import javax.swing.JRadioButtonMenuItem;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.TableColumn;

/**
 * @author Jennifer Grounds
 *
 */
public final class AGS_Interface extends JFrame {

	private static final long serialVersionUID = 1L;

//	private static Evacuee_DGS evac;
	private JFrame jFrame_AGS_Interface = null;  //  @jve:decl-index=0:visual-constraint="0,0"
	private JPanel jContentPane_AGS_Interface = null;
	private JTabbedPane jTabbedPane_AGS_Interface_Welcome = null;
	private JPanel jPanel_AGS_Welcome = null;
	private JButton jButton_Batch_View = null;
	private JButton jButton_Manual_View = null;
	private JButton jButton_Upload_Portmedia = null;
	private JTextField jTextField = null;
	private JTextArea jTextArea_Welcome_AGS = null;
	private JPanel jPanel_Batch_Report = null;
	private JTextArea jTextArea_Match_Report = null;
	/**
	 * 
	 */
	//public AGS_Interface() {
		//super();
		// TODO Auto-generated constructor stub
	//}

	/**
	 * This method initializes jFrame_AGS_Interface	
	 * 	
	 * @return javax.swing.JFrame	
	 */
	private JFrame getJFrame_AGS_Interface() {
		if (jFrame_AGS_Interface == null) {
			jFrame_AGS_Interface = new JFrame();
			jFrame_AGS_Interface.setSize(new java.awt.Dimension(732,272));
			jFrame_AGS_Interface.setTitle("Welcome to Concilio! Brought To You By Embeta, Inc.");
			jFrame_AGS_Interface.setIconImage(Toolkit.getDefaultToolkit().getImage("C:/Documents and Settings/Jennifer Grounds/My Documents/CMSC 375/Project/logo-2.jpg"));
			jFrame_AGS_Interface.setContentPane(getJContentPane_AGS_Interface());
		}
		return jFrame_AGS_Interface;
	}

	/**
	 * This method initializes jContentPane_AGS_Interface	
	 * 	
	 * @return javax.swing.JPanel	
	 */
	//private JPanel getJContentPane_AGS_Interface() {
		//if (jContentPane_AGS_Interface == null) {
			//jContentPane_AGS_Interface = new JPanel();
			//jContentPane_AGS_Interface.setLayout(null);
			//jContentPane_AGS_Interface.add(getJTabbedPane_AGS_Interface_Welcome(), null);
		//}
		//return jContentPane_AGS_Interface;
//	}

	/**
	 * This method initializes jTabbedPane_AGS_Interface_Welcome	
	 * 	
	 * @return javax.swing.JTabbedPane	
	 */
	private JTabbedPane getJTabbedPane_AGS_Interface_Welcome() {
		if (jTabbedPane_AGS_Interface_Welcome == null) {
			jTabbedPane_AGS_Interface_Welcome = new JTabbedPane();
			jTabbedPane_AGS_Interface_Welcome.setBounds(new java.awt.Rectangle(1,1,724,244));
			jTabbedPane_AGS_Interface_Welcome.setTabPlacement(javax.swing.JTabbedPane.LEFT);
			jTabbedPane_AGS_Interface_Welcome.addTab("Welcome to Concilio!", null, getJPanel_AGS_Welcome(), null);
			jTabbedPane_AGS_Interface_Welcome.addTab("Batch Report", null, getJPanel_Batch_Report(), null);
		}
		return jTabbedPane_AGS_Interface_Welcome;
	}

	/**
	 * This method initializes jPanel_AGS_Welcome	
	 * 	
	 * @return javax.swing.JPanel	
	 */
	private JPanel getJPanel_AGS_Welcome() {
		if (jPanel_AGS_Welcome == null) {
			jPanel_AGS_Welcome = new JPanel();
			jPanel_AGS_Welcome.setLayout(null);
			jPanel_AGS_Welcome.setBackground(new java.awt.Color(204,255,204));
			jPanel_AGS_Welcome.add(getJButton_Batch_View(), null);
			jPanel_AGS_Welcome.add(getJButton_Manual_View(), null);
			jPanel_AGS_Welcome.add(getJButton_Upload_Portmedia(), null);
			jPanel_AGS_Welcome.add(getJTextField(), null);
			jPanel_AGS_Welcome.add(getJTextArea_Welcome_AGS(), null);
		}
		return jPanel_AGS_Welcome;
	}

	/**
	 * This method initializes jButton_Batch_View	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton_Batch_View() {
		if (jButton_Batch_View == null) {
			jButton_Batch_View = new JButton();
			jButton_Batch_View.setBounds(new java.awt.Rectangle(176,36,203,42));
			jButton_Batch_View.setText("Run Match Report");
			jButton_Batch_View.addActionListener(new java.awt.event.ActionListener() {
				public void actionPerformed(java.awt.event.ActionEvent e) {
					try {
						String s = null;
						
						Process p = Runtime.getRuntime().exec("/System/Library/Frameworks/JavaVM.framework/Versions/1.5.0/Home/bin/java concilio/AGSGenMatchReportMain");
						
						BufferedReader stdInput = new BufferedReader(new 
								InputStreamReader(p.getInputStream()));
						
						BufferedReader stdError = new BufferedReader(new 
								InputStreamReader(p.getErrorStream()));
						
						while ((s = stdInput.readLine()) != null) {
							jTextArea_Match_Report.append(s+"\n");  // replace to put into append
						} 
						
						jTabbedPane_AGS_Interface_Welcome.setSelectedIndex(1);
					}
					catch (IOException e1) {
						System.out.println("exception happened - here's what I know: ");
						e1.printStackTrace();
						System.exit(-1);
					}
					
				}
			});
		}
		return jButton_Batch_View;
	}

	/**
	 * This method initializes jButton_Manual_View	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton_Manual_View() {
		if (jButton_Manual_View == null) {
			jButton_Manual_View = new JButton();
			jButton_Manual_View.setSize(new java.awt.Dimension(204,42));
			jButton_Manual_View.setText("View Manual Report");
			jButton_Manual_View.setEnabled(false);
			jButton_Manual_View.setLocation(new java.awt.Point(176,96));
		}
		
		return jButton_Manual_View;
	}

	/**
	 * This method initializes jButton_Upload_Portmedia	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton_Upload_Portmedia() {
		if (jButton_Upload_Portmedia == null) {
			jButton_Upload_Portmedia = new JButton();
			jButton_Upload_Portmedia.setLocation(new java.awt.Point(176,155));
			jButton_Upload_Portmedia.setText("Import Data From Disk");
			jButton_Upload_Portmedia.setSize(new java.awt.Dimension(205,42));
			jButton_Upload_Portmedia.addActionListener(new java.awt.event.ActionListener() {
				public void actionPerformed(java.awt.event.ActionEvent e) {
					try {
						String s = null;
						
						Process p = Runtime.getRuntime().exec("/System/Library/Frameworks/JavaVM.framework/Versions/1.5.0/Home/bin/java concilio2/AGSImportMain");
						
						BufferedReader stdInput = new BufferedReader(new 
								InputStreamReader(p.getInputStream()));
						
						BufferedReader stdError = new BufferedReader(new 
								InputStreamReader(p.getErrorStream()));
						
						while ((s = stdInput.readLine()) != null) {
							jTextArea_Match_Report.append(s + "\n");  // replace to put into append
						} 

					}
					catch (IOException e1) {
						System.out.println("exception happened - here's what I know: ");
						e1.printStackTrace();
						System.exit(-1);
					}
					
				}
			});
		}
		return jButton_Upload_Portmedia;
	}

	/**
	 * This method initializes jTextField	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField() {
		if (jTextField == null) {
			jTextField = new JTextField();
			jTextField.setBounds(new java.awt.Rectangle(2,-1,2,3));
		}
		return jTextField;
	}

	/**
	 * This method initializes jTextArea_Welcome_AGS	
	 * 	
	 * @return javax.swing.JTextArea	
	 */
	private JTextArea getJTextArea_Welcome_AGS() {
		if (jTextArea_Welcome_AGS == null) {
			jTextArea_Welcome_AGS = new JTextArea();
			jTextArea_Welcome_AGS.setBounds(new java.awt.Rectangle(2,3,117,87));
			jTextArea_Welcome_AGS.setLineWrap(true);
			jTextArea_Welcome_AGS.setText("Welcome to Concilio!  Please Select One of These Options -------------------->");
			jTextArea_Welcome_AGS.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 14));
			jTextArea_Welcome_AGS.setBackground(new java.awt.Color(204,255,204));
			jTextArea_Welcome_AGS.setWrapStyleWord(true);
		}
		return jTextArea_Welcome_AGS;
	}

	/**
	 * This method initializes jPanel_Batch_Report	
	 * 	
	 * @return javax.swing.JPanel	
	 */
	private JPanel getJPanel_Batch_Report() {
		if (jPanel_Batch_Report == null) {
			jPanel_Batch_Report = new JPanel();
			jPanel_Batch_Report.setLayout(null);
			jPanel_Batch_Report.setBackground(new java.awt.Color(204,255,204));
			jPanel_Batch_Report.add(getJTextArea_Match_Report(), null);
		}
		return jPanel_Batch_Report;
	}

	/**
	 * This method initializes jTextArea_Match_Report	
	 * 	
	 * @return javax.swing.JTextArea	
	 */
	private JTextArea getJTextArea_Match_Report() {
		if (jTextArea_Match_Report == null) {
			jTextArea_Match_Report = new JTextArea();
			jTextArea_Match_Report.setBounds(new java.awt.Rectangle(6,6,568,228));
			jTextArea_Match_Report.setLineWrap(true);
			jTextArea_Match_Report.setWrapStyleWord(true);
			//String header = (" %10s  %10s %-25s %6s\n  Shelter ID   Evacuee ID    Last   First Name   Score");
			//jTextArea_Match_Report.append(header);
			
		}
		return jTextArea_Match_Report;
	}
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("org.postgresql.Driver");
		
//		evac = new Evacuee_DGS();
		
		java.awt.EventQueue.invokeLater(new Runnable() {
			public void run() {
				new AGS_Interface().setVisible(true);
			}
		});
	}

	/**
	 * This is the default constructor
	 */
	public AGS_Interface() {
		super();
		initialize();
	}

	/**
	 * This method initializes this
	 * 
	 * @return void
	 */
	private void initialize() {
		this.setSize(709, 250);
		this.setContentPane(getJContentPane_AGS_Interface());
		this.setTitle("DGS Data Entry System");
	}

	

	/**
	 * This method initializes jContentPane
	 * 
	 * @return javax.swing.JPanel
	 */
	//private JPanel getJContentPane() {
		//if (jContentPane == null) {
		//	jContentPane = new JPanel();
			//jContentPane.setLayout(null);
			//jContentPane.add(getJTabbedPane_DGS_Intf(), null);
	//	}
		//return jContentPane;
	//}

//}  //  @jve:decl-index=0:visual-constraint="10,10"
	private JPanel getJContentPane_AGS_Interface() {
		if (jContentPane_AGS_Interface == null) {
			jContentPane_AGS_Interface = new JPanel();
			jContentPane_AGS_Interface.setLayout(null);
			jContentPane_AGS_Interface.add(getJTabbedPane_AGS_Interface_Welcome(), null);
		}
		return jContentPane_AGS_Interface;
	}

	

}
