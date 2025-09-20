package defpackage;

import java.io.IOException;
import java.util.Vector;

/* loaded from: KPAH_225.jar:op.class */
final class op implements gj {
    private final Vector a;
    private final int b;
    private final Object c;

    op(nu nuVar, Vector vector, int i, Object obj) {
        this.a = vector;
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.a.elementAt(this.b) instanceof ql) {
            acv.s.G.a(((ql) this.c).i, 0, 0);
        } else {
            acv.s.G.a(((ub) this.c).d, 2, 0);
        }
    }
}
