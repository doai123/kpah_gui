package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:gk.class */
public final class gk {
    private Image[] f;
    public byte[] a;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public byte[] e;
    private short[] g;
    private short[] h;

    public gk() {
        this.f = new Image[1];
    }

    public final void a(Graphics graphics, int i, int i2, int i3, int i4, int i5, int i6) {
        graphics.drawRegion(this.f[0], this.b[i3], this.c[i3], this.d[i3], this.e[i3], i4, i + (this.g[i3] * i5), i2 + this.h[i3], 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [gk] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    public gk(int i) throws IOException {
        short[] sArr = this;
        sArr.f = new Image[1];
        try {
            this.f[0] = yi.a(acf.a.c(new StringBuffer(String.valueOf(i)).append("_h").toString()), acf.a.c("data"));
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(acf.a.c("pos")));
            int i2 = dataInputStream.readByte();
            this.a = new byte[i2];
            this.b = new byte[i2];
            this.c = new byte[i2];
            this.d = new byte[i2];
            this.e = new byte[i2];
            this.g = new short[i2];
            this.h = new short[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                this.a[i3] = dataInputStream.readByte();
                this.b[i3] = dataInputStream.readByte();
                this.c[i3] = dataInputStream.readByte();
                this.d[i3] = dataInputStream.readByte();
                this.e[i3] = dataInputStream.readByte();
                this.g[i3] = dataInputStream.readByte();
                sArr = this.h;
                sArr[i3] = dataInputStream.readByte();
            }
        } catch (Exception e) {
            sArr.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [gk] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public gk(byte[] bArr) throws IOException {
        Object r0 = this;
        r0.f = new Image[1];
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            this.f = new Image[dataInputStream.readByte()];
            int i = 0;
            while (true) {
                r0 = i;
                if (r0 >= this.f.length) {
                    return;
                }
                int i2 = dataInputStream.readShort();
                byte[] bArr2 = new byte[i2];
                dataInputStream.read(bArr2);
                this.f[i] = Image.createImage(bArr2, 0, i2);
                i++;
            }
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }

    public final Image a(int i) {
        if (this.f == null) {
            return null;
        }
        return this.f[i];
    }
}
