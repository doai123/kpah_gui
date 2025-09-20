package defpackage;

/* loaded from: KPAH_225.jar:wk.class */
final class wk implements gj {
    private nu a;
    private final ql b;
    private final int c;

    wk(nu nuVar, ql qlVar, int i) {
        this.a = nuVar;
        this.b = qlVar;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() {
        nu.a(this.a, this.b.d(), (this.c % this.a.e) * 18, (this.c / this.a.e) * 18);
    }
}
