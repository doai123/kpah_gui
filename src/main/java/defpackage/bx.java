package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:bx.class */
public final class bx extends yu {
    public bx(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) {
        super(i, i2, i3, 0, 0, 0, false, false);
        this.d = i;
        this.e = i2;
        ((yu) this).n = i3;
    }

    @Override // defpackage.yu, defpackage.di
    public final void a(Graphics graphics) {
        if (acv.l % 2 == 0) {
            graphics.drawRegion(yi.i(), 0, ((yu) this).n * 24, 39, 24, 0, this.d, this.e, 3);
        }
    }
}
