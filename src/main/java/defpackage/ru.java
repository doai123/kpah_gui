package defpackage;

/* loaded from: KPAH_225.jar:ru.class */
final class ru implements gj {
    final nu a;

    ru(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.s = false;
        if (nu.k(this.a)) {
            return;
        }
        ql qlVar = (ql) acv.s.z.elementAt(this.a.d);
        short s = 0;
        int size = -1;
        if (this.a.r.size() > 0) {
            int size2 = this.a.r.size();
            int i = 0;
            while (true) {
                if (i >= size2) {
                    break;
                }
                if (((ql) this.a.r.elementAt(i)).l == qlVar.l) {
                    s = qlVar.j;
                    size = i;
                    break;
                }
                i++;
            }
        }
        if (size == -1) {
            size = this.a.r.size();
            this.a.r.addElement(qlVar);
        }
        if (s + acv.s.t.br[qlVar.l] >= 999) {
            nu.a(this.a, "MAX: 999", (this.a.d % this.a.e) * 18, (this.a.d / this.a.e) * 18);
            return;
        }
        short s2 = yi.V[qlVar.l].a;
        if (s2 > acv.s.t.bs) {
            nu.a(this.a, "Hết tiền", (this.a.d % this.a.e) * 18, (this.a.d / this.a.e) * 18);
        } else {
            acv.y.a("Số lượng: ", new rs(this, size, s2), 1, 10, true);
            acv.w = acv.y;
        }
    }
}
