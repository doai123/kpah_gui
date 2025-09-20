package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:abl.class */
public final class abl extends mo {
    private boolean f;
    private Vector g = new Vector();

    public abl(boolean z) {
        this.f = z;
    }

    @Override // defpackage.mo
    public final void a(Vector vector) {
        this.g = vector;
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        hwVar.O = (byte) 4;
        if (hwVar.av == 18) {
            hwVar.cW = (byte) 0;
            hwVar.av = (short) 0;
            hwVar.ay = (short) 0;
        } else if (hwVar.av >= 6 && hwVar.av < 18) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 7;
        } else if (hwVar.av == 5 || hwVar.av == 4) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 6;
        } else if (hwVar.av == 3 || hwVar.av == 2) {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 5;
        } else {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 4;
        }
        if (hwVar.av == 3) {
            if (this.f) {
                for (int i = 0; i < this.g.size(); i++) {
                    dl dlVar = new dl(hwVar.cL + mo.d[hwVar.D], hwVar.cM + mo.e[hwVar.D], hwVar, (ap) this.g.elementAt(i), (byte) 4);
                    if (hwVar.aM != 0 && hwVar.aM != 2000000) {
                        dlVar.n[0] = new StringBuffer("-").append(hwVar.aM).toString();
                    }
                    if (hwVar.bB != 0 && hwVar.bB < zp.d.length) {
                        dlVar.n[1] = zp.d[hwVar.bB];
                    }
                    abm.b.addElement(dlVar);
                }
            } else {
                for (int i2 = 0; i2 < this.g.size(); i2++) {
                    abj.a(5, hwVar, (ap) this.g.elementAt(i2), hwVar.cL + mo.d[hwVar.D], hwVar.cM + mo.e[hwVar.D], hwVar.aM, hwVar.bB);
                }
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }

    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }
}
