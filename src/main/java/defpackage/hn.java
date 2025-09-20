package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:hn.class */
public final class hn extends vh {
    public Image a;
    public byte b;
    public byte c;
    public byte d;
    private byte e;

    public hn() {
        this.cG = (byte) 100;
    }

    @Override // defpackage.vh
    public final void a(Graphics graphics) {
        if (this.a != null) {
            graphics.drawRegion(this.a, 0, this.e * this.cN, this.a.getWidth(), this.cN, 0, this.cL + 8, this.cM + 8, 33);
        }
    }

    @Override // defpackage.vh
    public final void a(short s, short s2) {
        this.cL = s;
        this.cM = s2;
    }

    @Override // defpackage.vh
    public final void a_(Graphics graphics) {
    }

    @Override // defpackage.vh
    public final void b() {
        if (acv.l % 3 == 0) {
            this.e = (byte) ((this.e + 1) % this.d);
        }
    }
}
