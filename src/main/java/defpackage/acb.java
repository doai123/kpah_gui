package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:acb.class */
public final class acb extends acd {
    private int a;
    private int b;
    private int c;
    private int d;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;

    public acb(int i, int i2, ap apVar, ap apVar2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        int[] iArr = {0, 2, 1, 3, 7, 4};
        this.d = i;
        this.f = i2;
        if (apVar != null) {
            this.g = apVar.cL - i4;
            this.h = apVar.cM - i5;
        } else {
            this.g = i6;
            this.h = i7;
        }
        this.a = i3;
        if (z && apVar2 != null) {
            apVar2.a_();
            abm.a(apVar2.cL, (apVar2.cM + apVar2.H) - 10, 11);
            acv.s.a(new StringBuffer("-").append(apVar2.J).toString(), 0, apVar2.cL, (apVar2.cM + apVar2.H) - 15, 1, -2);
        }
        this.j = i;
    }

    @Override // defpackage.acd
    public final void a(Graphics graphics) {
        Image imageD;
        try {
            if (this.a == 0 || (imageD = yi.d(34)) == null) {
                return;
            }
            graphics.drawRegion(imageD, 0, this.k * 15, 24, 15, 0, this.b, this.c, 3);
        } catch (Exception unused) {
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
        this.b = this.g + ((yg.b(this.d) * this.f) / 1024);
        this.c = this.h + ((yg.a(this.d) * this.f) / 1024);
        if (this.a == 0) {
            this.j += 30;
            if (this.j > 360) {
                this.j -= 360;
            }
            if (this.d != this.j) {
                this.d += 10;
                if (this.d > 360) {
                    this.d -= 360;
                }
            }
            if (this.i < 15) {
                this.i += 2;
            }
            abm.a(this.b, this.c, 33);
        } else {
            if (this.i < 24) {
                this.i += 8;
            }
            if (acv.l % 4 == 0) {
                if (this.k < 1) {
                    this.k++;
                } else {
                    this.k = 0;
                }
            }
        }
        this.f += this.i;
        if (this.b < abj.h - (acv.m / 2) || this.b > abj.h + acv.m + (acv.m / 2) || this.c < abj.i - (acv.n / 2) || this.c > abj.i + acv.n + (acv.n / 2)) {
            if (acv.s.r.contains(this)) {
                acv.s.r.removeElement(this);
            }
            if (abj.q.contains(this)) {
                abj.q.removeElement(this);
            }
        }
    }
}
