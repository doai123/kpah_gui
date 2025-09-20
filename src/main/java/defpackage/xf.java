package defpackage;

/* loaded from: KPAH_225.jar:xf.class */
final class xf implements gj {
    private wy a;
    private final xv b;
    private final int c;
    private final int d;
    private final xv e;

    xf(wy wyVar, xv xvVar, int i, int i2, xv xvVar2) {
        this.a = wyVar;
        this.b = xvVar;
        this.c = i;
        this.d = i2;
        this.e = xvVar2;
    }

    @Override // defpackage.gj
    public final void a() {
        boolean z = false;
        int size = this.a.a.a.h.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            xv xvVar = (xv) this.a.a.a.h.elementAt(i);
            if (xvVar.o != this.b.o) {
                i++;
            } else if (this.c + xvVar.n + this.d > 300) {
                acv.a("Không được mua nhiều hơn 300 cái.");
                return;
            } else {
                xvVar.n = (short) (xvVar.n + this.d);
                z = true;
            }
        }
        if (!z) {
            xv xvVar2 = new xv();
            xvVar2.o = this.b.o;
            xvVar2.n = (short) this.d;
            this.a.a.a.h.addElement(xvVar2);
        }
        if (this.e.p == 0) {
            acv.s.t.bs -= this.e.r * this.d;
        } else {
            acv.s.t.aW -= this.e.r * this.d;
        }
        acv.a("Đã mua. Món đồ đang ở trong hành trang.");
    }
}
