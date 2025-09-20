package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:mj.class */
final class mj implements gj {
    private abj a;

    mj(abj abjVar) {
        this.a = abjVar;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.t.db = null;
        this.a.u.db = null;
        if (!this.a.u.N() && this.a.u.g() != 7 && this.a.u.g() != 10 && this.a.u.g() != 22 && this.a.u.g() != 31 && this.a.u.g() != 21 && this.a.u.g() != 25) {
            abj.a(this.a.u, yi.a(this.a.u.g()), 500);
        } else {
            if (this.a.u.N()) {
                return;
            }
            abj.a(this.a, this.a.u.g(), new Vector());
        }
    }
}
