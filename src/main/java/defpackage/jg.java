package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:jg.class */
final class jg implements gj {
    final kj a;

    jg(kj kjVar) {
        this.a = kjVar;
    }

    @Override // defpackage.gj
    public final void a() {
        this.a.g = false;
        Vector vector = new Vector();
        if (!kj.c(this.a) && ((Vector) kj.a.elementAt(kj.a(this.a))).size() > 0 && this.a.d > -1) {
            if (this.a.d < 0) {
                return;
            }
            ql qlVar = (ql) ((Vector) kj.a.elementAt(kj.a(this.a))).elementAt(this.a.d);
            if (!qlVar.a()) {
                vector.addElement(new s("Mua", new jf(this, qlVar)));
                if (this.a.k()) {
                    vector.addElement(new s("Bid", new jh(this, qlVar)));
                }
            }
        }
        if (kj.d(this.a)) {
            vector.addElement(new s("Tìm", new ir(this)));
        }
        if (kj.e(this.a) != 0) {
            vector.addElement(new s("Tìm theo loại", new iv(this)));
        }
        if (kj.e(this.a) != 1) {
            vector.addElement(new s("Tìm theo người bán", new iu(this)));
        }
        if (((Vector) kj.a.elementAt(kj.a(this.a))).size() > 0) {
            vector.addElement(new s("Kết quả", new ix(this)));
        }
        if (kj.b[kj.a(this.a)] > 0) {
            if (kj.c[kj.a(this.a)] < kj.b[kj.a(this.a)] - 1) {
                vector.addElement(new s("Trang sau", new iw(this)));
            }
            if (kj.c[kj.a(this.a)] > 0) {
                vector.addElement(new s("Trang trước", new io(this)));
            }
        }
        acv.u.a(vector, 0);
    }
}
