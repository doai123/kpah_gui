package defpackage;

/* loaded from: KPAH_225.jar:nw.class */
final class nw implements gj {
    private nu a;
    private final int b;
    private final int c;

    nw(nu nuVar, int i, int i2) {
        this.a = nuVar;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.gj
    public final void a() {
        nu.a(this.a, nu.b(this.a, this.b), (this.c % this.a.e) * 18, (this.c / this.a.e) * 18);
    }
}
