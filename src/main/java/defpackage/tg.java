package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:tg.class */
final class tg implements gj {
    private im a;
    private final boolean b;

    tg(im imVar, boolean z) {
        this.a = imVar;
        this.b = z;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (hw.aT[this.a.c] <= 0) {
            acv.a("Chưa học kỹ năng này");
            return;
        }
        acv.u.a = false;
        byte b = qz.c[acv.s.t.aP][this.a.c - 4];
        int iB = qz.b(this.a.c, hw.aT[this.a.c - 4]);
        if (iB > acv.s.t.bA) {
            if (this.a.H) {
                return;
            }
            acv.s.a(new kk("", "Không đủ MP"));
            this.a.H = true;
            return;
        }
        this.a.H = false;
        if (acv.s.u == null || acv.s.u.cG != 0) {
            if (this.a.c == 6) {
                acv.a("Chỉ có thể hồi sinh cho người đã hết HP.");
                return;
            }
            acv.s.t.bA -= iB;
            if (this.b && (acv.s.X == -1 || acv.s.X == this.a.c)) {
                acv.s.X = this.a.c;
            }
            go.a().a(acv.s.t.cH, (byte) 0, b, (short) 0);
            return;
        }
        if (this.a.c == 6) {
            go.a().a(acv.s.u.cH, (byte) 0, b, (short) 0);
            acv.s.t.bA -= iB;
            return;
        }
        acv.s.t.bA -= iB;
        if (this.b && (acv.s.X == -1 || acv.s.X == this.a.c)) {
            acv.s.X = this.a.c;
        }
        this.a.a(acv.s.t, acv.s.u, b, qz.d[acv.s.t.aP][this.a.c - 4] == 1);
    }
}
