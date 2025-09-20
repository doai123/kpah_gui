package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:ay.class */
public final class ay extends mo {
    private Vector f = new Vector();

    public ay(int i) {
    }

    @Override // defpackage.mo
    public final void a(Vector vector) {
        this.f = vector;
    }

    @Override // defpackage.mo
    public final void b(Vector vector) {
        this.f = vector;
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        super.a(hwVar);
        if (hwVar.cW == 0) {
            return;
        }
        mo.b(hwVar);
        if (hwVar.av == 10) {
            if (this.f.size() > 0) {
                for (int i = 0; i < this.f.size(); i++) {
                    abj.b(0, hwVar, (ap) ((vh) this.f.elementAt(i)), hwVar.cL, hwVar.cM - 15, hwVar.aM, hwVar.bB, 1);
                }
            } else {
                abj.b(0, hwVar, hwVar.ap, hwVar.cL, hwVar.cM - 15, hwVar.aM, hwVar.bB, 1);
            }
        }
        if (hwVar.av >= 13) {
            if (this.f.size() > 0) {
                for (int i2 = 0; i2 < this.f.size(); i2++) {
                    a(hwVar, (vh) this.f.elementAt(i2));
                }
            } else {
                a(hwVar, hwVar.ap);
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }

    private static void a(hw hwVar, vh vhVar) {
        short s = vhVar.cL;
        int i = vhVar.cM - 20;
        int iM = yi.m(3) + 1;
        for (int i2 = 0; i2 < iM; i2++) {
            int iM2 = yi.m(50) + 50;
            abj.b(0, hwVar, (ap) vhVar, s + ((iM2 * yg.b(i2 * 30)) >> 10), i + ((-(iM2 * yg.a(i2 * 30))) >> 10), hwVar.aM, hwVar.bB, yi.m(2));
        }
    }

    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }
}
