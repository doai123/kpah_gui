package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:pr.class */
final class pr implements gj {
    private final int a;
    private final int b;
    private final boolean c;

    pr(nu nuVar, int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        sc.a[abj.Y][this.a].a(this.b, this.c);
        aai.b();
    }
}
