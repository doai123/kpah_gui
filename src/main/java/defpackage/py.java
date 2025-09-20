package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:py.class */
final class py implements gj {
    private nu a;
    private final boolean b;

    py(nu nuVar, boolean z) {
        this.a = nuVar;
        this.b = z;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (hw.aT[this.a.d] <= 0) {
            acv.a("Chưa học kỹ năng này");
            return;
        }
        acv.u.a = false;
        byte b = qz.c[acv.s.t.aP][this.a.d - 4];
        int iB = qz.b(this.a.d, hw.aT[this.a.d - 4]);
        if (iB > acv.s.t.bA) {
            if (this.a.ai) {
                return;
            }
            acv.s.a(new kk("", "Không đủ MP"));
            this.a.ai = true;
            return;
        }
        this.a.ai = false;
        if (acv.s.u == null || acv.s.u.cG != 0) {
            if (this.a.d == 6) {
                acv.a("Chỉ có thể hồi sinh cho người đã hết HP.");
                return;
            }
            acv.s.t.bA -= iB;
            if (this.b && (acv.s.X == -1 || acv.s.X == this.a.d)) {
                acv.s.X = this.a.d;
            }
            go.a().a(acv.s.t.cH, (byte) 0, b, (short) 0);
            return;
        }
        if (this.a.d == 6) {
            go.a().a(acv.s.u.cH, (byte) 0, b, (short) 0);
            acv.s.t.bA -= iB;
            return;
        }
        acv.s.t.bA -= iB;
        if (this.b && (acv.s.X == -1 || acv.s.X == this.a.d)) {
            acv.s.X = this.a.d;
        }
        this.a.a(acv.s.t, acv.s.u, b, qz.d[acv.s.t.aP][this.a.d - 4] == 1);
    }
}
