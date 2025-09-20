package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:kx.class */
final class kx implements gj {
    private nu a;
    private final gz b;
    private final int c;

    kx(nu nuVar, gz gzVar, int i) {
        this.a = nuVar;
        this.b = gzVar;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        go.a().d(this.b.b, (byte) 1);
        acv.b("Đang bán..", true);
        this.a.q.removeElementAt(this.c);
    }
}
