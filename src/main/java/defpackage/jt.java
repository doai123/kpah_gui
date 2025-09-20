package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:jt.class */
public final class jt extends hc {
    private static jt a;
    private String[] b;
    private String c;
    private int d = 50;
    private int e = 20;
    private int f = acv.m - 100;
    private int g = (acv.n - 40) - aae.an;
    private static int h;
    private static int i;
    private static int o;
    private static int p;
    private static int q;
    private static int r = 0;
    private static int s = 0;

    public static jt a() {
        if (a != null) {
            return a;
        }
        jt jtVar = new jt();
        a = jtVar;
        return jtVar;
    }

    public jt() {
        this.l = new s("Đóng", new bl(this));
        s = ((this.g - 30) / 2) / 14;
    }

    public final void a(String str, String str2) {
        this.b = d.h.a(str, this.f - 15);
        this.c = str2;
        int length = ((this.b.length * 14) - (this.g - 25)) + 15;
        q = length;
        if (length < 0) {
            q = 0;
        }
        h = 0;
        i = 0;
        r = s;
        acv.w = this;
    }

    @Override // defpackage.hc, defpackage.bg
    public final void a(Graphics graphics) {
        acv.a(graphics);
        yi.d(graphics, this.d, this.e, this.f, this.g);
        d.c.a(graphics, this.c, this.d + (this.f / 2), this.e + 2, 2);
        graphics.translate(this.d, this.e + 25);
        graphics.setClip(0, 0, this.f, this.g - 30);
        graphics.translate(0, -i);
        int i2 = i / 14;
        int i3 = i2 + (this.g / 14) + 1;
        int length = i3;
        if (i3 >= this.b.length) {
            length = this.b.length;
        }
        for (int i4 = i2; i4 < length; i4++) {
            d.h.a(graphics, this.b[i4], 7, 5 + (i4 * 14), 0);
        }
        super.a(graphics);
    }

    @Override // defpackage.hc
    public final void b() {
        boolean z = false;
        if (acv.e[2]) {
            int i2 = r - 1;
            r = i2;
            if (i2 < s) {
                r = s;
            }
            z = true;
        } else if (acv.e[8]) {
            z = true;
            if (i < q) {
                r++;
            }
            if (r > (this.b.length - s) + 1) {
                r = (this.b.length - s) + 1;
            }
        }
        if (z) {
            int i3 = (r * 14) - ((this.g - 25) / 2);
            h = i3;
            if (i3 < 0) {
                h = 0;
            }
            if (h > q) {
                h = q;
            }
        }
        if (i != h) {
            p = (h - i) << 2;
            o += p;
            i += o >> 4;
            o &= 15;
        }
        super.c();
    }
}
