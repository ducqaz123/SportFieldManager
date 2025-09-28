
package SportField;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class SanTheThaoGUI extends JFrame {
    private ArrayList<SanTheThao> danhSachSan = new ArrayList<>();

    public SanTheThaoGUI() {
        setTitle("Quản Lý Sân Thể Thao");
        setSize(600, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton btnThem = new JButton("Thêm Sân");
        JButton btnDat = new JButton("Đặt Sân");
        JButton btnXoa = new JButton("Xóa Sân");
        JButton btnXemBong = new JButton("Xem Sân Bóng");
        JButton btnXemTenis = new JButton("Xem Sân Tenis");
        JButton btnXemChuyen = new JButton("Xem Sân Bóng Chuyền");
        
        add(btnThem);
        add(btnDat);
        add(btnXoa);
        add(btnXemBong);
        add(btnXemTenis);
        add(btnXemChuyen);
        
        btnThem.addActionListener(e -> nhapSan());
        btnDat.addActionListener(e -> datSan());
        btnXoa.addActionListener(e -> xoaSan());
        btnXemBong.addActionListener(e -> xemDanhSach("SanDaBong"));
        btnXemTenis.addActionListener(e -> xemDanhSach("SanTenis"));
        btnXemChuyen.addActionListener(e -> xemDanhSach("SanBongChuyen"));
    }

    private void nhapSan() {
    NhapSanDialog dialog = new NhapSanDialog(this);
    dialog.setVisible(true);
    SanTheThao san = dialog.getSan();
    if (san != null) {
        danhSachSan.add(san);
        JOptionPane.showMessageDialog(this, "Thêm sân thành công!");
    }
}


    private void datSan() {
        String id = JOptionPane.showInputDialog("Nhập ID sân cần đặt:");
        for (SanTheThao san : danhSachSan) {
            if (san.getId().equals(id)) {
                san.setTrangThai("Đã đặt");
                JOptionPane.showMessageDialog(this, "Đặt thành công!");
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Không tìm thấy sân!");
    }

    private void xoaSan() {
        String id = JOptionPane.showInputDialog("Nhập ID sân cần xóa:");
        danhSachSan.removeIf(san -> san.getId().equals(id));
        JOptionPane.showMessageDialog(this, "Đã xóa nếu tồn tại!");
    }

    private void xemDanhSach(String loai) {
        JFrame frame = new JFrame("Danh Sách " + loai);
        frame.setSize(800, 400);
        frame.setLayout(new BorderLayout());

        ArrayList<SanTheThao> loc = new ArrayList<>();
        for (SanTheThao san : danhSachSan) {
            if (san.getLoaiSan().equals(loai)) {
                loc.add(san);
            }
        }

        String[] columnNames = getColumnNamesForLoai(loai);
        Object[][] data = new Object[loc.size()][columnNames.length];
        for (int i = 0; i < loc.size(); i++) {
            data[i] = loc.get(i).toRow();
        }

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane, BorderLayout.CENTER);

        JButton sortBtn = new JButton("Sắp xếp theo giá giảm dần");
        sortBtn.addActionListener(e -> {
            loc.sort((a, b) -> Double.compare(b.getGiaSan(), a.getGiaSan()));
            for (int i = 0; i < loc.size(); i++) {
                for (int j = 0; j < columnNames.length; j++) {
                    table.setValueAt(loc.get(i).toRow()[j], i, j);
                }
            }
        });

        frame.add(sortBtn, BorderLayout.SOUTH);
        frame.setVisible(true);
    }

    private String[] getColumnNamesForLoai(String loai) {
        switch (loai) {
            case "SanDaBong": return new String[]{"ID", "Diện Tích", "Sức Chứa", "Loại Cỏ", "Giá Thuê", "Trạng Thái"};
            case "SanTenis": return new String[]{"ID", "Diện Tích", "Loại Mặt Sân", "Mái Che", "Giá Thuê", "Trạng Thái"};
            case "SanBongChuyen": return new String[]{"ID", "Diện Tích", "Mặt Sân", "Mái Che", "Giá Thuê", "Trạng Thái"};
            default: return new String[]{};
        }
    }

    public static void main(String[] args) {
        new SanTheThaoGUI().setVisible(true);
    }
}

