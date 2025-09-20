package defpackage;

/* loaded from: KPAH_225.jar:rb.class */
final class rb implements gj {
    private nu a;
    private final short b;
    private final int c;
    private final int d;

    rb(nu nuVar, short s, int i, int i2) {
        this.a = nuVar;
        this.b = s;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.gj
    public final void a() {
        if (nu.V == 0 || nu.V == 2) {
            this.a.a(this.b, this.c, this.d);
        } else {
            this.a.b(this.b, this.c, this.d);
        }
    }
}
