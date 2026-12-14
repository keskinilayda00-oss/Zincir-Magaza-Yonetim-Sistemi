import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PersonelPaneli extends JPanel {
    private DefaultTableModel model;
    private JTable tablo;
    private JComboBox<Sube> comboSube = new JComboBox<>();

    public PersonelPaneli() {
        setLayout(new BorderLayout());
        model = new DefaultTableModel(new String[]{"Ad Soyad", "Görev", "Bağlı Şube"}, 0);
        tablo = new JTable(model);
        add(new JScrollPane(tablo), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Personel Yönetimi"));

        JTextField tAd = new JTextField();
        JTextField tGorev = new JTextField();
        JButton btnEkle = new JButton("Personel Kaydet");
        JButton btnSil = new JButton("İşten Çıkar (Sil)");

        form.add(new JLabel("Ad Soyad:")); form.add(tAd);
        form.add(new JLabel("Görev:")); form.add(tGorev);
        form.add(new JLabel("Çalıştığı Şube:")); form.add(comboSube);
        form.add(btnSil); form.add(btnEkle);
        add(form, BorderLayout.SOUTH);

        // EKLEME BUTONU
        btnEkle.addActionListener(e -> {
            if(!tAd.getText().isEmpty() && comboSube.getSelectedItem() != null) {
                String[] p = {tAd.getText(), tGorev.getText(), comboSube.getSelectedItem().toString()};
                VeriDeposu.personeller.add(p);
                model.addRow(p);
                tAd.setText(""); tGorev.setText("");
            }
        });

        // SİLME BUTONU
        btnSil.addActionListener(e -> {
            int row = tablo.getSelectedRow();
            if(row != -1) {
                VeriDeposu.personeller.remove(row);
                model.removeRow(row);
            }
        });

        // CANLI GÜNCELLEME DİNLEYİCİSİ
        this.addAncestorListener(new javax.swing.event.AncestorListener() {
            @Override
            public void ancestorAdded(javax.swing.event.AncestorEvent e) {
                // 1. Tabloyu Güncelle
                model.setRowCount(0);
                for (String[] p : VeriDeposu.personeller) {
                    model.addRow(p);
                }
                // 2. Şube Listesini Güncelle
                comboSube.removeAllItems();
                for (Sube s : VeriDeposu.subeler) {
                    comboSube.addItem(s);
                }
            }
            @Override public void ancestorMoved(javax.swing.event.AncestorEvent e) {}
            @Override public void ancestorRemoved(javax.swing.event.AncestorEvent e) {}
        });
    }
}