package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:zn.class */
final class zn implements gj {
    private im a;
    private final ql b;
    private final int c;

    zn(im imVar, ql qlVar, int i) {
        this.a = imVar;
        this.b = qlVar;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        im.a(this.a, this.b, this.a.o, (this.c % this.a.d) * 18, (this.c / this.a.d) * 18);
    }
}
