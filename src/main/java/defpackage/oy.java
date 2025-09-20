package defpackage;

/* loaded from: KPAH_225.jar:oy.class */
final class oy implements gj {
    final pa a;

    oy(pa paVar) {
        this.a = paVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (acv.K) {
            this.a.a.z = (byte) 5;
        }
        if (this.a.a.y == 1) {
            if (this.a.a.c == -1 || this.a.a.c > hr.A.size() - 1) {
                return;
            }
            if (this.a.a.i == 1 && !hr.E) {
                acv.a("Không thể chọn khi đang trong quá trình luyện tự động.", new ox(this));
                return;
            } else {
                hr.r = (ql) hr.A.elementAt(this.a.a.c);
                abbb.q = hr.r;
                return;
            }
        }
        if (this.a.a.y != 0 || hr.a.size() <= 0) {
            return;
        }
        if (this.a.a.i == 0 || this.a.a.i == 2 || this.a.a.i == 3) {
            hr.s = (gz) hr.a.elementAt(this.a.a.d);
            abbb.k = hr.s;
            return;
        }
        if (this.a.a.i == 4) {
            gz gzVar = (gz) hr.a.elementAt(this.a.a.d);
            xv xvVarA = yi.a(gzVar.a);
            if (hr.e(xvVarA.h)) {
                hr.s = gzVar;
                abbb.k = hr.s;
                return;
            } else {
                if (hr.f(xvVarA.h)) {
                    hr.t = gzVar;
                    abbb.z = hr.t;
                    return;
                }
                return;
            }
        }
        if (!hr.E) {
            acv.a("Không thể chọn khi đang trong quá trình luyện tự động.", new ow(this));
            return;
        }
        gz gzVar2 = (gz) hr.a.elementAt(this.a.a.d);
        if (hr.c(gzVar2.a)) {
            hr.u = gzVar2;
        } else if (hr.b(gzVar2.a)) {
            hr.t = gzVar2;
        } else if (hr.d(gzVar2.a)) {
            hr.s = gzVar2;
        }
    }
}
