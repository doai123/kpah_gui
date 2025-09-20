package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:yh.class */
public final class yh extends di {
    private short n;
    private short p;
    private short q;
    private short r;
    private short s;
    private short t;
    private short u;
    private short v;
    private short w;
    private short x;
    private short y;
    private int z;
    private int A;
    private int B;
    private short o = 10;
    private int[] C = {0, 2, 4};

    public yh(int i, int i2, int i3, int i4, int i5) {
        this.z = i5;
        if (i < i3) {
            this.y = (short) 1;
        } else {
            this.y = (short) -1;
        }
        this.v = (short) i;
        this.w = (short) i2;
        short s = (short) i3;
        this.t = s;
        this.d = s;
        short s2 = (short) i4;
        this.u = s2;
        this.e = s2;
        this.n = (short) yg.a(i - i3, -(i2 - i4));
        this.x = this.n;
        int iA = yg.a(i, i2, i3, i4);
        int iB = ((iA / 2) * yg.b(yg.c(this.n))) >> 10;
        int i6 = (-((iA / 2) * yg.a(yg.c(this.n)))) >> 10;
        int iC = yg.c(this.n + (90 * this.y));
        int iD = (iA / 3) + (45 - (this.x < 180 ? yg.d(this.x - 90) / 2 : yg.d(this.x - 270) / 2));
        int iB2 = (iD * yg.b(yg.c(iC))) >> 10;
        int i7 = (-(iD * yg.a(yg.c(iC)))) >> 10;
        this.p = (short) (i3 + iB + iB2);
        this.q = (short) (i4 + i6 + i7);
        this.r = (short) yg.a(this.p, this.q, i3, i4);
        this.n = (short) yg.a(i3 - this.p, -(i4 - this.q));
        this.s = (short) yg.a(i - this.p, -(i2 - this.q));
    }

    @Override // defpackage.di
    public final void a() {
        this.n = (short) yg.c(this.n + (this.o * this.y));
        int iB = (this.r * yg.b(yg.c(this.n))) >> 10;
        int i = (-(this.r * yg.a(yg.c(this.n)))) >> 10;
        this.A = this.d;
        this.B = this.e;
        if (this.g != 1) {
            this.d = this.p + iB;
        }
        this.e = this.q + i;
        int iA = yg.a(this.A, this.B, this.d, this.e);
        if (iA > 10) {
            this.o = (short) (10 - ((iA % 10) / 2));
        }
        if (yg.d(this.n - this.s) < this.o) {
            if (this.g != 1) {
                if (this.z != 0) {
                    acv.s.a(new StringBuffer("-").append(this.z).toString(), 0, this.v, this.w - 45, 1, -2);
                } else {
                    acv.s.a("MISS", 0, this.v, this.w - 45, 1, -2);
                }
            }
            abm.a(this.v, this.w - 10, 12);
            if (this.g != 1) {
                abm.a.addElement(new yu(this.v, this.w, 28, 3, 32, 31, false, false));
            } else {
                abm.b.addElement(new yu(this.v, this.w, 28, 3, 32, 31, false, true));
                abm.a(this.v, this.w, 48);
            }
            abm.b.removeElement(this);
            if (this.g == 1) {
                abm.a.addElement(new gt(this.v, this.w, null));
            }
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        int iA = yg.a(this.t, this.u, this.d, this.e);
        graphics.drawImage(yi.j, this.t + ((iA * yg.b(yg.c(this.x))) >> 10), this.u + ((-(iA * yg.a(yg.c(this.x)))) >> 10), 3);
        if (this.g == 1) {
            graphics.drawImage(yi.w, this.d, this.e, 3);
            return;
        }
        for (int i = 0; i < 3; i++) {
            yi.a(graphics, 4, 0, this.C[i] * 14, 14, 14, (this.d + yi.m(10)) - 5, (this.e + yi.m(10)) - 10, 3);
            int[] iArr = this.C;
            int i2 = i;
            iArr[i2] = iArr[i2] + 1;
            if (this.C[i] >= 5) {
                this.C[i] = 0;
            }
        }
    }
}
