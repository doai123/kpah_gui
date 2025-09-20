package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:ic.class */
final class ic extends di {
    private int o;
    private int p;
    int n;
    private ap r;
    private int q = 5;
    private int[] s = {0, 0, 24, 24};

    public ic(ts tsVar, int i, int i2, ap apVar) {
        this.o = acv.a(i - 15, i + 15);
        this.p = acv.a(i2 - 20, i2 + 20);
        this.r = apVar;
    }

    @Override // defpackage.di
    public final void a() {
        this.p += this.q;
        this.q += 2;
        if (this.p > this.r.cM - 15) {
            abm.b.removeElement(this);
            abm.a(this.o, this.p - 5, 30);
        }
        if (this.n != 0) {
            acv.s.a(new StringBuffer("-").append(this.n).toString(), 0, this.o, this.p - 15, 1, -2);
        } else {
            acv.s.a("MISS", 0, this.o, this.p - 15, 1, -2);
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        if (yi.c(4) != null) {
            graphics.drawRegion(yi.c(4), this.s[0], this.s[1], this.s[2], this.s[3], 5, this.o, this.p, 3);
        }
    }
}
