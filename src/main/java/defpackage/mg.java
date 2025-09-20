package defpackage;

/* loaded from: KPAH_225.jar:mg.class */
final class mg implements gj {
    private nu a;
    private final gz b;
    private final int c;

    mg(nu nuVar, gz gzVar, int i) {
        this.a = nuVar;
        this.b = gzVar;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.a(this.b.a, (this.c % this.a.e) * 18, (this.c / this.a.e) * 18);
    }
}
