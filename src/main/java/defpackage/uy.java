package defpackage;

/* loaded from: KPAH_225.jar:uy.class */
final class uy implements gj {
    private im a;
    private final ql b;
    private final int c;

    uy(im imVar, ql qlVar, int i) {
        this.a = imVar;
        this.b = qlVar;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() {
        im.a(this.a, this.b.d(), (this.c % this.a.d) * 18, (this.c / this.a.d) * 18);
    }
}
