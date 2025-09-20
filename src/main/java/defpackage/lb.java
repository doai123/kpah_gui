package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:lb.class */
final class lb extends s {
    private final int c;
    private final String d;

    lb(nu nuVar, String str, gj gjVar, int i, String str2) {
        super(str, gjVar);
        this.c = i;
        this.d = str2;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        ko.a(graphics, (short) this.c, i, i2);
        d.i[3].a(graphics, this.d, i + 8, i2 + 1, 1);
    }
}
