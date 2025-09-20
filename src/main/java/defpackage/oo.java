package defpackage;

/* loaded from: KPAH_225.jar:oo.class */
final class oo implements gj {
    private om a;
    private final aaq b;
    private final int c;
    private final int d;

    oo(om omVar, aaq aaqVar, int i, int i2) {
        this.a = omVar;
        this.b = aaqVar;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.b.d[this.c] > this.a.a.t.bs) {
            acv.a("Không còn đủ tiền");
        } else {
            this.a.a.c(this.d, this.c);
        }
    }
}
