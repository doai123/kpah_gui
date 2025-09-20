package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:in.class */
final class in implements gj {
    final kj a;
    private final Vector b;

    in(kj kjVar, Vector vector) {
        this.a = kjVar;
        this.b = vector;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.g = false;
        Vector vector = new Vector();
        if (kj.h > 0) {
            vector.addElement(new s("Rút tiền", new ip(this)));
        }
        if (this.b.size() > 0 && this.a.d >= 0) {
            vector.addElement(new s("Bỏ vào hành trang", new ib(this)));
        }
        acv.u.a(vector, 2);
    }
}
