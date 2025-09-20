package defpackage;

/* loaded from: KPAH_225.jar:wn.class */
final class wn implements gj {
    final nu a;
    private final int b;

    wn(nu nuVar, int i) {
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
        acv.b("Bạn có muốn cho thú cưng ăn vật phẩm này không?", new wm(this, yi.b((int) qlVar.r), qlVar));
    }
}
