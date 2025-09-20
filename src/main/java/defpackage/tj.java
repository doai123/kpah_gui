package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:tj.class */
final class tj implements gj {
    private im a;

    tj(im imVar) {
        this.a = imVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (acv.s.t.aB == 0) {
            acv.a("Đã hết điểm kỹ năng để cộng. Xin đánh lên level để có điểm kỹ năng.");
        } else if (acv.s.t.N < qz.c(this.a.c, hw.aT[this.a.c])) {
            acv.a("Chưa đủ cấp độ để cộng. Xin đánh lên level yêu cầu để có thể cộng.");
        } else {
            go.a().m(this.a.c);
            acv.b("Xin chờ..", true);
        }
    }
}
