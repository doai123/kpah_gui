package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:pv.class */
final class pv implements gj {
    private qg a;

    pv(qg qgVar) {
        this.a = qgVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (acv.s.t.bs < this.a.a.ah) {
            acv.a("Không đủ tiền");
            return;
        }
        acv.s.t.bs -= this.a.a.ah;
        if (nu.A[nu.z] == 21) {
            go.a().f(1);
        } else {
            go.a().s(1);
        }
        acv.h();
    }
}
