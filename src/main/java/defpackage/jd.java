package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:jd.class */
final class jd implements gj {
    private final s a;

    jd(xw xwVar, s sVar) {
        this.a = sVar;
    }

    @Override // defpackage.gj
    public final void a() {
        Vector vector = new Vector();
        vector.addElement(this.a);
        vector.addElement(new s("Chọn máy chủ", new je(this)));
        acv.u.a(vector, 0);
    }
}
