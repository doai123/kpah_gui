package defpackage;

/* loaded from: KPAH_225.jar:wp.class */
final class wp implements gj {
    final nu a;
    private final int b;

    wp(nu nuVar, int i) {
        this.a = nuVar;
        this.b = i;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.s();
        if (nu.k(this.a)) {
            return;
        }
        ql qlVar = null;
        int i = 0;
        if (this.b != -1) {
            int size = acv.s.z.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                ql qlVar2 = (ql) acv.s.z.elementAt(i2);
                if (yi.b((int) qlVar2.r).c == this.b) {
                    if (i == this.a.d) {
                        qlVar = qlVar2;
                        break;
                    }
                    i++;
                }
                i2++;
            }
        } else {
            qlVar = (ql) acv.s.z.elementAt(this.a.d);
        }
        ql qlVar3 = qlVar;
        if (acv.s.t.u() >= 42 * acv.s.t.e) {
            nu.a(this.a, "Hành trang đã đầy", (this.a.d % this.a.e) * 18, (this.a.d / this.a.e) * 18);
            return;
        }
        yc ycVarB = yi.b((int) qlVar.r);
        if (ycVarB.j > acv.s.t.bs) {
            nu.a(this.a, "Hết tiền", (this.a.d % this.a.e) * 18, (this.a.d / this.a.e) * 18);
        } else {
            acv.b(ycVarB.i == 0 ? new StringBuffer("Bạn có muốn mua ").append(ycVarB.a).append(", Giá: ").append(ycVarB.j).append("$ không?").toString() : new StringBuffer("Bạn có muốn thuê ").append(ycVarB.a).append(", Giá: ").append(ycVarB.j).append("Lượng không?").toString(), new wo(this, ycVarB, qlVar3));
        }
    }
}
