package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:aci.class */
final class aci implements gj {
    private abj a;
    private final abs b;
    private final short c;

    aci(abj abjVar, abs absVar, short s) {
        this.a = abjVar;
        this.b = absVar;
        this.c = s;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        try {
            this.b.c().writeByte(2);
            this.b.c().writeShort(this.c);
            this.a.G.a.a(this.b);
            this.b.d();
        } catch (Exception unused) {
        }
        acv.w = null;
    }
}
