package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:pj.class */
final class pj implements gj {
    final nu a;
    private final Vector b;

    pj(nu nuVar, Vector vector) {
        this.a = nuVar;
        this.b = vector;
    }

    @Override // defpackage.gj
    public final void a() {
        bt btVar = (bt) this.b.elementAt(this.a.d);
        acv.b(new StringBuffer("Bạn muốn học kỹ năng ").append(btVar.a).append(" với giá ").append(btVar.d).append("xu không? ").toString(), new pf(this));
    }
}
