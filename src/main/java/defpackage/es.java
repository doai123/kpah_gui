package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:es.class */
final class es implements gj {
    final nu a;

    es(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() {
        Vector vector = new Vector();
        vector.addElement(new s("Chọn", new ep(this)));
        vector.addElement(new s("Xem thêm", new ez(this)));
        acv.u.a(vector, 0);
    }
}
