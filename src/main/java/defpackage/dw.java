package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:dw.class */
final class dw implements gj {
    private eb a;

    dw(eb ebVar) {
        this.a = ebVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (acv.K) {
            this.a.a.E = (byte) 5;
        }
        if (po.G.size() > 0 && this.a.a.D == 1 && this.a.a.f != 6) {
            this.a.a.f();
        } else {
            if (po.G.size() <= 0 || this.a.a.f != 6) {
                return;
            }
            this.a.a.f();
        }
    }
}
