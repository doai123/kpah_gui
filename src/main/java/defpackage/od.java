package defpackage;

/* loaded from: KPAH_225.jar:od.class */
final class od implements gj {
    final lc a;

    od(lc lcVar) {
        this.a = lcVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.a.t.bs < this.a.a.t.g(2)) {
            acv.a("Hết tiền");
        } else {
            acv.a(new StringBuffer("Phí sửa chữa là ").append(this.a.a.t.g(2)).append(" ").append(yi.X).toString(), new oe(this), new og(this));
        }
    }
}
