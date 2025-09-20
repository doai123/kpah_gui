package defpackage;

/* loaded from: KPAH_225.jar:xa.class */
final class xa implements gj {
    private wz a;
    private final yc b;
    private final ql c;

    xa(wz wzVar, yc ycVar, ql qlVar) {
        this.a = wzVar;
        this.b = ycVar;
        this.c = qlVar;
    }

    @Override // defpackage.gj
    public final void a() {
        acv.s.t.bs -= this.b.j;
        this.a.a.h.addElement(this.c);
        acv.a("Đã mua. Món đồ đang ở trong hành trang.", false);
    }
}
