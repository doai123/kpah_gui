package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:kp.class */
public final class kp extends acd {
    private int a = 24;
    private int b;
    private int c;
    private int d;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private ap n;
    private int o;
    private int p;
    private bx q;
    private int r;
    private boolean s;

    public kp(ap apVar, ap apVar2, int i) {
        this.h = i;
        this.n = apVar2;
        this.f = apVar.cL;
        this.g = apVar.cM - 54;
        this.k = apVar2.cL;
        this.l = apVar2.cM;
        this.d = yg.a(this.f - apVar2.cL, (apVar2.cM - (apVar2.cN >> 1)) - this.g);
        this.b = (this.a * yg.b(this.d)) >> 10;
        this.c = (this.a * yg.a(this.d)) >> 10;
        this.m = apVar2.cN;
        if (i < 6) {
            this.q = new bx(this.k, this.l, i == 3 ? 1 : 0, 0, 0, 0, false, false);
            abm.a.addElement(this.q);
        }
        this.g = apVar.cM - 31;
        if (apVar.D == 2) {
            this.f = apVar.cL - 30;
        } else if (apVar.D == 3) {
            this.f = apVar.cL + 30;
        }
        int iB = vipp.b(yg.a(apVar2.cL - this.f, -((apVar2.cM + (apVar2.cN >> 1)) - this.g)));
        this.o = vipp.d[iB];
        this.p = vipp.c[iB];
    }

    @Override // defpackage.acd
    public final void a(Graphics graphics) {
        if (this.s) {
            if (yi.d(38) != null) {
                graphics.drawRegion(yi.d(38), 0, this.r * 27, 27, 27, 0, this.k, this.l, 33);
            }
        } else {
            if (yi.c(this.h) == null || this.h == 6 || this.h == 7) {
                return;
            }
            graphics.drawRegion(yi.c(this.h), 0, this.o * vipp.b[1][this.h], vipp.b[0][this.h], vipp.b[1][this.h], this.p, this.f, this.g, 3);
        }
    }

    @Override // defpackage.acd
    public final void a(int i, int i2, int i3, int i4, byte b, ap apVar, ap apVar2) {
    }

    @Override // defpackage.acd
    public final void a(int i) {
    }

    @Override // defpackage.acd
    public final void a() {
        if (this.n != null) {
            this.k = this.n.cL;
            this.l = this.n.cM;
        }
        this.i = this.k - this.f;
        this.j = (this.l - (this.m >> 1)) - this.g;
        this.d = yg.a(this.i, this.j);
        this.b = (this.a * yg.b(this.d)) >> 10;
        this.c = (this.a * yg.a(this.d)) >> 10;
        this.f += this.b;
        this.g += this.c;
        if (!this.s) {
            if (this.h < 6) {
                abm.a(this.f, this.g, this.h == 3 ? 8 : 6);
            } else if (this.h == 6) {
                abm.a(this.f, this.g, 46);
            }
        }
        if (yi.a(this.f - 20, this.f + 20, this.k - (this.m / 2), this.k + (this.m / 2), this.g - 20, this.g + 20, this.l - (this.m / 2), this.l + (this.m / 2))) {
            if (!this.s) {
                if (this.h == 3) {
                    a(this.n, 0, 0, 18);
                    a(this.n, 1, 0, 24);
                    a(this.n, 2, 0, 28);
                    a(this.n, 3, 0, 32);
                } else if (this.h < 6) {
                    abm.a(this.k, this.l - 10, 30);
                    if (acv.s.r.contains(this)) {
                        acv.s.r.removeElement(this);
                    }
                    if (abj.q.contains(this)) {
                        abj.q.removeElement(this);
                    }
                    this.n.l();
                    a(this.n, 0, 1, 40);
                    a(this.n, 1, 1, 40);
                    a(this.n, 2, 1, 40);
                    a(this.n, 3, 1, 40);
                } else if (this.h == 6) {
                    if (acv.s.r.contains(this)) {
                        acv.s.r.removeElement(this);
                    }
                    if (abj.q.contains(this)) {
                        abj.q.removeElement(this);
                    }
                    this.n.l();
                }
            }
            this.s = true;
        }
        if (this.s && acv.l % 2 == 0) {
            this.r++;
            if (this.r > 4) {
                if (acv.s.r.contains(this)) {
                    acv.s.r.removeElement(this);
                }
                if (abj.q.contains(this)) {
                    abj.q.removeElement(this);
                }
                this.s = false;
                this.r = 0;
            }
        }
    }

    private static void a(ap apVar, int i, int i2, int i3) {
        abm.b.addElement(new cd(apVar, i, i2, i3));
    }
}
