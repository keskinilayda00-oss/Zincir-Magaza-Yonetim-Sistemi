import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UrunPaneli extends JPanel {
    private DefaultTableModel model;
    private JTable tablo;

    public UrunPaneli() {
        setLayout(new BorderLayout());
        
        // Tablo Sütunları
        String[] kolonlar = {"ID", "Ürün Adı", "Fiyat", "Stok"};
        model = new DefaultTableModel(kolonlar, 0);
        tablo = new JTable(model);
        add(new JScrollPane(tablo), BorderLayout.CENTER);

        // Alt Kısım: Form
        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Ürün Yönetimi"));

        JTextField txtAd = new JTextField();
        JTextField txtFiyat = new JTextField();
        JTextField txtStok = new JTextField();
        JButton btnEkle = new JButton("Yeni Ürün Ekle");
        JButton btnSil = new JButton("Seçili Ürünü Sil");

        form.add(new JLabel("Ürün Adı:")); form.add(txtAd);
        form.add(new JLabel("Birim Fiyat:")); form.add(txtFiyat);
        form.add(new JLabel("Başlangıç Stoğu:")); form.add(txtStok);
        form.add(btnSil); form.add(btnEkle);
        
        add(form, BorderLayout.SOUTH);

        // 1. EKLEME BUTONU İŞLEVİ
        btnEkle.addActionListener(e -> {
            try {
                int yeniId = VeriDeposu.urunler.size() + 1;
                String ad = txtAd.getText();
                double fiyat = Double.parseDouble(txtFiyat.getText());
                int stok = Integer.parseInt(txtStok.getText());

                Urun yeniUrun = new Urun(yeniId, ad, fiyat, stok);
                VeriDeposu.urunler.add(yeniUrun);
                
                model.addRow(new Object[]{yeniId, ad, fiyat, stok});
                
                txtAd.setText(""); txtFiyat.setText(""); txtStok.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lütfen sayısal değerleri kontrol edin!");
            }
        });

        // 2. SİLME BUTONU İŞLEVİ
        btnSil.addActionListener(e -> {
            int row = tablo.getSelectedRow();
            if (row != -1) {
                VeriDeposu.urunler.remove(row);
                model.removeRow(row);
            } else {
                JOptionPane.showMessageDialog(this, "Silmek için bir satır seçin!");
            }
        });

        // 3. GÜNCELLEME KODU 

        this.addAncestorListener(new javax.swing.event.AncestorListener() {
            @Override
            public void ancestorAdded(javax.swing.event.AncestorEvent e) {
                
                model.setRowCount(0); 
                for (Urun u : VeriDeposu.urunler) {
                    model.addRow(new Object[]{u.getId(), u.getAd(), u.getFiyat(), u.getStok()});
                }
            }
            @Override
            public void ancestorMoved(javax.swing.event.AncestorEvent e) {}
            @Override
            public void ancestorRemoved(javax.swing.event.AncestorEvent e) {}
        });
    }
}