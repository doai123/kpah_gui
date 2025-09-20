package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:fu.class */
final class fu implements gj {
    private abj a;
    private final int b;
    private final byte c;

    fu(abj abjVar, int i, byte b) {
        this.a = abjVar;
        this.b = i;
        this.c = b;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        this.a.G.a(this.b, this.c, acv.y.a.e());
        acv.g();
    }
}
