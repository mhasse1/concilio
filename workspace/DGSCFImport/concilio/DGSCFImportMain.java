package concilio;

import java.awt.BorderLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class DGSCFImportMain extends JPanel
implements ActionListener {
	
	private static final long serialVersionUID = 1L;
	private JButton openButton;
	private JTextArea log;
	private JFileChooser fc;
	
	public DGSCFImportMain() {
		super(new BorderLayout());
		
		log = new JTextArea(5,20);
		log.setMargin(new Insets(5,5,5,5));
		log.setEditable(false);
		JScrollPane logScrollPane = new JScrollPane(log);
		
		fc = new JFileChooser();
		fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
		
		openButton = new JButton("Select a directory...");
		openButton.addActionListener(this);
		
		JPanel buttonPanel = new JPanel();
		buttonPanel.add(openButton);
		
		log.append(
				"Select the directory containing the\n" +
				"control files to import.\n\n" + 
				"Please close this dialog to exit.\n");
		
		add(buttonPanel, BorderLayout.CENTER);
		add(logScrollPane, BorderLayout.PAGE_START);
	}
	
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == openButton) {
			int returnVal = fc.showOpenDialog(DGSCFImportMain.this);
			
			if (returnVal == JFileChooser.APPROVE_OPTION) {
				File dir = fc.getSelectedFile();
				
				RunImport ri = new RunImport(dir);
				
				try {
//					try {
						ri.ImportFiles();
//					} catch (ClassNotFoundException e1) {
//						JOptionPane.showMessageDialog(null, 
//								"Unexpected error (AIM1).  \n" + 
//								"Please contact Embeta for support.");
//					} catch (SQLException e1) {
//						JOptionPane.showMessageDialog(null, 
//								"Unexpected error (AIM2).  \n" + 
//								"Please contact Embeta for support.");
//					}
				} catch (IOException e1) {
					JOptionPane.showMessageDialog(null, 
							"Error processing import.  \n" + 
							"Please request a new export try again.");
				}
			} 
		}
	}
	
	private static void createAndShowGUI() {
		//Make sure we have nice window decorations.
		JFrame.setDefaultLookAndFeelDecorated(true);
		JDialog.setDefaultLookAndFeelDecorated(true);
		
		//Create and set up the window.
		JFrame frame = new JFrame("Control File Import");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		//Create and set up the content pane.
		JComponent newContentPane = new DGSCFImportMain();
		newContentPane.setOpaque(true); //content panes must be opaque
		frame.setContentPane(newContentPane);
		
		//Display the window.
		frame.pack();
		frame.setVisible(true);
	}
	
	
	
	public static void main(String[] args) throws ClassNotFoundException {
		
		Class.forName("org.postgresql.Driver");  // load the driver
		
		javax.swing.SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				createAndShowGUI();
			}
		});
		
	}
	
}
