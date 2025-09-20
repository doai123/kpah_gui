package defpackage;

/* loaded from: KPAH_225.jar:cq.class */
final class cq implements gj {
    private bg a;

    cq(bg bgVar) {
        this.a = bgVar;
    }

    @Override // defpackage.gj
    public final void a() {
        acv.g();
        if (!acv.G && bz.b) {
            this.a.n = true;
            bz.b = false;
        }
        abj.aI = abj.aK;
        acv.G = !acv.G;
        acv.a.sizeChanged(0, 0);
        acv.g = false;
    }
}
