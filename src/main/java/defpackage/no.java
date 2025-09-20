package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:no.class */
final class no extends s {
    private final xv c;

    no(nu nuVar, String str, gj gjVar, xv xvVar) {
        super(str, gjVar);
        this.c = xvVar;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        ko.a(graphics, (short) (yi.b(this.c.o).l + 5500), i, i2);
        d.i[3].a(graphics, new StringBuffer(String.valueOf((int) (this.c.o > 1 ? yi.b(this.c.o).m : (short) 1))).toString(), i + 8, i2 + 1, 1);
    }
}
