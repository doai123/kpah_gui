package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:pn.class */
public final class pn extends di {
    private int n;
    private int o;
    private int p = 0;
    private int[] q;
    private int[] r;
    private int s;
    private int t;
    private int u;
    private byte v;

    public pn(int i, int i2, int i3, int i4) {
        this.o = 0;
        this.d = i;
        this.e = i2;
        this.n = i3;
        this.o = i4;
        this.s = this.n - this.d;
        this.t = this.o - this.e;
        yg.a(this.s, this.t);
        int iAbs = (Math.abs(this.s) + Math.abs(this.t)) / 20;
        int i5 = iAbs < 2 ? 2 : iAbs;
        this.q = new int[i5];
        this.r = new int[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            this.q[i6] = this.d + ((i6 * this.s) / i5);
            this.r[i6] = this.e + ((i6 * this.t) / i5);
        }
        this.u = 10;
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        if (yi.c(10) != null) {
            graphics.drawRegion(yi.c(10), 0, this.v * vipp.b[1][10], vipp.b[0][10], vipp.b[1][10], 0, this.q[this.p], this.r[this.p], 3);
        }
    }

    @Override // defpackage.di
    public final void a() {
        if (this.u >= 0) {
            this.u--;
        }
        this.v = (byte) (this.v + 1);
        if (this.v >= 3) {
            this.v = (byte) 0;
        }
        if (this.u < 0) {
            if (this.p < this.q.length) {
                this.p++;
            }
            if (this.p >= this.q.length) {
                this.p = this.q.length - 1;
                this.q[this.p] = this.n;
                this.r[this.p] = this.o;
                this.i = true;
            }
        }
    }
}
