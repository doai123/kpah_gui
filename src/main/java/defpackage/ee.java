package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:ee.class */
final class ee implements gj {
    private po a;

    ee(po poVar) {
        this.a = poVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (po.w == null) {
            acv.a("Bạn chưa bỏ trang bị vào");
        } else {
            if (this.a.h) {
                return;
            }
            go.a().a(po.w.i, 4, 0, 0);
            acv.a("Xin chờ");
        }
    }
}
