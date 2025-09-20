package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:an.class */
final class an implements gj {
    private g a;

    an(g gVar) {
        this.a = gVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.a.e.e().length() < 4 || this.a.e.e().length() > 15) {
            acv.a("Tên nhân vật phải từ 4 đến 15 ký tự");
        } else {
            go.a().a(this.a.e.e(), this.a.g, g.b[this.a.g][g.c].e, g.c, g.d);
            acv.b("Xin chờ", true);
        }
    }
}
