package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:lc.class */
final class lc implements gj {
    final abj a;

    lc(abj abjVar) {
        this.a = abjVar;
    }

    @Override // defpackage.gj
    public final void a() {
        Vector vector = new Vector();
        vector.addElement(new s("Vũ khí", new le(this)));
        vector.addElement(new s("Quần áo", new lk(this)));
        vector.addElement(new s("Tất cả", new od(this)));
        acv.u.a(vector, 3);
    }
}
