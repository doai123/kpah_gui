package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:jo.class */
final class jo implements gj {
    private kj a;

    jo(kj kjVar) {
        this.a = kjVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.d < 0) {
            return;
        }
        this.a.a(0, (ql) ((Vector) kj.a.elementAt(kj.a(this.a))).elementAt(this.a.d));
    }
}
