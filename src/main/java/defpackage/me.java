package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:me.class */
final class me extends s {
    private final gz c;
    private final xv d;

    me(nu nuVar, String str, gj gjVar, gz gzVar, xv xvVar) {
        super(str, gjVar);
        this.c = gzVar;
        this.d = xvVar;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        if (yi.a(this.c.a) != null) {
            yi.a(graphics, yi.a(this.c.a).l, i, i2);
            if (this.d.s != -1) {
                yi.a(graphics, i - 9, i2 - 9, 17, 17, this.d.t, xv.u[this.d.s], 16516369);
                this.d.t += 3;
                if (this.d.t > 68) {
                    this.d.t = 0;
                }
            }
            d.i[3].a(graphics, new StringBuffer(String.valueOf(this.c.c)).toString(), i + 8, i2 + 1, 1);
        }
    }
}
