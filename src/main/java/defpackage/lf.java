package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:lf.class */
final class lf implements gj {
    private final abz a;

    lf(nu nuVar, abz abzVar) {
        this.a = abzVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if ((acv.s.t.cl > -1 || acv.s.t.bc > -1) && this.a.d == 0) {
            acv.a("Không thể cưỡi.");
        } else {
            go.a().f(this.a.e, this.a.d);
        }
    }
}
