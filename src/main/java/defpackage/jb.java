package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:jb.class */
final class jb implements gj {
    private final s a;

    jb(xw xwVar, s sVar) {
        this.a = sVar;
    }

    @Override // defpackage.gj
    public final void a() {
        Vector vector = new Vector();
        vector.addElement(this.a);
        vector.addElement(new s("Trạng thái kết nối", new jc(this)));
        acv.u.a(vector, 0);
    }
}
