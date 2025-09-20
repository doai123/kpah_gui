package defpackage;

/* loaded from: KPAH_225.jar:pt.class */
final class pt implements gj {
    private nu a;
    private final boolean b;

    pt(nu nuVar, boolean z) {
        this.a = nuVar;
        this.b = z;
    }

    @Override // defpackage.gj
    public final void a() {
        if (hw.aT[this.a.d] > 0) {
            this.a.a(this.a.d, this.b);
        } else {
            acv.a("Chưa học kỹ năng này");
        }
    }
}
