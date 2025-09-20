package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:pi.class */
final class pi extends di {
    private int n;
    private int o;
    private int p;
    private byte q = 0;
    private byte r;
    private boolean s;
    private td t;

    public pi(td tdVar, int i, int i2) {
        this.t = tdVar;
        this.n = 0;
        this.r = (byte) 10;
        int i3 = i2 - 10;
        this.o = i;
        this.p = i3;
        this.d = i + 50;
        this.e = i3 - 150;
        this.r = (byte) (5 + yi.m(10));
        this.n = yg.a(i - this.d, -(i3 - this.e));
    }

    @Override // defpackage.di
    public final void a() {
        if (this.s) {
            this.q = (byte) (this.q + 1);
            if (this.q >= 12) {
                abm.a.removeElement(this);
                return;
            }
            return;
        }
        int iB = (this.r * yg.b(this.n)) >> 10;
        int i = (-(this.r * yg.a(this.n))) >> 10;
        this.r = (byte) (this.r + 2);
        this.d += iB;
        this.e += i;
        if (yg.a(this.d, this.e, this.o, this.p) <= 20) {
            this.e = this.p;
            this.q = (byte) 4;
            this.s = true;
            abm.a.addElement(this);
            abm.b.removeElement(this);
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        graphics.drawRegion(this.t.f, 0, 15 * (this.q / 3), 13, 15, 0, this.d, this.e, 3);
    }
}
