package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:ew.class */
public final class ew extends di {
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;

    public ew(int i, int i2, int i3) {
        this.n = acv.a(i - 10, i + 10);
        this.o = acv.a(i2 - 10, i2 + 10);
        this.p = i3;
        this.g = (short) 0;
    }

    public ew(int i, int i2, ap apVar) {
        this.n = i;
        this.o = i2;
        this.r = apVar.cM;
        this.g = (short) 1;
    }

    @Override // defpackage.di
    public final void a() {
        if (this.g == 0) {
            this.q++;
            if (this.q > 50) {
                abm.b.removeElement(this);
                abm.a.removeElement(this);
                this.q = 0;
                return;
            }
            return;
        }
        this.o += this.s;
        this.s += 2;
        if (this.o > this.r) {
            this.s = 0;
            abm.b.removeElement(this);
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        Image imageC;
        if (this.g == 0) {
            if (this.q <= 0 || (imageC = yi.c(7)) == null) {
                return;
            }
            graphics.drawRegion(imageC, 0, 38, 20, 18, this.p, this.n, this.o, 3);
            return;
        }
        Image imageF = yi.f(5);
        if (imageF != null) {
            graphics.drawRegion(imageF, 0, 0, 32, 32, 0, this.n, this.o, 3);
            graphics.drawRegion(imageF, 0, 32, 32, 32, 0, this.n, this.o, 3);
            graphics.drawRegion(imageF, 0, 0, 32, 32, 0, this.n + 2, this.o + 2, 3);
            graphics.drawRegion(imageF, 0, 32, 32, 32, 0, this.n + 2, this.o + 2, 3);
        }
    }
}
