package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:mq.class */
final class mq implements gj {
    private nu a;
    private final ql b;
    private final int c;

    mq(nu nuVar, ql qlVar, int i) {
        this.a = nuVar;
        this.b = qlVar;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        nu.a(this.a, this.b, this.a.t, (this.c % this.a.e) * 18, (this.c / this.a.e) * 18);
    }
}
