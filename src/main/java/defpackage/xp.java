package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:xp.class */
public final class xp extends di {
    private ap n;
    private int o;
    private int p;

    public xp(ap apVar, int i, int i2) {
        this.n = apVar;
        this.d = i;
        this.e = i2;
    }

    @Override // defpackage.di
    public final void a() {
        this.o = yg.a(this.n.cL - this.d, -(this.n.cM - this.e));
        int iB = (10 * yg.b(yg.c(this.o))) >> 10;
        int i = (-(10 * yg.a(yg.c(this.o)))) >> 10;
        this.d += iB;
        this.e += i;
        if (yg.a(this.d, this.e, this.n.cL, this.n.cM) <= 20) {
            abm.a(this.n.cL, this.n.cM - 10, 30);
            abm.b.removeElement(this);
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        yi.a(graphics, 19, 0, (this.p % 3) * 14, 25, 14, this.d, this.e, 3);
        this.p++;
    }
}
