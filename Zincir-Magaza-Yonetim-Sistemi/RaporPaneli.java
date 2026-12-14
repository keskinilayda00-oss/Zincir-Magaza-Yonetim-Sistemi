import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RaporPaneli extends JPanel {
    private DefaultTableModel model;

    public RaporPaneli() {
        setLayout(new BorderLayout());
        model = new DefaultTableModel(new String[]{"Şube Adı", "Yapılan Satış Adedi", "Toplam Kazanç (Ciro)"}, 0);
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);

        JButton btnRapor = new JButton("Şube Satış Raporunu Güncelle");
        add(btnRapor, BorderLayout.SOUTH);

        btnRapor.addActionListener(e -> {
            model.setRowCount(0);
            for (Sube s : VeriDeposu.subeler) {
                double subeCiro = 0;
                int satisAdet = 0;
                
                for (Object[] kayit : VeriDeposu.satisKayitlari) {
                    if (kayit[0].equals(s.getAd())) {
                        satisAdet++;
                        subeCiro += (double) kayit[3];
                    }
                }
                model.addRow(new Object[]{s.getAd(), satisAdet, subeCiro + " TL"});
            }
        });
    }
}