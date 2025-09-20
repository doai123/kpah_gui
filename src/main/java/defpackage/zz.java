package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:zz.class */
public final class zz {
    private qw[] c;
    private byte[] d;
    private static byte[][] f = {new byte[]{0, 0, 1, 2, 3, 1, 1, 1, 1, 1, 1, 1, 1}, new byte[]{4, 4, 5, 6, 7, 5, 5, 5, 5, 5, 5, 5, 5}};
    private Vector a = new Vector();
    private Vector b = new Vector();
    private String e = "";

    public zz(byte[] bArr) throws IOException {
        a(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v79, types: [java.util.Vector] */
    /* JADX WARN: Type inference failed for: r13v15, types: [int] */
    /* JADX WARN: Type inference failed for: r17v2, types: [int] */
    private void a(byte[] bArr) throws IOException {
        Object r0 = 0;
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            int i = dataInputStream.readByte();
            this.c = new qw[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.c[i2] = new qw(dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte());
            }
            short s = dataInputStream.readShort();
            for (short s2 = 0; s2 < s; s2++) {
                byte b = dataInputStream.readByte();
                Vector vector = new Vector();
                Vector vector2 = new Vector();
                for (byte b2 = 0; b2 < b; b2++) {
                    hm hmVar = new hm(dataInputStream.readShort(), dataInputStream.readShort(), dataInputStream.readByte());
                    hmVar.d = dataInputStream.readByte();
                    hmVar.e = dataInputStream.readByte();
                    if (hmVar.e == 0) {
                        vector.addElement(hmVar);
                    } else {
                        vector2.addElement(hmVar);
                    }
                }
                this.a.addElement(new bw(vector, vector2));
            }
            int i3 = dataInputStream.readShort();
            this.d = new byte[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                this.d[i4] = (byte) dataInputStream.readShort();
            }
            byte[] bArr2 = new byte[dataInputStream.readByte()];
            dataInputStream.read(bArr2);
            this.b.addElement(new ao(bArr2));
            byte[] bArr3 = new byte[dataInputStream.readByte()];
            dataInputStream.read(bArr3);
            this.b.addElement(new ao(bArr3));
            byte[] bArr4 = new byte[dataInputStream.readByte()];
            dataInputStream.read(bArr4);
            this.b.addElement(new ao(bArr4));
            byte[] bArr5 = new byte[dataInputStream.readByte()];
            dataInputStream.read(bArr5);
            this.b.addElement(new ao(bArr5));
            byte[] bArr6 = new byte[dataInputStream.readByte()];
            dataInputStream.read(bArr6);
            this.b.addElement(new ao(bArr6));
            byte[] bArr7 = new byte[dataInputStream.readByte()];
            dataInputStream.read(bArr7);
            this.b.addElement(new ao(bArr7));
            byte[] bArr8 = new byte[dataInputStream.readByte()];
            dataInputStream.read(bArr8);
            this.b.addElement(new ao(bArr8));
            byte[] bArr9 = new byte[dataInputStream.readByte()];
            dataInputStream.read(bArr9);
            ao aoVar = new ao(bArr9);
            r0 = this.b;
            r0.addElement(aoVar);
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }

    public final ao a(int i, int i2) {
        return (ao) this.b.elementAt(f[i2][i]);
    }

    public final int a(int i, int i2, int i3) {
        ao aoVar = (ao) this.b.elementAt(f[i3][i2]);
        if (i < aoVar.a.length) {
            return aoVar.a[i];
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [int] */
    public final void a(Graphics graphics, int i, int i2, int i3, int i4, Image image) {
        Graphics graphics2;
        Image image2;
        short s;
        short s2;
        int i5;
        short s3;
        int i6;
        if (image == null) {
            return;
        }
        bw bwVar = (bw) this.a.elementAt(i);
        try {
            Vector vector = new Vector();
            for (int i7 = 0; i7 < bwVar.b.size(); i7++) {
                vector.addElement(bwVar.b.elementAt(i7));
            }
            for (int i8 = 0; i8 < bwVar.a.size(); i8++) {
                vector.addElement(bwVar.a.elementAt(i8));
            }
            for (int i9 = 0; i9 < vector.size(); i9++) {
                hm hmVar = (hm) vector.elementAt(i9);
                qw qwVar = this.c[hmVar.c];
                int i10 = hmVar.a;
                int width = qwVar.c;
                short height = qwVar.d;
                short s4 = qwVar.a;
                short s5 = qwVar.b;
                if (s4 > image.getWidth()) {
                    s4 = 0;
                }
                if (s5 > image.getHeight()) {
                    s5 = 0;
                }
                if (s4 + width > image.getWidth()) {
                    width = image.getWidth() - s4;
                }
                if (s5 + height > image.getHeight()) {
                    height = image.getHeight() - s5;
                }
                if (i4 == 2) {
                    i10 = (-i10) - width;
                }
                if (hmVar.d != 1) {
                    graphics2 = graphics;
                    image2 = image;
                    s = s4;
                    s2 = s5;
                    i5 = width;
                    s3 = height;
                    i6 = i4;
                } else {
                    graphics2 = graphics;
                    image2 = image;
                    s = s4;
                    s2 = s5;
                    i5 = width;
                    s3 = height;
                    i6 = i4 == 2 ? 0 : 2;
                }
                graphics2.drawRegion(image2, s, s2, i5, s3, i6, i2 + i10, i3 + hmVar.b, 0);
            }
        } catch (Exception e) {
            System.out.println(new StringBuffer("loi dataeff: ").append(this.e).toString());
            e.printStackTrace();
        }
    }
}
