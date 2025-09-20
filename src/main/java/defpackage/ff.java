package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:ff.class */
final class ff implements gj {
    private abj a;
    private final int b;
    private final byte c;
    private final int d;

    ff(abj abjVar, int i, byte b, int i2) {
        this.a = abjVar;
        this.b = i;
        this.c = b;
        this.d = i2;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        this.a.G.a(this.b, this.c, this.d);
    }
}
