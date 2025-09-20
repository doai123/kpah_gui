package defpackage;

/* loaded from: KPAH_225.jar:rc.class */
final class rc implements gj {
    private nu a;
    private final boolean b;
    private final gz c;

    rc(nu nuVar, boolean z, gz gzVar) {
        this.a = nuVar;
        this.b = z;
        this.c = gzVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v74, types: [int] */
    @Override // defpackage.gj
    public final void a() {
        if (this.b) {
            nu.a(this.a, this.c);
        } else {
            byte b = 0;
            int size = this.a.H.size();
            for (int i = 0; i < size; i++) {
                kq kqVar = (kq) this.a.H.elementAt(i);
                if (this.c.a - kqVar.b >= 0 && this.c.a - kqVar.b <= 5) {
                    int size2 = this.a.G.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        gz gzVar = (gz) this.a.G.elementAt(i2);
                        if (gzVar.a - kqVar.b >= 0 && gzVar.a - kqVar.b <= 5) {
                            b += gzVar.c;
                        }
                    }
                    if (b >= kqVar.c) {
                        acv.a("Đã đủ số lượng.");
                        return;
                    }
                }
            }
            boolean z = false;
            int size3 = this.a.G.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size3) {
                    break;
                }
                gz gzVar2 = (gz) this.a.G.elementAt(i3);
                if (gzVar2.a == this.c.a) {
                    gzVar2.c++;
                    z = true;
                    break;
                }
                i3++;
            }
            if (!z) {
                gz gzVar3 = new gz(this.c.a);
                gz.a(this.c, gzVar3);
                gzVar3.c = 1;
                this.a.G.addElement(gzVar3);
            }
            this.c.c--;
            if (this.c.c <= 0) {
                this.a.F.removeElement(this.c);
            }
        }
        nu.d(this.a);
    }
}
