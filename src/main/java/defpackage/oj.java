package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:oj.class */
final class oj implements gj {
    private nu a;
    private final ql b;

    oj(nu nuVar, ql qlVar) {
        this.a = nuVar;
        this.b = qlVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.b.F) {
            nu.a(this.a, this.b.a(false), ((this.a.d % this.a.e) * 18) - nu.v, this.a.c);
        } else {
            this.b.F = true;
            go.a().a(this.b.i, acv.s.t.cH);
        }
    }
}
