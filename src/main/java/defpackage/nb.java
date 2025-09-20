package defpackage;

/* loaded from: KPAH_225.jar:nb.class */
final class nb implements gj {
    private nu a;

    nb(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.s();
        if (this.a.d >= yi.f.size()) {
            return;
        }
        if (acv.s.t.s()) {
            acv.a("Hành trang đã đầy.");
            return;
        }
        int i = 0;
        int size = yi.f.size();
        for (int i2 = 0; i2 < size; i2++) {
            xv xvVar = (xv) yi.f.elementAt(i2);
            if (xvVar.g == nu.z && xvVar.q) {
                if (i == this.a.d) {
                    acv.b("Bạn có muốn mua vật phẩm này không ?", new mz(this, (xv) yi.f.elementAt(i2)));
                    return;
                }
                i++;
            }
        }
    }
}
