package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:xs.class */
public final class xs extends mo {
    private Vector f = new Vector();

    @Override // defpackage.mo
    public final void a(Vector vector) {
        this.f = vector;
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        super.a(hwVar);
        if (hwVar.cW == 0) {
            return;
        }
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
        if (hwVar.av == 9) {
            if (this.f.size() > 0) {
                for (int i = 0; i < this.f.size(); i++) {
                    vh vhVar = (vh) this.f.elementAt(i);
                    abm.b.addElement(new tx(vhVar.cL, vhVar.cM, hwVar.aM));
                }
            } else {
                abm.b.addElement(new tx(hwVar.ap.cL, hwVar.ap.cM, hwVar.aM));
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }

    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }
}
