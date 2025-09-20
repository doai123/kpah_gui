package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:ya.class */
public final class ya extends di {
    private ap n;
    private boolean p;
    private boolean o = false;
    private int q = 0;

    public ya(ap apVar, int i, int i2, boolean z) {
        this.d = i;
        this.e = i2;
        this.n = apVar;
        this.p = z;
    }

    @Override // defpackage.di
    public final void a() {
        if (!this.o) {
            int iA = yg.a(this.n.cL - this.d, -(this.n.cM - this.e));
            int iB = (10 * yg.b(iA)) >> 10;
            int i = (-(10 * yg.a(iA))) >> 10;
            this.d += iB;
            this.e += i;
            abm.b(this.d, this.e, this.p ? 35 : 4);
            if (yg.a(this.d, this.e, this.n.cL, this.n.cM) <= 10) {
                this.o = true;
                return;
            }
            return;
        }
        if (acv.l % 2 == 0) {
            for (int i2 = 0; i2 < 5; i2++) {
                abm.b(this.n.cL + ((byte) (20 - yi.m(40))), this.n.cM + ((byte) (10 - yi.m(20))), 35);
            }
            this.q++;
            if (this.q > 3) {
                abm.a.removeElement(this);
            }
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
    }
}
