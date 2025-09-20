package defpackage;

import java.io.IOException;
import java.util.Vector;

/* loaded from: KPAH_225.jar:qc.class */
final class qc implements gj {
    private nu a;

    qc(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        int i = ((this.a.d / this.a.e) * 3) + (this.a.d % this.a.e);
        if (this.a.d % this.a.e >= 3) {
            Vector vector = nu.A[nu.z] == 22 ? hw.by : this.a.E;
            if (i - 3 < vector.size()) {
                if (vector.elementAt(i - 3) instanceof ql) {
                    nu.a(this.a, (ql) vector.elementAt(i - 3), this.a.t, (this.a.d % this.a.e) * this.a.g, ((this.a.d / this.a.e) * this.a.h) - nu.v);
                    return;
                } else {
                    this.a.a((dq) vector.elementAt(i - 3), (this.a.d % this.a.e) * this.a.g, ((this.a.d / this.a.e) * this.a.h) - nu.v);
                    return;
                }
            }
            return;
        }
        if (i >= hw.bv.size()) {
            if (i < hw.bv.size() + sc.g.size()) {
                this.a.a(((gz) sc.g.elementAt(i - hw.bv.size())).a, (this.a.d % this.a.e) * this.a.g, ((this.a.d / this.a.e) * this.a.h) - nu.v);
            }
        } else {
            ql qlVar = (ql) hw.bv.elementAt(i);
            if (qlVar != null) {
                nu.a(this.a, qlVar, this.a.t, (this.a.d % this.a.e) * this.a.g, ((this.a.d / this.a.e) * this.a.h) - nu.v);
            }
        }
    }
}
