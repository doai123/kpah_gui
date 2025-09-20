package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:ak.class */
final class ak implements gj {
    private gv a;

    ak(gv gvVar) {
        this.a = gvVar;
    }

    @Override // defpackage.gj
    public final void a() {
        Vector vector = new Vector();
        if (this.a.f.size() > 0) {
            xl xlVar = (xl) this.a.f.elementAt(gv.b(this.a));
            if (xlVar.d == 0) {
                vector.addElement(this.a.h);
            } else if (xlVar.d == 2 || xlVar.d == 3) {
                vector.addElement(this.a.i);
            }
            acv.u.a(vector, 0);
        }
    }
}
