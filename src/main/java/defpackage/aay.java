package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:aay.class */
final class aay implements gj {
    private abj a;

    aay(abj abjVar) {
        this.a = abjVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        acv.s.f();
        this.a.W = null;
        if (this.a.M != -1 || this.a.N != -1) {
            this.a.a(this.a.M);
            new StringBuffer("KIEM TRA = ").append((int) this.a.M).toString();
        }
        acv.s.a();
        this.a.G.c(-500, 0, 0);
        try {
            abj.a(this.a);
            this.a.o();
        } catch (Exception unused) {
        }
    }
}
