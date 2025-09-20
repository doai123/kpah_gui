package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:ro.class */
final class ro extends s {
    private nu c;
    private final int d;
    private final int e;

    ro(nu nuVar, String str, gj gjVar, int i, int i2) {
        super(str, gjVar);
        this.c = nuVar;
        this.d = i;
        this.e = i2;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        graphics.setClip(i - (this.c.g / 2), i2 - (this.c.h / 2), this.c.g, this.c.h);
        ko.a(graphics, (short) (this.d + 1600), (i - (this.c.g / 2)) + 9, i2);
        int i3 = 0;
        if (this.e == this.c.d && !this.c.u) {
            int iA = d.e.a(acv.s.aY[this.d].c);
            if (iA > this.c.b - ((this.c.g / 2) + 16)) {
                this.c.ac += 2;
                if (this.c.ac > iA - ((this.c.g / 2) + 30)) {
                    this.c.ac = -20;
                }
            }
            i3 = this.c.ac;
            if (this.c.ac < 0) {
                i3 = 0;
            }
        }
        graphics.setClip((i - (this.c.g / 2)) + 18, i2 - (this.c.h / 2), this.c.g - 20, this.c.h);
        d.e.a(graphics, acv.s.aY[this.d].c, ((i - (this.c.g / 2)) + 18) - i3, i2 - (d.e.b() / 2), 0);
    }
}
