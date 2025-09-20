package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:gc.class */
public final class gc extends acd {
    private int c;
    private int d;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    public int a;
    public int b;
    private int[] l;
    private int m;

    public gc(ap apVar, ap apVar2, int i, int i2, int i3, int i4) {
        this.k = -1;
        this.l = new int[]{16741818, 8388469, 7710463};
        this.m = 0;
        this.f = apVar.cL + i;
        this.g = apVar.cM + i2;
        this.a = apVar2.cL;
        this.b = apVar2.cM - 28;
        this.h = this.a - this.f;
        this.i = this.b - this.g;
        this.c = yg.a(this.h, this.i);
        this.d = 6;
        this.m = i4;
        apVar2.a_();
        abm.a(apVar2.cL, (apVar2.cM + apVar2.H) - 10, 11);
        acv.s.a(new StringBuffer("-").append(i3).toString(), 0, apVar2.cL, (apVar2.cM + apVar2.H) - 15, 1, -2);
    }

    public gc(int i, int i2, int i3, int i4, int i5, int i6) {
        this.k = -1;
        this.l = new int[]{16741818, 8388469, 7710463};
        this.m = 0;
        this.f = i;
        this.g = i2;
        this.a = i3;
        this.b = i4;
        this.h = this.a - i;
        this.i = this.b - i2;
        this.c = yg.a(this.h, this.i);
        this.d = 2;
        this.j = 40;
    }

    public gc(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.k = -1;
        this.l = new int[]{16741818, 8388469, 7710463};
        this.m = 0;
        this.f = i;
        this.g = i2;
        this.a = i3;
        this.b = i4;
        this.h = this.a - i;
        this.i = this.b - i2;
        this.c = yg.a(this.h, this.i);
        this.d = 3;
        this.j = 100;
        this.k = i7;
    }

    public final void b() {
        if (this.k >= 0) {
            this.k--;
        }
        if (this.j >= 0) {
            this.j--;
        }
        if (this.j <= 0) {
            this.d--;
        }
        if (this.d <= 0) {
            this.e = true;
        }
    }

    @Override // defpackage.acd
    public final void a(Graphics graphics) {
        if (this.k < 0) {
            if ((this.c <= 60 || this.c >= 120) && (this.c <= 240 || this.c >= 300)) {
                graphics.setColor(this.l[this.m]);
                for (int i = 0; i < this.d; i++) {
                    graphics.drawLine(this.f, this.g + i, this.f + this.h, this.g + this.i + i);
                    graphics.drawLine(this.f, this.g - i, this.f + this.h, (this.g + this.i) - i);
                }
                graphics.setColor(16777215);
                for (int i2 = 0; i2 < this.d / 2; i2++) {
                    graphics.drawLine(this.f, this.g + i2, this.f + this.h, this.g + this.i + i2);
                    graphics.drawLine(this.f, this.g - i2, this.f + this.h, (this.g + this.i) - i2);
                }
                return;
            }
            graphics.setColor(this.l[this.m]);
            for (int i3 = 0; i3 < this.d; i3++) {
                graphics.drawLine(this.f + i3, this.g, this.f + i3 + this.h, this.g + this.i);
                graphics.drawLine(this.f - i3, this.g, (this.f - i3) + this.h, this.g + this.i);
            }
            graphics.setColor(16777215);
            for (int i4 = 0; i4 < this.d / 2; i4++) {
                graphics.drawLine(this.f + i4, this.g, this.f + i4 + this.h, this.g + this.i);
                graphics.drawLine(this.f - i4, this.g, (this.f - i4) + this.h, this.g + this.i);
            }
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
        this.d--;
        if (this.d <= 0) {
            if (acv.s.r.contains(this)) {
                acv.s.r.removeElement(this);
            }
            if (abj.q.contains(this)) {
                abj.q.removeElement(this);
            }
        }
    }
}
