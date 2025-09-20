package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:sl.class */
final class sl implements gj {
    private im a;
    private final boolean b;
    private final gz c;

    sl(im imVar, boolean z, gz gzVar) {
        this.a = imVar;
        this.b = z;
        this.c = gzVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v70, types: [int] */
    @Override // defpackage.gj
    public final void a() {
        if (this.b) {
            im.a(this.a, this.c);
        } else {
            byte b = 0;
            Vector vector = null;
            int size = vector.size();
            for (int i = 0; i < size; i++) {
                Vector vector2 = null;
                kq kqVar = (kq) vector2.elementAt(i);
                if (this.c.a - kqVar.b >= 0 && this.c.a - kqVar.b <= 5) {
                    int size2 = this.a.y.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        gz gzVar = (gz) this.a.y.elementAt(i2);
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
            int size3 = this.a.y.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size3) {
                    break;
                }
                gz gzVar2 = (gz) this.a.y.elementAt(i3);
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
                this.a.y.addElement(gzVar3);
            }
            this.c.c--;
            if (this.c.c <= 0) {
                this.a.x.removeElement(this.c);
            }
        }
        im.d(this.a);
    }
}
