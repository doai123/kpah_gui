package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:jq.class */
final class jq implements gj {
    private jn a;

    jq(jn jnVar) {
        this.a = jnVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.a.d < 0) {
            return;
        }
        this.a.a.a(0, (ql) ((Vector) kj.a.elementAt(kj.a(this.a.a))).elementAt(this.a.a.d));
    }
}
