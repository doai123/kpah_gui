package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:qe.class */
final class qe implements gj {
    private nu a;

    qe(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        int i = ((this.a.d / this.a.e) * 3) + (this.a.d % this.a.e);
        ql qlVar = null;
        if (this.a.d % this.a.e >= 3) {
            this.a.s();
            if (nu.A[nu.z] == 22 && i - 3 < hw.by.size()) {
                acv.s.G.e(((ql) hw.by.elementAt(i - 3)).i);
                return;
            }
            if (nu.A[nu.z] != 23 || i - 3 >= this.a.E.size()) {
                return;
            }
            dq dqVar = null;
            if (this.a.E.elementAt(i - 3) instanceof ql) {
                qlVar = (ql) this.a.E.elementAt(i - 3);
            } else {
                dqVar = (dq) this.a.E.elementAt(i - 3);
            }
            this.a.a(qlVar, dqVar != null ? dqVar.a : (short) -1, 0, false);
            return;
        }
        if (i >= hw.bv.size()) {
            if (i >= hw.bv.size() + sc.g.size() || nu.A[nu.z] != 23) {
                return;
            }
            this.a.a((ql) null, ((gz) sc.g.elementAt(i - hw.bv.size())).b);
            return;
        }
        ql qlVar2 = (ql) hw.bv.elementAt(i);
        if (nu.A[nu.z] == 22) {
            acv.s.G.d(qlVar2.i);
        } else if (nu.A[nu.z] == 23) {
            if (qlVar2.z) {
                acv.a("Vật phẩm đang được bán.");
            } else {
                this.a.a(qlVar2, (short) -1);
            }
        }
    }
}
