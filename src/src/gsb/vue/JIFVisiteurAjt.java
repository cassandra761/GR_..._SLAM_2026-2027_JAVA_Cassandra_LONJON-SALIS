
package src.gsb.vue;

import src.gsb.modele.Visiteur;
import src.gsb.modele.Localite;
import src.gsb.modele.dao.VisiteurDao;
import src.gsb.modele.dao.LocaliteDao;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

public class JIFVisiteurAjt extends JIFVisiteur implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JButton ajouter;

    protected JLabel JLlogin;
    protected JLabel JLmdp;
    protected JLabel JLcp;

    protected JTextField JTlogin;
    protected JPasswordField JTmdp;
    protected JTextField JTcp;

    public JIFVisiteurAjt() {

        super();

        // Organisation des champs sur une seule colonne
        pTexte.setLayout(new GridLayout(13, 2, 5, 5));

        // Création des champs supplémentaires
        JLlogin = new JLabel("Login");
        JLmdp = new JLabel("Mot de passe");
        JLcp = new JLabel("Code postal");

        JTlogin = new JTextField(20);
        JTmdp = new JPasswordField(20);
        JTcp = new JTextField(20);

        // Ordre identique à la table VISITEUR

        pTexte.add(JLmatricule);
        pTexte.add(JTmatricule);

        pTexte.add(Jlnom);
        pTexte.add(JTnom);

        pTexte.add(JLprenom);
        pTexte.add(JTprenom);

        pTexte.add(JLlogin);
        pTexte.add(JTlogin);

        pTexte.add(JLmdp);
        pTexte.add(JTmdp);

        pTexte.add(JLadresse);
        pTexte.add(JTadresse);

        pTexte.add(JLcp);
        pTexte.add(JTcp);

        pTexte.add(JLtelephone);
        pTexte.add(JTtelephone);

        pTexte.add(JLdateEntree);
        pTexte.add(JTdateEntree);

        pTexte.add(JLprime);
        pTexte.add(JTprime);

        pTexte.add(JLcodeUnite);
        pTexte.add(JTcodeUnite);

        pTexte.add(JLnomUnite);
        pTexte.add(JTnomUnite);

        // Bouton Ajouter
        ajouter = new JButton("Ajouter");
        pBoutons.add(ajouter);
        ajouter.addActionListener(this);

        setDefaultCloseOperation(HIDE_ON_CLOSE);
        setTitle("Ajout d'un visiteur");

        viderChampsAjout();

        addInternalFrameListener(new InternalFrameAdapter() {
            @Override
            public void internalFrameClosing(InternalFrameEvent e) {
                viderChampsAjout();
            }
        });

        pack();
    }

    private void viderChampsAjout() {

        viderText();

        JTlogin.setText("");
        JTmdp.setText("");
        JTcp.setText("");
    }

    @Override
    public void actionPerformed(ActionEvent evt) {

        if (evt.getSource() == ajouter) {

            try {

                // Vérification des champs obligatoires
                if (JTmatricule.getText().trim().isEmpty()
                    || JTnom.getText().trim().isEmpty()
                    || JTprenom.getText().trim().isEmpty()
                    || JTlogin.getText().trim().isEmpty()
                    || JTmdp.getPassword().length == 0
                    || JTadresse.getText().trim().isEmpty()
                    || JTcp.getText().trim().isEmpty()
                    || JTtelephone.getText().trim().isEmpty()
                    || JTdateEntree.getText().trim().isEmpty()
                    || JTprime.getText().trim().isEmpty()
                    || JTcodeUnite.getText().trim().isEmpty()
                    || JTnomUnite.getText().trim().isEmpty()) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Veuillez remplir tous les champs."
                    );
                    return;
                }

                // Vérification du mot de passe
                String mdp = new String(JTmdp.getPassword());

                if (mdp.length() < 8) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Le mot de passe doit contenir au moins 8 caractères."
                    );
                    return;
                }

                // Récupération des données dans l'ordre de la base
                String matricule = JTmatricule.getText().trim();
                String nom = JTnom.getText().trim();
                String prenom = JTprenom.getText().trim();
                String login = JTlogin.getText().trim();
                String adresse = JTadresse.getText().trim();

                String codePostal = JTcp.getText().trim();
                String telephone = JTtelephone.getText().trim();
                String dateEntree = JTdateEntree.getText().trim();

                int prime = Integer.parseInt(JTprime.getText().trim());

                String codeUnite = JTcodeUnite.getText().trim();
                String nomUnite = JTnomUnite.getText().trim();

                // Recherche de la localité
                Localite uneLocalite = LocaliteDao.rechercher(codePostal);

                if (uneLocalite == null) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Ce code postal n'existe pas dans la base de données."
                    );
                    return;
                }

                // Création du visiteur
                Visiteur unVisiteur = new Visiteur(
                    matricule,
                    nom,
                    prenom,
                    login,
                    mdp,
                    adresse,
                    uneLocalite,
                    telephone,
                    dateEntree,
                    prime,
                    codeUnite,
                    nomUnite
                );

                // Enregistrement dans la base
                int resultat = VisiteurDao.ajouterVisiteur(unVisiteur);

                if (resultat > 0) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Visiteur enregistré avec succès !"
                    );

                    viderChampsAjout();

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "L'enregistrement du visiteur a échoué."
                    );
                }

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                    this,
                    "La prime doit être un nombre entier valide."
                );

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                    this,
                    "Erreur lors de l'enregistrement : " + e.getMessage()
                );

                e.printStackTrace();
            }
        }
    }
}



