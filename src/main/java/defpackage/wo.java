package defpackage;

/* loaded from: KPAH_225.jar:wo.class */
final class wo implements gj {
    private wp a;
    private final yc b;
    private final ql c;

    wo(wp wpVar, yc ycVar, ql qlVar) {
        this.a = wpVar;
        this.b = ycVar;
        this.c = qlVar;
    }

    @Override // defpackage.gj
    public final void a() {
        acv.s.t.bs -= this.b.j;
        this.a.a.r.addElement(this.c);
        acv.a("Đã mua. Món đồ đang ở trong hành trang.", false);
    }
}
