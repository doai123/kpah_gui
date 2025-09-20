package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:qp.class */
final class qp implements gj {
    private qr a;

    qp(qr qrVar) {
        this.a = qrVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.a.a.E.elementAt(this.a.a.d) instanceof ql) {
            go.a().a(this.a.a.D, this.a.a.af, this.a.a.ag, ((ql) this.a.a.E.elementAt(this.a.a.d)).i, 0);
        } else {
            go.a().a(this.a.a.D, this.a.a.af, this.a.a.ag, ((dq) this.a.a.E.elementAt(this.a.a.d)).a, 1);
        }
        acv.h();
    }
}
