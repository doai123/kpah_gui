package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:il.class */
public final class il {
    private Vector b = new Vector();
    private Vector c;
    private qw[] d;
    public byte[] a;
    private static byte[] e = {0, 0, 1, 2, 3, 1, 1, 1, 1};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [il] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.util.Vector] */
    /* JADX WARN: Type inference failed for: r12v8, types: [int] */
    /* JADX WARN: Type inference failed for: r16v6, types: [int] */
    public il(byte[] bArr) throws IOException {
        Object r0 = this;
        r0.c = new Vector();
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            int i = dataInputStream.readByte();
            this.d = new qw[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.d[i2] = new qw(dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte());
            }
            short s = dataInputStream.readShort();
            for (short s2 = 0; s2 < s; s2++) {
                byte b = dataInputStream.readByte();
                Vector vector = new Vector();
                for (byte b2 = 0; b2 < b; b2++) {
                    vector.addElement(new hm(dataInputStream.readShort(), dataInputStream.readShort(), dataInputStream.readByte()));
                }
                this.b.addElement(new bw(vector));
            }
            int i3 = dataInputStream.readShort();
            this.a = new byte[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                this.a[i4] = (byte) dataInputStream.readShort();
            }
            dataInputStream.readByte();
            dataInputStream.readByte();
            byte[] bArr2 = new byte[dataInputStream.readByte()];
            dataInputStream.read(bArr2);
            this.c.addElement(new ao(bArr2));
            byte[] bArr3 = new byte[dataInputStream.readByte()];
            dataInputStream.read(bArr3);
            this.c.addElement(new ao(bArr3));
            byte[] bArr4 = new byte[dataInputStream.readByte()];
            dataInputStream.read(bArr4);
            this.c.addElement(new ao(bArr4));
            byte[] bArr5 = new byte[dataInputStream.readByte()];
            dataInputStream.read(bArr5);
            ao aoVar = new ao(bArr5);
            r0 = this.c;
            r0.addElement(aoVar);
        } catch (Exception e2) {
            r0.printStackTrace();
        }
    }

    public final ao a(int i) {
        return (ao) this.c.elementAt(e[i]);
    }

    public final int a(int i, int i2) {
        ao aoVar = (ao) this.c.elementAt(e[i2]);
        if (i < aoVar.a.length) {
            return aoVar.a[i];
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final void a(Graphics graphics, int i, int i2, int i3, int i4, Image image) {
        if (image == null) {
            return;
        }
        bw bwVar = (bw) this.b.elementAt(i);
        Object r0 = 0;
        int i5 = 0;
        while (true) {
            try {
                r0 = i5;
                if (r0 >= bwVar.a.size()) {
                    return;
                }
                hm hmVar = (hm) bwVar.a.elementAt(i5);
                qw qwVar = this.d[hmVar.c];
                int i6 = hmVar.a;
                if (i4 == 2) {
                    i6 = (-i6) - qwVar.c;
                }
                Graphics graphics2 = graphics;
                graphics2.drawRegion(image, qwVar.a, qwVar.b, qwVar.c, qwVar.d, i4, i2 + i6, i3 + hmVar.b, 0);
                i5++;
                r0 = graphics2;
            } catch (Exception e2) {
                r0.printStackTrace();
                return;
            }
        }
    }
}
