package defpackage;

/* loaded from: KPAH_225.jar:ww.class */
final class ww implements gj {
    private vf a;
    private final yc b;
    private final ql c;

    ww(vf vfVar, yc ycVar, ql qlVar) {
        this.a = vfVar;
        this.b = ycVar;
        this.c = qlVar;
    }

    @Override // defpackage.gj
    public final void a() {
        acv.s.t.bs -= this.b.j;
        this.a.a.h.addElement(this.c);
        acv.a("Đã chọn vật phẩm cho thú cưng ăn.", false);
    }
}
