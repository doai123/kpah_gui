package defpackage;

/* loaded from: KPAH_225.jar:jh.class */
final class jh implements gj {
    final jg a;
    private final ql b;

    jh(jg jgVar, ql qlVar) {
        this.a = jgVar;
        this.b = qlVar;
    }

    @Override // defpackage.gj
    public final void a() {
        acv.y.a("Nhập giá", new iq(this, this.b), 3, 10, true);
        acv.w = acv.y;
    }
}
