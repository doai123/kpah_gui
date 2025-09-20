package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:st.class */
final class st implements gj {
    private sv a;

    st(sv svVar) {
        this.a = svVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.a.a.w.elementAt(this.a.a.c) instanceof ql) {
            go.a().a(0, 0, 0, ((ql) this.a.a.w.elementAt(this.a.a.c)).i, 0);
        } else {
            go.a().a(0, 0, 0, ((dq) this.a.a.w.elementAt(this.a.a.c)).a, 1);
        }
        acv.h();
    }
}
