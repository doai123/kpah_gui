package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:ps.class */
final class ps implements gj {
    private nu a;

    ps(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (acv.s.t.aB == 0) {
            acv.a("Đã hết điểm kỹ năng để cộng. Xin đánh lên level để có điểm kỹ năng.");
        } else if (acv.s.t.N < qz.c(this.a.d, hw.aT[this.a.d])) {
            acv.a("Chưa đủ cấp độ để cộng. Xin đánh lên level yêu cầu để có thể cộng.");
        } else {
            go.a().m(this.a.d);
            acv.b("Xin chờ..", true);
        }
    }
}
