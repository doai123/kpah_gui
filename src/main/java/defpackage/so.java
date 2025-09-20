package defpackage;

/* loaded from: KPAH_225.jar:so.class */
final class so implements gj {
    private im a;
    private final gz b;

    so(im imVar, gz gzVar) {
        this.a = imVar;
        this.b = gzVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.y.size() < 5) {
            this.b.c--;
            if (this.b.c <= 0) {
                this.a.x.removeElement(this.b);
            }
            dq dqVar = new dq(this.b.b);
            dqVar.b = this.b.a;
            this.a.y.addElement(dqVar);
        }
    }
}
