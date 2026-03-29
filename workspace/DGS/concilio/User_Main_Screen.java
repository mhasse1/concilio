package concilio;

import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JWindow;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.ImageIcon;
import java.awt.Toolkit;

public class User_Main_Screen {

	private JFrame jFrame_AGS_Welcome = null;  //  @jve:decl-index=0:visual-constraint="3,-3"
	private JPanel jContentPane_AGS_Welcome = null;
	private JRadioButtonMenuItem jRadioButtonMenuItem_AGS_Opt1 = null;
	private JRadioButtonMenuItem jRadioButtonMenuItem_AGS_Opt2 = null;
	private JRadioButtonMenuItem jRadioButtonMenuItem_AGS_Opt3 = null;
	private JButton jButton_AGS_Welcome_Cancel = null;
	private JButton jButton_Welcome_Next = null;
	private JTextField jTextField_AGS_Welcome = null;
	/**
	 * This method initializes jFrame_AGS_Welcome	
	 * 	
	 * @return javax.swing.JFrame	
	 */
	private JFrame getJFrame_AGS_Welcome() {
		if (jFrame_AGS_Welcome == null) {
			jFrame_AGS_Welcome = new JFrame();
			jFrame_AGS_Welcome.setSize(new java.awt.Dimension(780,367));
			jFrame_AGS_Welcome.setTitle("Welcome to Concilio!  ");
			jFrame_AGS_Welcome.setIconImage(Toolkit.getDefaultToolkit().getImage("C:/Documents and Settings/Jennifer Grounds/My Documents/CMSC 375/Project/logo-2.jpg"));
			jFrame_AGS_Welcome.setContentPane(getJContentPane_AGS_Welcome());
		}
		return jFrame_AGS_Welcome;
	}

	/**
	 * This method initializes jContentPane_AGS_Welcome	
	 * 	
	 * @return javax.swing.JPanel	
	 */
	private JPanel getJContentPane_AGS_Welcome() {
		if (jContentPane_AGS_Welcome == null) {
			jContentPane_AGS_Welcome = new JPanel();
			jContentPane_AGS_Welcome.setLayout(null);
			jContentPane_AGS_Welcome.setBackground(new java.awt.Color(204,255,204));
			jContentPane_AGS_Welcome.add(getJRadioButtonMenuItem_AGS_Opt1(), null);
			jContentPane_AGS_Welcome.add(getJRadioButtonMenuItem_AGS_Opt2(), null);
			jContentPane_AGS_Welcome.add(getJRadioButtonMenuItem_AGS_Opt3(), null);
			jContentPane_AGS_Welcome.add(getJButton_AGS_Welcome_Cancel(), null);
			jContentPane_AGS_Welcome.add(getJButton_Welcome_Next(), null);
			jContentPane_AGS_Welcome.add(getJTextField_AGS_Welcome(), null);
		}
		return jContentPane_AGS_Welcome;
	}

	/**
	 * This method initializes jRadioButtonMenuItem_AGS_Opt1	
	 * 	
	 * @return javax.swing.JRadioButtonMenuItem	
	 */
	private JRadioButtonMenuItem getJRadioButtonMenuItem_AGS_Opt1() {
		if (jRadioButtonMenuItem_AGS_Opt1 == null) {
			jRadioButtonMenuItem_AGS_Opt1 = new JRadioButtonMenuItem();
			jRadioButtonMenuItem_AGS_Opt1.setBounds(new java.awt.Rectangle(325,143,195,10));
			jRadioButtonMenuItem_AGS_Opt1.setBackground(new java.awt.Color(204,255,204));
			jRadioButtonMenuItem_AGS_Opt1.setText("View Batch Report");
		}
		return jRadioButtonMenuItem_AGS_Opt1;
	}

	/**
	 * This method initializes jRadioButtonMenuItem_AGS_Opt2	
	 * 	
	 * @return javax.swing.JRadioButtonMenuItem	
	 */
	private JRadioButtonMenuItem getJRadioButtonMenuItem_AGS_Opt2() {
		if (jRadioButtonMenuItem_AGS_Opt2 == null) {
			jRadioButtonMenuItem_AGS_Opt2 = new JRadioButtonMenuItem();
			jRadioButtonMenuItem_AGS_Opt2.setBounds(new java.awt.Rectangle(325,171,195,10));
			jRadioButtonMenuItem_AGS_Opt2.setBackground(new java.awt.Color(204,255,204));
			jRadioButtonMenuItem_AGS_Opt2.setText("View Manual Match");
		}
		return jRadioButtonMenuItem_AGS_Opt2;
	}

	/**
	 * This method initializes jRadioButtonMenuItem_AGS_Opt3	
	 * 	
	 * @return javax.swing.JRadioButtonMenuItem	
	 */
	private JRadioButtonMenuItem getJRadioButtonMenuItem_AGS_Opt3() {
		if (jRadioButtonMenuItem_AGS_Opt3 == null) {
			jRadioButtonMenuItem_AGS_Opt3 = new JRadioButtonMenuItem();
			jRadioButtonMenuItem_AGS_Opt3.setBounds(new java.awt.Rectangle(324,198,195,10));
			jRadioButtonMenuItem_AGS_Opt3.setBackground(new java.awt.Color(204,255,204));
			jRadioButtonMenuItem_AGS_Opt3.setText("Upload from Portable Media");
		}
		return jRadioButtonMenuItem_AGS_Opt3;
	}

	/**
	 * This method initializes jButton_AGS_Welcome_Cancel	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton_AGS_Welcome_Cancel() {
		if (jButton_AGS_Welcome_Cancel == null) {
			jButton_AGS_Welcome_Cancel = new JButton();
			jButton_AGS_Welcome_Cancel.setBounds(new java.awt.Rectangle(278,279,91,24));
			jButton_AGS_Welcome_Cancel.setText("Cancel");
		}
		return jButton_AGS_Welcome_Cancel;
	}

	/**
	 * This method initializes jButton_Welcome_Next	
	 * 	
	 * @return javax.swing.JButton	
	 */
	private JButton getJButton_Welcome_Next() {
		if (jButton_Welcome_Next == null) {
			jButton_Welcome_Next = new JButton();
			jButton_Welcome_Next.setBounds(new java.awt.Rectangle(454,278,81,23));
			jButton_Welcome_Next.setText("Next");
		}
		return jButton_Welcome_Next;
	}

	/**
	 * This method initializes jTextField_AGS_Welcome	
	 * 	
	 * @return javax.swing.JTextField	
	 */
	private JTextField getJTextField_AGS_Welcome() {
		if (jTextField_AGS_Welcome == null) {
			jTextField_AGS_Welcome = new JTextField();
			jTextField_AGS_Welcome.setBounds(new java.awt.Rectangle(2,3,361,69));
			jTextField_AGS_Welcome.setBackground(new java.awt.Color(204,255,204));
			jTextField_AGS_Welcome.setEditable(false);
			jTextField_AGS_Welcome.setFont(new java.awt.Font("Times New Roman", java.awt.Font.ITALIC, 24));
			jTextField_AGS_Welcome.setText("Please select an action below.");
		}
		return jTextField_AGS_Welcome;
	}



}
