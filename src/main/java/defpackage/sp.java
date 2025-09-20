package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:sp.class */
final class sp extends dy {
    private final short[][] a;
    private final int b;

    sp(wc wcVar, short[][] sArr, int i) {
        this.a = sArr;
        this.b = i;
    }

    @Override // defpackage.dy
    public final void a(Graphics graphics) {
        ko.b(graphics, (short) 800, 98, 95);
        yi.c(2, acv.s.t.aK).a(graphics, (int) this.a[this.b][0], (int) this.a[this.b][1], 0, 1);
    }
}
