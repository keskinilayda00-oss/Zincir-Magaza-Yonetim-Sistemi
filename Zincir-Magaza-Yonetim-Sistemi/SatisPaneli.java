import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SatisPaneli extends JPanel {
    private JTable urunBilgiTablo;
    private DefaultTableModel urunModel;
    private JComboBox<Object> comboSubeler = new JComboBox<>(); 
    private JComboBox<Urun> comboUrunler = new JComboBox<>();
    private JTextField tAdet = new JTextField();
    private JTextField tIndirim = new JTextField("0");
    private DefaultTableModel sepetModel;

    public SatisPaneli() {
        setLayout(new BorderLayout());

        // 1. ÜST KISIM: Tablo
        urunModel = new DefaultTableModel(new String[]{"Şube/Depo", "Ürün Adı", "Kalan Stok", "Birim Fiyat"}, 0);
        urunBilgiTablo = new JTable(urunModel);
        add(new JScrollPane(urunBilgiTablo), BorderLayout.NORTH);

        // 2. ORTA KISIM: Sepet
        sepetModel = new DefaultTableModel(new String[]{"Satış Noktası", "Ürün", "Adet", "Toplam Tutar"}, 0);
        add(new JScrollPane(new JTable(sepetModel)), BorderLayout.CENTER);

        // 3. ALT KISIM: Form
        JPanel formAlt = new JPanel(new GridLayout(6, 2, 5, 5));
        formAlt.setBorder(BorderFactory.createTitledBorder("Satış İşlemi"));
        
        formAlt.add(new JLabel("Satış Yapılan Şube/Depo:")); formAlt.add(comboSubeler);
        formAlt.add(new JLabel("Ürün Seçiniz:")); formAlt.add(comboUrunler);
        formAlt.add(new JLabel("Adet:")); formAlt.add(tAdet);
        formAlt.add(new JLabel("İndirim Oranı (%):")); formAlt.add(tIndirim);
        
        JButton btnSat = new JButton("Satışı Onayla ve Stoktan Düş");
        btnSat.setBackground(new Color(173, 216, 230));
        formAlt.add(new JLabel("")); formAlt.add(btnSat);
        add(formAlt, BorderLayout.SOUTH);

        this.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent e) { verileriYenile(); }
            public void ancestorMoved(javax.swing.event.AncestorEvent e) {}
            public void ancestorRemoved(javax.swing.event.AncestorEvent e) {}
        });

        btnSat.addActionListener(e -> {
            try {
                String seciliSubeAd = comboSubeler.getSelectedItem().toString();
                Urun seciliUrun = (Urun) comboUrunler.getSelectedItem();
                int adet = Integer.parseInt(tAdet.getText());
                double indirim = Double.parseDouble(tIndirim.getText());

                boolean satisBasarili = false;
                double toplamTutar = (seciliUrun.getFiyat() * adet) * (1 - indirim/100);

                // --- DURUM 1: ANA DEPO'DAN SATIŞ ---
                if (seciliSubeAd.equals("ANA DEPO (Genel)")) {
                    if (seciliUrun.getStok() >= adet) {
                        seciliUrun.setStok(seciliUrun.getStok() - adet);
                        satisBasarili = true;
                    } else {
                        JOptionPane.showMessageDialog(this, "Ana Depoda yeterli stok yok!");
                    }
                } 
                // --- DURUM 2: ŞUBEDEN SATIŞ ---
                else {
                    for (Object[] stok : VeriDeposu.subeStoklari) {
                        if (stok[0].equals(seciliSubeAd) && stok[1].equals(seciliUrun.getAd())) {
                            int mevcutStok = (int) stok[2];
                            if (mevcutStok >= adet) {
                                stok[2] = mevcutStok - adet;
                                satisBasarili = true;
                                break;
                            }
                        }
                    }
                    if (!satisBasarili) JOptionPane.showMessageDialog(this, "Bu şubede yeterli stok bulunamadı!");
                }

                if (satisBasarili) {
                    VeriDeposu.toplamCiro += toplamTutar;
                    VeriDeposu.satisKayitlari.add(new Object[]{seciliSubeAd, seciliUrun.getAd(), adet, toplamTutar});
                    sepetModel.addRow(new Object[]{seciliSubeAd, seciliUrun.getAd(), adet, toplamTutar});
                    JOptionPane.showMessageDialog(this, "Satış Tamamlandı!");
                    verileriYenile();
                }

            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Hatalı Giriş!"); }
        });
    }

    private void verileriYenile() {
        urunModel.setRowCount(0);
        comboUrunler.removeAllItems();
        comboSubeler.removeAllItems();

        // Ürünleri ve Ana Depo Bilgisini Ekle
        for (Urun u : VeriDeposu.urunler) {
            urunModel.addRow(new Object[]{"ANA DEPO (Genel)", u.getAd(), u.getStok(), u.getFiyat() + " TL"});
            comboUrunler.addItem(u);
        }

        // Şube Stoklarını Tabloya Ekle
        for (Object[] s : VeriDeposu.subeStoklari) {
            urunModel.addRow(new Object[]{s[0], s[1], s[2], "Şube Fiyatı"}); 
        }

        // Şubeleri ComboBox'a Ekle 
        comboSubeler.addItem("ANA DEPO (Genel)");
        for (Sube s : VeriDeposu.subeler) {
           
            if(!s.getAd().equals("ANA DEPO (Genel)")) {
                comboSubeler.addItem(s);
            }
        }
    }
}