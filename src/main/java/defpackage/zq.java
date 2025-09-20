package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:zq.class */
public final class zq extends vh {
    private int a = 0;
    private int b;

    public zq(short s, short s2) {
        this.cG = (byte) 126;
        this.cL = s;
        this.cM = s2;
        this.b = 0;
    }

    @Override // defpackage.vh
    public final void a(Graphics graphics) {
        boolean z = this.cL >= abj.h && this.cL <= abj.h + acv.m && this.cM >= abj.i && this.cM <= (abj.i + acv.n) + 30;
        if (z) {
            graphics.drawRegion(yi.s, 0, this.a * 24, 24, 24, 0, this.cL - 12, this.cM - 24, 0);
        }
    }

    @Override // defpackage.vh
    public final void a(short s, short s2) {
        this.cL = s;
        this.cM = s2;
    }

    @Override // defpackage.vh
    public final void b() {
        this.b++;
        if (this.b > 8) {
            this.b = 0;
            this.cF = true;
        }
        this.a = this.b >> 1;
    }
}
