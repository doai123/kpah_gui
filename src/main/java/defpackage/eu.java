package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:eu.class */
final class eu implements gj {
    private ey a;
    private final short[] b;
    private final int c;

    eu(ey eyVar, short[] sArr, int i) {
        this.a = eyVar;
        this.b = sArr;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (acv.y.a.e().equals("")) {
            return;
        }
        acv.h();
        this.a.a.G.a(this.b[this.c], acv.y.a.e());
        xy.e().l.b.a();
    }
}
