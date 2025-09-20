package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:cj.class */
final class cj implements gj {
    private ju a;
    private final boolean b;
    private final int c;
    private final int d;

    cj(ju juVar, boolean z, int i, int i2) {
        this.a = juVar;
        this.b = z;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.b) {
            abj.Y = 1;
            this.a.p[this.c] = this.d;
        } else {
            abj.Y = 0;
            this.a.q[this.c] = this.d;
        }
        sc.a[abj.Y][this.c].a(this.d, this.b);
        aai.b();
        abj.Y = 0;
    }
}
