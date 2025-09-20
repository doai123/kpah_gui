package defpackage;

/* loaded from: KPAH_225.jar:wz.class */
final class wz implements gj {
    final im a;
    private final int b;

    wz(im imVar, int i) {
        this.a = imVar;
        this.b = i;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.n();
        if (im.k(this.a)) {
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
                    if (i == this.a.c) {
                        qlVar = qlVar2;
                        break;
                    }
                    i++;
                }
                i2++;
            }
        } else {
            qlVar = (ql) acv.s.z.elementAt(this.a.c);
        }
        ql qlVar3 = qlVar;
        if (acv.s.t.u() >= 42 * acv.s.t.e) {
            im.a(this.a, "Hành trang đã đầy", (this.a.c % this.a.d) * 18, (this.a.c / this.a.d) * 18);
            return;
        }
        yc ycVarB = yi.b((int) qlVar.r);
        if (ycVarB.j > acv.s.t.bs) {
            im.a(this.a, "Hết tiền", (this.a.c % this.a.d) * 18, (this.a.c / this.a.d) * 18);
        } else {
            acv.b(ycVarB.i == 0 ? new StringBuffer("Bạn có muốn mua ").append(ycVarB.a).append(", Giá: ").append(ycVarB.j).append("$ không?").toString() : new StringBuffer("Bạn có muốn thuê ").append(ycVarB.a).append(", Giá: ").append(ycVarB.j).append("Lượng không?").toString(), new xa(this, ycVarB, qlVar3));
        }
    }
}
