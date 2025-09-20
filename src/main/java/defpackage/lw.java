package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:lw.class */
final class lw extends s {
    private final gz c;

    lw(nu nuVar, String str, gj gjVar, gz gzVar) {
        super(str, gjVar);
        this.c = gzVar;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        yi.e(graphics, yi.b(this.c.a).l, i, i2, 3);
        d.i[3].a(graphics, new StringBuffer(String.valueOf(this.c.c)).toString(), i + 8, i2 + 1, 1);
    }
}
