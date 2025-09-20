package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:ack.class */
final class ack implements gj {
    private abj a;
    private final short b;

    ack(abj abjVar, short s) {
        this.a = abjVar;
        this.b = s;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        this.a.G.g(this.b, -1);
        acv.w = null;
    }
}
