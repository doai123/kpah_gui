package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:bv.class */
public final class bv extends mo {
    private Vector f;
    private boolean g;

    public bv(boolean z) {
        this.g = z;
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
        hwVar.O = (byte) 4;
        if (hwVar.av == 16) {
            hwVar.cW = (byte) 0;
            hwVar.av = (short) 0;
            hwVar.ay = (short) 0;
        } else if (hwVar.av >= 14 && hwVar.av < 16) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 7;
        } else if (hwVar.av == 13 || hwVar.av == 12) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 6;
        } else if (hwVar.av == 11 || hwVar.av == 10) {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 5;
        } else {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 4;
        }
        if (hwVar.av == 9 && this.f != null) {
            if (this.g) {
                for (int i = 0; i < this.f.size(); i++) {
                    kc kcVar = new kc(hwVar.cL, hwVar.cM + 30, (ap) this.f.elementAt(i), 0, true);
                    if (hwVar.aM != 0 && hwVar.aM != 2000000) {
                        kcVar.n[0] = new StringBuffer("-").append(hwVar.aM).toString();
                    }
                    if (hwVar.bB != 0) {
                        kcVar.n[1] = zp.d[hwVar.bB];
                    }
                    abm.b.addElement(kcVar);
                }
            } else {
                if (hwVar.aM == 0) {
                    acv.s.a("MISS", 0, hwVar.ap.cL, hwVar.ap.cM - 15, 1, -2);
                }
                for (int i2 = 0; i2 < this.f.size(); i2++) {
                    dl dlVar = new dl(hwVar.cL + mo.d[hwVar.D], hwVar.cM + mo.e[hwVar.D], hwVar, (ap) this.f.elementAt(i2), (byte) 3);
                    if (hwVar.aM != 0 && hwVar.aM != 2000000) {
                        dlVar.n[0] = new StringBuffer("-").append(hwVar.aM).toString();
                    }
                    if (hwVar.bB != 0 && hwVar.bB < zp.d.length) {
                        dlVar.n[1] = zp.d[hwVar.bB];
                    }
                    abm.b.addElement(dlVar);
                }
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }

    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }
}
