package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:pq.class */
final class pq implements gj {
    private final sc a;
    private final int b;

    pq(nu nuVar, sc scVar, int i) {
        this.a = scVar;
        this.b = i;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        go.a().a(this.a.cH, (byte) 0, (byte) this.b, (short) 0);
    }
}
