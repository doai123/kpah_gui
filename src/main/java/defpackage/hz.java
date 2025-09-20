package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:hz.class */
final class hz implements gj {
    private final int a;
    private final byte b;
    private final String c;

    hz(bi biVar, int i, byte b, String str) {
        this.a = i;
        this.b = b;
        this.c = str;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        acv.g();
        go.a().a(this.a, this.b, this.c, 0);
    }
}
