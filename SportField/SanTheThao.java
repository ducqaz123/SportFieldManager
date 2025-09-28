package SportField;

abstract class SanTheThao {

    protected String id;
    protected double dienTich;
    protected String trangThai;
    protected double giaSan;

    public SanTheThao(String id, double dienTich, String trangThai, double giaSan) {
        this.id = id;
        this.dienTich = dienTich;
        this.trangThai = trangThai;
        this.giaSan = giaSan;
    }

    public String getId() {
        return id;
    }

    public double getDienTich() {
        return dienTich;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public double getGiaSan() {
        return giaSan;
    }

    public void setTrangThai(String t) {
        this.trangThai = t;
    }

    public abstract Object[] toRow();

    public abstract String getLoaiSan();
}
