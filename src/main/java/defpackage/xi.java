package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:xi.class */
final class xi extends s {
    private final ql c;

    xi(im imVar, String str, gj gjVar, ql qlVar) {
        super(str, gjVar);
        this.c = qlVar;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        ko.a(graphics, (short) (sc.l[this.c.l].e + 5500), i, i2);
    }
}
