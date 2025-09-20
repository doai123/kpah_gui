package defpackage;

/* loaded from: KPAH_225.jar:le.class */
final class le implements gj {
    final lc a;

    le(lc lcVar) {
        this.a = lcVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.a.t.bs < this.a.a.t.g(1)) {
            acv.a("Hết tiền");
        } else {
            acv.a(new StringBuffer("Phí sửa chữa là ").append(this.a.a.t.g(1)).append(" ").append(yi.X).toString(), new lg(this), new li(this));
        }
    }
}
