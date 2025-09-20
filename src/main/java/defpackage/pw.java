package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:pw.class */
public final class pw extends gr {
    public String b;
    private byte d;
    public static aab c;

    public pw(String str, int i, int i2) {
        super(i, i2, 0);
        this.cL = (short) i;
        this.cM = (short) i2;
        this.b = str;
        this.d = (byte) yi.m(8);
    }

    @Override // defpackage.vh
    public final void b() {
    }

    @Override // defpackage.gr, defpackage.vh
    public final void a(Graphics graphics) {
        this.d = (byte) (this.d + 1);
        if (this.d >= 8) {
            this.d = (byte) 0;
        }
        graphics.drawImage(yi.j, this.cL, this.cM, 3);
        if (c != null) {
            c.a(0, this.cL, (this.cM - 10) + (this.d / 2), 0, 33, graphics);
        }
        d.a.a(graphics, this.b, this.cL, (this.cM - 32) + (this.d / 2), 2);
    }
}
