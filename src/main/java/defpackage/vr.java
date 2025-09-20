package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:vr.class */
final class vr implements gj {
    private nu a;
    private final int b;

    vr(nu nuVar, int i) {
        this.a = nuVar;
        this.b = i;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (acv.s.t.cZ && this.b >= 14 && this.b <= 18) {
            acv.a("Không thể đeo khăn khi đang phạm tội.");
            return;
        }
        acv.s.b(this.b);
        if (acv.s.t.br[this.b] == 0) {
            this.a.q.removeElementAt(this.a.d);
        }
        if (this.b < 14 || this.b > 18) {
            return;
        }
        acv.s.t.at = System.currentTimeMillis();
        acv.s.t.cS = (byte) this.b;
    }
}
