package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:jn.class */
final class jn implements gj {
    final kj a;

    jn(kj kjVar) {
        this.a = kjVar;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.g = false;
        Vector vector = new Vector();
        vector.addElement(new s("Mua", new jq(this)));
        vector.addElement(new s("Bid", new jp(this)));
        acv.u.a(vector, 0);
    }
}
