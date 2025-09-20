package defpackage;

import game.GameMidlet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:yv.class */
public final class yv extends aae {
    private static yv f;
    private int g;
    private int h;
    private int i;
    private int o = 200;
    private int p = 135;
    private int q = 91;
    private static int r;
    private static int s;
    private static int t;
    private static int u;
    private static int v;
    public static int a;
    static String[] b = {"Cổ Loa (mới)", "Thăng Long", "Hoa Lư", "Kinh Môn", "Hoàng Vương", "Mỹ Sơn", "Tràng An", "Tiên La"};
    public static String[] c = {"127.0.0.1", "112.213.84.163", "27.0.12.112", "112.213.94.124", "112.213.94.124", "112.213.94.124", "112.213.94.124", "112.213.94.124"};
    public static short[] d = {19129, 19129, 19129, 19129, 19129, 19129, 19129, 19129};
    public static byte[] e = {0, 0, 0, 0, 3, 4, 1, 2};
    private boolean w;
    private int x;

    public static yv e() {
        if (f != null) {
            return f;
        }
        yv yvVar = new yv();
        f = yvVar;
        return yvVar;
    }

    @Override // defpackage.aae
    public final void a() {
        super.a();
        acv.s.f();
        h();
        b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.DataInputStream] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.io.DataInputStream] */
    public yv() throws IOException {
        byte[] bArrA = aai.a("ipnqsh");
        if (bArrA != null) {
            Object dataInputStream = new DataInputStream(new ByteArrayInputStream(bArrA));
            try {
                int i = dataInputStream.readByte();
                b = new String[i];
                c = new String[i];
                d = new short[i];
                e = new byte[i];
                for (int i2 = 0; i2 < i; i2++) {
                    b[i2] = dataInputStream.readUTF();
                    c[i2] = dataInputStream.readUTF();
                    d[i2] = dataInputStream.readShort();
                    e[i2] = dataInputStream.readByte();
                }
                dataInputStream = dataInputStream;
                dataInputStream.close();
            } catch (IOException e2) {
                dataInputStream.printStackTrace();
            }
        }
        this.j = new s("Cập nhật", new sd(this));
        this.l = new s("Thoát", new rz(this));
        this.k = new s("Chọn", new sb(this));
    }

    @Override // defpackage.aae
    public final void b() {
        abj.h = abj.f;
        abj.i = abj.g;
        r = 0;
        s = 0;
        a = 0;
        int length = (b.length << 4) - (this.q - 10);
        v = length;
        if (length < 0) {
            v = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.io.DataOutputStream] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.io.DataOutputStream] */
    public final void f() {
        acv.h();
        String strA = GameMidlet.a("http://teamobi.com/srvips/NQSH2.txt");
        if (strA == null) {
            acv.a("Không thể kết nối, xin kiểm tra lại GPRS/3G/Wifi.");
            return;
        }
        String[] strArrA = d.a(strA, ",");
        b = new String[strArrA.length];
        c = new String[strArrA.length];
        d = new short[strArrA.length];
        e = new byte[strArrA.length];
        for (int i = 0; i < strArrA.length; i++) {
            String[] strArrA2 = d.a(strArrA[i], ":");
            b[i] = strArrA2[0];
            c[i] = strArrA2[1];
            d[i] = Short.parseShort(strArrA2[2].trim());
            e[i] = Byte.parseByte(strArrA2[3].trim());
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Object dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(b.length);
            for (int i2 = 0; i2 < b.length; i2++) {
                dataOutputStream.writeUTF(b[i2]);
                dataOutputStream.writeUTF(c[i2]);
                dataOutputStream.writeShort(d[i2]);
                dataOutputStream.writeByte(e[i2]);
            }
            aai.a("ipnqsh", byteArrayOutputStream.toByteArray());
            dataOutputStream = dataOutputStream;
            dataOutputStream.close();
        } catch (Exception e2) {
            dataOutputStream.printStackTrace();
        }
        b();
        acv.g();
    }

    @Override // defpackage.aae
    public final void d() {
        if (s != r) {
            u = (r - s) << 2;
            t += u;
            s += t >> 4;
            t &= 15;
        }
        h();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        boolean z = false;
        if (acv.b(2)) {
            int i = a - 1;
            a = i;
            if (i < 0) {
                a = b.length - 1;
            }
            z = true;
        } else if (acv.b(8)) {
            int i2 = a + 1;
            a = i2;
            if (i2 >= b.length) {
                a = 0;
            }
            z = true;
        }
        if (z) {
            int i3 = (a << 4) - ((this.q - 10) / 2);
            r = i3;
            if (i3 < 0) {
                r = 0;
            }
            if (r > v) {
                r = v;
            }
        }
        super.c();
        if (acv.f && acv.a(acv.o - 61, acv.p - 19, 120, 100)) {
            if (!this.w) {
                this.x = s;
                this.w = true;
            }
            int i4 = ((r + acv.k) - (acv.p - 20)) / 16;
            int length = i4;
            if (i4 < 0) {
                length = 0;
            }
            if (length > b.length - 1) {
                length = b.length - 1;
            }
            a = length;
            if (Math.abs(acv.D - acv.k) != 0) {
                int i5 = this.x + (acv.D - acv.k);
                r = i5;
                if (i5 < 0) {
                    r = 0;
                }
                if (r > v) {
                    r = v;
                }
                a = -1;
            }
        }
        if (acv.g) {
            this.w = false;
            acv.g = false;
            int i6 = acv.o - 61;
            int i7 = acv.p - 19;
            if (acv.j >= i6 && acv.j <= i6 + 120 && acv.k >= i7 && acv.k <= i7 + 100) {
                int i8 = ((r + acv.k) - (acv.p - 20)) / 16;
                int length2 = i8;
                if (i8 < 0) {
                    length2 = 0;
                }
                if (length2 > b.length - 1) {
                    length2 = b.length - 1;
                }
                if (Math.abs(acv.D - acv.k) < 10) {
                    a = length2;
                    if (s != r || a == -1 || this.k == null) {
                        return;
                    }
                    this.k.b.a();
                }
            }
        }
    }

    private void h() {
        this.g++;
        if (this.g > 360) {
            this.g = 0;
        }
        this.h = (yg.b(this.g) * this.o) >> 10;
        this.i = (yg.a(this.g) * this.o) >> 10;
        abj.f = this.h + 380;
        abj.g = this.i + 380;
        acv.s.g();
    }

    public static void b(Graphics graphics) {
        acv.a(graphics);
        graphics.translate(-abj.h, -abj.i);
        ls.a(graphics);
        ls.b(graphics);
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        b(graphics);
        acv.a(graphics);
        graphics.drawImage(acv.a(), acv.o, acv.p - 70, 3);
        yi.c(graphics, acv.o - 70, (acv.p - 50) + 20, 140, 100);
        graphics.setClip(acv.o - 69, acv.p - 28, this.p, this.q);
        graphics.translate(0, -s);
        if (a != -1) {
            graphics.setColor(11908790);
            graphics.fillRect(acv.o - 61, (acv.p - 21) + (a << 4), 122, 18);
            graphics.setColor(34949);
            graphics.fillRect(acv.o - 60, (acv.p - 20) + (a << 4), 120, 16);
        }
        for (int i = 0; i < b.length; i++) {
            d.j[0].a(graphics, b[i], acv.o, (acv.p - 19) + (i << 4), 2);
        }
        super.a(graphics);
    }

    public static void g() {
        f = null;
    }
}
