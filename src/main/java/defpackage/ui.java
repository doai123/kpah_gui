package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:ui.class */
final class ui implements gj {
    private final ql a;

    ui(im imVar, ql qlVar) {
        this.a = qlVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (acv.s.t.j.size() >= 12) {
            acv.a("Không thể thêm.");
        } else {
            if (this.a.z) {
                return;
            }
            acv.s.G.a(this.a.i, 0, 0);
        }
    }
}
