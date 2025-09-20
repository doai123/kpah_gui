package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:ca.class */
public final class ca extends di {
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private short u;
    private short v;
    private short w;
    private short x;
    private ap y;
    private boolean z;
    private boolean A;
    private int B;
    private int C;
    private byte[] D = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3};
    private byte E;

    public ca(int i, int i2, ap apVar) {
        this.d = i;
        this.e = i2;
        this.y = apVar;
        this.r = apVar.cL;
        this.s = apVar.cM;
        this.t = 17;
        this.u = (short) 12;
        this.s += 5;
        this.v = (short) 1;
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        if (yi.c(this.t) != null) {
            graphics.drawRegion(yi.c(this.t), 0, this.q * vipp.b[1][this.t], vipp.b[0][this.t], vipp.b[1][this.t], 0, this.d, this.e, 3);
        }
    }

    @Override // defpackage.di
    public final void a() {
        this.E = (byte) (this.E + 1);
        if (this.E > this.D.length - 1) {
            this.E = (byte) 0;
        }
        this.q = this.D[this.E];
        if (this.y != null) {
            this.r = this.y.cL;
            this.s = this.y.cM;
        }
        this.n = (short) (this.r - this.d);
        this.o = (short) ((this.s - (this.v >> 1)) - this.e);
        this.p = yg.a(this.n, this.o);
        this.w = (short) ((this.u * yg.b(this.p)) >> 10);
        this.x = (short) ((this.u * yg.a(this.p)) >> 10);
        this.d += this.w;
        this.e += this.x;
        this.B = yg.d(this.d - this.r);
        this.C = yg.d(this.e - this.s);
        if (this.B <= this.w) {
            this.d = (short) this.r;
            this.z = true;
        }
        if (this.C < this.x) {
            this.e = (short) this.s;
            this.A = true;
        }
        if ((this.z && this.A) || yi.a(this.d, this.e, this.r, this.s) <= 10) {
            this.d = this.r;
            this.e = this.s;
            abm.a(this.d, this.e, 48);
            this.i = true;
            acv.s.a(new StringBuffer("-").append(this.y.J).toString(), 0, this.y.cL, (this.y.cM + this.y.H) - 15, 1, -2);
            this.y.a_();
        }
        if (this.d == this.r || this.e == this.s || acv.l % 2 != 0) {
            return;
        }
        abm.b(this.d, this.e - 5, 15);
    }
}
