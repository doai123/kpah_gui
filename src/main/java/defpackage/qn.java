package defpackage;

/* loaded from: KPAH_225.jar:qn.class */
final class qn implements gj {
    private nu a;
    private final int b;

    qn(nu nuVar, int i) {
        this.a = nuVar;
        this.b = i;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.E.elementAt(this.b) instanceof ql) {
            nu.a(this.a, ((ql) this.a.E.elementAt(this.b)).e(), (this.b % this.a.e) * this.a.g, (this.b / this.a.e) * this.a.g);
        } else {
            this.a.a((dq) this.a.E.elementAt(this.b), (this.b % this.a.e) * this.a.g, (this.b / this.a.e) * this.a.g);
        }
    }
}
