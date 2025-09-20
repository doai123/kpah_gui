package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:ce.class */
final class ce implements gj {
    private final short[] a;
    private final int b;
    private final String[] c;

    ce(abj abjVar, short[] sArr, int i, String[] strArr) {
        this.a = sArr;
        this.b = i;
        this.c = strArr;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        go.a().b(this.a[this.b * 3], this.a[(this.b * 3) + 1], this.a[(this.b * 3) + 2]);
        gm.e().a();
        yi.g();
        abj.a = this.c[this.b];
    }
}
