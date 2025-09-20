package defpackage;

/* loaded from: KPAH_225.jar:wx.class */
final class wx implements gj {
    final im a;

    wx(im imVar) {
        this.a = imVar;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.n();
        if (im.k(this.a)) {
            return;
        }
        xv xvVar = (xv) acv.s.z.elementAt(this.a.c);
        boolean z = false;
        int i = 0;
        gz gzVarA = gz.a(xvVar.o);
        if (gzVarA != null) {
            i = gzVarA.c;
            z = true;
        }
        if (!z && acv.s.t.s()) {
            im.a(this.a, "Hành trang đã đầy", (this.a.c % this.a.d) * 18, (this.a.c / this.a.d) * 18);
        } else {
            acv.y.a("Số lượng: ", new wy(this, yi.a(xvVar.o), xvVar, i), 1, 4, true);
            acv.w = acv.y;
        }
    }
}
