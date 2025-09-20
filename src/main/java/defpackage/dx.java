package defpackage;

/* loaded from: KPAH_225.jar:dx.class */
final class dx implements gj {
    final eb a;

    dx(eb ebVar) {
        this.a = ebVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.a.f == 5 && this.a.a.h) {
            acv.a("Không thể chọn trong quá trình luyện");
            return;
        }
        if (this.a.a.f == 6 && this.a.a.o) {
            acv.a("Không thể chọn trong quá trình luyện");
            return;
        }
        if (this.a.a.f == 6 && po.G.size() > 0) {
            if (this.a.a.F == 1) {
                this.a.a.x = (ql) po.G.elementAt(this.a.a.b);
                if (po.a(this.a.a, this.a.a.x)) {
                    acv.a("Item Da duoc chon");
                    this.a.a.x = null;
                }
            }
            if (this.a.a.F == 2 && po.B != null) {
                this.a.a.v[1] = true;
            }
            if (this.a.a.F == 3) {
                this.a.a.y = (ql) po.G.elementAt(this.a.a.b);
                if (po.a(this.a.a, this.a.a.y)) {
                    acv.a("Item Da duoc chon");
                    this.a.a.y = null;
                }
            }
            if (this.a.a.F == 4) {
                this.a.a.z = (ql) po.G.elementAt(this.a.a.b);
                if (po.a(this.a.a, this.a.a.z)) {
                    acv.a("Item Da duoc chon");
                    this.a.a.z = null;
                }
            }
            if (this.a.a.F == 5) {
                po.w = (ql) po.G.elementAt(this.a.a.b);
                if (po.a(this.a.a, po.w)) {
                    acv.a("Item Da duoc chon");
                    po.w = null;
                }
            }
            if (this.a.a.F == 6) {
                this.a.a.A = (ql) po.G.elementAt(this.a.a.b);
                if (po.a(this.a.a, this.a.a.A)) {
                    acv.a("Item Da duoc chon");
                    this.a.a.A = null;
                }
            }
        }
        if (this.a.a.f == 5) {
            if (this.a.a.g) {
                this.a.a.g = false;
            }
            if (this.a.a.p <= 0) {
                this.a.a.p = this.a.a.r;
            }
            if (this.a.a.q > 0) {
                this.a.a.q = 0;
            }
        }
        if (acv.K) {
            this.a.a.E = (byte) 5;
        }
        if (this.a.a.D != 1 || this.a.a.f == 6 || po.G.size() <= 0 || this.a.a.b == -1 || this.a.a.b > po.G.size() - 1 || this.a.a.o) {
            return;
        }
        if (this.a.a.f != 1 || po.H) {
            po.w = (ql) po.G.elementAt(this.a.a.b);
        } else {
            acv.a("Không thể chọn khi đang trong quá trình luyện tự động.", new dz(this));
        }
    }
}
