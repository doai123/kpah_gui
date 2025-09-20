package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:r.class */
final class r implements gj {
    final zt a;

    r(zt ztVar) {
        this.a = ztVar;
    }

    @Override // defpackage.gj
    public final void a() {
        Vector vector = new Vector();
        if (zt.d(this.a) == 0) {
            if (acv.s.t.af == 0) {
                vector.addElement(new s("Đặt slogan", new u(this)));
            }
            vector.addElement(new s("Danh sách thành viên", new i(this)));
        }
        acv.u.a(vector, 0);
    }
}
