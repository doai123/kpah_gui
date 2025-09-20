package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:abo.class */
final class abo implements gj {
    private abj a;
    private final int b;
    private final short[] c;
    private final int d;
    private final String[] e;

    abo(abj abjVar, int i, short[] sArr, int i2, String[] strArr) {
        this.a = abjVar;
        this.b = i;
        this.c = sArr;
        this.d = i2;
        this.e = strArr;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        this.a.G.a((byte) this.b, (int) this.c[this.d * 3]);
        gm.e().a();
        gm.e().a(this.a.aL, 0, 0);
        yi.g();
        abj.a = this.e[this.d];
    }
}
