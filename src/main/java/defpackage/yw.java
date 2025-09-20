package defpackage;

import java.io.IOException;
import java.util.Vector;

/* loaded from: KPAH_225.jar:yw.class */
final class yw implements gj {
    private im a;

    yw(im imVar) {
        this.a = imVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.a.i) {
            this.a.n();
            return;
        }
        this.a.x.removeAllElements();
        this.a.y = null;
        im.u = this.a.D;
        this.a.o();
        acv.s.a();
        this.a.g.removeAllElements();
        im.a(this.a, (String[]) null);
        im.a(this.a, (Vector) null);
        this.a.G = null;
        im.A = null;
        this.a.I = 0;
        this.a.J = 1;
        this.a.o = false;
    }
}
