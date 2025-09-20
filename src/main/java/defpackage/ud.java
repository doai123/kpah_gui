package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:ud.class */
final class ud implements gj {
    final im a;
    private final Vector b;

    ud(im imVar, Vector vector) {
        this.a = imVar;
        this.b = vector;
    }

    @Override // defpackage.gj
    public final void a() {
        bt btVar = (bt) this.b.elementAt(this.a.c);
        acv.b(new StringBuffer("Bạn muốn học kỹ năng ").append(btVar.a).append(" với giá ").append(btVar.d).append("xu không? ").toString(), new ug(this));
    }
}
