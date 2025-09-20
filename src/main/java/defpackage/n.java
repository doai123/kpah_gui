package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:n.class */
final class n implements gj {
    private l a;

    n(l lVar) {
        this.a = lVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        acv.s.G.a((byte) 2, (byte) 100);
        acv.g();
        am.a(this.a.a, 0);
        am.b(this.a.a, false);
        am.c(this.a.a, false);
        am.a(this.a.a, false);
        this.a.a.k = this.a.a.b;
        this.a.a.l = this.a.a.c;
        this.a.a.g = 0;
        am amVar = this.a.a;
        this.a.a.i = 0;
        amVar.h = 0;
        if (this.a.a.f != null) {
            byte b = 0;
            while (true) {
                byte b2 = b;
                if (b2 >= this.a.a.f.length) {
                    break;
                }
                this.a.a.f[b2] = "";
                b = (byte) (b2 + 1);
            }
        }
        this.a.a.a.removeAllElements();
        if (this.a.a.e == null) {
            return;
        }
        byte b3 = 0;
        while (true) {
            byte b4 = b3;
            if (b4 >= this.a.a.e.length) {
                return;
            }
            this.a.a.e[b4] = "";
            b3 = (byte) (b4 + 1);
        }
    }
}
