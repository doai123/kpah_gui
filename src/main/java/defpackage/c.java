package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:c.class */
public final class c extends di {
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int[] s = {-10, 12, 0};
    private int[] t = {0, 1};

    public c(int i, int i2) {
        this.d = i;
        this.e = i2;
        this.n = acv.a(-1, 3);
        this.p = acv.a(5, 10);
        this.q = i2 + this.s[Math.abs(acv.t.nextInt() % this.s.length)];
        this.r = this.t[yg.d(acv.t.nextInt() % this.t.length)];
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        Image imageD = yi.d(60);
        if (imageD != null) {
            graphics.drawImage(imageD, this.d, this.e, 3);
        }
    }

    @Override // defpackage.di
    public final void a() {
        if (this.r >= 0) {
            this.r--;
        }
        if (this.r < 0) {
            this.d += this.n;
            this.e += this.o;
            if (this.o < 10) {
                this.o += 2;
            }
            if (this.e >= this.q) {
                this.o = -this.p;
                this.p /= 3;
            }
            if (this.p <= 2) {
                this.n = 0;
                this.i = true;
            }
        }
    }
}
