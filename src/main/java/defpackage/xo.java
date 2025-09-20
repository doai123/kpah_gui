package defpackage;

import java.util.Random;
import java.util.Vector;

/* loaded from: KPAH_225.jar:xo.class */
public final class xo extends mo {
    private boolean f;
    private Vector g = new Vector();

    public xo(boolean z) {
        this.f = false;
        this.f = z;
    }

    @Override // defpackage.mo
    public final void a(Vector vector) {
        this.g = vector;
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        hwVar.O = (byte) 4;
        mo.a(hwVar, 0);
        if (hwVar.av == 13) {
            int iNextInt = new Random(System.currentTimeMillis()).nextInt() % 20;
            int i = iNextInt;
            int i2 = iNextInt;
            if (hwVar.D == 0 || hwVar.D == 1) {
                i2 = 0;
            } else {
                i = 0;
            }
            if (hwVar.ap != null) {
                if (hwVar.ap.cG == 1) {
                    if (hwVar.bB == 0) {
                        abm.a(hwVar.ap.cL + i, (hwVar.ap.cM - 10) + i2, 11);
                        hwVar.ap.a_();
                    } else if (hwVar.bB == 2) {
                        abm.a(hwVar.ap.cL + i, (hwVar.ap.cM - 10) + i2, 12);
                        hwVar.ap.l();
                    }
                }
                hwVar.ap.u = 2;
            }
            if (this.f) {
                for (int i3 = 0; i3 < this.g.size(); i3++) {
                    kc kcVar = new kc(hwVar.cL, hwVar.cM + 37, (ap) this.g.elementAt(i3), 1, true);
                    if (hwVar.aM != 0 && hwVar.aM != 2000000) {
                        kcVar.n[0] = new StringBuffer("-").append(hwVar.aM).toString();
                    }
                    if (hwVar.bB != 0) {
                        kcVar.n[1] = zp.d[hwVar.bB];
                    }
                    abm.b.addElement(kcVar);
                }
            } else {
                for (int i4 = 0; i4 < this.g.size(); i4++) {
                    ap apVar = (ap) this.g.elementAt(i4);
                    abm.b((apVar.cL - 10) + i, (apVar.cM - 25) + i2, 14);
                    abm.b(apVar.cL + 10 + i, (apVar.cM - 25) + i2, 14);
                    abm.b(apVar.cL + i, ((apVar.cM - 25) - 10) + i2, 14);
                    if (hwVar.aM != 0 && hwVar.aM != 2000000) {
                        acv.s.a(new StringBuffer("-").append(hwVar.aM).toString(), 0, apVar.cL, apVar.cM - 15, -1, -2);
                    }
                    if (hwVar.bB != 0 && hwVar.bB < zp.d.length) {
                        acv.s.a(zp.d[hwVar.bB], 0, apVar.cL, apVar.cM - 15, 2, -2);
                    }
                }
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }

    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }
}
