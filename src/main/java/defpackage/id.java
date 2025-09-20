package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:id.class */
final class id implements gj {
    final kj a;

    id(kj kjVar) {
        this.a = kjVar;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.g = false;
        Vector vector = new Vector();
        vector.addElement(new s("Mua", new ig(this)));
        vector.addElement(new s("Đặt bid", new vip(this)));
        acv.u.a(vector, 0);
    }
}
