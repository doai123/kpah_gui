package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:aas.class */
public final class aas extends xx {
    private int d;
    private int e;
    private static byte[] f = {15};
    private static final byte[][] g = {new byte[]{0, 1, 2, 1, 0, 1, 2, 0}};
    private byte h;

    public aas(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.h = (byte) 0;
    }

    @Override // defpackage.xx
    public final void a(Graphics graphics) {
        yi.a(graphics, f[this.h], 0, g[this.h][this.d] * di.c[f[this.h]], di.b[f[this.h]], di.c[f[this.h]], this.a, this.b, 33);
    }

    @Override // defpackage.xx
    public final void a() {
        this.e++;
        if (this.e % 2 == 0) {
            this.d++;
            if (this.d >= g[this.h].length) {
                this.d = 0;
                this.c = true;
            }
        }
    }
}
