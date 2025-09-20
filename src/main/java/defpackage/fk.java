package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:fk.class */
public final class fk extends di {
    private byte q;
    private byte r;
    private int t;
    private int n = 120;
    private byte o = 0;
    private byte p = 5;
    private byte[] s = {0, 1, 2, 3};

    public fk(int i, int i2, int i3) {
        this.q = (byte) 10;
        this.d = i;
        this.e = i2;
        this.q = (byte) acv.a(5, 20);
        di diVar = new di(i, i2, 34);
        diVar.k = (byte) 3;
        abm.b(diVar);
        this.t = i3;
    }

    @Override // defpackage.di
    public final void a() {
        this.r = (byte) (this.r + 1);
        if (this.r > this.s.length - 1) {
            this.r = (byte) 0;
        }
        this.o = this.s[this.r];
        if (this.q > 0) {
            this.q = (byte) (this.q - 1);
        }
        if (this.q <= 0 && this.n > 0) {
            this.n -= this.p;
            this.p = (byte) (this.p + 8);
            if (this.n < 0) {
                this.n = 0;
                abm.b.removeElement(this);
                abm.a.addElement(this);
            }
        }
        if (this.n == 0 && acv.l % 2 == 1) {
            abm.b(this.d, this.e, 62);
            abm.a.removeElement(this);
            acv.s.a(new StringBuffer("- ").append(this.t).toString(), 0, this.d, this.e - 25, 1, -2);
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        Image imageD = yi.d(61);
        if (imageD != null) {
            graphics.drawRegion(imageD, 0, this.o * di.c[61], di.b[61], di.c[61], 0, this.d, this.e - this.n, 3);
        }
    }
}
