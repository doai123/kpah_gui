package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:td.class */
public final class td extends mo {
    Image f;
    private Vector g = new Vector();

    public td(int i) {
        acf.b("/skillpublic.sh");
        this.f = acf.a("muabang");
        acf.a();
    }

    @Override // defpackage.mo
    public final void a(Vector vector) {
        this.g = vector;
    }

    @Override // defpackage.mo
    public final void b(Vector vector) {
        this.g = vector;
    }

    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        super.a(hwVar);
        if (hwVar.cW == 0) {
            return;
        }
        mo.d(hwVar);
        if (hwVar.av % 3 == 0) {
            if (this.g.size() > 0) {
                for (int i = 0; i < this.g.size(); i++) {
                    vh vhVar = (vh) this.g.elementAt(i);
                    for (int i2 = 0; i2 < 6; i2++) {
                        abm.b.addElement(new pi(this, (vhVar.cL - 25) + yi.m(50), (vhVar.cM - 25) + yi.m(50)));
                    }
                }
            } else {
                for (int i3 = 0; i3 < 6; i3++) {
                    abm.b.addElement(new pi(this, (hwVar.ap.cL - 25) + yi.m(50), (hwVar.ap.cM - 25) + yi.m(50)));
                }
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }
}
