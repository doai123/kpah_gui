package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:on.class */
final class on implements gj {
    private nu a;
    private final Object b;
    private final int c;
    private final int d;

    on(nu nuVar, Object obj, int i, int i2) {
        this.a = nuVar;
        this.b = obj;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.b instanceof ql) {
            nu.a(this.a, (ql) this.b, this.a.t, this.c, this.d);
            return;
        }
        int length = sc.l.length;
        for (int i = 0; i < length; i++) {
            if (sc.l[i].e == ((ub) this.b).e) {
                nu.a(this.a, nu.b(this.a, i), this.c, this.d);
                return;
            }
        }
    }
}
