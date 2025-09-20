package defpackage;

/* loaded from: KPAH_225.jar:qr.class */
final class qr implements gj {
    final nu a;

    qr(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.d < this.a.E.size()) {
            acv.b("Bạn có muốn mua không ?", new qp(this));
        }
    }
}
