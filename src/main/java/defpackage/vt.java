package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:vt.class */
final class vt implements gj {
    private vu a;
    private final int b;

    vt(vu vuVar, int i) {
        this.a = vuVar;
        this.b = i;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        acv.g();
        go.a().p(this.b);
        this.a.a.q.removeElementAt(this.a.a.d);
        acv.s.t.br[this.b] = 0;
        acv.w = null;
    }
}
