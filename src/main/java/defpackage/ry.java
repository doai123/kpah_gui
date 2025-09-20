package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:ry.class */
final class ry extends s {
    private im c;
    private final int d;
    private final int e;

    ry(im imVar, String str, gj gjVar, int i, int i2) {
        super(str, gjVar);
        this.c = imVar;
        this.d = i;
        this.e = i2;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        graphics.setClip(i - (this.c.e / 2), i2 - (this.c.f / 2), this.c.e, this.c.f);
        ko.a(graphics, (short) (this.d + 1600), (i - (this.c.e / 2)) + 9, i2);
        int i3 = 0;
        if (this.e == this.c.c && !this.c.p) {
            int iA = d.e.a(acv.s.aY[this.d].c);
            if (iA > this.c.a - ((this.c.e / 2) + 16)) {
                this.c.F += 2;
                if (this.c.F > iA - ((this.c.e / 2) + 30)) {
                    this.c.F = -20;
                }
            }
            i3 = this.c.F;
            if (this.c.F < 0) {
                i3 = 0;
            }
        }
        graphics.setClip((i - (this.c.e / 2)) + 18, i2 - (this.c.f / 2), this.c.e - 20, this.c.f);
        d.e.a(graphics, acv.s.aY[this.d].c, ((i - (this.c.e / 2)) + 18) - i3, i2 - (d.e.b() / 2), 0);
    }
}
