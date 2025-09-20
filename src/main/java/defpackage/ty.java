package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:ty.class */
public final class ty extends bb {
    private int ak;
    private int al;
    private int am;

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void b() {
        switch (this.cW) {
            case 5:
                this.O = (byte) 3;
                this.i = (short) (this.i + 1);
                this.cL = (short) (this.cL + this.j);
                this.cM = (short) (this.cM + this.k);
                this.j = (short) (this.j >> 1);
                this.k = (short) (this.k >> 1);
                if (this.i == 5) {
                    acv.s.a(this.cL, this.cM);
                }
                if (this.i > 7) {
                    acv.s.o.removeElement(this);
                    abj.ab = null;
                    break;
                }
                break;
        }
        this.ak = 0;
        this.al = 0;
        if (this.am > 0) {
            this.am--;
            this.ak = yi.m(2) - 1;
            this.al = yi.m(2) - 1;
        }
    }

    @Override // defpackage.bb, defpackage.ap
    public final void a(int i) {
        super.a(i);
        this.am = 20;
    }

    @Override // defpackage.ap
    public final void a(vh vhVar) {
    }

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void a(Graphics graphics) {
        if (yi.T[this.l] == null || yi.T[this.l].a == null) {
            return;
        }
        graphics.drawRegion(yi.T[this.l].a, 32, 0, 48, 89, 0, (this.cL - 48) + this.ak, this.cM + this.al, 36);
        graphics.drawRegion(yi.T[this.l].a, 32, 0, 48, 89, 2, this.cL + this.ak, this.cM + this.al, 36);
        graphics.drawRegion(yi.T[this.l].a, 0, 9, 32, 76, 0, (this.cL - 127) - 48, this.cM, 36);
        graphics.drawRegion(yi.T[this.l].a, 0, 9, 32, 76, 2, ((this.cL - 127) + 31) - 48, this.cM, 36);
        graphics.drawRegion(yi.T[this.l].a, 0, 9, 32, 76, 0, (this.cL + 161) - 48, this.cM, 36);
        graphics.drawRegion(yi.T[this.l].a, 0, 9, 32, 76, 2, ((this.cL + 161) + 31) - 48, this.cM, 36);
    }
}
