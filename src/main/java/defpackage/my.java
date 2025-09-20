package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:my.class */
final class my implements gj {
    private na a;

    my(na naVar) {
        this.a = naVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.DataOutputStream] */
    @Override // defpackage.gj
    public final void a() throws IOException {
        go goVarA = go.a();
        short s = ((zy) this.a.c.elementAt(na.e)).a;
        Object absVar = new abs((byte) -53);
        try {
            absVar = absVar.c();
            absVar.writeShort(s);
        } catch (Exception e) {
            absVar.printStackTrace();
        }
        goVarA.a.a(absVar);
    }
}
