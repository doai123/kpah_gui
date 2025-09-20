package defpackage;

/* loaded from: KPAH_225.jar:ng.class */
final class ng implements gj {
    private nu a;
    private final gz b;

    ng(nu nuVar, gz gzVar) {
        this.a = nuVar;
        this.b = gzVar;
    }

    @Override // defpackage.gj
    public final void a() {
        this.b.c--;
        if (this.b.c <= 0) {
            this.a.G.removeElement(this.b);
        }
        boolean z = false;
        int size = this.a.F.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            gz gzVar = (gz) this.a.F.elementAt(i);
            if (gzVar.a == this.b.a) {
                gzVar.c++;
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            new gz(this.b.a).c = 1;
            this.a.F.addElement(this.b);
        }
        this.a.c(-1);
    }
}
