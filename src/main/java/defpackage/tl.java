package defpackage;

/* loaded from: KPAH_225.jar:tl.class */
final class tl implements gj {
    private im a;
    private final boolean b;

    tl(im imVar, boolean z) {
        this.a = imVar;
        this.b = z;
    }

    @Override // defpackage.gj
    public final void a() {
        if (hw.aT[this.a.c] > 0) {
            this.a.a(this.a.c, this.b);
        } else {
            acv.a("Chưa học kỹ năng này");
        }
    }
}
