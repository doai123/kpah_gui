package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:bp.class */
public final class bp extends di {
    private int[] n;
    private int[] o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private byte x;
    private byte y;
    private int z;
    private boolean A;
    private short B;
    private ap C;

    public bp(int i, int i2, int i3, int i4, ap apVar, int i5) {
        this.C = null;
        this.C = apVar;
        this.d = i;
        this.e = i2 + 30;
        this.u = i3;
        this.v = i4;
        this.w = 15;
        this.t = i2 - 60;
        this.z = i5;
        this.p = this.u - this.d;
        this.q = this.v - this.t;
        int iAbs = (Math.abs(this.p) + Math.abs(this.q)) / 20;
        int i6 = iAbs < 2 ? 2 : iAbs;
        this.n = new int[i6];
        this.o = new int[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            this.n[i7] = this.d + ((i7 * this.p) / i6);
            this.o[i7] = this.t + ((i7 * this.q) / i6);
        }
        this.B = (short) 55;
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        Image imageC;
        Image imageD;
        if (this.z < 0) {
            if (this.e > this.t && (imageD = yi.d(this.B)) != null) {
                graphics.drawRegion(imageD, 0, (this.y * imageD.getHeight()) / 2, imageD.getWidth(), imageD.getHeight() / 2, 0, this.d, this.e, 3);
            }
            if (!this.A || (imageC = yi.c(this.w)) == null) {
                return;
            }
            graphics.drawRegion(imageC, 0, this.x * vipp.b[1][this.w], vipp.b[0][this.w], vipp.b[1][this.w], 0, this.n[this.r], this.o[this.r], 3);
        }
    }

    @Override // defpackage.di
    public final void a() {
        this.x = (byte) ((this.x + 1) % 3);
        this.y = (byte) ((this.y + 1) % 2);
        if (this.z >= 0) {
            this.z--;
        }
        if (this.z < 0) {
            if (this.e > this.t) {
                this.e -= 10;
            }
            if (this.e <= this.t && this.s <= 6) {
                this.s++;
            }
            if (this.s == 2) {
                abm.a(this.d, this.e, 54);
            }
            if (this.s >= 6 && !this.A) {
                this.A = true;
            }
            if (this.s > 6 && this.r < this.n.length) {
                this.r++;
            }
            if (this.r >= this.n.length) {
                this.r = this.n.length - 1;
                this.n[this.r] = this.u;
                this.o[this.r] = this.v;
                abm.b(this.u, this.v, 53);
                this.i = true;
                if (this.C == null || this.C.J == 0 || this.C.J == 2000000) {
                    return;
                }
                acv.s.a(new StringBuffer("-").append(this.C.J).toString(), 0, this.C.cL, (this.C.cM + this.C.H) - 15, 1, -2);
            }
        }
    }
}
