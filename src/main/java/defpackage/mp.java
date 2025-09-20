package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:mp.class */
final class mp extends s {
    private final ql c;

    mp(nu nuVar, String str, gj gjVar, ql qlVar) {
        super(str, gjVar);
        this.c = qlVar;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        if (this.c.z) {
            graphics.setColor(7706352);
            graphics.fillRect(i - 8, i2 - 8, 16, 16);
        }
        this.c.a(graphics, i, i2);
    }
}
