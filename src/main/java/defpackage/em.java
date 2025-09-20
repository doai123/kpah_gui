package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:em.class */
final class em implements gj {
    private abj a;
    private final int b;
    private final int c;
    private final short d;

    em(abj abjVar, int i, int i2, short s) {
        this.a = abjVar;
        this.b = i;
        this.c = i2;
        this.d = s;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        this.a.G.a(this.b, this.c, (int) this.d);
        acv.h();
    }
}
