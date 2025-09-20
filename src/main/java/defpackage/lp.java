package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:lp.class */
final class lp implements gj {
    private mw a;

    lp(mw mwVar) {
        this.a = mwVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        go.a().b(((hw) this.a.a.c.elementAt(na.e)).an);
        this.a.a.c.removeElementAt(na.e);
        this.a.a.b.removeElementAt(na.e);
        int i = na.e - 1;
        na.e = i;
        if (i < 0) {
            na.e = 0;
        }
        na.c(this.a.a);
        int size = (this.a.a.c.size() * na.d(this.a.a)) - (na.e(this.a.a) - 32);
        na.d = size;
        if (size < 0) {
            na.d = 0;
        }
        acv.a("Đã xóa bạn");
    }
}
