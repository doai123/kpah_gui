package defpackage;

import java.io.IOException;
import java.util.Vector;

/* loaded from: KPAH_225.jar:si.class */
final class si implements gj {
    private im a;
    private final byte[][] b;

    si(im imVar, byte[][] bArr) {
        this.a = imVar;
        this.b = bArr;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        for (int size = this.a.y.size() - 1; size >= 0; size--) {
            im.a(this.a, (gz) this.a.y.elementAt(size));
        }
        Vector vector = null;
        go.a().a((short) vector.size(), (short) 0, this.b);
        this.a.l.b.a();
        acv.h();
    }
}
