package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:om.class */
final class om implements gj {
    final abj a;

    om(abj abjVar) {
        this.a = abjVar;
    }

    @Override // defpackage.gj
    public final void a() {
        aaq aaqVarC = yi.c();
        if (aaqVarC != null) {
            Vector vector = new Vector();
            for (int i = 0; i < aaqVarC.a.length; i++) {
                int i2 = i;
                vector.addElement(new s(yi.ae[aaqVarC.a[i2]], new oo(this, aaqVarC, i2, aaqVarC.a[i2])));
            }
            acv.u.a(vector, 3);
        }
    }
}
