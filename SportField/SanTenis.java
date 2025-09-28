package SportField;

class SanTenis extends SanTheThao {

    private String loaiMatSan;
    private boolean maiChe;

    public SanTenis(String id, double dienTich, String loaiMatSan, boolean maiChe, double giaSan, String trangThai) {
        super(id, dienTich, trangThai, giaSan);
        this.loaiMatSan = loaiMatSan;
        this.maiChe = maiChe;
    }

    @Override
    public Object[] toRow() {
        return new Object[]{id, dienTich, loaiMatSan, maiChe, giaSan, trangThai};
    }

    public String getLoaiSan() {
        return "SanTenis";
    }
}
