package defpackage;

/* loaded from: KPAH_225.jar:cr.class */
final class cr implements gj {
    private bg a;

    cr(bg bgVar) {
        this.a = bgVar;
    }

    @Override // defpackage.gj
    public final void a() {
        acv.g();
        if (!acv.G && bz.b) {
            this.a.n = true;
            bz.b = false;
        }
        abj.aI = (byte) 0;
        acv.G = !acv.G;
        acv.a.sizeChanged(0, 0);
        acv.g = false;
    }
}
