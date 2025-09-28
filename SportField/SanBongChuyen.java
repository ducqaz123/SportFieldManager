package SportField;

class SanBongChuyen extends SanTheThao {

    private String matSan;
    private boolean maiChe;

    public SanBongChuyen(String id, double dienTich, String matSan, boolean maiChe, double giaSan, String trangThai) {
        super(id, dienTich, trangThai, giaSan);
        this.matSan = matSan;
        this.maiChe = maiChe;
    }

    @Override
    public Object[] toRow() {
        return new Object[]{id, dienTich, matSan, maiChe, giaSan, trangThai};
    }

    public String getLoaiSan() {
        return "SanBongChuyen";
    }
}
