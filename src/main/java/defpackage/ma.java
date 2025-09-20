package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:ma.class */
final class ma extends s {
    private nu c;
    private final int d;

    ma(nu nuVar, String str, gj gjVar, int i) {
        super(str, gjVar);
        this.c = nuVar;
        this.d = i;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        yi.e(graphics, sc.l[this.d].e, i, i2, 3);
        d.i[3].a(graphics, new StringBuffer(String.valueOf(nu.d(this.d))).toString(), i + 8, i2 + 1, 1);
    }
}
