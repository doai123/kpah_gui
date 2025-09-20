package defpackage;

/* loaded from: KPAH_225.jar:vf.class */
final class vf implements gj {
    final im a;
    private final int b;

    vf(im imVar, int i) {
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
        acv.b("Bạn có muốn cho thú cưng ăn vật phẩm này không?", new ww(this, yi.b((int) qlVar.r), qlVar));
    }
}
