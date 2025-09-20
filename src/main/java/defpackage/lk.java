package defpackage;

/* loaded from: KPAH_225.jar:lk.class */
final class lk implements gj {
    final lc a;

    lk(lc lcVar) {
        this.a = lcVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.a.t.bs < this.a.a.t.g(0)) {
            acv.a("Hết tiền");
        } else {
            acv.a(new StringBuffer("Phí sửa chữa là ").append(this.a.a.t.g(0)).append(" ").append(yi.X).toString(), new os(this), new ob(this));
        }
    }
}
