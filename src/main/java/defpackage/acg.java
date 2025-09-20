package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:acg.class */
public final class acg extends di {
    private ap o;
    private int p;
    public int n;
    private int q;
    private Image r;
    private int[] s;
    private short t;
    private zx u;

    public acg(short s, int i, ap apVar) {
        this.o = apVar;
        this.g = s;
        this.n = i;
        this.p = (int) (System.currentTimeMillis() / 1000);
        switch (s) {
            case 0:
                if (apVar.cH == acv.s.t.cH) {
                    acv.s.x = true;
                    break;
                } else {
                    apVar.R.removeElement(this);
                    break;
                }
            case 1:
                this.q = ((int) (System.currentTimeMillis() / 1000)) - 1;
                this.u = new zx(apVar.cL, apVar.cM - 17, 22);
                break;
            case 2:
                this.s = new int[]{7053112, 7517233, 16317187, 8386060, 16453379};
                break;
            case 3:
            case 4:
                int[] iArr = s == 3 ? new int[]{-1, -2950406, -4849665, -5778950, -7354371, -9718017, -9786901, -10969884, -11889954, -12811056} : new int[]{-1381912, -3092533, -4408651, -5330011, -6185321, -6711666, -7961734, -8817301, -10330540, -11317177};
                this.r = Image.createImage(50, 105);
                Graphics graphics = this.r.getGraphics();
                graphics.setColor(-65315);
                graphics.fillRect(0, 0, 50, 105);
                graphics.translate((-apVar.cL) + 25, ((-apVar.cM) + 105) - 5);
                apVar.a(graphics);
                this.r = yi.a(this.r);
                int[] iArr2 = new int[5250];
                this.r.getRGB(iArr2, 0, 50, 0, 0, 50, 105);
                for (int i2 = 0; i2 < iArr2.length; i2++) {
                    if (iArr2[i2] != 16777215) {
                        iArr2[i2] = iArr[yg.d(iArr2[i2] / 1864135)];
                    }
                }
                this.r = Image.createRGBImage(iArr2, 50, 105, true);
                apVar.S = true;
                break;
            case 5:
                this.t = apVar.I;
                apVar.I = (short) (apVar.I / 2);
                break;
        }
    }

    @Override // defpackage.di
    public final void a() {
        if (this.g == 1) {
            this.u.a();
            this.u.a(this.o.cL, this.o.cM - 17);
            if ((System.currentTimeMillis() / 1000) - this.q > 1) {
                this.q = (int) (System.currentTimeMillis() / 1000);
                this.o.v -= 1000;
                acv.s.a("-1000", 4, this.o.cL, this.o.cM - 40, 0, -1);
                if (this.o.v < 0) {
                    this.o.v = 0;
                }
            }
        }
        if ((System.currentTimeMillis() / 1000) - this.p > this.n) {
            switch (this.g) {
                case 0:
                    acv.s.x = false;
                    break;
                case 3:
                case 4:
                    this.o.S = false;
                    break;
                case 5:
                    this.o.I = this.t;
                    break;
            }
            this.o.R.removeElement(this);
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        switch (this.g) {
            case 1:
                this.u.a(graphics);
                break;
            case 2:
                for (int i = 0; i < 12; i++) {
                    int iB = (8 * yg.b(i * 30)) >> 10;
                    int i2 = (-(8 * yg.a(i * 30))) >> 10;
                    graphics.setColor(this.s[yi.m(5)]);
                    graphics.fillRect(this.o.cL + iB, (this.o.cM - this.o.cN) + 4 + i2, 1, 5);
                }
                break;
            case 3:
            case 4:
                graphics.drawImage(this.r, this.o.cL, this.o.cM + 5, 33);
                break;
        }
    }
}
