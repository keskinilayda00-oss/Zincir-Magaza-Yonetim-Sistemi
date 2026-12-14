import javax.swing.*;

public class AnaEkran extends JFrame {
    public AnaEkran() {
        setTitle("Zincir Mağaza Yönetim Sistemi v2.0");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

      
        JTabbedPane sekmeler = new JTabbedPane();

        
        sekmeler.addTab("Ürünler", new UrunPaneli());
        sekmeler.addTab("Şubeler", new SubePaneli());
        sekmeler.addTab("Transferler", new TransferPaneli());
        sekmeler.addTab("Personeller", new PersonelPaneli());
        sekmeler.addTab("Satış Ekranı", new SatisPaneli());
        sekmeler.addTab("Rapor", new RaporPaneli());

        add(sekmeler);
    }

    public static void main(String[] args) {
        
        VeriDeposu.ornekVerileriYukle();

        
        try { 
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); 
        } catch(Exception e) {
            e.printStackTrace();
        }

      
        SwingUtilities.invokeLater(() -> {
            new AnaEkran().setVisible(true);
        });
    }
}