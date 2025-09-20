package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:h.class */
final class h implements gj {
    private u a;

    h(u uVar) {
        this.a = uVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        String strE = acv.y.a.e();
        if (strE.equals("")) {
            return;
        }
        go.a().d(strE);
        zt.a(this.a.a.a, strE);
        acv.g();
        this.a.a.a.a = 0;
        this.a.a.a.b = 1;
    }
}
