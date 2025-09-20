package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:bj.class */
final class bj implements gj {
    final act a;

    bj(act actVar) {
        this.a = actVar;
    }

    @Override // defpackage.gj
    public final void a() {
        Vector vector = new Vector();
        if (act.a(this.a) != 0) {
            vector.addElement(new s("Đóng tab", new bn(this)));
        }
        vector.addElement(new s("Đóng", new bo(this)));
        acv.u.a(vector, 0);
    }
}
