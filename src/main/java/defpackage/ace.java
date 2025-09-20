package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:ace.class */
public final class ace {
    private static Hashtable q = new Hashtable();
    public Image a;
    byte b;
    byte d;
    public byte e;
    public byte f;
    public byte g;
    public byte h;
    public byte i;
    public byte j;
    public String l;
    public byte m;
    public byte n;
    public gk p;
    private int r = -1;
    byte c = 1;
    public byte k = 0;
    public boolean o = false;
    private Vector s = new Vector();
    private byte[] t = null;

    public final void a(int i, String str, byte b, byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8, byte b9) {
        this.r = i;
        this.l = str;
        this.b = b;
        this.c = b2;
        this.d = b3;
        this.e = b4;
        this.f = b5;
        this.g = b6;
        this.h = b7;
        this.i = b8;
        this.j = b9;
    }

    public final void a(Graphics graphics, int i, int i2, int i3, int i4, int i5) {
        if (this.a != null) {
            try {
                graphics.drawRegion(this.a, 0, i5 * this.f, this.e, this.f, 0, i - this.g, i2 - this.h, 0);
            } catch (Exception unused) {
            }
        }
        System.currentTimeMillis();
    }

    public final Vector a() throws IOException {
        try {
            if (this.r > -1) {
                Vector vector = (Vector) q.get(new StringBuffer().append((int) this.n).toString());
                if (vector != null) {
                    this.s = vector;
                } else {
                    DataInputStream dataInputStream = this.t != null ? new DataInputStream(new ByteArrayInputStream(this.t)) : new DataInputStream("".getClass().getResourceAsStream(new StringBuffer("/boss/").append((int) this.n).toString()));
                    int i = dataInputStream.readByte();
                    for (int i2 = 0; i2 < i; i2++) {
                        byte[] bArr = new byte[dataInputStream.readShort()];
                        dataInputStream.read(bArr, 0, bArr.length);
                        this.s.addElement(new il(bArr));
                    }
                    q.put(new StringBuffer().append((int) this.n).toString(), this.s);
                    dataInputStream.close();
                }
            }
            System.currentTimeMillis();
        } catch (Exception unused) {
        }
        return this.s;
    }

    public final void b() {
        if (this.o || this.r <= -1) {
            return;
        }
        go goVarA = go.a();
        int i = this.r;
        byte b = this.m;
        byte b2 = this.n;
        abs absVar = new abs((byte) -47);
        try {
            absVar.c().writeByte(b);
            absVar.c().writeByte(b2);
            absVar.c().writeShort(i);
        } catch (Exception unused) {
        }
        goVarA.a.a(absVar);
        this.o = true;
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x00a3: INVOKE (r0 I:java.lang.Throwable) VIRTUAL call: java.lang.Throwable.printStackTrace():void A[MD:():void (c)], block:B:23:0x00a2 */
    public final void a(byte[] bArr) {
        Throwable thPrintStackTrace;
        try {
            if ((this.m >= 70 && this.m <= 88) || this.m == 90 || this.m == 91 || this.m == 92 || this.k == 1) {
                this.p = new gk(bArr);
            } else {
                acf.a(bArr);
                if (this.m == 39 || this.m == 40) {
                    this.p = new gk(this.n);
                } else {
                    this.a = yi.a(acf.a.c(new StringBuffer(String.valueOf((int) this.n)).append("_h").toString()), acf.a.c("data"));
                }
                acf.a();
            }
        } catch (Exception e) {
            thPrintStackTrace.printStackTrace();
        }
        this.o = false;
    }

    public final Image a(int i) {
        if (this.p == null) {
            return null;
        }
        return this.p.a(i);
    }

    public final void b(byte[] bArr) {
        try {
            this.t = bArr;
            Vector vector = (Vector) q.get(new StringBuffer().append((int) this.n).toString());
            if (vector != null) {
                this.s = vector;
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            int i = dataInputStream.readByte();
            for (int i2 = 0; i2 < i; i2++) {
                byte[] bArr2 = new byte[dataInputStream.readShort()];
                dataInputStream.read(bArr2, 0, bArr2.length);
                this.s.addElement(new il(bArr2));
            }
            q.put(new StringBuffer().append((int) this.n).toString(), this.s);
            dataInputStream.close();
        } catch (Exception unused) {
        }
    }
}
