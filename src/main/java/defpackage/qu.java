package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:qu.class */
final class qu implements gj {
    private abj a;

    qu(abj abjVar) {
        this.a = abjVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (((hw) this.a.u).cS > 0 || ((hw) this.a.u).cZ) {
            acv.a("Không thể mời người trong trạng thái đánh nhau hoặc phạm tội");
        } else if (this.a.t.cJ != -1) {
            this.a.G.e(this.a.u.cH, 0);
        } else {
            this.a.G.g((int) this.a.t.cH);
            abj.K = this.a.u.cH;
        }
    }
}
