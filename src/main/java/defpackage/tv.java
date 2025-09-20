package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:tv.class */
final class tv implements gj {
    private final vh a;
    private final int b;

    tv(im imVar, vh vhVar, int i) {
        this.a = vhVar;
        this.b = i;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        go.a().a(this.a.cH, (byte) 0, (byte) this.b, (short) 0);
    }
}
