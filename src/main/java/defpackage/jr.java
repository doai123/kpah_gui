package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:jr.class */
final class jr implements gj {
    private js a;
    private final int b;

    jr(js jsVar, int i) {
        this.a = jsVar;
        this.b = i;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.a.a.a.a.d < 0) {
            return;
        }
        go.a().f(this.a.a.a.a.d, 0, this.b);
        acv.g();
    }
}
