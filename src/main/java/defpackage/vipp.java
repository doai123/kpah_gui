package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:vipp.class */
public final class vipp extends acd {
    private int g;
    private byte h;
    public byte a = -1;
    private ap i;
    private int[] j;
    private int[] k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private byte q;
    private static int[] f = {0, 15, 37, 52, 75, 105, 127, 142, 165, 195, 217, 232, 255, 285, 307, 322, 345, 370};
    public static final byte[][] b = {new byte[]{16, 24, 36, 24, 24, 36, 17, 28, 28, 73, 32, 14, 21, 56, 56, 42, 46, 24, 29, 32}, new byte[]{16, 24, 36, 24, 24, 36, 17, 28, 28, 73, 32, 13, 16, 54, 54, 41, 50, 24, 28, 32}};
    public static final int[] c = {0, 0, 0, 7, 6, 6, 6, 2, 2, 3, 3, 4, 5, 5, 5, 1};
    public static final byte[] d = {0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0};

    public vipp(int i) {
        this.o = i;
    }

    @Override // defpackage.acd
    public final void a(int i) {
    }

    @Override // defpackage.acd
    public final void a(Graphics graphics) {
        Image imageC = yi.c(this.o);
        if (imageC != null) {
            if (this.o == 18 || this.o == 16) {
                graphics.drawRegion(imageC, 0, this.q * b[1][this.o], b[0][this.o], b[1][this.o], 0, this.j[this.n], this.k[this.n], 3);
            } else {
                graphics.drawRegion(imageC, 0, this.l * b[1][this.o], b[0][this.o], b[1][this.o], this.m, this.j[this.n], this.k[this.n], 3);
            }
        }
    }

    @Override // defpackage.acd
    public final void a(int i, int i2, int i3, int i4, byte b2, ap apVar, ap apVar2) {
        this.h = b2;
        this.i = apVar2;
        this.g = i4;
        int i5 = apVar2.cL - i2;
        int i6 = (apVar2.cM + apVar2.H) - i3;
        if (i == 7) {
            i5 = (apVar2.cL + 10) - i2;
            i6 = (apVar2.cM + apVar2.H) - i3;
        } else if (i == 8) {
            i5 = (apVar2.cL - 10) - i2;
            i6 = ((apVar2.cM - 10) + apVar2.H) - i3;
        }
        int iC = (abj.c(i5) + abj.c(i6)) / 20;
        int i7 = iC;
        if (iC < 2) {
            i7 = 2;
        }
        this.j = new int[i7];
        this.k = new int[i7];
        for (int i8 = 1; i8 < i7; i8++) {
            this.j[i8] = i2 + ((i8 * i5) / i7);
            this.k[i8] = i3 + ((i8 * i6) / i7);
        }
        this.p = b(yg.a(i5, -i6));
        this.l = d[this.p];
        this.m = c[this.p];
    }

    public static int b(int i) {
        for (int i2 = 0; i2 < f.length - 1; i2++) {
            if (i >= f[i2] && i <= f[i2 + 1]) {
                if (i2 >= 16) {
                    return 0;
                }
                return i2;
            }
        }
        return 0;
    }

    @Override // defpackage.acd
    public final void a() {
        if (this.o == 18) {
            this.q = (byte) ((this.q + 1) % 4);
        }
        this.n++;
        if (this.n >= this.j.length) {
            this.n = this.j.length;
        }
        if (this.n == this.j.length) {
            if (this.g != 0 && this.g != 2000000) {
                acv.s.a(new StringBuffer("-").append(this.g).toString(), 0, this.i.cL, (this.i.cM + this.i.H) - 15, 1, -2);
            }
            if (this.h != 0 && this.h < zp.d.length) {
                acv.s.a(zp.d[this.h], 0, this.i.cL, (this.i.cM + this.i.H) - 15, 2, -2);
            }
            this.i.u = 2;
            if (this.i.cG == 1) {
                if (this.h == 0) {
                    ((bb) this.i).a_();
                    abm.a(this.i.cL, (this.i.cM + this.i.H) - 10, 11);
                } else if (this.h == 2) {
                    ((bb) this.i).l();
                    abm.a(this.i.cL, (this.i.cM + this.i.H) - 10, 12);
                }
            }
            if (this.h != 1) {
                if (this.o == 1) {
                    abm.a(this.i.cL, (this.i.cM + this.i.H) - 10, 9);
                }
                if (this.o == 2) {
                    abm.a(this.i.cL - 10, this.i.cM + this.i.H, 16);
                    abm.a(this.i.cL + 10, this.i.cM + this.i.H, 16);
                    abm.a(this.i.cL, (this.i.cM + this.i.H) - 10, 16);
                    abm.a(this.i.cL, (this.i.cM + this.i.H) - 10, 16);
                }
                if (this.o == 5) {
                    abm.a(this.i.cL, (this.i.cM + this.i.H) - 10, 30);
                }
                if (this.o == 7) {
                    ew ewVar = new ew(this.i.cL, this.i.cM + this.i.H, this.m);
                    abm.b.addElement(ewVar);
                    abm.a.addElement(ewVar);
                }
                if (this.o == 8) {
                    abm.a(this.i.cL, (this.i.cM + this.i.H) - 10, 11);
                }
                if (this.o == 13) {
                    abm.a(this.i.cL, (this.i.cM + this.i.H) - 10, 50);
                }
                if (this.o == 18) {
                    abm.a(this.i.cL, (this.i.cM + this.i.H) - 10, 50);
                }
                if (this.a != -1) {
                    di diVar = new di(this.i.cL, this.i.cM - (this.i.cN / 2), this.a);
                    diVar.k = this.a == 30 ? (byte) 0 : (byte) 1;
                    abm.b.addElement(diVar);
                }
            }
            this.e = true;
        }
    }
}
