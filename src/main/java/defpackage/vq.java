package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:vq.class */
final class vq implements gj {
    private final int a;

    vq(nu nuVar, int i) {
        this.a = i;
    }

    @Override // defpackage.gj
    public final void a() {
        Vector vector = new Vector();
        for (int i = 0; i < 2; i++) {
            vector.addElement(new s(new StringBuffer("Phím số ").append(7 + (i * 2)).toString(), new vs(this, i, this.a)));
        }
        acv.u.a(vector, 2);
    }
}
