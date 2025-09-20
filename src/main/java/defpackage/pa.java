package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:pa.class */
final class pa implements gj {
    final hr a;

    pa(hr hrVar) {
        this.a = hrVar;
    }

    @Override // defpackage.gj
    public final void a() {
        Vector vector = new Vector();
        vector.addElement(new s("Bỏ vào", new oy(this)));
        vector.addElement(new s("Thông tin", new ov(this)));
        acv.u.a(vector, 3);
        acv.w = null;
    }
}
