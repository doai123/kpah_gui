package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:rd.class */
final class rd implements gj {
    private nu a;
    private final byte[][] b;

    rd(nu nuVar, byte[][] bArr) {
        this.a = nuVar;
        this.b = bArr;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        for (int size = this.a.G.size() - 1; size >= 0; size--) {
            nu.a(this.a, (gz) this.a.G.elementAt(size));
        }
        go.a().a((short) this.a.H.size(), nu.Q, this.b);
        this.a.l.b.a();
        acv.h();
    }
}
