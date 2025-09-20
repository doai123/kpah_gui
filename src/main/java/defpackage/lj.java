package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:lj.class */
final class lj implements gj {
    private nu a;
    private final gz b;
    private final int c;

    lj(nu nuVar, gz gzVar, int i) {
        this.a = nuVar;
        this.b = gzVar;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        go.a().d(this.b.b, (byte) 0);
        acv.b("Đang bán..", true);
        this.a.q.removeElementAt(this.c);
    }
}
