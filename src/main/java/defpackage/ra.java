package defpackage;

/* loaded from: KPAH_225.jar:ra.class */
final class ra implements gj {
    private nu a;
    private final gz b;

    ra(nu nuVar, gz gzVar) {
        this.a = nuVar;
        this.b = gzVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.G.size() < 5) {
            this.b.c--;
            if (this.b.c <= 0) {
                this.a.F.removeElement(this.b);
            }
            dq dqVar = new dq(this.b.b);
            dqVar.b = this.b.a;
            this.a.G.addElement(dqVar);
        }
    }
}
