package defpackage;

import java.io.IOException;
import java.util.Vector;

/* loaded from: KPAH_225.jar:sy.class */
final class sy implements gj {
    private im a;

    sy(im imVar) {
        this.a = imVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        int i = ((this.a.c / this.a.d) * 3) + (this.a.c % this.a.d);
        if (this.a.c % this.a.d >= 3) {
            Vector vector = im.v[im.u] == 22 ? hw.by : this.a.w;
            if (i - 3 < vector.size()) {
                if (vector.elementAt(i - 3) instanceof ql) {
                    im.a(this.a, (ql) vector.elementAt(i - 3), this.a.o, (this.a.c % this.a.d) * this.a.e, ((this.a.c / this.a.d) * this.a.f) - im.q);
                    return;
                } else {
                    this.a.a((dq) vector.elementAt(i - 3), (this.a.c % this.a.d) * this.a.e, ((this.a.c / this.a.d) * this.a.f) - im.q);
                    return;
                }
            }
            return;
        }
        if (i >= this.a.B.size()) {
            if (i < this.a.B.size() + sc.g.size()) {
                this.a.a(((gz) sc.g.elementAt(i - this.a.B.size())).a, (this.a.c % this.a.d) * this.a.e, ((this.a.c / this.a.d) * this.a.f) - im.q);
            }
        } else {
            ql qlVar = (ql) this.a.B.elementAt(i);
            if (qlVar != null) {
                im.a(this.a, qlVar, this.a.o, (this.a.c % this.a.d) * this.a.e, ((this.a.c / this.a.d) * this.a.f) - im.q);
            }
        }
    }
}
