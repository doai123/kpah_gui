package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:de.class */
public final class de extends acd {
    private int b;
    private int c;
    private byte d;
    private int f;
    private int g;
    private int h;
    private int i;
    public static Image a;
    private static int[] k = {-1, -1, -1, 4, 3, 4, 6, -1, 7, 16, 19};
    private byte n;
    private gx j = new gx();
    private byte[][] l = {new byte[]{0, 0, 1, 1}, new byte[]{2, 2, 3, 3}, new byte[]{4, 4, 5, 5}};
    private byte m = 0;

    @Override // defpackage.acd
    public final void a(int i) {
        this.j.a(i);
    }

    @Override // defpackage.acd
    public final void a(int i, int i2, int i3, int i4, byte b, ap apVar, ap apVar2) {
        this.j.a(i, i2, i3, apVar.D, apVar2);
        this.c = i;
        this.d = b;
        this.f = i4;
        this.b = i4;
    }

    @Override // defpackage.acd
    public final void a() {
        this.j.a();
        this.h = this.j.a;
        this.i = this.j.b;
        if (this.j.i) {
            short s = this.j.d.cL;
            short s2 = this.j.d.cM;
            switch (this.c) {
                case 0:
                    acv.s.a(s, s2);
                    break;
                case 1:
                    abm.a(s, s2 - 10, 3);
                    abm.b(s, s2 - 25, 11);
                    abm.a(s, s2 - 15, 11);
                    abm.a(s - 10, s2 - 20, 11);
                    abm.a(s + 10, s2 - 20, 11);
                    break;
                case 2:
                    abm.a(s, s2 - 10, 5);
                    break;
                case 3:
                    abm.a(s, s2 - 10, 7);
                    break;
                case 4:
                    abm.b(s, s2 - 25, 15);
                    abm.a(s, s2 - 15, 15);
                    abm.a(s - 10, s2 - 20, 15);
                    abm.a(s + 10, s2 - 20, 15);
                    break;
                case 5:
                case 7:
                    abm.a(s, s2 - 10, 30);
                    break;
                case 8:
                    abm.a(s, s2 - 10, 3);
                    abm.b(s, s2 - 25, 11);
                    abm.a(s, s2 - 15, 9);
                    abm.a(s - 10, s2 - 20, 11);
                    abm.a(s + 10, s2 - 20, 9);
                    break;
                case 9:
                    abm.a(s, s2 - 15, 50);
                    break;
            }
            if (this.d != 0 && this.d < zp.d.length) {
                acv.s.a(zp.d[this.d], 0, s, s2 - 25, 1, -2);
            }
            if (this.b != 2000000) {
                if (this.b == 0) {
                    acv.s.a("MISS", 0, s, s2 - 15, 1, -2);
                } else if (this.c < 20) {
                    acv.s.a(new StringBuffer("-").append(this.b).toString(), 0, s, s2 - 15, 1, -2);
                } else {
                    acv.s.a(new StringBuffer("-").append(this.f).toString(), 0, s, s2 - 15, 1, -2);
                }
            }
            this.j.d.u = 2;
            if (this.j.d.cG == 1) {
                if (this.d == 0) {
                    ((bb) this.j.d).a_();
                    abm.b.addElement(new di(s, s2 - 10, 11));
                } else if (this.d == 2) {
                    ((bb) this.j.d).l();
                    abm.b.addElement(new di(s, s2 - 10, 12));
                }
            } else if (this.j.d.cG == 0) {
                if (this.d == 0) {
                    ((hw) this.j.d).a_();
                    abm.b.addElement(new di(s, s2 - 10, 11));
                } else if (this.d == 2) {
                    ((hw) this.j.d).l();
                    abm.b.addElement(new di(s, s2 - 10, 12));
                }
            }
            this.e = true;
        }
        switch (this.c) {
            case 0:
                abm.a(this.h, this.i, 1);
                break;
            case 1:
                abm.a(this.h, this.i, 2);
                break;
            case 2:
                abm.a(this.h, this.i, 4);
                break;
            case 3:
                abm.a(this.h, this.i, 6);
                abm.a(this.h, this.i, 7);
                break;
            case 4:
                abm.a(this.h, this.i, 8);
                break;
            case 5:
            case 7:
                abm.a(this.h, this.i, 29);
                break;
            case 8:
                break;
            case 9:
                abm.b(this.h, this.i + 25, 59);
                abm.b(new c(this.h, this.i + 25));
                abm.b(new c(this.h, this.i + 25));
                this.m = (byte) (this.m + 1);
                if (this.m > 3) {
                    this.m = (byte) 0;
                    break;
                }
                break;
            case 10:
                this.g++;
                if (this.g > this.l[this.j.g].length - 1) {
                    this.g = 0;
                }
                this.n = this.l[this.j.g][this.g];
                break;
        }
    }

    @Override // defpackage.acd
    public final void a(Graphics graphics) {
        int i;
        Image imageC;
        if (this.c >= 20) {
            graphics.drawImage(a, this.h, this.i, 3);
            return;
        }
        if (k[this.c] == -1 || (imageC = yi.c((i = k[this.c]))) == null) {
            return;
        }
        if (this.c != 10 && this.c != 9) {
            graphics.drawRegion(imageC, 0, this.j.g * vipp.b[1][i], vipp.b[0][i], vipp.b[1][i], this.j.h, this.h, this.i, 3);
        } else if (this.c == 10) {
            graphics.drawRegion(imageC, 0, this.n * vipp.b[1][i], vipp.b[0][i], vipp.b[1][i], this.j.h, this.h, this.i, 3);
        } else if (this.c == 9) {
            graphics.drawRegion(imageC, 0, this.m * vipp.b[1][i], vipp.b[0][i], vipp.b[1][i], 0, this.h, this.i, 3);
        }
    }
}
