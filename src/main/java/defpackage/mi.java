package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:mi.class */
final class mi extends s {
    private nu c;
    private final gz d;
    private final int e;
    private final xv f;

    mi(nu nuVar, String str, gj gjVar, gz gzVar, int i, xv xvVar) {
        super(str, gjVar);
        this.c = nuVar;
        this.d = gzVar;
        this.e = i;
        this.f = xvVar;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        if (yi.a(this.d.a) != null) {
            if (this.e - (nu.A[nu.z] == 0 ? this.c.Z * 42 : 0) != this.c.d) {
                graphics.setColor(3276851);
                graphics.fillRect(i - 7, i2 - 7, 16, 16);
            }
            yi.b(graphics, yi.a(this.d.a).l, i, i2);
            if (this.f.s != -1) {
                yi.a(graphics, i - 9, i2 - 9, 17, 17, this.f.t, xv.u[this.f.s], 16516369);
                this.f.t += 3;
                if (this.f.t > 68) {
                    this.f.t = 0;
                }
            }
            d.i[3].a(graphics, new StringBuffer(String.valueOf(this.d.c)).toString(), i + 8, i2 + 1, 1);
        }
    }
}
