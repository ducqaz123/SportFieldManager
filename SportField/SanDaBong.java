package SportField;

class SanDaBong extends SanTheThao {

    private int sucChua;
    private String loaiCo;

    public SanDaBong(String id, double dienTich, int sucChua, String loaiCo, double giaSan, String trangThai) {
        super(id, dienTich, trangThai, giaSan);
        this.sucChua = sucChua;
        this.loaiCo = loaiCo;
    }

    @Override
    public Object[] toRow() {
        return new Object[]{id, dienTich, sucChua, loaiCo, giaSan, trangThai};
    }

    public String getLoaiSan() {
        return "SanDaBong";
    }
}
