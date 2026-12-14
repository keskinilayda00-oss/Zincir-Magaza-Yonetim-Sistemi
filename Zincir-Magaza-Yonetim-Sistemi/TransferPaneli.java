import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TransferPaneli extends JPanel {
    private JTable subeStokTablo;
    private DefaultTableModel model;
    private JComboBox<Object> comboKaynak = new JComboBox<>(); 
    private JComboBox<Object> comboHedef = new JComboBox<>();  
    private JComboBox<Urun> comboUrun = new JComboBox<>();
    private JTextField txtMiktar = new JTextField();

    public TransferPaneli() {
        setLayout(new BorderLayout());

        // 1. Üst Kısım: Tablo
        model = new DefaultTableModel(new String[]{"Şube/Depo", "Ürün Adı", "Mevcut Stok"}, 0);
        subeStokTablo = new JTable(model);
        JScrollPane scroll = new JScrollPane(subeStokTablo);
        scroll.setBorder(BorderFactory.createTitledBorder("Şube Bazlı Envanter Takibi"));
        scroll.setPreferredSize(new Dimension(1100, 250));
        add(scroll, BorderLayout.NORTH);

        // 2. Orta Kısım: Form
        JPanel form = new JPanel(new GridLayout(6, 2, 10, 10));
        form.setBorder(BorderFactory.createTitledBorder("Stok Dağıtım ve Transfer Paneli"));
        
        form.add(new JLabel("Kaynak Şube:")); form.add(comboKaynak);
        form.add(new JLabel("Hedef Şube:")); form.add(comboHedef);
        form.add(new JLabel("Ürün Seçiniz:")); form.add(comboUrun);
        form.add(new JLabel("Miktar:")); form.add(txtMiktar);

        JButton btnTransfer = new JButton("Transferi Onayla");
        btnTransfer.setBackground(new Color(255, 204, 153));
        form.add(new JLabel("")); form.add(btnTransfer);
        add(form, BorderLayout.CENTER);

        this.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent e) { verileriYenile(); }
            public void ancestorMoved(javax.swing.event.AncestorEvent e) {}
            public void ancestorRemoved(javax.swing.event.AncestorEvent e) {}
        });

        btnTransfer.addActionListener(e -> {
            try {
                
                String kaynakAd = comboKaynak.getSelectedItem().toString();
                String hedefAd = comboHedef.getSelectedItem().toString();
                Urun seciliUrun = (Urun) comboUrun.getSelectedItem();
                int miktar = Integer.parseInt(txtMiktar.getText());

                if (kaynakAd.equals(hedefAd)) {
                    JOptionPane.showMessageDialog(this, "Aynı şube içinde transfer yapılamaz!");
                    return;
                }

                boolean transferYapildi = false;

                // --- ÖZEL DURUM: ANA DEPO'DAN TRANSFER ---
                if (kaynakAd.equals("ANA DEPO (Genel)")) {
                    if (seciliUrun.getStok() >= miktar) {
                        seciliUrun.setStok(seciliUrun.getStok() - miktar); 
                        hedefStogaEkle(hedefAd, seciliUrun.getAd(), miktar); 
                        transferYapildi = true;
                    } else {
                        JOptionPane.showMessageDialog(this, "Ana Depoda yeterli stok yok!");
                        return;
                    }
                } 
                // --- NORMAL DURUM: ŞUBEDEN ŞUBEYE TRANSFER ---
                else {
                    for (Object[] stok : VeriDeposu.subeStoklari) {
                        if (stok[0].equals(kaynakAd) && stok[1].equals(seciliUrun.getAd())) {
                            int mevcutSubeStogu = (int) stok[2];
                            if (mevcutSubeStogu >= miktar) {
                                stok[2] = mevcutSubeStogu - miktar;
                                hedefStogaEkle(hedefAd, seciliUrun.getAd(), miktar);
                                transferYapildi = true;
                                break;
                            }
                        }
                    }
                }

                if (transferYapildi) {
                    JOptionPane.showMessageDialog(this, "Transfer Tamamlandı!");
                    verileriYenile();
                    txtMiktar.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Kaynakta bu ürün bulunamadı veya yetersiz!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Geçersiz giriş!");
            }
        });
    }

    private void hedefStogaEkle(String subeAd, String urunAd, int miktar) {
        boolean bulundu = false;
        for (Object[] stok : VeriDeposu.subeStoklari) {
            if (stok[0].equals(subeAd) && stok[1].equals(urunAd)) {
                stok[2] = (int) stok[2] + miktar;
                bulundu = true;
                break;
            }
        }
        if (!bulundu) {
            VeriDeposu.subeStoklari.add(new Object[]{subeAd, urunAd, miktar});
        }
    }

    private void verileriYenile() {
        model.setRowCount(0);
        comboKaynak.removeAllItems();
        comboHedef.removeAllItems();
        comboUrun.removeAllItems();



        for (Urun u : VeriDeposu.urunler) {
            model.addRow(new Object[]{"ANA DEPO (Genel)", u.getAd(), u.getStok()});
            comboUrun.addItem(u);
        }

        for (Object[] s : VeriDeposu.subeStoklari) {
            model.addRow(s);
        }

        // 2. Diğer şubeleri ComboBox'lara ekleme
        for (Sube s : VeriDeposu.subeler) {
            comboKaynak.addItem(s);
            comboHedef.addItem(s);
        }
    }
}