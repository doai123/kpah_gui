package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:aao.class */
final class aao implements gj {
    private bq a;

    aao(bq bqVar) {
        this.a = bqVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        acv.b("Xin chờ..", true);
        go.a().i(this.a.b[this.a.d].ad, 1);
        acv.s.t.aY = this.a.c[this.a.d].aY;
        acv.s.t.ba = this.a.c[this.a.d].ba;
        acv.s.t.bb = this.a.c[this.a.d].bb;
        gm.e().a();
        this.a.c = null;
        bq.a = null;
    }
}
