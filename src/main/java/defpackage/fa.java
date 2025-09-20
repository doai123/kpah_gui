package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:fa.class */
public final class fa extends mo {
    private boolean f;
    private byte g;
    private Vector h = new Vector();

    public fa(byte b, boolean z, byte b2) {
        this.f = false;
        this.f = z;
        this.g = b2;
    }

    @Override // defpackage.mo
    public final void a(Vector vector) {
        this.h = vector;
    }

    @Override // defpackage.mo
    public final void b(Vector vector) {
        this.h = vector;
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        super.a(hwVar);
        if (hwVar.cW == 0) {
            return;
        }
        mo.b(hwVar);
        if (hwVar.av == 10) {
            for (int i = 0; i < this.h.size(); i++) {
                abj.b(0, hwVar, (ap) this.h.elementAt(i), hwVar.cL, hwVar.cM - 15, hwVar.aM, hwVar.bB, this.g);
            }
        }
        if (this.f && hwVar.av == 14) {
            if (this.h.size() > 0) {
                abm.b.addElement(new xr(this.h, hwVar));
            } else {
                Vector vector = new Vector();
                vector.addElement(hwVar.ap);
                abm.b.addElement(new xr(vector, hwVar));
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }

    @Override // defpackage.mo
    public final void a(bb bbVar) {
        if (this.h == null || this.h.size() <= 0) {
            abj.b(0, bbVar, bbVar.e, bbVar.cL, bbVar.cM - 15, 0, (byte) 0, this.g);
        } else {
            for (int i = 0; i < this.h.size(); i++) {
                abj.b(0, bbVar, (ap) this.h.elementAt(i), bbVar.cL, bbVar.cM - 15, 0, (byte) 0, this.g);
            }
        }
        bbVar.i = (short) (bbVar.i + 1);
    }
}
