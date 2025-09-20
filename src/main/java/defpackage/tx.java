package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:tx.class */
public final class tx extends di {
    private int n;
    private int o;
    private int p;
    private int q;
    private byte r;

    public tx(int i, int i2, int i3) {
        this.n = i;
        this.o = i2;
        this.d = i - 100;
        this.e = i2 - 200;
        this.p = 1;
        this.q = i3;
    }

    @Override // defpackage.di
    public final void a() {
        this.p++;
        abm.a(this.d, this.e, 32);
        int iA = yg.a(this.n - this.d, -(this.o - this.e));
        int iB = (this.p * yg.b(iA)) >> 10;
        int i = (-(this.p * yg.a(iA))) >> 10;
        this.d += iB;
        this.e += i;
        if (yg.a(this.d, this.e, this.n, this.o) <= this.p) {
            if (this.q != 2000000) {
                acv.s.a(new StringBuffer("-").append(this.q).toString(), 0, this.d, this.e - 15, 1, -2);
            }
            abm.b.removeElement(this);
            abm.a.addElement(new yu(this.n, this.o, 28, 3, 32, 31, false, false));
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        yi.a(graphics, 31, 0, (this.r / 3) * 20, 20, 20, this.d, this.e, 3);
        this.r = (byte) (this.r + 1);
        if (this.r >= 6) {
            this.r = (byte) 0;
        }
    }
}
