package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:ha.class */
final class ha implements gj {
    private hd a;

    ha(hd hdVar) {
        this.a = hdVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        go.a().c(((hw) this.a.a.c.elementAt(na.e)).an);
        this.a.a.c.removeElementAt(na.e);
        na.e--;
        acv.g();
        na.c(this.a.a);
    }
}
