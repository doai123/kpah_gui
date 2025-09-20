package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:gw.class */
public final class gw {
    public Vector a = new Vector();
    private qw[] i;
    private byte[][] j;
    private byte[] k;
    private byte l;
    private byte m;
    public boolean b;
    private byte n;
    public int c;
    public long d;
    public boolean e;
    private byte o;
    public static Hashtable f = new Hashtable();
    public byte g;
    private long p;
    public long h;

    /* JADX WARN: Type inference failed for: r1v2, types: [byte[], byte[][]] */
    public gw(int i, long j, boolean z, boolean z2, boolean z3, int i2, byte b) throws IOException {
        new Vector();
        this.j = new byte[]{new byte[1], new byte[1], new byte[1], new byte[1]};
        this.c = 0;
        this.o = (byte) 0;
        this.h = j;
        this.c = (short) i;
        this.g = b;
        if (j == -1) {
            this.o = (byte) 3;
        } else if (j == 0) {
            this.o = (byte) 1;
        } else {
            this.o = (byte) 2;
        }
        this.e = z2;
        hm hmVar = (hm) f.get(new StringBuffer(String.valueOf(i)).toString());
        if (hmVar != null) {
            a(hmVar.f);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [byte[], byte[][]] */
    public gw(int i, long j) throws IOException {
        new Vector();
        this.j = new byte[]{new byte[1], new byte[1], new byte[1], new byte[1]};
        this.c = 0;
        this.o = (byte) 0;
        this.h = j;
        this.c = (short) i;
        if (j == -1) {
            this.o = (byte) 3;
        } else if (j == 0) {
            this.o = (byte) 1;
        } else {
            this.o = (byte) 2;
        }
        hm hmVar = (hm) f.get(new StringBuffer(String.valueOf(i)).toString());
        if (hmVar != null) {
            a(hmVar.f);
        }
    }

    public final void a(byte b) {
        this.n = b;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [byte[], byte[][]] */
    public gw(int i) throws IOException {
        new Vector();
        this.j = new byte[]{new byte[1], new byte[1], new byte[1], new byte[1]};
        this.c = 0;
        this.o = (byte) 0;
        this.c = i;
        hm hmVar = (hm) f.get(new StringBuffer(String.valueOf(i)).toString());
        if (hmVar != null) {
            a(hmVar.f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [java.lang.Throwable] */
    private void a(byte[] bArr) throws IOException {
        Object r0;
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            int i = dataInputStream.readByte();
            this.i = new qw[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.i[i2] = new qw(dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte());
            }
            int i3 = dataInputStream.readShort();
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = dataInputStream.readByte();
                Vector vector = new Vector();
                Vector vector2 = new Vector();
                for (int i6 = 0; i6 < i5; i6++) {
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
            int unsignedByte = (short) dataInputStream.readUnsignedByte();
            this.k = new byte[unsignedByte];
            for (int i7 = 0; i7 < unsignedByte; i7++) {
                this.k[i7] = (byte) dataInputStream.readShort();
            }
            dataInputStream.readByte();
            int i8 = dataInputStream.readByte();
            this.j[0] = new byte[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                this.j[0][i9] = dataInputStream.readByte();
            }
            int i10 = dataInputStream.readByte();
            this.j[1] = new byte[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                this.j[1][i11] = dataInputStream.readByte();
            }
            int i12 = dataInputStream.readByte();
            this.j[3] = new byte[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                r0 = this.j[3];
                r0[i13] = dataInputStream.readByte();
            }
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [bw] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v59, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final void a(Graphics graphics, int i, int i2, int i3, int i4) {
        if (i3 >= this.a.size()) {
            return;
        }
        Object r0 = (bw) this.a.elementAt(i3);
        try {
            Vector vector = r0.b;
            int i5 = 0;
            while (true) {
                r0 = i5;
                if (r0 >= vector.size()) {
                    return;
                }
                hm hmVar = (hm) vector.elementAt(i5);
                qw qwVar = this.i[hmVar.c];
                dh dhVarA = ko.a((short) this.c);
                if (dhVarA != null && dhVarA.a != null) {
                    int i6 = hmVar.a;
                    int i7 = qwVar.c;
                    short s = qwVar.d;
                    short s2 = qwVar.a;
                    short s3 = qwVar.b;
                    int width = dhVarA.a.getWidth();
                    int height = dhVarA.a.getHeight();
                    if (s2 > width) {
                        s2 = 0;
                    }
                    if (s3 > height) {
                        s3 = 0;
                    }
                    if (s2 + i7 > width) {
                        i7 = width - s2;
                    }
                    if (s3 + s > height) {
                        s = height - s3;
                    }
                    int i8 = hmVar.d == 1 ? 2 : 0;
                    if (i4 == 2 || i4 == 6) {
                        i8 = i8 == 2 ? 0 : 2;
                        i6 = -(i6 + i7);
                    }
                    graphics.drawRegion(dhVarA.a, s2, s3, i7, s, i8, i + i6, i2 + hmVar.b, 0);
                }
                i5++;
            }
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v5, types: [bw] */
    /* JADX WARN: Type inference failed for: r0v52, types: [int] */
    /* JADX WARN: Type inference failed for: r0v54, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    public final void a(Graphics graphics) {
        if (this.l >= this.a.size()) {
            return;
        }
        Object r0 = (bw) this.a.elementAt(this.l);
        try {
            Vector vector = r0.b;
            int i = 0;
            while (true) {
                r0 = i;
                if (r0 >= vector.size()) {
                    return;
                }
                hm hmVar = (hm) vector.elementAt(i);
                qw qwVar = this.i[hmVar.c];
                dh dhVarA = ko.a((short) this.c);
                if (dhVarA != null && dhVarA.a != null) {
                    short s = hmVar.a;
                    short s2 = qwVar.c;
                    short s3 = qwVar.d;
                    short s4 = qwVar.a;
                    short s5 = qwVar.b;
                    int width = dhVarA.a.getWidth();
                    int height = dhVarA.a.getHeight();
                    if (s4 > width) {
                        s4 = 0;
                    }
                    if (s5 > height) {
                        s5 = 0;
                    }
                    if (s4 + s2 > width) {
                        s2 = width - s4;
                    }
                    if (s5 + s3 > height) {
                        s3 = height - s5;
                    }
                    graphics.drawRegion(dhVarA.a, s4, s5, s2, s3, hmVar.d == 1 ? 2 : 0, s + 0, 0 + hmVar.b, 0);
                }
                i++;
            }
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v5, types: [bw] */
    /* JADX WARN: Type inference failed for: r0v52, types: [int] */
    /* JADX WARN: Type inference failed for: r0v54, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    public final void b(Graphics graphics) {
        if (this.l >= this.a.size()) {
            return;
        }
        Object r0 = (bw) this.a.elementAt(this.l);
        try {
            Vector vector = r0.c;
            int i = 0;
            while (true) {
                r0 = i;
                if (r0 >= vector.size()) {
                    return;
                }
                hm hmVar = (hm) vector.elementAt(i);
                qw qwVar = this.i[hmVar.c];
                dh dhVarA = ko.a((short) this.c);
                if (dhVarA != null && dhVarA.a != null) {
                    short s = hmVar.a;
                    short s2 = qwVar.c;
                    short s3 = qwVar.d;
                    short s4 = qwVar.a;
                    short s5 = qwVar.b;
                    int width = dhVarA.a.getWidth();
                    int height = dhVarA.a.getHeight();
                    if (s4 > width) {
                        s4 = 0;
                    }
                    if (s5 > height) {
                        s5 = 0;
                    }
                    if (s4 + s2 > width) {
                        s2 = width - s4;
                    }
                    if (s5 + s3 > height) {
                        s3 = height - s5;
                    }
                    graphics.drawRegion(dhVarA.a, s4, s5, s2, s3, hmVar.d == 1 ? 2 : 0, s + 0, 0 + hmVar.b, 0);
                }
                i++;
            }
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [bw] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v59, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final void b(Graphics graphics, int i, int i2, int i3, int i4) {
        if (i3 >= this.a.size()) {
            return;
        }
        Object r0 = (bw) this.a.elementAt(i3);
        try {
            Vector vector = r0.c;
            int i5 = 0;
            while (true) {
                r0 = i5;
                if (r0 >= vector.size()) {
                    return;
                }
                hm hmVar = (hm) vector.elementAt(i5);
                qw qwVar = this.i[hmVar.c];
                dh dhVarA = ko.a((short) this.c);
                if (dhVarA != null && dhVarA.a != null) {
                    int i6 = hmVar.a;
                    int i7 = qwVar.c;
                    short s = qwVar.d;
                    short s2 = qwVar.a;
                    short s3 = qwVar.b;
                    int width = dhVarA.a.getWidth();
                    int height = dhVarA.a.getHeight();
                    if (s2 > width) {
                        s2 = 0;
                    }
                    if (s3 > height) {
                        s3 = 0;
                    }
                    if (s2 + i7 > width) {
                        i7 = width - s2;
                    }
                    if (s3 + s > height) {
                        s = height - s3;
                    }
                    int i8 = hmVar.d == 1 ? 2 : 0;
                    if (i4 == 2 || i4 == 6) {
                        i8 = i8 == 2 ? 0 : 2;
                        i6 = -(i6 + i7);
                    }
                    graphics.drawRegion(dhVarA.a, s2, s3, i7, s, i8, i + i6, i2 + hmVar.b, 0);
                }
                i5++;
            }
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v48, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [bw] */
    /* JADX WARN: Type inference failed for: r0v50, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    public final void a(Graphics graphics, int i, int i2) {
        if (this.l >= this.a.size()) {
            return;
        }
        Object r0 = (bw) this.a.elementAt(this.l);
        try {
            Vector vector = r0.b;
            int i3 = 0;
            while (true) {
                r0 = i3;
                if (r0 >= vector.size()) {
                    return;
                }
                hm hmVar = (hm) vector.elementAt(i3);
                qw qwVar = this.i[hmVar.c];
                dh dhVarA = ko.a((short) this.c);
                if (dhVarA != null && dhVarA.a != null) {
                    short s = hmVar.a;
                    short s2 = qwVar.c;
                    short s3 = qwVar.d;
                    short s4 = qwVar.a;
                    short s5 = qwVar.b;
                    int width = dhVarA.a.getWidth();
                    int height = dhVarA.a.getHeight();
                    if (s4 > width) {
                        s4 = 0;
                    }
                    if (s5 > height) {
                        s5 = 0;
                    }
                    if (s4 + s2 > width) {
                        s2 = width - s4;
                    }
                    if (s5 + s3 > height) {
                        s3 = height - s5;
                    }
                    graphics.drawRegion(dhVarA.a, s4, s5, s2, s3, hmVar.d == 1 ? 2 : 0, i + s, i2 + hmVar.b, 0);
                }
                i3++;
            }
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v47, types: [int] */
    /* JADX WARN: Type inference failed for: r0v49, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [bw] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    public final void b(Graphics graphics, int i, int i2) {
        if (this.l >= this.a.size()) {
            return;
        }
        Object r0 = (bw) this.a.elementAt(this.l);
        try {
            Vector vector = r0.c;
            int i3 = 0;
            while (true) {
                r0 = i3;
                if (r0 >= vector.size()) {
                    return;
                }
                hm hmVar = (hm) vector.elementAt(i3);
                qw qwVar = this.i[hmVar.c];
                dh dhVarA = ko.a((short) this.c);
                if (dhVarA != null && dhVarA.a != null) {
                    short s = hmVar.a;
                    short s2 = qwVar.c;
                    short s3 = qwVar.d;
                    short s4 = qwVar.a;
                    short s5 = qwVar.b;
                    int width = dhVarA.a.getWidth();
                    int height = dhVarA.a.getHeight();
                    if (s4 > width) {
                        s4 = 0;
                    }
                    if (s5 > height) {
                        s5 = 0;
                    }
                    if (s4 + s2 > width) {
                        s2 = width - s4;
                    }
                    if (s5 + s3 > height) {
                        s3 = height - s5;
                    }
                    graphics.drawRegion(dhVarA.a, s4, s5, s2, s3, hmVar.d == 1 ? 2 : 0, i + s, i2 + hmVar.b, 0);
                }
                i3++;
            }
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }

    public final void a() {
        try {
            switch (this.o) {
                case 0:
                case 1:
                    this.m = (byte) (this.m + 1);
                    if (this.m < this.k.length) {
                        this.l = this.k[this.m];
                    }
                    if (this.m >= this.k.length) {
                        this.m = (byte) 0;
                        this.b = true;
                        break;
                    }
                    break;
                case 2:
                    this.m = (byte) (this.m + 1);
                    if (this.m > this.k.length - 1) {
                        this.m = (byte) 0;
                    }
                    if (this.m < this.k.length) {
                        this.l = this.k[this.m];
                    }
                    if (this.h - System.currentTimeMillis() < 0) {
                        this.b = true;
                        break;
                    }
                    break;
                case 3:
                    this.m = (byte) (this.m + 1);
                    if (this.m < this.k.length) {
                        this.l = this.k[this.m];
                    }
                    if (this.m > this.k.length) {
                        if (this.n <= 0) {
                            this.m = (byte) 0;
                            break;
                        } else if (System.currentTimeMillis() - this.p > this.n * 1000) {
                            this.m = (byte) 0;
                            this.p = System.currentTimeMillis();
                            break;
                        }
                    }
                    break;
            }
        } catch (Exception unused) {
        }
    }
}
