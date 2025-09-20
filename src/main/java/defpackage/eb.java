package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:eb.class */
final class eb implements gj {
    final po a;

    eb(po poVar) {
        this.a = poVar;
    }

    @Override // defpackage.gj
    public final void a() {
        Vector vector = new Vector();
        vector.addElement(new s("Bỏ vào", new dx(this)));
        if (!acv.K) {
            vector.addElement(new s("Thông tin", new dw(this)));
        }
        acv.u.a(vector, 3);
        acv.w = null;
    }
}
