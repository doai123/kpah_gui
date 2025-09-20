package defpackage;

/* loaded from: KPAH_225.jar:ni.class */
final class ni implements gj {
    private nu a;
    private final gz b;

    ni(nu nuVar, gz gzVar) {
        this.a = nuVar;
        this.b = gzVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.G.size() < 6) {
            if (this.a.a(false) >= nu.M) {
                acv.a("Nguyên liệu đã đủ số lượng.");
                return;
            }
            this.b.c--;
            if (this.b.c <= 0) {
                this.a.F.removeElement(this.b);
            }
            gz gzVar = new gz(this.b.b);
            gzVar.a = this.b.a;
            this.a.G.addElement(gzVar);
        }
        boolean z = false;
        int size = this.a.G.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            gz gzVar2 = (gz) this.a.G.elementAt(i);
            if (gzVar2.a == this.b.a) {
                gzVar2.c++;
                z = true;
                break;
            }
            i++;
        }
        for (int i2 = 0; i2 < size; i2++) {
            gz gzVar3 = (gz) this.a.G.elementAt(i2);
            if (gzVar3.c == 0) {
                this.a.G.removeElement(gzVar3);
            }
        }
        if (z) {
            return;
        }
        gz gzVar4 = new gz(this.b.a);
        gz.a(this.b, gzVar4);
        gzVar4.c = 1;
        this.a.G.addElement(gzVar4);
    }
}
