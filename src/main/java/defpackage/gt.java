package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:gt.class */
public final class gt extends di {
    private Vector n;
    private Vector o;
    private int[] p = {0, 30, 60, 90, 120, 150, 180, 210, 240, 270, 300, 330};

    public gt(int i, int i2, Vector vector) {
        this.n = new Vector();
        this.n = new Vector();
        this.o = new Vector();
        this.o = vector;
        for (int i3 = 0; i3 < this.p.length; i3++) {
            this.n.addElement(new gp(this, i, i2, this.p[i3]));
        }
    }

    @Override // defpackage.di
    public final void a() {
        for (int i = 0; i < this.n.size(); i++) {
            gp gpVar = (gp) this.n.elementAt(i);
            if (gpVar != null) {
                if (gpVar.a != gpVar.c) {
                    if (((gpVar.c - gpVar.a) >> 1) == 0) {
                        gpVar.a = gpVar.c;
                    } else {
                        gpVar.a += (gpVar.c - gpVar.a) >> 1;
                    }
                }
                if (gpVar.b != gpVar.d) {
                    if (((gpVar.d - gpVar.b) >> 1) == 0) {
                        gpVar.b = gpVar.d;
                    } else {
                        gpVar.b += (gpVar.d - gpVar.b) >> 1;
                    }
                }
                if (gpVar.a == gpVar.c && gpVar.b == gpVar.d) {
                    gpVar.e = true;
                }
                if (gpVar.e) {
                    for (int i2 = 0; i2 < 5; i2++) {
                        abm.a((gpVar.a + yi.m(10)) - 5, (gpVar.b + yi.m(10)) - 10, 28);
                    }
                } else {
                    abm.a(gpVar.a, gpVar.b, 15);
                    abm.a(gpVar.a, gpVar.b, 49);
                }
                if (gpVar.e) {
                    this.n.removeElement(gpVar);
                }
            }
        }
        if (this.n.size() == 0) {
            this.i = true;
            for (int i3 = 0; i3 < this.o.size(); i3++) {
                ap apVar = (ap) this.o.elementAt(i3);
                if (apVar != null) {
                    int i4 = apVar.J;
                    apVar.l();
                    if (i4 > 0) {
                        acv.s.a(new StringBuffer("-").append(i4).toString(), 0, apVar.cL, (apVar.cM + apVar.H) - 15, 1, -2);
                    } else {
                        acv.s.a("MISS", 0, apVar.cL, (apVar.cM + apVar.H) - 15, 1, -2);
                    }
                }
            }
        }
    }
}
