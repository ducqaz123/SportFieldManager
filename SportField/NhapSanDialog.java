package SportField;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

class NhapSanDialog extends JDialog {

    private JComboBox<String> loaiSanCombo;
    private JTextField tfID, tfDienTich, tfGia, tfTrangThai;
    private JTextField tfSucChua, tfLoaiCo;           // cho Sân đá bóng
    private JTextField tfLoaiMatSan;                  // cho Tenis
    private JCheckBox cbMaiChe;                       // Tenis + Bóng chuyền
    private JTextField tfMatSan;                      // Bóng chuyền

    private SanTheThao sanMoi = null;

    public NhapSanDialog(JFrame parent) {
        super(parent, "Nhập Thông Tin Sân", true);
        setLayout(new GridLayout(12, 2, 5, 5));
        setSize(400, 500);

        loaiSanCombo = new JComboBox<>(new String[]{"SanDaBong", "SanTenis", "SanBongChuyen"});
        tfID = new JTextField();
        tfDienTich = new JTextField();
        tfGia = new JTextField();
        tfTrangThai = new JTextField();

        tfSucChua = new JTextField();
        tfLoaiCo = new JTextField();
        tfLoaiMatSan = new JTextField();
        cbMaiChe = new JCheckBox("Có Mái Che");
        tfMatSan = new JTextField();

        add(new JLabel("Loại Sân:"));
        add(loaiSanCombo);
        add(new JLabel("ID:"));
        add(tfID);
        add(new JLabel("Diện Tích:"));
        add(tfDienTich);
        add(new JLabel("Giá Thuê:"));
        add(tfGia);
        add(new JLabel("Trạng Thái:"));
        add(tfTrangThai);

        // Các thuộc tính tùy loại sân
        add(new JLabel("Sức Chứa (Đá Bóng):"));
        add(tfSucChua);
        add(new JLabel("Loại Cỏ (Đá Bóng):"));
        add(tfLoaiCo);

        add(new JLabel("Loại Mặt Sân (Tenis):"));
        add(tfLoaiMatSan);
        add(new JLabel("Mái Che (Tenis/Bóng Chuyền):"));
        add(cbMaiChe);

        add(new JLabel("Mặt Sân (Bóng Chuyền):"));
        add(tfMatSan);

        JButton btnOK = new JButton("Lưu");
        btnOK.addActionListener(e -> {
            try {
                String id = tfID.getText();
                double dt = Double.parseDouble(tfDienTich.getText());
                double gia = Double.parseDouble(tfGia.getText());
                String tt = tfTrangThai.getText();
                String loai = (String) loaiSanCombo.getSelectedItem();

                if (loai.equals("SanDaBong")) {
                    int suc = Integer.parseInt(tfSucChua.getText());
                    String co = tfLoaiCo.getText();
                    sanMoi = new SanDaBong(id, dt, suc, co, gia, tt);
                } else if (loai.equals("SanTenis")) {
                    String mat = tfLoaiMatSan.getText();
                    boolean mai = cbMaiChe.isSelected();
                    sanMoi = new SanTenis(id, dt, mat, mai, gia, tt);
                } else if (loai.equals("SanBongChuyen")) {
                    String mat = tfMatSan.getText();
                    boolean mai = cbMaiChe.isSelected();
                    sanMoi = new SanBongChuyen(id, dt, mat, mai, gia, tt);
                }

                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi nhập dữ liệu!");
            }
        });

        add(btnOK);
    }

    public SanTheThao getSan() {
        return sanMoi;
    }
}
