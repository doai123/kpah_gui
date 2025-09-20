package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:ym.class */
final class ym implements gj {
    private im a;
    private final Object b;
    private final int c;
    private final int d;

    ym(im imVar, Object obj, int i, int i2) {
        this.a = imVar;
        this.b = obj;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.b instanceof ql) {
            im.a(this.a, (ql) this.b, this.a.o, this.c, this.d);
            return;
        }
        int length = sc.l.length;
        for (int i = 0; i < length; i++) {
            if (sc.l[i].e == ((ub) this.b).e) {
                im.a(this.a, im.b(this.a, i), this.c, this.d);
                return;
            }
        }
    }
}
