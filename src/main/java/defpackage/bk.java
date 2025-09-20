package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:bk.class */
public final class bk {
    private qw[] d;
    private byte[] e;
    private short f;
    private short g;
    private static byte[][] i = {new byte[]{0, 0, 1, 2, 3, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new byte[]{4, 4, 5, 6, 7, 5, 5, 5, 5, 5, 5, 5, 5, 5}, new byte[]{8, 8, 9, 10, 11, 9, 9, 9, 9, 9, 9, 9, 9, 9}};
    private Vector b = new Vector();
    private Vector c = new Vector();
    private String h = "";
    public byte a = 0;

    public bk(byte[] bArr, int i2) throws IOException {
        a(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v133, types: [java.util.Vector] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.Vector] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r16v17, types: [int] */
    /* JADX WARN: Type inference failed for: r18v2, types: [int] */
    /* JADX WARN: Type inference failed for: r19v3, types: [int] */
    private void a(byte[] bArr) throws IOException {
        DataInputStream dataInputStream = null;
        ByteArrayInputStream byteArrayInputStream = null;
        this.b.removeAllElements();
        Object r0 = this.c;
        r0.removeAllElements();
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
                DataInputStream dataInputStream2 = new DataInputStream(byteArrayInputStream);
                dataInputStream = dataInputStream2;
                int i2 = dataInputStream2.readByte();
                this.d = new qw[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    this.d[i3] = new qw(dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte());
                }
                int iD = 0;
                int i4 = -1000000;
                short s = dataInputStream.readShort();
                for (short s2 = 0; s2 < s; s2++) {
                    byte b = dataInputStream.readByte();
                    Vector vector = new Vector();
                    for (byte b2 = 0; b2 < b; b2++) {
                        hm hmVar = new hm(dataInputStream.readShort(), dataInputStream.readShort(), dataInputStream.readByte());
                        hmVar.d = dataInputStream.readByte();
                        hmVar.e = dataInputStream.readByte();
                        vector.addElement(hmVar);
                        if (s2 == false) {
                            if (i4 < hmVar.b + this.d[hmVar.c].d) {
                                i4 = hmVar.b + this.d[hmVar.c].d;
                            }
                            if (iD < yg.d(hmVar.b)) {
                                iD = yg.d(hmVar.b);
                            }
                        }
                    }
                    if (s2 == false && i4 <= -5) {
                        this.a = (byte) i4;
                    }
                    this.b.addElement(new bw(vector, null));
                }
                this.f = this.d[0].c;
                this.g = (short) iD;
                int i5 = dataInputStream.readShort();
                this.e = new byte[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    this.e[i6] = (byte) dataInputStream.readShort();
                }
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
                this.c.addElement(new ao(bArr5));
                byte[] bArr6 = new byte[dataInputStream.readByte()];
                dataInputStream.read(bArr6);
                this.c.addElement(new ao(bArr6));
                byte[] bArr7 = new byte[dataInputStream.readByte()];
                dataInputStream.read(bArr7);
                this.c.addElement(new ao(bArr7));
                byte[] bArr8 = new byte[dataInputStream.readByte()];
                dataInputStream.read(bArr8);
                this.c.addElement(new ao(bArr8));
                byte[] bArr9 = new byte[dataInputStream.readByte()];
                dataInputStream.read(bArr9);
                this.c.addElement(new ao(bArr9));
                if (dataInputStream.available() > 0) {
                    dataInputStream.readByte();
                    for (short s3 = 0; s3 < s; s3++) {
                        bw bwVar = (bw) this.b.elementAt(s3);
                        bwVar.d = dataInputStream.readByte();
                        bwVar.e = dataInputStream.readByte();
                    }
                }
                if (dataInputStream.available() > 0) {
                    byte[] bArr10 = new byte[dataInputStream.readByte()];
                    dataInputStream.read(bArr10);
                    this.c.addElement(new ao(bArr10));
                    byte[] bArr11 = new byte[dataInputStream.readByte()];
                    dataInputStream.read(bArr11);
                    this.c.addElement(new ao(bArr11));
                    byte[] bArr12 = new byte[dataInputStream.readByte()];
                    dataInputStream.read(bArr12);
                    this.c.addElement(new ao(bArr12));
                    byte[] bArr13 = new byte[dataInputStream.readByte()];
                    dataInputStream.read(bArr13);
                    ao aoVar = new ao(bArr13);
                    r0 = this.c;
                    r0.addElement(aoVar);
                }
                try {
                    dataInputStream.close();
                } catch (Exception unused) {
                }
                try {
                    byteArrayInputStream.close();
                } catch (Exception unused2) {
                }
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Exception unused3) {
                }
                try {
                    byteArrayInputStream.close();
                } catch (Exception unused4) {
                }
                throw th;
            }
        } catch (Exception e) {
            r0.printStackTrace();
            try {
                dataInputStream.close();
            } catch (Exception unused5) {
            }
            try {
                byteArrayInputStream.close();
            } catch (Exception unused6) {
            }
        }
    }

    public final ao a(int i2, int i3) {
        return (ao) this.c.elementAt(i[i3][i2]);
    }

    public final int a(int i2, int i3, int i4) {
        ao aoVar = (ao) this.c.elementAt(i[i4][i3]);
        if (i2 < aoVar.a.length) {
            return aoVar.a[i2];
        }
        return 0;
    }

    public final byte[] a(int i2) {
        bw bwVar = (bw) this.b.elementAt(i2);
        return bwVar != null ? new byte[]{bwVar.d, bwVar.e} : new byte[2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v47, types: [int] */
    public final void a(Graphics graphics, int i2, int i3, int i4, int i5, Image image, int i6) {
        Graphics graphics2;
        Image image2;
        short s;
        short s2;
        int i7;
        short s3;
        int i8;
        if (image == null) {
            return;
        }
        bw bwVar = (bw) this.b.elementAt(i2);
        if (bwVar != null) {
            bwVar.getClass();
        }
        if (bwVar.c == null) {
            return;
        }
        for (int i9 = 0; i9 < bwVar.c.size(); i9++) {
            try {
                hm hmVar = (hm) bwVar.c.elementAt(i9);
                qw qwVar = this.d[hmVar.c];
                int i10 = hmVar.a;
                short s4 = hmVar.b;
                int i11 = s4;
                if (s4 < -40) {
                    i11 += i6;
                }
                int width = qwVar.c;
                short height = qwVar.d;
                short s5 = qwVar.a;
                short s6 = qwVar.b;
                if (s5 > image.getWidth()) {
                    s5 = 0;
                }
                if (s6 > image.getHeight()) {
                    s6 = 0;
                }
                if (s5 + width > image.getWidth()) {
                    width = image.getWidth() - s5;
                }
                if (s6 + height > image.getHeight()) {
                    height = image.getHeight() - s6;
                }
                if (i5 == 2) {
                    i10 = (-i10) - width;
                }
                if (hmVar.d != 1) {
                    graphics2 = graphics;
                    image2 = image;
                    s = s5;
                    s2 = s6;
                    i7 = width;
                    s3 = height;
                    i8 = i5;
                } else {
                    graphics2 = graphics;
                    image2 = image;
                    s = s5;
                    s2 = s6;
                    i7 = width;
                    s3 = height;
                    i8 = i5 == 2 ? 0 : 2;
                }
                graphics2.drawRegion(image2, s, s2, i7, s3, i8, i3 + i10, i4 + i11, 0);
            } catch (Exception e) {
                System.out.println(new StringBuffer("loi dataeff: ").append(this.h).toString());
                e.printStackTrace();
                return;
            }
        }
    }

    public final short a() {
        return this.f;
    }

    public final short b() {
        return this.g;
    }
}
