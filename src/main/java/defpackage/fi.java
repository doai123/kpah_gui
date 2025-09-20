package defpackage;

import java.io.IOException;
import java.util.Vector;

/* loaded from: KPAH_225.jar:fi.class */
final class fi implements gj {
    private nu a;

    fi(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.a.s) {
            this.a.s();
            return;
        }
        this.a.F.removeAllElements();
        this.a.G = null;
        nu.z = this.a.ab;
        this.a.u();
        acv.s.a();
        this.a.q.removeAllElements();
        nu.a(this.a, (String[]) null);
        nu.a(this.a, (Vector) null);
        this.a.ae = null;
        nu.R = null;
        this.a.aj = 0;
        this.a.ak = 1;
        this.a.t = false;
    }
}
