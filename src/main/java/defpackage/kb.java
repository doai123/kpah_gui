package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:kb.class */
final class kb implements gj {
    private kj a;
    private final int b;

    kb(kj kjVar, int i) {
        this.a = kjVar;
        this.b = i;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        go.a().o(this.a.d, this.b);
        acv.g();
        acv.a("Xin chờ");
    }
}
