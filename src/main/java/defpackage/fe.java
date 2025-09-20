package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:fe.class */
final class fe extends s {
    private final short[] c;
    private final int d;

    fe(abj abjVar, String str, gj gjVar, short[] sArr, int i) {
        super(str, gjVar);
        this.c = sArr;
        this.d = i;
    }

    @Override // defpackage.s
    public final void a(Graphics graphics, int i, int i2) {
        ko.a(graphics, (short) (this.c[this.d] + 1000), i, i2);
    }
}
