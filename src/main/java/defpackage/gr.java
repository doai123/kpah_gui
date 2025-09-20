package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:gr.class */
public class gr extends vh {
    public int a;

    public gr(int i, int i2, int i3) {
        this.cL = (short) i;
        this.cM = (short) i2;
        this.a = i3;
        this.cG = (byte) 13;
    }

    @Override // defpackage.vh
    public void a(Graphics graphics) {
        vp vpVarH = yi.h(this.a);
        int i = (this.cL << 4) + vpVarH.a;
        int i2 = (this.cM << 4) + vpVarH.b;
        if (i >= abj.h - vpVarH.c && i2 >= abj.i - vpVarH.d && i <= abj.h + abj.D && i2 <= abj.i + abj.E) {
            if (System.currentTimeMillis() - vpVarH.g > 180000 && vpVarH.e == null) {
                go.a().d(vpVarH.f, 0, 0);
            }
            vpVarH.g = System.currentTimeMillis();
            if (vpVarH.e != null) {
                graphics.drawImage(vpVarH.e, i, i2, 0);
            }
        }
    }

    @Override // defpackage.vh
    public final int e_() {
        return (this.cM << 4) + yi.k(this.a) + yi.i(this.a);
    }

    @Override // defpackage.vh
    public final void a(short s, short s2) {
    }
}
