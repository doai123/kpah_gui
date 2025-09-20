package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:tc.class */
final class tc implements gj {
    private sz a;

    tc(sz szVar) {
        this.a = szVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (acv.s.t.bs < 0) {
            acv.a("Không đủ tiền");
            return;
        }
        sc scVar = acv.s.t;
        scVar.bs = scVar.bs;
        if (im.v[im.u] == 21) {
            go.a().f(1);
        } else {
            go.a().s(1);
        }
        acv.h();
    }
}
