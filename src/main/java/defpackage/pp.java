package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:pp.class */
public final class pp extends hc {
    private String[] b;
    private int d = 0;
    public boolean a = true;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private static int o;
    private static int p;
    private static int q;
    private static int r;
    private static int s;
    private String[] u;
    private boolean v;
    private int w;
    private static final int[] c = {0, 7, 3, 6};
    private static int t = 0;

    public final void a(String str, s sVar, s sVar2, s sVar3) {
        this.b = d.h.a(str, 100);
        this.j = sVar;
        this.k = sVar2;
        this.l = sVar3;
        a();
        this.g = t;
        this.v = false;
    }

    public final void a(String[] strArr, s sVar, s sVar2, s sVar3) {
        this.b = strArr;
        this.j = sVar;
        this.k = null;
        this.l = null;
        a();
        this.g = t;
        this.v = false;
    }

    public final void a(String str, String[] strArr, s sVar, s sVar2, s sVar3) {
        this.b = d.h.a(str, acv.m - 60);
        this.j = sVar;
        this.k = sVar2;
        this.l = sVar3;
        this.u = strArr;
        a();
        this.g = t;
        this.w = (strArr.length * 20) + (20 * this.b.length);
        this.v = true;
    }

    private void a() {
        this.h = 90;
        this.f = acv.p - 42;
        this.e = 15;
        if (this.a) {
            this.h -= 50;
            this.e += 50;
        }
        this.i = this.h;
        if (this.b.length * 13 < this.h) {
            this.e += (this.h / 2) - ((this.b.length * 13) / 2);
            this.i -= this.h - (this.b.length * 13);
        }
        int length = (this.b.length * 13) - this.h;
        s = length;
        if (length < 0) {
            s = 0;
        }
        t = (this.h / 2) / 13;
    }

    @Override // defpackage.hc, defpackage.bg
    public final void a(Graphics graphics) {
        acv.a(graphics);
        graphics.translate(0, this.f);
        if (this.v) {
            acv.a(graphics);
            int i = (acv.p - (this.w / 2)) - 20;
            int i2 = i;
            if (i <= 10) {
                i2 = 10;
            }
            yi.c(graphics, 20, i2, acv.m - 40, this.w + 20);
            for (int i3 = 0; i3 < this.u.length; i3++) {
                d.h.a(graphics, this.u[i3], acv.o, (i3 * 20) + 10 + i2, 2);
            }
            for (int i4 = 0; i4 < this.b.length; i4++) {
                d.j[0].a(graphics, this.b[i4], acv.o, ((((i4 * 20) + ((this.u.length - 1) * 20)) + 42) + i2) - 4, 2);
            }
            graphics.translate(0, this.f);
        } else {
            yi.c(graphics, acv.o - 70, 12, 140, 100);
            if (this.a) {
                graphics.drawRegion(yi.z, 0, 0, 25, 25, c[this.d], acv.o, 47, 3);
            }
            graphics.translate(0, this.e);
            graphics.setClip(0, 0, acv.m, this.i);
            graphics.translate(0, -p);
            for (int i5 = 0; i5 < this.b.length; i5++) {
                d.h.a(graphics, this.b[i5], acv.o, i5 * 13, 2);
            }
        }
        super.a(graphics);
    }

    @Override // defpackage.hc
    public final void b() {
        this.d++;
        if (this.d > 3) {
            this.d = 0;
        }
        boolean z = false;
        if (acv.e[2]) {
            this.g--;
            if (this.g < t) {
                this.g = t;
            }
            z = true;
        } else if (acv.e[8]) {
            z = true;
            if (p < s) {
                this.g++;
            }
            if (this.g > this.b.length - t) {
                this.g = this.b.length - t;
            }
        }
        if (z) {
            int i = (this.g * 13) - (this.h / 2);
            o = i;
            if (i < 0) {
                o = 0;
            }
            if (o > s) {
                o = s;
            }
        }
        if (p != o) {
            r = (o - p) << 2;
            q += r;
            p += q >> 4;
            q &= 15;
        }
        super.b();
    }
}
