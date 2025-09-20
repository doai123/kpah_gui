package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:dm.class */
public final class dm extends di {
    private byte o;
    private static int[] p = {15006715, 11598072, 7994363, 4062203, 16383610, 16682106};
    private boolean r;
    private boolean s;
    private int n = 0;
    private Vector q = new Vector();

    public dm(int i, int i2, short s, byte b, boolean z) {
        this.o = (byte) 0;
        this.r = false;
        this.s = false;
        this.r = z;
        this.d = i;
        this.e = i2;
        this.g = s;
        this.o = b;
        this.s = false;
    }

    @Override // defpackage.di
    public final void a() throws IOException {
        if (this.g != 0 && this.d + 20 > abj.h && this.d - 20 < abj.h + acv.m && this.e > abj.i && this.e < abj.i + acv.n) {
            for (int i = 0; i < 2; i++) {
                int iM = yi.m(360);
                int iB = (18 * yg.b(yg.c(iM))) >> 10;
                int i2 = (-(18 * yg.a(yg.c(iM)))) >> 10;
                kt ktVar = new kt(this.d + iB, this.e + (i2 - (i2 / 3)), (byte) (15 + yi.m(20)));
                ktVar.e = (byte) yi.m(20);
                this.q.addElement(ktVar);
            }
        }
        if (this.r) {
            if (this.g != acv.s.aL) {
                if (this.o == 1) {
                    abm.b.removeAllElements();
                    return;
                } else {
                    if (this.o == 0) {
                        abm.a.removeAllElements();
                        return;
                    }
                    return;
                }
            }
            if (this.s || yg.a(this.d, this.e, acv.s.t.cL, acv.s.t.cM) >= 17) {
                return;
            }
            go.a().a(this.d, this.e, this.g);
            acv.s.u = null;
            gm.e().a();
            this.s = true;
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        if (this.d + 20 <= abj.h || this.d - 20 >= abj.h + acv.m || this.e <= abj.i || this.e - 40 >= abj.i + acv.n) {
            return;
        }
        if (this.o == 0) {
            graphics.drawRegion(yi.i(), 0, (this.n / 6) * 24, 39, 24, 0, this.d, this.e, 3);
            this.n++;
            if (this.n >= 12) {
                this.n = 0;
                return;
            }
            return;
        }
        for (int i = 0; i < this.q.size(); i++) {
            kt ktVar = (kt) this.q.elementAt(i);
            if (ktVar.e == 5) {
                graphics.setColor(p[4]);
            } else if (ktVar.e == 15) {
                graphics.setColor(p[5]);
            } else {
                graphics.setColor(p[ktVar.c / 10]);
            }
            graphics.fillRect(ktVar.a, ktVar.b - (1 + (ktVar.c / 3)), 1, 1 + (ktVar.c / 3));
            ktVar.b -= 2;
            ktVar.c = (byte) (ktVar.c - 1);
            if (ktVar.c < 0) {
                this.q.removeElementAt(i);
            }
        }
    }
}
