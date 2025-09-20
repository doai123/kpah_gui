package defpackage;

/* loaded from: KPAH_225.jar:rf.class */
final class rf implements gj {
    private nu a;
    private final gz b;
    private final int c;
    private final int d;

    rf(nu nuVar, gz gzVar, int i, int i2) {
        this.a = nuVar;
        this.b = gzVar;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.gj
    public final void a() {
        if (nu.W == 0 || nu.W == 2) {
            this.a.a(this.b.a, this.c, this.d);
        } else {
            this.a.b(this.b.a, this.c, this.d);
        }
    }
}
