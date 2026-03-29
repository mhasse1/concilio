/**
 * 
 */
package concilio;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * @author Jennifer Grounds
 *
 */
public final class DGS_Interface_Tabbed extends JFrame {

	private JPanel jContentPane = null;
	private JFrame jFrame_DGS_Interface = null;  //  @jve:decl-index=0:visual-constraint="0,0"
	private JPanel jContentPane_DGS_Interface = null;
	private JTabbedPane jTabbedPane_DGS_Interface = null;
	private JDesktopPane DGS_Welcome = null;
	private JTabbedPane DGS_User_Info_1 = null;
	private JDesktopPane DGS_User_Info2 = null;
	private JTextArea jTextArea = null;
	private JButton jButton = null;
	private JTextField jTextField = null;
	private JTextField jTextField1 = null;
	private JTextField jTextField2 = null;
	private JTextField jTextField3 = null;
	private JTextField jTextField4 = null;
	private JTextField jTextField5 = null;
	private JTextField jTextField6 = null;
	private JRadioButtonMenuItem jRadioButtonMenuItem = null;
	private JRadioButtonMenuItem jRadioButtonMenuItem1 = null;
	private JTextField jTextField7 = null;
	private JTextField jTextField8 = null;
	private JTextField jTextField9 = null;
	private JTextField jTextField10 = null;
	private JButton jButton1 = null;
	private JButton jButton2 = null;
	private JButton jButton3 = null;
	private JRadioButtonMenuItem jRadioButtonMenuItem2 = null;
	private JComboBox jComboBox = null;
	private JTextField jTextField11_Ethn = null;
	private JDesktopPane DGS_Info3 = null;
	private JTextField jTextField11 = null;
	private JTextField jTextField12 = null;
	private JTextField jTextField13 = null;
	private JTextField jTextField14 = null;
	private JTextField jTextField15 = null;
	private JTextField jTextField16 = null;
	private JTextField jTextField17 = null;
	private JTextField jTextField19 = null;
	private JTextField jTextField20 = null;
	private JComboBox jComboBox1_State = null;
	private JTextField jTextField18 = null;
	private JTextField jTextField21 = null;
	private JTextField jTextField22 = null;
	private JTextField jTextField23 = null;
	private JTextField jTextField24 = null;
	private JTextField jTextField25 = null;
	private JButton jButton4 = null;
	private JButton jButton5 = null;
	private JButton jButton6 = null;
	private JDesktopPane jDesktopPane_DGS_Finish = null;
	private JRadioButtonMenuItem jRadioButtonMenuItem4 = null;
	private JRadioButtonMenuItem jRadioButtonMenuItem5 = null;
	private JRadioButtonMenuItem jRadioButtonMenuItem6 = null;
	private JTextField jTextField26_DGS_Finish = null;
	private JButton jButton7 = null;
	private JButton jButton8 = null;
	private JButton jButton9 = null;
	
	String fname;
	String lname;
	String nname;
	
	char gender;
	String age;
	String birth;
	String ethnicity;
	boolean relocate;
	
	String saddress;
	String aptno;
	String city;
	String state;
	String zip;
	String hnumber;
	String wnumber;
	String onumber;
	
	
	
	
	/**
	 * This method initializes jFrame_DGS_Interface	
	 * 	
	 * @return javax.swing.JFrame	
	 */
	private JFrame getJFrame_DGS_Interface() {
		if (jFrame_DGS_Interface == null) {
			jFrame_DGS_Interface = new JFrame();
			jFrame_DGS_Interface.setSize(new java.awt.Dimension(800,500));
			jFrame_DGS_Interface.setPreferredSize(new java.awt.Dimension(9,28));
			jFrame_DGS_Interface.setContentPane(getJContentPane_DGS_Interface());
		}
		return jFrame_DGS_Interface;
	}

	/**
	 * This method initializes jContentPane_DGS_Interface	
	 * 	
	 * @return javax.swing.JPanel	
	 */
	//private JPanel getJContentPane_DGS_Interface() {
		//if (jContentPane_DGS_Interface == null) {
			//jContentPane_DGS_Interface = new JPanel();
		//	jContentPane_DGS_Interface.setLayout(null);
		//	jContentPane_DGS_Interface.add(getJTabbedPane_DGS_Interface(), null);
	//	}
	//	return jContentPane_DGS_Interface;
//	}

	/**
	 * This method initializes jTabbedPane_DGS_Interface	
	 * 	
	 * @return javax.swing.JTabbedPane	
	 */
	private JTabbedPane getJTabbedPane_DGS_Interface() {
		if (jTabbedPane_DGS_Interface == null) {
			jTabbedPane_DGS_Interface = new JTabbedPane();
			jTabbedPane_DGS_Interface.setBounds(new java.awt.Rectangle(0,0,776,406));
			jTabbedPane_DGS_Interface.setTabPlacement(javax.swing.JTabbedPane.LEFT);
			jTabbedPane_DGS_Interface.setBackground(new java.awt.Color(144,136,140));
			jTabbedPane_DGS_Interface.addTab("Welcome to Concilio", null, getDGS_Welcome(), null);
			jTabbedPane_DGS_Interface.addTab("About You (1)", null, getDGS_User_Info2(), null);
			jTabbedPane_DGS_Interface.addTab("About You (2)", null, getDGS_Info3(), null);
			jTabbedPane_DGS_Interface.addTab("Finish Up", null, getJDesktopPane_DGS_Finish(), null);
		}
		return jTabbedPane_DGS_Interface;
	}

	/**
	 * This method initializes DGS_Welcome	
	 * 	
	 * @return javax.swing.JDesktopPane	
	 */
	private JDesktopPane getDGS_Welcome() {
		if (DGS_Welcome == null) {
			DGS_Welcome = new JDesktopPane();
			DGS_Welcome.setBackground(new java.awt.Color(144,136,140));
			DGS_Welcome.add(getJTextArea(), null);
			DGS_Welcome.add(getJButton(), null);
		}
		return DGS_Welcome;
	}

	
	/**
	 * This method initializes DGS_User_Info2	
	 * 	
	 * @return javax.swing.JDesktopPane	
	 */
	private JDesktopPane getDGS_User_Info2() {
		if (DGS_User_Info2 == null) {
			DGS_User_Info2 = new JDesktopPane();
			DGS_User_Info2.setBackground(new java.awt.Color(144,136,140));
			DGS_User_Info2.add(getJTextField(), null);
			DGS_User_Info2.add(getJTextField1(), null);
			DGS_User_Info2.add(getJTextField2(), null);
			DGS_User_Info2.add(getJTextField3(), null);
			DGS_User_Info2.add(getJTextField4(), null);
			DGS_User_Info2.add(getJTextField5(), null);
			DGS_User_Info2.add(getJTextField6(), null);
			DGS_User_Info2.add(getJRadioButtonMenuItem(), null);
			DGS_User_Info2.add(getJRadioButtonMenuItem1(), null);
			DGS_User_Info2.add(getJTextField7(), null);
			DGS_User_Info2.add(getJTextField8(), null);
			DGS_User_Info2.add(getJTextField9(), null);
			DGS_User_Info2.add(getJTextField10(), null);
			DGS_User_Info2.add(getJButton1(), null);
			DGS_User_Info2.add(getJButton2(), null);
			DGS_User_Info2.add(getJButton3(), null);
			DGS_User_Info2.add(getJRadioButtonMenuItem2(), null);
			DGS_User_Info2.add(getJComboBox(), null);
			DGS_User_Info2.add(getJTextField11_Ethn(), null);
		}
		return DGS_User_Info2;
	}

	/**
	 * This method initializes jTextArea	
	 * 	
	 * @return javax.swing.JTextArea	
	 */
	private JTextArea getJTextArea() {
		if (jTextArea == null) {
			jTextArea = new JTextArea();
			jTextArea.setBounds(new java.awt.Rectangle(120,26,350,199));
			jTextArea.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 18));
			jTextArea.setText("Welcome to the Concilio System.  Over the next several pages I will ask you some questions about yourself and those who are with you as well as those that you may be searching for.     Please Answer the questions as accurately and as completely as possible, as that will increase our chances of finding a match.");
			jTextArea.setLineWrap(true);
			jTextArea.setWrapStyleWord(true);
			jTextArea.setForeground(java.awt.SystemColor.controlText);
			jTextArea.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextArea;
	}

	/**
	 * This method initializes jButton	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton() {
		if (jButton == null) {
			jButton = new JButton();
			jButton.setBounds(new java.awt.Rectangle(224,242,117,39));
			jButton.setBackground(new java.awt.Color(238,238,238));
			jButton.setMnemonic(java.awt.event.KeyEvent.VK_ENTER);
			jButton.setText("Continue");
			jButton.addActionListener(new java.awt.event.ActionListener() {
				public void actionPerformed(java.awt.event.ActionEvent e) {
					int index = jTabbedPane_DGS_Interface.getSelectedIndex();
					jTabbedPane_DGS_Interface.setSelectedIndex(index+1); // TODO Auto-generated Event stub actionPerformed()
				}
			});
		}
		return jButton;
	}

	/**
	 * This method initializes jTextField	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField() {
		if (jTextField == null) {
			jTextField = new JTextField();
			jTextField.setBounds(new java.awt.Rectangle(5,4,136,25));
			jTextField.setFont(new Font("Times New Roman", Font.BOLD, 18));
			jTextField.setText("First Name");
			jTextField.setHorizontalAlignment(JTextField.RIGHT);
			jTextField.setForeground(java.awt.SystemColor.controlText);
			jTextField.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField;
	}

	/**
	 * This method initializes jTextField1	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField1() {
		if (jTextField1 == null) {
			jTextField1 = new JTextField();
			jTextField1.setBounds(new java.awt.Rectangle(158,4,405,24));
			jTextField1.setBackground(java.awt.SystemColor.controlLtHighlight);
			jTextField1.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
			jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
				public void keyTyped(java.awt.event.KeyEvent e) {
					fname = jTextField1.getText();
				}
			});
		}
		return jTextField1;
	}

	/**
	 * This method initializes jTextField2	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField2() {
		if (jTextField2 == null) {
			jTextField2 = new JTextField();
			jTextField2.setBounds(new java.awt.Rectangle(5,36,136,23));
			jTextField2.setFont(new Font("Times New Roman", Font.BOLD, 18));
			jTextField2.setText("Last Name");
			jTextField2.setHorizontalAlignment(JTextField.RIGHT);
			jTextField2.setForeground(java.awt.SystemColor.controlText);
			jTextField2.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField2;
	}

	/**
	 * This method initializes jTextField3	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField3() {
		if (jTextField3 == null) {
			jTextField3 = new JTextField();
			jTextField3.setBounds(new java.awt.Rectangle(159,36,405,22));
			jTextField3.setBackground(java.awt.SystemColor.controlLtHighlight);
			jTextField3.addKeyListener(new java.awt.event.KeyAdapter() {
				public void keyTyped(java.awt.event.KeyEvent e) {
					lname = jTextField3.getText(); // TODO Auto-generated Event stub keyTyped()
				}
			});
			jTextField1.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
			
		}
		return jTextField3;
	}

	/**
	 * This method initializes jTextField4	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField4() {
		if (jTextField4 == null) {
			jTextField4 = new JTextField();
			jTextField4.setBounds(new java.awt.Rectangle(5,66,137,21));
			jTextField4.setFont(new Font("Times New Roman", Font.BOLD, 18));
			jTextField4.setText("Nick Name");
			jTextField4.setHorizontalAlignment(JTextField.RIGHT);
			jTextField4.setForeground(java.awt.SystemColor.controlText);
			jTextField4.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField4;
	}

	/**
	 * This method initializes jTextField5	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField5() {
		if (jTextField5 == null) {
			jTextField5 = new JTextField();
			jTextField5.setBounds(new java.awt.Rectangle(160,66,404,20));
			jTextField5.setBackground(java.awt.SystemColor.controlLtHighlight);
			jTextField5.addKeyListener(new java.awt.event.KeyAdapter() {
				public void keyTyped(java.awt.event.KeyEvent e) {
					nname = jTextField5.getText(); // TODO Auto-generated Event stub keyTyped()
				}
			});
		}
		return jTextField5;
	}

	/**
	 * This method initializes jTextField6	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField6() {
		if (jTextField6 == null) {
			jTextField6 = new JTextField();
			jTextField6.setBounds(new java.awt.Rectangle(15,105,73,17));
			jTextField6.setFont(new Font("Times New Roman", Font.BOLD, 18));
			jTextField6.setText("Gender");
			jTextField6.setHorizontalAlignment(JTextField.RIGHT);
			jTextField6.setForeground(java.awt.SystemColor.controlText);
			jTextField6.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField6;
	}

	/**
	 * This method initializes jRadioButtonMenuItem	
	 * 	
	 * @return javax.swing.JRadioButtonMenuItem	
	 */
	private JRadioButtonMenuItem getJRadioButtonMenuItem() {
		if (jRadioButtonMenuItem == null) {
			jRadioButtonMenuItem = new JRadioButtonMenuItem();
			jRadioButtonMenuItem.setBounds(new java.awt.Rectangle(102,105,70,16));
			jRadioButtonMenuItem.setText("Male");
			jRadioButtonMenuItem.setForeground(java.awt.SystemColor.controlText);
			jRadioButtonMenuItem.setBackground(new java.awt.Color(158,153,155));
			jRadioButtonMenuItem.addMouseListener(new java.awt.event.MouseAdapter() {
				public void mouseClicked(java.awt.event.MouseEvent e) {
					gender = 'm';
					
				}
			});
		}
		return jRadioButtonMenuItem;
	}

	/**
	 * This method initializes jRadioButtonMenuItem1	
	 * 	
	 * @return javax.swing.JRadioButtonMenuItem	
	 */
	private JRadioButtonMenuItem getJRadioButtonMenuItem1() {
		if (jRadioButtonMenuItem1 == null) {
			jRadioButtonMenuItem1 = new JRadioButtonMenuItem();
			jRadioButtonMenuItem1.setBounds(new java.awt.Rectangle(184,105,74,16));
			jRadioButtonMenuItem1.setText("Female");
			jRadioButtonMenuItem1.setForeground(java.awt.SystemColor.controlText);
			jRadioButtonMenuItem1.setBackground(new java.awt.Color(158,153,155));
			jRadioButtonMenuItem1.addMouseListener(new java.awt.event.MouseAdapter() {
				public void mouseClicked(java.awt.event.MouseEvent e) {
					gender = 'f'; // TODO Auto-generated Event stub mouseClicked()
				}
			});
		}
		return jRadioButtonMenuItem1;
	}

	/**
	 * This method initializes jTextField7	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField7() {
		if (jTextField7 == null) {
			jTextField7 = new JTextField();
			jTextField7.setBounds(new java.awt.Rectangle(341,103,56,26));
			jTextField7.setFont(new Font("Times New Roman", Font.BOLD, 18));
			jTextField7.setText("Age");
			jTextField7.setHorizontalAlignment(JTextField.RIGHT);
			jTextField7.setForeground(java.awt.SystemColor.controlText);
			jTextField7.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField7;
	}

	/**
	 * This method initializes jTextField8	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField8() {
		if (jTextField8 == null) {
			jTextField8 = new JTextField();
			jTextField8.setBounds(new java.awt.Rectangle(404,103,74,27));
			jTextField8.setBackground(java.awt.SystemColor.controlLtHighlight);
			jTextField8.addKeyListener(new java.awt.event.KeyAdapter() {
				public void keyTyped(java.awt.event.KeyEvent e) {
					age = jTextField8.getSelectedText(); // TODO Auto-generated Event stub keyTyped()
				}
			});
			jTextField1.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
			
		}
		return jTextField8;
	}

	/**
	 * This method initializes jTextField9	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField9() {
		if (jTextField9 == null) {
			jTextField9 = new JTextField();
			jTextField9.setBounds(new java.awt.Rectangle(15,134,133,21));
			jTextField9.setFont(new Font("Times New Roman", Font.BOLD, 18));
			jTextField9.setText("Date of Birth");
			jTextField9.setHorizontalAlignment(JTextField.RIGHT);
			jTextField9.setForeground(java.awt.SystemColor.controlText);
			jTextField9.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField9;
	}

	/**
	 * This method initializes jTextField10	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField10() {
		if (jTextField10 == null) {
			jTextField10 = new JTextField();
			jTextField10.setBounds(new java.awt.Rectangle(165,135,93,18));
			jTextField10.setBackground(java.awt.SystemColor.controlLtHighlight);
		}
		return jTextField10;
	}

	/**
	 * This method initializes jButton1	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton1() {
		if (jButton1 == null) {
			jButton1 = new JButton();
			jButton1.setBounds(new java.awt.Rectangle(101,299,83,30));
			jButton1.setText("Back");
			jButton1.addActionListener(new java.awt.event.ActionListener() {
				public void actionPerformed(java.awt.event.ActionEvent e) {
					int index = jTabbedPane_DGS_Interface.getSelectedIndex();
					jTabbedPane_DGS_Interface.setSelectedIndex(index-1);
				}
			});
		}
		return jButton1;
	}

	/**
	 * This method initializes jButton2	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton2() {
		if (jButton2 == null) {
			jButton2 = new JButton();
			jButton2.setBounds(new java.awt.Rectangle(199,299,78,30));
			jButton2.setText("Cancel");
			jButton2.addActionListener(new java.awt.event.ActionListener() {
				public void actionPerformed(java.awt.event.ActionEvent e) {
					int index = jTabbedPane_DGS_Interface.getSelectedIndex();
					jTabbedPane_DGS_Interface.setSelectedIndex(0);
				}
			});
			}
		return jButton2;
	}

	/**
	 * This method initializes jButton3	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton3() {
		if (jButton3 == null) {
			jButton3 = new JButton();
			jButton3.setText("Next");
			jButton3.setLocation(new java.awt.Point(290,299));
			jButton3.setSize(new java.awt.Dimension(81,29));
			jButton3.addActionListener(new java.awt.event.ActionListener() {
				public void actionPerformed(java.awt.event.ActionEvent e) {
					int index = jTabbedPane_DGS_Interface.getSelectedIndex();
					jTabbedPane_DGS_Interface.setSelectedIndex(index+1);				
				}
			});
		}
		return jButton3;
	}

	/**
	 * This method initializes jRadioButtonMenuItem2	
	 * 	
	 * @return javax.swing.JRadioButtonMenuItem	
	 */
	private JRadioButtonMenuItem getJRadioButtonMenuItem2() {
		if (jRadioButtonMenuItem2 == null) {
			jRadioButtonMenuItem2 = new JRadioButtonMenuItem();
			jRadioButtonMenuItem2.setBounds(new java.awt.Rectangle(46,269,384,19));
			jRadioButtonMenuItem2.setText("Check This Box if You Were Not Relcoated in the Disaster");
			jRadioButtonMenuItem2.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 12));
			jRadioButtonMenuItem2.setForeground(java.awt.SystemColor.controlText);
			jRadioButtonMenuItem2.setBackground(new java.awt.Color(158,155,153));
			jRadioButtonMenuItem2.addMouseListener(new java.awt.event.MouseAdapter() {
				public void mouseClicked(java.awt.event.MouseEvent e) {
					relocate = false; // TODO Auto-generated Event stub mouseClicked()
				}
			});
		}
		return jRadioButtonMenuItem2;
	}

	/**
	 * This method initializes jComboBox	
	 * 	
	 * @return javax.swing.JComboBox	
	 */
	private JComboBox getJComboBox() {
		if (jComboBox == null) {
			jComboBox = new JComboBox();
			jComboBox.setBounds(new java.awt.Rectangle(288,155,227,97));
			jComboBox.addItem("African-American");
			jComboBox.addItem("Hispanic");
			jComboBox.addItem("Caucasion");
			jComboBox.addItem("Native American");
			jComboBox.addItem("Other");
		}
		return jComboBox;
	}

	/**
	 * This method initializes jTextField11_Ethn	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField11_Ethn() {
		if (jTextField11_Ethn == null) {
			jTextField11_Ethn = new JTextField();
			jTextField11_Ethn.setBounds(new java.awt.Rectangle(70,178,195,19));
			jTextField11_Ethn.setBackground(new java.awt.Color(144,136,140));
			jTextField11_Ethn.setForeground(java.awt.SystemColor.controlText);
			jTextField11_Ethn.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 14));
			jTextField11_Ethn.setText("Please Select Your Ethnicity");
		}
		return jTextField11_Ethn;
	}

	/**
	 * This method initializes DGS_Info3	
	 * 	
	 * @return javax.swing.JDesktopPane	
	 */
	private JDesktopPane getDGS_Info3() {
		if (DGS_Info3 == null) {
			DGS_Info3 = new JDesktopPane();
			DGS_Info3.setBackground(new java.awt.Color(144,136,140));
			DGS_Info3.add(getJTextField11(), null);
			DGS_Info3.add(getJTextField12(), null);
			DGS_Info3.add(getJTextField13(), null);
			DGS_Info3.add(getJTextField14(), null);
			DGS_Info3.add(getJTextField15(), null);
			DGS_Info3.add(getJTextField16(), null);
			DGS_Info3.add(getJTextField17(), null);
			DGS_Info3.add(getJTextField19(), null);
			DGS_Info3.add(getJTextField20(), null);
			DGS_Info3.add(getJComboBox1_State(), null);
			DGS_Info3.add(getJTextField18(), null);
			DGS_Info3.add(getJTextField21(), null);
			DGS_Info3.add(getJTextField22(), null);
			DGS_Info3.add(getJTextField23(), null);
			DGS_Info3.add(getJTextField24(), null);
			DGS_Info3.add(getJTextField25(), null);
			DGS_Info3.add(getJButton4(), null);
			DGS_Info3.add(getJButton5(), null);
			DGS_Info3.add(getJButton6(), null);
		}
		return DGS_Info3;
	}

	/**
	 * This method initializes jTextField11	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField11() {
		if (jTextField11 == null) {
			jTextField11 = new JTextField();
			jTextField11.setBounds(new java.awt.Rectangle(17,11,152,21));
			jTextField11.setText("Street Address");
			jTextField11.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 18));
			jTextField11.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
			jTextField11.setForeground(java.awt.SystemColor.controlText);
			jTextField11.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField11;
	}

	/**
	 * This method initializes jTextField12	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField12() {
		if (jTextField12 == null) {
			jTextField12 = new JTextField();
			jTextField12.setBackground(java.awt.SystemColor.controlLtHighlight);
			jTextField12.setSize(new java.awt.Dimension(387,22));
			jTextField12.setLocation(new java.awt.Point(187,11));
			jTextField12.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
			jTextField12.addKeyListener(new java.awt.event.KeyAdapter() {
				public void keyTyped(java.awt.event.KeyEvent e) {
					saddress = jTextField12.getText();
				}
			});
			
		}
		return jTextField12;
	}

	/**
	 * This method initializes jTextField13	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField13() {
		if (jTextField13 == null) {
			jTextField13 = new JTextField();
			jTextField13.setBounds(new java.awt.Rectangle(17,48,153,17));
			jTextField13.setText("Apt No or Unit No");
			jTextField13.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 18));
			jTextField13.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
			jTextField13.setForeground(java.awt.SystemColor.controlText);
			jTextField13.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField13;
	}

	/**
	 * This method initializes jTextField14	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField14() {
		if (jTextField14 == null) {
			jTextField14 = new JTextField();
			jTextField14.setBackground(java.awt.SystemColor.controlLtHighlight);
			jTextField14.setLocation(new java.awt.Point(187,48));
			jTextField14.setSize(new java.awt.Dimension(106,18));
			jTextField14.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
			jTextField14.addKeyListener(new java.awt.event.KeyAdapter() {
				public void keyTyped(java.awt.event.KeyEvent e) {
					aptno = jTextField14.getText();
				}
			});
		}
		return jTextField14;
	}

	/**
	 * This method initializes jTextField15	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField15() {
		if (jTextField15 == null) {
			jTextField15 = new JTextField();
			jTextField15.setText("City");
			jTextField15.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 18));
			jTextField15.setForeground(java.awt.SystemColor.controlText);
			jTextField15.setSize(new java.awt.Dimension(67,24));
			jTextField15.setLocation(new java.awt.Point(17,76));
			jTextField15.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
			jTextField15.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField15;
	}

	/**
	 * This method initializes jTextField16	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField16() {
		if (jTextField16 == null) {
			jTextField16 = new JTextField();
			jTextField16.setBackground(java.awt.SystemColor.controlLtHighlight);
			jTextField16.setLocation(new java.awt.Point(187,77));
			jTextField16.setSize(new java.awt.Dimension(391,23));
			jTextField16.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
			jTextField16.addKeyListener(new java.awt.event.KeyAdapter() {
				public void keyTyped(java.awt.event.KeyEvent e) {
					city = jTextField16.getText();
				}
			});
		}
		return jTextField16;
	}

	/**
	 * This method initializes jTextField17	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField17() {
		if (jTextField17 == null) {
			jTextField17 = new JTextField();
			jTextField17.setText("State");
			jTextField17.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 18));
			jTextField17.setForeground(java.awt.SystemColor.controlText);
			jTextField17.setSize(new java.awt.Dimension(59,26));
			jTextField17.setLocation(new java.awt.Point(17,112));
			jTextField17.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
			jTextField17.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField17;
	}

	/**
	 * This method initializes jTextField19	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField19() {
		if (jTextField19 == null) {
			jTextField19 = new JTextField();
			jTextField19.setText("Zip Code");
			jTextField19.setSize(new java.awt.Dimension(84,30));
			jTextField19.setLocation(new java.awt.Point(187,112));
			jTextField19.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 18));
			jTextField19.setForeground(java.awt.SystemColor.controlText);
			jTextField19.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
			jTextField19.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField19;
	}

	/**
	 * This method initializes jTextField20	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField20() {
		if (jTextField20 == null) {
			jTextField20 = new JTextField();
			jTextField20.setText("");
			jTextField20.setLocation(new java.awt.Point(287,112));
			jTextField20.setSize(new java.awt.Dimension(85,32));
			jTextField20.setBackground(java.awt.SystemColor.controlLtHighlight);
			jTextField20.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
			jTextField20.addKeyListener(new java.awt.event.KeyAdapter() {
				public void keyTyped(java.awt.event.KeyEvent e) {
					zip = jTextField20.getText();
				}
			});
		}
		return jTextField20;
	}

	/**
	 * This method initializes jComboBox1_State	
	 * 	
	 * @return javax.swing.JComboBox	
	 */
	private JComboBox getJComboBox1_State() {
		if (jComboBox1_State == null) {
			String[] state = {"AL","AK","AS","AZ","AR","CA","CO","CT",
"DE","DC","FL","GA", "ID", "IL", "IN", "IA", "KS", "KY", "LA", "ME", "MD", 
"MA", "MI", "MN", "MS", "MO", "MT", "NE", "NV", "NH","NJ","NM","NY","NC","ND","OH",
"OK", "OR","PA","RI","SC","SD","TN","TX", "UT","VT",
"VA", "WA","WV", "WI", "WY"};
			jComboBox1_State = new JComboBox(state);
			jComboBox1_State.setSize(new java.awt.Dimension(50,38));
			jComboBox1_State.setLocation(new java.awt.Point(95,112));
		}
		return jComboBox1_State;
	}

	/**
	 * This method initializes jTextField18	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField18() {
		if (jTextField18 == null) {
			jTextField18 = new JTextField();
			jTextField18.setText("Home Phone");
			jTextField18.setSize(new java.awt.Dimension(110,21));
			jTextField18.setLocation(new java.awt.Point(80,177));
			jTextField18.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 18));
			jTextField18.setForeground(java.awt.SystemColor.controlText);
			jTextField18.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
			jTextField18.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField18;
	}

	/**
	 * This method initializes jTextField21	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField21() {
		if (jTextField21 == null) {
			jTextField21 = new JTextField();
			jTextField21.setBounds(new java.awt.Rectangle(193,178,140,17));
			jTextField21.setBackground(java.awt.SystemColor.controlLtHighlight);
			jTextField21.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
			jTextField21.addKeyListener(new java.awt.event.KeyAdapter() {
				public void keyTyped(java.awt.event.KeyEvent e) {
					hnumber = jTextField21.getText();
				}
			});
		}
		return jTextField21;
	}

	/**
	 * This method initializes jTextField22	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField22() {
		if (jTextField22 == null) {
			jTextField22 = new JTextField();
			jTextField22.setBounds(new java.awt.Rectangle(79,207,112,20));
			jTextField22.setText("Work Phone");
			jTextField22.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 18));
			jTextField22.setForeground(java.awt.SystemColor.controlText);
			jTextField22.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
			jTextField22.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField22;
	}

	/**
	 * This method initializes jTextField23	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField23() {
		if (jTextField23 == null) {
			jTextField23 = new JTextField();
			jTextField23.setSize(new java.awt.Dimension(141,18));
			jTextField23.setLocation(new java.awt.Point(193,207));
			jTextField23.setBackground(java.awt.SystemColor.controlLtHighlight);
			jTextField23.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
			jTextField23.addKeyListener(new java.awt.event.KeyAdapter() {
				public void keyTyped(java.awt.event.KeyEvent e) {
					wnumber = jTextField23.getText();
				}
			});
		}
		return jTextField23;
	}

	/**
	 * This method initializes jTextField24	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField24() {
		if (jTextField24 == null) {
			jTextField24 = new JTextField();
			jTextField24.setText("Other Phone");
			jTextField24.setSize(new java.awt.Dimension(114,20));
			jTextField24.setLocation(new java.awt.Point(79,237));
			jTextField24.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 18));
			jTextField24.setForeground(java.awt.SystemColor.controlText);
			jTextField24.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
			jTextField24.setBackground(new java.awt.Color(144,136,140));
		}
		return jTextField24;
	}

	/**
	 * This method initializes jTextField25	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField25() {
		if (jTextField25 == null) {
			jTextField25 = new JTextField();
			jTextField25.setSize(new java.awt.Dimension(141,21));
			jTextField25.setLocation(new java.awt.Point(193,237));
			jTextField25.setBackground(java.awt.SystemColor.controlLtHighlight);
			jTextField25.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
			jTextField25.addKeyListener(new java.awt.event.KeyAdapter() {
				public void keyTyped(java.awt.event.KeyEvent e) {
					onumber = jTextField25.getText();
				}
			});
		}
		return jTextField25;
	}

	/**
	 * This method initializes jButton4	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton4() {
		if (jButton4 == null) {
			jButton4 = new JButton();
			jButton4.setBounds(new java.awt.Rectangle(106,292,77,27));
			jButton4.setText("Back");
			jButton4.addActionListener(new java.awt.event.ActionListener() {
				public void actionPerformed(java.awt.event.ActionEvent e) {
					int index = jTabbedPane_DGS_Interface.getSelectedIndex();
					jTabbedPane_DGS_Interface.setSelectedIndex(index-1);
				}
			});
		}
		return jButton4;
	}

	/**
	 * This method initializes jButton5	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton5() {
		if (jButton5 == null) {
			jButton5 = new JButton();
			jButton5.setText("Cancel");
			jButton5.setLocation(new java.awt.Point(198,292));
			jButton5.addActionListener(new java.awt.event.ActionListener() {
				public void actionPerformed(java.awt.event.ActionEvent e) {
					int index = jTabbedPane_DGS_Interface.getSelectedIndex();
					jTabbedPane_DGS_Interface.setSelectedIndex(0);
				}
			});
			jButton5.setSize(new java.awt.Dimension(78,26));
		}
		return jButton5;
	}

	/**
	 * This method initializes jButton6	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton6() {
		if (jButton6 == null) {
			jButton6 = new JButton();
			jButton6.setText("Next");
			jButton6.setLocation(new java.awt.Point(289,292));
			jButton6.addActionListener(new java.awt.event.ActionListener() {
				public void actionPerformed(java.awt.event.ActionEvent e) {
					int index = jTabbedPane_DGS_Interface.getSelectedIndex();
					jTabbedPane_DGS_Interface.setSelectedIndex(index+1);
				}
			});
			jButton6.setSize(new java.awt.Dimension(73,26));
		}
		return jButton6;
	}

	/**
	 * This method initializes jDesktopPane_DGS_Finish	
	 * 	
	 * @return javax.swing.JDesktopPane	
	 */
	private JDesktopPane getJDesktopPane_DGS_Finish() {
		if (jDesktopPane_DGS_Finish == null) {
			jDesktopPane_DGS_Finish = new JDesktopPane();
			jDesktopPane_DGS_Finish.setBackground(new java.awt.Color(144,136,140));
			jDesktopPane_DGS_Finish.add(getJRadioButtonMenuItem4(), null);
			jDesktopPane_DGS_Finish.add(getJRadioButtonMenuItem5(), null);
			jDesktopPane_DGS_Finish.add(getJRadioButtonMenuItem6(), null);
			jDesktopPane_DGS_Finish.add(getJTextField26_DGS_Finish(), null);
			jDesktopPane_DGS_Finish.add(getJButton7(), null);
			jDesktopPane_DGS_Finish.add(getJButton8(), null);
			jDesktopPane_DGS_Finish.add(getJButton9(), null);
		}
		return jDesktopPane_DGS_Finish;
	}

	/**
	 * This method initializes jRadioButtonMenuItem4	
	 * 	
	 * @return javax.swing.JRadioButtonMenuItem	
	 */
	private JRadioButtonMenuItem getJRadioButtonMenuItem4() {
		if (jRadioButtonMenuItem4 == null) {
			jRadioButtonMenuItem4 = new JRadioButtonMenuItem();
			jRadioButtonMenuItem4.setBounds(new java.awt.Rectangle(113,90,362,29));
			jRadioButtonMenuItem4.setText("Save What You\'ve Done and Exit");
			jRadioButtonMenuItem4.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 14));
			jRadioButtonMenuItem4.setForeground(java.awt.SystemColor.controlText);
			jRadioButtonMenuItem4.setBackground(new java.awt.Color(155,153,158));
		}
		return jRadioButtonMenuItem4;
	}

	/**
	 * This method initializes jRadioButtonMenuItem5	
	 * 	
	 * @return javax.swing.JRadioButtonMenuItem	
	 */
	private JRadioButtonMenuItem getJRadioButtonMenuItem5() {
		if (jRadioButtonMenuItem5 == null) {
			jRadioButtonMenuItem5 = new JRadioButtonMenuItem();
			jRadioButtonMenuItem5.setText("Add Other People That Are With You");
			jRadioButtonMenuItem5.setSize(new java.awt.Dimension(362,30));
			jRadioButtonMenuItem5.setLocation(new java.awt.Point(113,136));
			jRadioButtonMenuItem5.setForeground(java.awt.SystemColor.controlText);
			jRadioButtonMenuItem5.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 14));
			jRadioButtonMenuItem5.setBackground(new java.awt.Color(155,153,158));
		}
		return jRadioButtonMenuItem5;
	}

	/**
	 * This method initializes jRadioButtonMenuItem6	
	 * 	
	 * @return javax.swing.JRadioButtonMenuItem	
	 */
	private JRadioButtonMenuItem getJRadioButtonMenuItem6() {
		if (jRadioButtonMenuItem6 == null) {
			jRadioButtonMenuItem6 = new JRadioButtonMenuItem();
			jRadioButtonMenuItem6.setText("Add Information About People You Are Looking for");
			jRadioButtonMenuItem6.setSize(new java.awt.Dimension(362,31));
			jRadioButtonMenuItem6.setLocation(new java.awt.Point(113,182));
			jRadioButtonMenuItem6.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 14));
			jRadioButtonMenuItem6.setForeground(java.awt.SystemColor.controlText);
			jRadioButtonMenuItem6.setBackground(new java.awt.Color(155,153,158));
		}
		return jRadioButtonMenuItem6;
	}

	/**
	 * This method initializes jTextField26_DGS_Finish	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField26_DGS_Finish() {
		if (jTextField26_DGS_Finish == null) {
			jTextField26_DGS_Finish = new JTextField();
			jTextField26_DGS_Finish.setBounds(new java.awt.Rectangle(28,16,323,44));
			jTextField26_DGS_Finish.setBackground(new java.awt.Color(144,136,140));
			jTextField26_DGS_Finish.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 18));
			jTextField26_DGS_Finish.setForeground(java.awt.SystemColor.controlText);
			jTextField26_DGS_Finish.setText("What Would You Like To Do Next?");
		}
		return jTextField26_DGS_Finish;
	}

	/**
	 * This method initializes jButton7	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton7() {
		if (jButton7 == null) {
			jButton7 = new JButton();
			jButton7.setBounds(new java.awt.Rectangle(121,256,76,29));
			jButton7.setText("Back");
			jButton7.addActionListener(new java.awt.event.ActionListener() {
				public void actionPerformed(java.awt.event.ActionEvent e) {
					int index = jTabbedPane_DGS_Interface.getSelectedIndex();
					jTabbedPane_DGS_Interface.setSelectedIndex(index-1);
				}
			});
		}
		return jButton7;
	}

	/**
	 * This method initializes jButton8	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton8() {
		if (jButton8 == null) {
			jButton8 = new JButton();
			jButton8.setBounds(new java.awt.Rectangle(227,256,75,30));
			jButton8.setText("Cancel");
			jButton8.addActionListener(new java.awt.event.ActionListener() {
				public void actionPerformed(java.awt.event.ActionEvent e) {
					int index = jTabbedPane_DGS_Interface.getSelectedIndex();
					jTabbedPane_DGS_Interface.setSelectedIndex(0);
				}
			});
		}
		return jButton8;
	}

	/**
	 * This method initializes jButton9	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton9() {
		if (jButton9 == null) {
			jButton9 = new JButton();
			jButton9.setBounds(new java.awt.Rectangle(331,256,78,29));
			jButton9.setText("Submit");
		}
		return jButton9;
	}
	public static void main(String[] args) throws ClassNotFoundException {
		Class.forName("org.postgresql.Driver");
		
		java.awt.EventQueue.invokeLater(new Runnable() {
			public void run() {
				new DGS_Interface_Tabbed().setVisible(true);
			}
		});
	}

	/**
	 * This is the default constructor
	 */
	public DGS_Interface_Tabbed() {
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
		this.setContentPane(getJContentPane_DGS_Interface());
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
	private JPanel getJContentPane_DGS_Interface() {
		if (jContentPane_DGS_Interface == null) {
			jContentPane_DGS_Interface = new JPanel();
			jContentPane_DGS_Interface.setLayout(null);
			jContentPane_DGS_Interface.add(getJTabbedPane_DGS_Interface(), null);
		}
		return jContentPane_DGS_Interface;
	}

}
