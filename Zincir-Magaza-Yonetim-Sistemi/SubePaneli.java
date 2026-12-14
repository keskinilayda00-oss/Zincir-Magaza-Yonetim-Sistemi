import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SubePaneli extends JPanel {
    private DefaultTableModel model;
    private JTable tablo;

    public SubePaneli() {
        setLayout(new BorderLayout());
        model = new DefaultTableModel(new String[]{"ID", "Şube Adı", "Konum"}, 0);
        tablo = new JTable(model);
        add(new JScrollPane(tablo), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Şube Yönetimi"));

        JTextField tAd = new JTextField();
        JTextField tKonum = new JTextField();
        JButton btnEkle = new JButton("Şube Ekle");
        JButton btnSil = new JButton("Seçiliyi Sil");

        form.add(new JLabel("Şube Adı:")); form.add(tAd);
        form.add(new JLabel("Konum:")); form.add(tKonum);
        form.add(btnSil); form.add(btnEkle);
        add(form, BorderLayout.SOUTH);

        // EKLEME BUTONU
        btnEkle.addActionListener(e -> {
            if(!tAd.getText().isEmpty()){
                int yeniId = VeriDeposu.subeler.size() + 1;
                Sube s = new Sube(yeniId, tAd.getText(), tKonum.getText());
                VeriDeposu.subeler.add(s);
                model.addRow(new Object[]{s.getId(), s.getAd(), s.getKonum()});
                tAd.setText(""); tKonum.setText("");
            }
        });

        // SİLME BUTONU
        btnSil.addActionListener(e -> {
            int row = tablo.getSelectedRow();
            if(row != -1) {
                VeriDeposu.subeler.remove(row);
                model.removeRow(row);
            }
        });

        // CANLI GÜNCELLEME DİNLEYİCİSİ
        this.addAncestorListener(new javax.swing.event.AncestorListener() {
            @Override
            public void ancestorAdded(javax.swing.event.AncestorEvent e) {
                model.setRowCount(0); 
                for (Sube s : VeriDeposu.subeler) {
                    model.addRow(new Object[]{s.getId(), s.getAd(), s.getKonum()});
                }
            }
            @Override public void ancestorMoved(javax.swing.event.AncestorEvent e) {}
            @Override public void ancestorRemoved(javax.swing.event.AncestorEvent e) {}
        });
    }
}