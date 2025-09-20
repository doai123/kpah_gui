package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:bd.class */
public final class bd extends mo {
    private Vector f = new Vector();

    public bd(int i) {
    }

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
        mo.a(hwVar, 0);
        if (hwVar.av == 13) {
            if (this.f.size() > 0) {
                for (int i = 0; i < this.f.size(); i++) {
                    abm.a.addElement(new ya((ap) ((vh) this.f.elementAt(i)), hwVar.cL, hwVar.cM, false));
                }
            } else {
                abm.a.addElement(new ya(hwVar.ap, hwVar.cL, hwVar.cM, false));
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }
}
