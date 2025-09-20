package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* loaded from: KPAH_225.jar:abg.class */
final class abg implements gj {
    private final String[] a;
    private final short[] b;
    private final String[] c;

    abg(abj abjVar, String[] strArr, short[] sArr, String[] strArr2) {
        this.a = strArr;
        this.b = sArr;
        this.c = strArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.DataOutputStream] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.io.DataOutputStream] */
    @Override // defpackage.gj
    public final void a() throws IOException {
        acv.w = null;
        yv.e().a();
        yv.c = this.a;
        yv.d = this.b;
        yv.b = this.c;
        String[] strArr = this.a;
        short[] sArr = this.b;
        String[] strArr2 = this.c;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Object dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(strArr.length);
            for (int i = 0; i < strArr.length; i++) {
                dataOutputStream.writeUTF(strArr[i]);
                dataOutputStream.writeShort(sArr[i]);
                dataOutputStream.writeUTF(strArr2[i]);
            }
            aai.a("nqshIP", byteArrayOutputStream.toByteArray());
            dataOutputStream = dataOutputStream;
            dataOutputStream.close();
        } catch (Exception e) {
            dataOutputStream.printStackTrace();
        }
        aco.a().c();
    }
}
