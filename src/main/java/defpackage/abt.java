package defpackage;

import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:abt.class */
public final class abt {
    public byte[] a;
    public ad[] b;
    public Image c;
    public uq[] d;
    public short e;

    /* JADX WARN: Type inference failed for: r0v28, types: [byte[], java.lang.Throwable] */
    public final void a(abs absVar) {
        Object r0;
        try {
            byte[] bArr = new byte[absVar.b().readShort()];
            absVar.b().read(bArr);
            this.c = yi.b(bArr);
            int i = absVar.b().readByte();
            this.b = new ad[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.b[i2] = new ad();
                this.b[i2].c = absVar.b().readByte();
                this.b[i2].d = absVar.b().readByte();
                this.b[i2].e = absVar.b().readByte();
                this.b[i2].a = absVar.b().readByte();
                this.b[i2].b = absVar.b().readByte();
            }
            int i3 = absVar.b().readByte();
            this.d = new uq[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                this.d[i4] = new uq();
                int i5 = absVar.b().readByte();
                this.d[i4].a = new byte[i5];
                this.d[i4].b = new byte[i5];
                this.d[i4].c = new byte[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    this.d[i4].a[i6] = absVar.b().readByte();
                    this.d[i4].b[i6] = absVar.b().readByte();
                    this.d[i4].c[i6] = absVar.b().readByte();
                }
            }
            int i7 = absVar.b().readByte();
            this.a = new byte[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                r0 = this.a;
                r0[i8] = absVar.b().readByte();
            }
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }
}
