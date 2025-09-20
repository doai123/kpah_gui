package defpackage;

/* loaded from: KPAH_225.jar:zc.class */
final class zc implements gj {
    private im a;
    private final gz b;

    zc(im imVar, gz gzVar) {
        this.a = imVar;
        this.b = gzVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.y.size() < 6) {
            if (this.a.a(false) >= 0) {
                acv.a("Nguyên liệu đã đủ số lượng.");
                return;
            }
            this.b.c--;
            if (this.b.c <= 0) {
                this.a.x.removeElement(this.b);
            }
            gz gzVar = new gz(this.b.b);
            gzVar.a = this.b.a;
            this.a.y.addElement(gzVar);
        }
        boolean z = false;
        int size = this.a.y.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            gz gzVar2 = (gz) this.a.y.elementAt(i);
            if (gzVar2.a == this.b.a) {
                gzVar2.c++;
                z = true;
                break;
            }
            i++;
        }
        for (int i2 = 0; i2 < size; i2++) {
            gz gzVar3 = (gz) this.a.y.elementAt(i2);
            if (gzVar3.c == 0) {
                this.a.y.removeElement(gzVar3);
            }
        }
        if (z) {
            return;
        }
        gz gzVar4 = new gz(this.b.a);
        gz.a(this.b, gzVar4);
        gzVar4.c = 1;
        this.a.y.addElement(gzVar4);
    }
}
