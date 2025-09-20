package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:aad.class */
final class aad implements gj {
    private aac a;

    aad(aac aacVar) {
        this.a = aacVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v23, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.io.DataOutputStream] */
    @Override // defpackage.gj
    public final void a() throws NumberFormatException, IOException {
        aaa aaaVar = this.a.a;
        if (aaaVar.b >= 0 && aaaVar.b < aaaVar.a.size()) {
            int i = Integer.parseInt((String) aaaVar.a.elementAt(aaaVar.b));
            go goVarA = go.a();
            byte b = (byte) i;
            Object absVar = new abs((byte) -63);
            try {
                absVar = absVar.c();
                absVar.writeByte(b);
            } catch (Exception e) {
                absVar.printStackTrace();
            }
            goVarA.a.a(absVar);
        }
        acv.s.a();
        this.a.a.b = (byte) 0;
        this.a.a.a.removeAllElements();
    }
}
