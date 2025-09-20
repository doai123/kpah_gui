package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:yf.class */
final class yf implements gj {
    private im a;
    private final ql b;

    yf(im imVar, ql qlVar) {
        this.a = imVar;
        this.b = qlVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.b.F) {
            im.a(this.a, this.b.a(false), ((this.a.c % this.a.d) * 18) - im.q, this.a.b);
        } else {
            this.b.F = true;
            go.a().a(this.b.i, acv.s.t.cH);
        }
    }
}
