package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:rq.class */
public final class rq extends di {
    private int n;
    private int o;
    private int p;
    private boolean q;

    public rq(int i, int i2, ap apVar, Vector vector) {
        new Vector();
        this.f = 2;
        this.d = i;
        this.e = i2;
        for (int i3 = 0; i3 < 20; i3++) {
            byte bM = (byte) (20 - yi.m(40));
            byte bM2 = (byte) (20 - yi.m(40));
            this.n = i + bM;
            this.o = i2 + bM2;
        }
    }

    @Override // defpackage.di
    public final void a() {
        if (this.n < this.d) {
            this.n += this.p;
        }
        if (this.n >= this.d) {
            this.n -= this.p;
        }
        if (this.o < this.e) {
            this.o += this.p;
        }
        if (this.o > this.e) {
            this.o -= this.p;
        }
        this.p++;
        if (Math.abs(this.d - this.n) > 5 || Math.abs(this.e - this.o) > 5) {
            return;
        }
        this.q = true;
        this.p = 0;
        abm.b.removeElement(this);
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        for (int i = 0; i < 5; i++) {
            if (!this.q) {
                graphics.drawRegion(hw.ab, 0, 7, 7, 7, 0, this.n, this.o, 0);
                graphics.drawRegion(hw.ab, 0, 14, 7, 7, 0, (this.n + 7) - yi.m(15), (this.o + 7) - yi.m(15), 0);
            }
        }
    }
}
