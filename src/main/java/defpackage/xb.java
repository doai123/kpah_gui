package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:xb.class */
final class xb extends s {
    private final xv c;

    xb(im imVar, String str, gj gjVar, xv xvVar) {
        super(str, gjVar);
        this.c = xvVar;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        yi.a(graphics, this.c.l, i, i2);
    }
}
