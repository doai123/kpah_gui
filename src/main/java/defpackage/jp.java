package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:jp.class */
final class jp implements gj {
    final jn a;

    jp(jn jnVar) {
        this.a = jnVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.a.d < 0) {
            return;
        }
        acv.y.a("Nhập giá", new js(this, (ql) ((Vector) kj.a.elementAt(kj.a(this.a.a))).elementAt(this.a.a.d)), 3, 10, true);
        acv.w = acv.y;
    }
}
