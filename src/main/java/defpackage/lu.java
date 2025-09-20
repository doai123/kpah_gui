package defpackage;

/* loaded from: KPAH_225.jar:lu.class */
final class lu implements gj {
    private nu a;
    private final gz b;
    private final int c;

    lu(nu nuVar, gz gzVar, int i) {
        this.a = nuVar;
        this.b = gzVar;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.b(this.b.a, (this.c % this.a.e) * 18, (this.c / this.a.e) * 18);
    }
}
