package defpackage;

/* loaded from: KPAH_225.jar:ws.class */
final class ws implements gj {
    final nu a;

    ws(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.s();
        if (nu.k(this.a)) {
            return;
        }
        xv xvVar = (xv) acv.s.z.elementAt(this.a.d);
        boolean z = false;
        int i = 0;
        gz gzVarA = gz.a(xvVar.o);
        if (gzVarA != null) {
            i = gzVarA.c;
            z = true;
        }
        if (!z && acv.s.t.s()) {
            nu.a(this.a, "Hành trang đã đầy", (this.a.d % this.a.e) * 18, (this.a.d / this.a.e) * 18);
        } else {
            acv.y.a("Số lượng: ", new wq(this, yi.a(xvVar.o), xvVar, i), 1, 4, true);
            acv.w = acv.y;
        }
    }
}
