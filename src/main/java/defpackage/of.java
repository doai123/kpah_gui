package defpackage;

/* loaded from: KPAH_225.jar:of.class */
final class of implements gj {
    private final int a;

    of(oh ohVar, int i) {
        this.a = i;
    }

    @Override // defpackage.gj
    public final void a() throws NumberFormatException {
        try {
            int i = Integer.parseInt(acv.y.a.e());
            if (i <= 0 || i > sc.l[this.a].a - sc.l[this.a].b) {
                return;
            }
            acv.s.G.a((short) this.a, 1, i);
            acv.g();
        } catch (Exception unused) {
        }
    }
}
