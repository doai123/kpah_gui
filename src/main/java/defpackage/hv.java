package defpackage;

/* loaded from: KPAH_225.jar:hv.class */
final class hv implements gj {
    private final bz a;
    private final bz b;
    private final ql c;

    hv(bz bzVar, bz bzVar2, ql qlVar) {
        this.a = bzVar;
        this.b = bzVar2;
        this.c = qlVar;
    }

    @Override // defpackage.gj
    public final void a() throws NumberFormatException {
        try {
            int i = Integer.parseInt(this.a.e().trim());
            int i2 = Integer.parseInt(this.b.e().trim());
            if (i < i2) {
                acv.a("Giá bid phải nhỏ hơn giá bán");
            } else {
                acv.b(new StringBuffer("Bạn có muốn đặt bán vật phẩm này với giá ").append(this.a.e().trim()).append("  không?").toString(), new hu(this, this.c, i, i2));
            }
        } catch (Exception e) {
            acv.a("Giá bán không hợp lệ");
        }
    }
}
