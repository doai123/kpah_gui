package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:hq.class */
final class hq implements gj {
    private na a;

    hq(na naVar) {
        this.a = naVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        go.a().a((String) null, (byte) 2, ((kk) this.a.c.elementAt(na.e)).b);
        this.a.c.removeElementAt(na.e);
        int i = na.e - 1;
        na.e = i;
        if (i < 0) {
            na.e = 0;
        }
    }
}
