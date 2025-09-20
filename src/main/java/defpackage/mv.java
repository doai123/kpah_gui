package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:mv.class */
final class mv implements gj {
    private na a;

    mv(na naVar) {
        this.a = naVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        acv.h();
        if (na.b(this.a) == 1) {
            go goVarA = go.a();
            short s = ((hw) this.a.c.elementAt(na.e)).cI;
            na naVar = this.a;
            byte b = (byte) (naVar.f + 1);
            naVar.f = b;
            goVarA.b((int) s, b);
            return;
        }
        go goVarA2 = go.a();
        int iB = na.b(this.a);
        na naVar2 = this.a;
        byte b2 = (byte) (naVar2.f + 1);
        naVar2.f = b2;
        goVarA2.l(iB, b2);
    }
}
