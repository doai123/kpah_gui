package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:se.class */
final class se extends s {
    private final ql c;

    se(nu nuVar, String str, gj gjVar, ql qlVar) {
        super(str, gjVar);
        this.c = qlVar;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        ko.a(graphics, (short) (sc.l[this.c.l].e + 5500), i, i2);
    }
}
