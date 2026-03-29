/**
 * 
 */
package concilio;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JTabbedPane;
import javax.swing.ImageIcon;
import java.awt.Toolkit;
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
public class AGS_Interface {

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
	private JButton jButton_FName = null;
	private JButton jButton_LName = null;
	private JButton jButton_Age = null;
	private JButton jButton_Current_Shelter_ID = null;
	private JButton jButton_Percent_Match = null;
	private JTextField AGS_Batch_FName = null;
	private JTextField AGS_Batch_LName = null;
	private JTextField AGS_Batch_Age = null;
	private JTextField AGS_Batch_Shelter_ID = null;
	private JTextField AGS_Batch_Matchpercent = null;
	/**
	 * 
	 */
	public AGS_Interface() {
		super();
		// TODO Auto-generated constructor stub
	}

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
	private JPanel getJContentPane_AGS_Interface() {
		if (jContentPane_AGS_Interface == null) {
			jContentPane_AGS_Interface = new JPanel();
			jContentPane_AGS_Interface.setLayout(null);
			jContentPane_AGS_Interface.add(getJTabbedPane_AGS_Interface_Welcome(), null);
		}
		return jContentPane_AGS_Interface;
	}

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
			jButton_Batch_View.setText("View Batch Report");
			jButton_Batch_View.addActionListener(new java.awt.event.ActionListener() {
				public void actionPerformed(java.awt.event.ActionEvent e) {
					int index = jTabbedPane_AGS_Interface_Welcome.getSelectedIndex();
					jTabbedPane_AGS_Interface_Welcome.setSelectedIndex(1);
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
			jButton_Upload_Portmedia.setText("Upload from Portable Media");
			jButton_Upload_Portmedia.setSize(new java.awt.Dimension(205,42));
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
			jPanel_Batch_Report.add(getJButton_FName(), null);
			jPanel_Batch_Report.add(getJButton_LName(), null);
			jPanel_Batch_Report.add(getJButton_Age(), null);
			jPanel_Batch_Report.add(getJButton_Current_Shelter_ID(), null);
			jPanel_Batch_Report.add(getJButton_Percent_Match(), null);
			jPanel_Batch_Report.add(getAGS_Batch_FName(), null);
			jPanel_Batch_Report.add(getAGS_Batch_LName(), null);
			jPanel_Batch_Report.add(getAGS_Batch_Age(), null);
			jPanel_Batch_Report.add(getAGS_Batch_Shelter_ID(), null);
			jPanel_Batch_Report.add(getAGS_Batch_Matchpercent(), null);
		}
		return jPanel_Batch_Report;
	}

	/**
	 * This method initializes jButton_FName	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton_FName() {
		if (jButton_FName == null) {
			jButton_FName = new JButton();
			jButton_FName.setBounds(new java.awt.Rectangle(13,17,111,20));
			jButton_FName.setText("First Name");
		}
		return jButton_FName;
	}

	/**
	 * This method initializes jButton_LName	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton_LName() {
		if (jButton_LName == null) {
			jButton_LName = new JButton();
			jButton_LName.setBounds(new java.awt.Rectangle(14,46,110,21));
			jButton_LName.setText("Last Name");
		}
		return jButton_LName;
	}

	/**
	 * This method initializes jButton_Age	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton_Age() {
		if (jButton_Age == null) {
			jButton_Age = new JButton();
			jButton_Age.setBounds(new java.awt.Rectangle(16,77,68,23));
			jButton_Age.setText("Age");
		}
		return jButton_Age;
	}

	/**
	 * This method initializes jButton_Current_Shelter_ID	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton_Current_Shelter_ID() {
		if (jButton_Current_Shelter_ID == null) {
			jButton_Current_Shelter_ID = new JButton();
			jButton_Current_Shelter_ID.setBounds(new java.awt.Rectangle(211,77,126,26));
			jButton_Current_Shelter_ID.setText("Current Shelter");
		}
		return jButton_Current_Shelter_ID;
	}

	/**
	 * This method initializes jButton_Percent_Match	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton_Percent_Match() {
		if (jButton_Percent_Match == null) {
			jButton_Percent_Match = new JButton();
			jButton_Percent_Match.setBounds(new java.awt.Rectangle(16,122,103,26));
			jButton_Percent_Match.setText("% Match");
		}
		return jButton_Percent_Match;
	}

	/**
	 * This method initializes AGS_Batch_FName	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getAGS_Batch_FName() {
		if (AGS_Batch_FName == null) {
			AGS_Batch_FName = new JTextField();
			AGS_Batch_FName.setBounds(new java.awt.Rectangle(148,15,346,22));
		}
		return AGS_Batch_FName;
	}

	/**
	 * This method initializes AGS_Batch_LName	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getAGS_Batch_LName() {
		if (AGS_Batch_LName == null) {
			AGS_Batch_LName = new JTextField();
			AGS_Batch_LName.setBounds(new java.awt.Rectangle(148,46,347,21));
		}
		return AGS_Batch_LName;
	}

	/**
	 * This method initializes AGS_Batch_Age	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getAGS_Batch_Age() {
		if (AGS_Batch_Age == null) {
			AGS_Batch_Age = new JTextField();
			AGS_Batch_Age.setBounds(new java.awt.Rectangle(105,77,68,24));
		}
		return AGS_Batch_Age;
	}

	/**
	 * This method initializes AGS_Batch_Shelter_ID	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getAGS_Batch_Shelter_ID() {
		if (AGS_Batch_Shelter_ID == null) {
			AGS_Batch_Shelter_ID = new JTextField();
			AGS_Batch_Shelter_ID.setBounds(new java.awt.Rectangle(360,77,110,24));
		}
		return AGS_Batch_Shelter_ID;
	}

	/**
	 * This method initializes AGS_Batch_Matchpercent	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getAGS_Batch_Matchpercent() {
		if (AGS_Batch_Matchpercent == null) {
			AGS_Batch_Matchpercent = new JTextField();
			AGS_Batch_Matchpercent.setBounds(new java.awt.Rectangle(136,121,105,26));
		}
		return AGS_Batch_Matchpercent;
	}

	

}
