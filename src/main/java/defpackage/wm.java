package defpackage;

/* loaded from: KPAH_225.jar:wm.class */
final class wm implements gj {
    private wn a;
    private final yc b;
    private final ql c;

    wm(wn wnVar, yc ycVar, ql qlVar) {
        this.a = wnVar;
        this.b = ycVar;
        this.c = qlVar;
    }

    @Override // defpackage.gj
    public final void a() {
        acv.s.t.bs -= this.b.j;
        this.a.a.r.addElement(this.c);
        acv.a("Đã chọn vật phẩm cho thú cưng ăn.", false);
    }
}
