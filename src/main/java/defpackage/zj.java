package defpackage;

/* loaded from: KPAH_225.jar:zj.class */
final class zj implements gj {
    private im a;

    zj(im imVar) {
        this.a = imVar;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.n();
        if (this.a.c >= yi.f.size()) {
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
            if (xvVar.g == im.u && xvVar.q) {
                if (i == this.a.c) {
                    acv.b("Bạn có muốn mua vật phẩm này không ?", new zi(this, (xv) yi.f.elementAt(i2)));
                    return;
                }
                i++;
            }
        }
    }
}
