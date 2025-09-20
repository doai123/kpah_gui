package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:acf.class */
public final class acf {
    public static acf a;
    private String[] c;
    private int[] d;
    private int[] e;
    private byte[] f;
    private int g;
    private int h;
    private String i;
    private byte[] j;
    private int k;
    public static final String[] b = {"/c/leg/", "/c/body/", "/c/head/", "/c/hat/", "/c/coat/"};
    private DataInputStream l;

    public acf() {
        this.j = new byte[]{78, 103, 117, 121, 101, 110, 86, 97, 110, 77, 105, 110, 104};
        this.k = this.j.length;
    }

    public static void a() {
        if (a != null) {
            a.b();
        }
        a = null;
        System.gc();
    }

    public acf(String str, byte[] bArr) throws IOException {
        this.j = new byte[]{78, 103, 117, 121, 101, 110, 86, 97, 110, 77, 105, 110, 104};
        this.k = this.j.length;
        int i = 0;
        int i2 = 0;
        this.i = str;
        this.h = 0;
        if (bArr == null) {
            this.l = new DataInputStream(getClass().getResourceAsStream(this.i));
        } else {
            this.l = new DataInputStream(new ByteArrayInputStream(bArr));
        }
        if (this.l == null) {
            a = null;
            return;
        }
        try {
            this.g = this.l.readUnsignedByte();
            this.h++;
            this.c = new String[this.g];
            this.d = new int[this.g];
            this.e = new int[this.g];
            for (int i3 = 0; i3 < this.g; i3++) {
                int i4 = this.l.readByte();
                byte[] bArr2 = new byte[i4];
                this.l.read(bArr2);
                b(bArr2);
                this.c[i3] = new String(bArr2);
                this.d[i3] = i;
                this.e[i3] = this.l.readUnsignedShort();
                i += this.e[i3];
                i2 += this.e[i3];
                this.h += i4 + 3;
            }
            this.f = new byte[i2];
            this.l.readFully(this.f);
            b(this.f);
        } catch (Exception e) {
            new StringBuffer(String.valueOf(str)).append(" Error in fileback constructor > ").append(e.toString()).toString();
        }
        b();
    }

    public static Image a(String str) {
        return a.d(new StringBuffer(String.valueOf(str)).append(".png").toString());
    }

    public static void b(String str) {
        a = new acf(str, null);
    }

    public static void a(byte[] bArr) {
        a = new acf("", bArr);
    }

    private void b(byte[] bArr) {
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (bArr[i] ^ this.j[i % this.k]);
        }
    }

    public final void b() {
        try {
            if (this.l != null) {
                this.l.close();
            }
        } catch (IOException unused) {
        }
    }

    public final byte[] c(String str) throws Exception {
        for (int i = 0; i < this.g; i++) {
            if (this.c[i].compareTo(str) == 0) {
                byte[] bArr = new byte[this.e[i]];
                System.arraycopy(this.f, this.d[i], bArr, 0, this.e[i]);
                return bArr;
            }
        }
        throw new Exception(new StringBuffer("File '").append(str).append("' not found!").toString());
    }

    public final Image d(String str) {
        for (int i = 0; i < this.g; i++) {
            if (this.c[i].compareTo(str) == 0) {
                return Image.createImage(this.f, this.d[i], this.e[i]);
            }
        }
        return null;
    }

    public final InputStream e(String str) {
        for (int i = 0; i < this.g; i++) {
            if (this.c[i].compareTo(str) == 0) {
                byte[] bArr = new byte[this.e[i]];
                System.arraycopy(this.f, this.d[i], bArr, 0, this.e[i]);
                return new ByteArrayInputStream(bArr);
            }
        }
        return null;
    }
}
