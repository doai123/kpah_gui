package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:vl.class */
final class vl implements gj {
    private nu a;
    private final ql b;
    private final int c;

    vl(nu nuVar, ql qlVar, int i) {
        this.a = nuVar;
        this.b = qlVar;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        go.a().f(this.b.i);
        acv.b("Đang bán..", true);
        this.a.q.removeElementAt(this.c);
    }
}
