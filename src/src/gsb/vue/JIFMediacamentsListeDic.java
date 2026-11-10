package src.gsb.vue;

import src.gsb.modele.Medicaments;
import src.gsb.modele.dao.MedicamentsDao;
import src.gsb.service.MedicamentsService;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionListener;

public class JIFMediacamentsListeDic extends JInternalFrame implements ActionListener {
	private static final long serialVersionUID = 1L;

	//private ArrayList<Medicaments> lesMedecins;
	private HashMap<String,Medicaments> diccoMedicaments;


	protected JPanel p;
	protected JScrollPane scrollPane;
	protected JPanel pSaisie;
	protected JTextField JTdepot;
	protected JButton JBafficherFiche;
	protected MenuPrincipal fenetreContainer;
	protected JTable table;

	public JIFMediacamentsListeDic(MenuPrincipal uneFenetreContainer) {

		fenetreContainer = uneFenetreContainer;
		// recuperation des donnees Medicaments dans la collection
		//lesMedicamentss = MedicamentsDao.retournerCollectionDesMedicamentss();

		//int nbLignes = lesMedicamentss.size();
		diccoMedicaments = MedicamentsDao.retournerDictionnaireDesMedicaments();
		int nbLignes= diccoMedicaments.size();
		
		p = new JPanel(); // panneau principal de la fenetre

		int i=0;
		String[][] data = new String[nbLignes][3] ;
		//for(Medicaments unMedicaments : lesMedicamentss){
		
		for (Map.Entry<String,Medicaments> uneEntree : diccoMedicaments.entrySet()){
			data[i][0] = uneEntree.getValue().getDepotlegal();
			data[i][1] = uneEntree.getValue().getNomcommerciale();
			data[i][2] = uneEntree.getValue().getLibfamille();
			i++;
			}
		String[] columnNames = {"Code", "Nom","Famille"};
		table = new JTable(data, columnNames);
		table.getSelectionModel().addListSelectionListener(table);
		
		scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(400, 200));
		p.add(scrollPane);
		
		pSaisie = new JPanel();
		JTdepot = new JTextField(20);
		JTdepot.setMaximumSize(JTdepot.getPreferredSize());
		JBafficherFiche = new JButton("Afficher Fiche Medicaments");
		JBafficherFiche.addActionListener(this); // source d'evenement
		pSaisie.add(JTdepot);
		pSaisie.add(JBafficherFiche);
		p.add(pSaisie);
		
		// mise en forme de la fenetre
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	/* (non-Javadoc)
	 * @see java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
	 */
	@Override
	public void actionPerformed(ActionEvent arg0) {
		Object source = arg0.getSource();
   		if (source == JBafficherFiche){
   			if (diccoMedicaments.containsKey(JTdepot.getText())){
   	   			Medicaments unMedicaments = diccoMedicaments.get(JTdepot.getText());
   	   			fenetreContainer.ouvrirFenetre(new JIFMedicamentsFiche(unMedicaments));
   			}
   		}
   		if(source == table){
   			JTdepot.setText((String)table.getValueAt(table.getSelectedRow(), table.getSelectedColumn()));
   			
   		}
	}
}
