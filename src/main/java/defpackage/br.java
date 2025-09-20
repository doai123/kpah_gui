package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:br.class */
public final class br {
    private int d;
    private int e;
    private int[][] f;
    private int[][] g;
    private int[][] h;
    private int[][] i;
    public Image b;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    public int c;
    private static byte[][] r = {new byte[]{0, 0, 1, 2, 3, 4}, new byte[]{0, 0, 1, 2, 3, 4}, new byte[6], new byte[6], new byte[]{0, 1, 0, 1, 0, 1}};
    public int a = 0;
    private int[][] j = new int[4][6];
    private int[][] k = new int[4][6];

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], byte[][]] */
    static {
        int[] iArr = {0, 2, 1};
    }

    public final void a(byte[] bArr, int i) {
        ByteArrayInputStream byteArrayInputStream = null;
        DataInputStream dataInputStream = null;
        ByteArrayInputStream byteArrayInputStream2 = null;
        DataInputStream dataInputStream2 = null;
        try {
            ByteArrayInputStream byteArrayInputStream3 = new ByteArrayInputStream(bArr);
            DataInputStream dataInputStream3 = new DataInputStream(byteArrayInputStream3);
            byte[] bArr2 = new byte[dataInputStream3.readShort()];
            dataInputStream3.read(bArr2, 0, bArr2.length);
            this.b = Image.createImage(bArr2, 0, bArr2.length);
            byte[] bArr3 = new byte[dataInputStream3.readShort()];
            dataInputStream3.read(bArr3, 0, bArr3.length);
            ByteArrayInputStream byteArrayInputStream4 = new ByteArrayInputStream(bArr3);
            DataInputStream dataInputStream4 = new DataInputStream(byteArrayInputStream4);
            this.n = yi.a(dataInputStream4);
            this.o = yi.a(dataInputStream4);
            this.p = yi.a(dataInputStream4);
            this.q = yi.a(dataInputStream4);
            this.l = yi.a(dataInputStream4);
            this.m = yi.a(dataInputStream4);
            try {
                if (i < 4) {
                    for (int i2 = 0; i2 < 4; i2++) {
                        for (int i3 = 0; i3 < this.f[i2].length; i3++) {
                            this.f[i2][i3] = dataInputStream4.read();
                            this.g[i2][i3] = dataInputStream4.read();
                            this.h[i2][i3] = dataInputStream4.read();
                            this.i[i2][i3] = dataInputStream4.read();
                        }
                        for (int i4 = 0; i4 < 6; i4++) {
                            this.j[i2][i4] = yi.a(dataInputStream4);
                            this.k[i2][i4] = yi.a(dataInputStream4);
                        }
                    }
                } else {
                    for (int i5 = 0; i5 < 3; i5++) {
                        for (int i6 = 0; i6 < this.f[i5].length; i6++) {
                            this.f[i5][i6] = dataInputStream4.read();
                            this.g[i5][i6] = dataInputStream4.read();
                            this.h[i5][i6] = dataInputStream4.read();
                            this.i[i5][i6] = dataInputStream4.read();
                        }
                    }
                    for (int i7 = 0; i7 < 4; i7++) {
                        for (int i8 = 0; i8 < 6; i8++) {
                            this.j[i7][i8] = yi.a(dataInputStream4);
                            this.k[i7][i8] = yi.a(dataInputStream4);
                        }
                    }
                }
            } catch (Exception unused) {
            }
            try {
                byteArrayInputStream3.close();
            } catch (Exception unused2) {
            }
            try {
                byteArrayInputStream4.close();
            } catch (Exception unused3) {
            }
            try {
                dataInputStream4.close();
            } catch (Exception unused4) {
            }
            try {
                dataInputStream3.close();
            } catch (Exception unused5) {
            }
        } catch (Exception unused6) {
            try {
                byteArrayInputStream.close();
            } catch (Exception unused7) {
            }
            try {
                byteArrayInputStream2.close();
            } catch (Exception unused8) {
            }
            try {
                dataInputStream2.close();
            } catch (Exception unused9) {
            }
            try {
                dataInputStream.close();
            } catch (Exception unused10) {
            }
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Exception unused11) {
            }
            try {
                byteArrayInputStream2.close();
            } catch (Exception unused12) {
            }
            try {
                dataInputStream2.close();
            } catch (Exception unused13) {
            }
            try {
                dataInputStream.close();
            } catch (Exception unused14) {
            }
            throw th;
        }
    }

    private void a(int i, int i2) throws IOException {
        DataInputStream dataInputStream = null;
        ByteArrayInputStream byteArrayInputStream = null;
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream("".getClass().getResourceAsStream(new StringBuffer(String.valueOf(acf.b[i])).append(i2).toString()));
            dataInputStream = dataInputStream3;
            byte[] bArr = new byte[dataInputStream3.readShort()];
            dataInputStream.read(bArr, 0, bArr.length);
            this.b = Image.createImage(bArr, 0, bArr.length);
            byte[] bArr2 = new byte[dataInputStream.readShort()];
            dataInputStream.read(bArr2, 0, bArr2.length);
            byteArrayInputStream = new ByteArrayInputStream(bArr2);
            dataInputStream2 = new DataInputStream(byteArrayInputStream);
            this.n = yi.a(dataInputStream2);
            this.o = yi.a(dataInputStream2);
            this.p = yi.a(dataInputStream2);
            this.q = yi.a(dataInputStream2);
            this.l = yi.a(dataInputStream2);
            this.m = yi.a(dataInputStream2);
            for (int i3 = 0; i3 < 3; i3++) {
                for (int i4 = 0; i4 < this.f[i3].length; i4++) {
                    this.f[i3][i4] = dataInputStream2.read();
                    this.g[i3][i4] = dataInputStream2.read();
                    this.h[i3][i4] = dataInputStream2.read();
                    this.i[i3][i4] = dataInputStream2.read();
                }
            }
            for (int i5 = 0; i5 < 4; i5++) {
                for (int i6 = 0; i6 < 6; i6++) {
                    this.j[i5][i6] = yi.a(dataInputStream2);
                    this.k[i5][i6] = yi.a(dataInputStream2);
                }
            }
            dataInputStream2.close();
            try {
                ByteArrayInputStream byteArrayInputStream2 = null;
                byteArrayInputStream2.close();
            } catch (Exception unused) {
            }
            try {
                byteArrayInputStream.close();
            } catch (Exception unused2) {
            }
            try {
                dataInputStream2.close();
            } catch (Exception unused3) {
            }
            try {
                dataInputStream.close();
            } catch (Exception unused4) {
            }
        } catch (Exception unused5) {
            ByteArrayInputStream byteArrayInputStream3 = null;
            try {
                byteArrayInputStream3.close();
            } catch (Exception unused6) {
            }
            try {
                byteArrayInputStream.close();
            } catch (Exception unused7) {
            }
            try {
                dataInputStream2.close();
            } catch (Exception unused8) {
            }
            try {
                dataInputStream.close();
            } catch (Exception unused9) {
            }
        } catch (Throwable th) {
            try {
                ByteArrayInputStream byteArrayInputStream4 = null;
                byteArrayInputStream4.close();
            } catch (Exception unused10) {
            }
            try {
                byteArrayInputStream.close();
            } catch (Exception unused11) {
            }
            try {
                dataInputStream2.close();
            } catch (Exception unused12) {
            }
            try {
                dataInputStream.close();
            } catch (Exception unused13) {
            }
            throw th;
        }
    }

    private void b(int i, int i2) throws IOException {
        DataInputStream dataInputStream = null;
        ByteArrayInputStream byteArrayInputStream = null;
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream("".getClass().getResourceAsStream(new StringBuffer(String.valueOf(acf.b[i])).append(i2).toString()));
            dataInputStream = dataInputStream3;
            byte[] bArr = new byte[dataInputStream3.readShort()];
            dataInputStream.read(bArr, 0, bArr.length);
            this.b = Image.createImage(bArr, 0, bArr.length);
            byte[] bArr2 = new byte[dataInputStream.readShort()];
            dataInputStream.read(bArr2, 0, bArr2.length);
            byteArrayInputStream = new ByteArrayInputStream(bArr2);
            dataInputStream2 = new DataInputStream(byteArrayInputStream);
            this.n = yi.a(dataInputStream2);
            this.o = yi.a(dataInputStream2);
            this.p = yi.a(dataInputStream2);
            this.q = yi.a(dataInputStream2);
            this.l = yi.a(dataInputStream2);
            this.m = yi.a(dataInputStream2);
            for (int i3 = 0; i3 < 4; i3++) {
                for (int i4 = 0; i4 < this.f[i3].length; i4++) {
                    try {
                        this.f[i3][i4] = dataInputStream2.read();
                        this.g[i3][i4] = dataInputStream2.read();
                        this.h[i3][i4] = dataInputStream2.read();
                        this.i[i3][i4] = dataInputStream2.read();
                    } catch (Exception unused) {
                    }
                }
                for (int i5 = 0; i5 < 6; i5++) {
                    this.j[i3][i5] = yi.a(dataInputStream2);
                    this.k[i3][i5] = yi.a(dataInputStream2);
                }
            }
            try {
                ByteArrayInputStream byteArrayInputStream2 = null;
                byteArrayInputStream2.close();
            } catch (Exception unused2) {
            }
            try {
                byteArrayInputStream.close();
            } catch (Exception unused3) {
            }
            try {
                dataInputStream2.close();
            } catch (Exception unused4) {
            }
            try {
                dataInputStream.close();
            } catch (Exception unused5) {
            }
        } catch (Exception unused6) {
            ByteArrayInputStream byteArrayInputStream3 = null;
            try {
                byteArrayInputStream3.close();
            } catch (Exception unused7) {
            }
            try {
                byteArrayInputStream.close();
            } catch (Exception unused8) {
            }
            try {
                dataInputStream2.close();
            } catch (Exception unused9) {
            }
            try {
                dataInputStream.close();
            } catch (Exception unused10) {
            }
        } catch (Throwable th) {
            try {
                ByteArrayInputStream byteArrayInputStream4 = null;
                byteArrayInputStream4.close();
            } catch (Exception unused11) {
            }
            try {
                byteArrayInputStream.close();
            } catch (Exception unused12) {
            }
            try {
                dataInputStream2.close();
            } catch (Exception unused13) {
            }
            try {
                dataInputStream.close();
            } catch (Exception unused14) {
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public br(int i, int i2) throws IOException {
        int i3;
        int[] iArr = {new int[]{1, 1, 0}, new int[]{1, 1, 0}};
        int[] iArr2 = {new int[]{3, 2, 2}, new int[]{3, 2, 2}};
        this.d = i;
        this.e = i2;
        switch (i) {
            case 0:
            case 1:
                i3 = 5;
                break;
            case 2:
            case 3:
                i3 = 1;
                break;
            default:
                i3 = 2;
                break;
        }
        this.f = new int[4][i3];
        this.g = new int[4][i3];
        this.h = new int[4][i3];
        this.i = new int[4][i3];
        if (i < 4) {
            b(i, i2);
        } else {
            a(i, i2);
        }
    }

    public final void a(Graphics graphics, int i, int i2, int i3, int i4) {
        if (this.d < 0) {
            return;
        }
        int i5 = 0;
        int i6 = i3;
        if (i3 > 2) {
            i5 = 2;
            i6 = 2;
        }
        if (this.b != null) {
            int i7 = this.j[i6][i4];
            int i8 = this.k[i6][i4];
            int width = this.h[i6][r[this.d][i4]];
            int height = this.i[i6][r[this.d][i4]];
            int i9 = this.f[i6][r[this.d][i4]];
            int i10 = this.g[i6][r[this.d][i4]];
            if (i9 > this.b.getWidth()) {
                i9 = 0;
            }
            if (i10 > this.b.getHeight()) {
                i10 = 0;
            }
            if (i9 + width > this.b.getWidth()) {
                width = this.b.getWidth() - i9;
            }
            if (i10 + height > this.b.getHeight()) {
                height = this.b.getHeight() - i10;
            }
            if (i3 > 2) {
                i7 = (-this.j[i6][i4]) - width;
                i8 = this.k[i6][i4];
            }
            graphics.drawRegion(this.b, i9, i10, width, height, i5, i + i7, i2 + i8, 0);
        } else {
            yi.a(graphics, i, i3, i4, this.d);
        }
        System.currentTimeMillis();
    }

    public final void a(Graphics graphics, short s, short s2, int i, int i2) {
        try {
            if (this.b != null) {
                int width = this.h[i][r[this.d][i2]];
                int height = this.i[i][r[this.d][i2]];
                int i3 = this.f[i][r[this.d][i2]];
                int i4 = this.g[i][r[this.d][i2]];
                if (i3 > this.b.getWidth()) {
                    i3 = 0;
                }
                if (i4 > this.b.getHeight()) {
                    i4 = 0;
                }
                if (i3 + width > this.b.getWidth()) {
                    width = this.b.getWidth() - i3;
                }
                if (i4 + height > this.b.getHeight()) {
                    height = this.b.getHeight() - i4;
                }
                graphics.drawRegion(this.b, i3, i4, width, height, 0, s, s2, 3);
            }
        } catch (Exception unused) {
            System.out.println(new StringBuffer("LOI PART ").append(this.e).toString());
        }
    }

    public final void a(Graphics graphics, short s, short s2) {
        try {
            if (this.b != null) {
                graphics.drawRegion(this.b, this.n, this.o, this.p, this.q, 0, s + this.l, s2 + this.m, 0);
            }
        } catch (Exception unused) {
        }
    }
}
