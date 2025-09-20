package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:sw.class */
final class sw extends s {
    private im c;
    private final int d;

    sw(im imVar, String str, gj gjVar, int i) {
        super(str, gjVar);
        this.c = imVar;
        this.d = i;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        if (!(this.c.w.elementAt(this.d) instanceof ql)) {
            yi.a(graphics, yi.a(((dq) this.c.w.elementAt(this.d)).b).l, i, i2);
            return;
        }
        ql qlVar = (ql) this.c.w.elementAt(this.d);
        if (qlVar.z) {
            graphics.setColor(7706352);
            graphics.fillRect(i - 7, i2 - 7, 14, 14);
        }
        qlVar.a(graphics, i, i2);
    }
}
