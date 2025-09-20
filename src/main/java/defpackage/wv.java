package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:wv.class */
final class wv extends s {
    private final ql c;

    wv(nu nuVar, String str, gj gjVar, ql qlVar) {
        super(str, gjVar);
        this.c = qlVar;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        this.c.a(graphics, i, i2);
    }
}
