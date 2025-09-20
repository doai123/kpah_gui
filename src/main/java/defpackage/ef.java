package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:ef.class */
public final class ef extends acd {
    private byte b;
    private byte c;
    private short f;
    private short g;
    private short h;
    private short i;
    private short j;
    private short k;
    private short l;
    private short m;
    private boolean n;
    private int o;
    private byte a = 6;
    private byte d = 0;

    public ef(byte b) {
    }

    @Override // defpackage.acd
    public final void a() {
        int iB = (this.c * yg.b(this.l)) >> 10;
        int i = (-(this.c * yg.a(this.l))) >> 10;
        this.f = (short) (this.f + iB);
        this.g = (short) (this.g + i);
        int iB2 = (this.c * yg.b(this.m)) >> 10;
        int i2 = (-(this.c * yg.a(this.m))) >> 10;
        this.h = (short) (this.h + iB2);
        this.i = (short) (this.i + i2);
        if (this.d == 0 && yg.a(this.j, this.k, this.f, this.g) <= (this.c << 1)) {
            short s = this.j;
            this.h = s;
            this.f = s;
            short s2 = this.k;
            this.i = s2;
            this.g = s2;
            this.c = (byte) 0;
            if (this.n) {
                if (this.o != 0) {
                    acv.s.a(new StringBuffer("-").append(this.o).toString(), 0, this.f, this.g - 15, 1, -2);
                }
                abm.a(this.f, this.g - 20, 12);
            } else {
                this.d = (byte) (yi.m(30) + 20);
                acv.s.r.addElement(this);
                acv.s.a(this.f, (short) (this.g + 10));
            }
            abj.q.removeElement(this);
        } else if (yg.a(this.j, this.k, this.f, this.g) > 1000) {
            abj.q.removeElement(this);
        }
        if (this.d > 0) {
            this.d = (byte) (this.d - 1);
            if (this.d == 0) {
                acv.s.r.removeElement(this);
            }
        }
    }

    @Override // defpackage.acd
    public final void a(Graphics graphics) {
        if (yi.c(this.a) != null) {
            graphics.drawImage(yi.j, this.h, this.i, 17);
            Image imageC = yi.c(this.a);
            if (imageC != null) {
                graphics.drawRegion(imageC, 0, vipp.d[this.b] * vipp.b[1][this.a], vipp.b[0][this.a], vipp.b[1][this.a], vipp.c[this.b], this.f, this.g, 3);
            }
        }
    }

    public final void a(int i, int i2, int i3, int i4, int i5, byte b, boolean z) {
        this.o = i3;
        this.n = z;
        this.c = b;
        short s = (short) i;
        this.h = s;
        this.f = s;
        this.g = (short) i2;
        this.j = (short) i4;
        this.k = (short) i5;
        this.i = (short) (i2 + 30);
        this.b = (byte) vipp.b(yg.a(i4 - i, -(i5 - i2)));
        this.l = (short) yg.a(i4 - i, -(i5 - i2));
        this.m = (short) yg.a(i4 - this.h, -(i5 - this.i));
    }

    @Override // defpackage.acd
    public final void a(int i, int i2, int i3, int i4, byte b, ap apVar, ap apVar2) {
    }

    @Override // defpackage.acd
    public final void a(int i) {
    }
}
