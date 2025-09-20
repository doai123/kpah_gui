package defpackage;

/* loaded from: KPAH_225.jar:sx.class */
final class sx implements gj {
    private im a;
    private final int b;

    sx(im imVar, int i) {
        this.a = imVar;
        this.b = i;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.w.elementAt(this.b) instanceof ql) {
            im.a(this.a, ((ql) this.a.w.elementAt(this.b)).e(), (this.b % this.a.d) * this.a.e, (this.b / this.a.d) * this.a.e);
        } else {
            this.a.a((dq) this.a.w.elementAt(this.b), (this.b % this.a.d) * this.a.e, (this.b / this.a.d) * this.a.e);
        }
    }
}
