package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:cd.class */
public final class cd extends di {
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private ap v;
    private int w;
    private int x;
    private int y;
    private int z;

    public cd(ap apVar, int i, int i2, int i3) {
        this.v = apVar;
        this.t = i;
        if (i == 0) {
            this.d = apVar.cL - (i2 == 0 ? (short) 100 : (short) 20);
            this.e = (apVar.cM - 100) - (i2 == 0 ? 0 : 100);
            this.n = apVar.cL + (i2 == 0 ? (short) 0 : (short) -20);
        } else if (i == 1) {
            this.d = apVar.cL + (i2 == 0 ? (short) 100 : (short) -10);
            this.e = (apVar.cM - 100) - (i2 == 0 ? 0 : 100);
            this.n = apVar.cL + (i2 == 0 ? (short) 0 : (short) -10);
        } else if (i == 2) {
            this.d = apVar.cL + (i2 == 0 ? (short) 100 : (short) 10);
            this.e = apVar.cM + (i2 == 0 ? (short) 100 : (short) -200);
            this.n = apVar.cL + (i2 == 0 ? (short) 0 : (short) 10);
        } else {
            this.d = apVar.cL - (i2 == 0 ? (short) 100 : (short) 20);
            this.e = apVar.cM + (i2 == 0 ? (short) 100 : (short) -200);
            this.n = apVar.cL + (i2 == 0 ? (short) 0 : (short) 20);
        }
        this.o = apVar.cM;
        this.u = i2;
        this.s = yg.a(this.d - apVar.cL, (apVar.cM - (apVar.cN >> 1)) - this.e);
        this.p = i3;
        this.q = (i3 * yg.b(this.s)) >> 10;
        this.r = (i3 * yg.a(this.s)) >> 10;
        this.y = apVar.cN;
    }

    @Override // defpackage.di
    public final void a() {
        if (this.v != null) {
            if (this.t == 0) {
                this.n = this.v.cL + (this.u == 0 ? (short) -4 : (short) -20);
                short s = this.v.cM;
                int i = this.u;
                this.o = s;
            } else if (this.t == 1) {
                this.n = this.v.cL + (this.u == 0 ? (short) 8 : (short) -10);
                short s2 = this.v.cM;
                int i2 = this.u;
                this.o = s2;
            } else if (this.t == 2) {
                this.n = this.v.cL + (this.u == 0 ? (short) 4 : (short) 10);
                short s3 = this.v.cM;
                int i3 = this.u;
                this.o = s3;
            } else {
                this.n = this.v.cL + (this.u == 0 ? (short) -8 : (short) 20);
                short s4 = this.v.cM;
                int i4 = this.u;
                this.o = s4;
            }
        }
        this.w = this.n - this.d;
        this.x = (this.o - (this.y >> 1)) - this.e;
        this.s = yg.a(this.w, this.x);
        this.q = (this.p * yg.b(this.s)) >> 10;
        this.r = (this.p * yg.a(this.s)) >> 10;
        this.d += this.q;
        this.e += this.r;
        abm.b(this.d, this.e, this.u == 0 ? 32 : 29);
        if (yi.a(this.d - 20, this.d + 20, this.n - (this.y / 2), this.n + (this.y / 2), this.e - 20, this.e + 20, this.o - (this.y / 2), this.o + (this.y / 2))) {
            abm.a(this.n, this.o - 10, this.u == 0 ? 38 : 30);
            abm.b.removeElement(this);
            if (this.v != null) {
                int i5 = this.v.J;
                this.v.l();
                acv.s.a(new StringBuffer("-").append(i5).toString(), 0, this.v.cL, (this.v.cM + this.v.H) - 15, 1, -2);
            }
        }
        if (this.u != 1) {
            if (this.t == 0) {
                this.z = 0;
                return;
            }
            if (this.t == 1) {
                this.z = 2;
            } else if (this.t == 3) {
                this.z = 1;
            } else {
                this.z = 7;
            }
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        if (this.u == 1) {
            if (yi.c(4) != null) {
                graphics.drawRegion(yi.c(4), 0, 0, 24, 24, 5, this.d, this.e, 3);
            }
        } else if (yi.d(31) != null) {
            graphics.drawRegion(yi.d(31), 0, 0, 20, 20, this.z, this.d, this.e, 3);
        }
    }
}
