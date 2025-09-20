package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:gy.class */
public final class gy extends hc {
    private String b;
    private gj c;
    private gj d;
    private int e;
    private boolean f = false;
    public bz a = new bz();

    public gy() {
        this.a.i = 21;
        this.a.g = acv.n - 56;
        this.a.a = true;
    }

    public final void a() {
        this.a.g = acv.n - 56;
        this.e = d.b.a(this.b) + 30;
        if (this.e > acv.m) {
            String string = "";
            int i = 0;
            while (true) {
                if (i >= this.b.length() - 1) {
                    break;
                }
                string = new StringBuffer(String.valueOf(string)).append(this.b.substring(i, i + 1)).toString();
                if (d.b.a(string) >= acv.m - 50) {
                    this.b = new StringBuffer(String.valueOf(string)).append("...").toString();
                    this.e = d.b.a(this.b) + 30;
                    break;
                }
                i++;
            }
        } else if (!this.f) {
            this.e = acv.m - 30;
        }
        if (this.e < 110) {
            this.e = 110;
        }
        this.a.h = this.e - 40;
        this.a.f = acv.o - (this.a.h / 2);
    }

    public final void a(String str, gj gjVar, int i, int i2, boolean z) {
        this.f = z;
        this.a.a("");
        this.a.c(i);
        this.a.b(i2);
        this.b = str;
        this.c = gjVar;
        this.d = new wr(this);
        this.j = new s("Đóng", this.d);
        this.k = new s("Ok", this.c);
        this.l = this.a.e;
        a();
    }

    @Override // defpackage.hc, defpackage.bg
    public final void a(Graphics graphics) {
        acv.a(graphics);
        yi.d(graphics, acv.o - (this.e / 2), acv.n - 90, this.e, 69);
        d.b.a(graphics, this.b, acv.o, acv.n - 86, 2);
        this.a.a(graphics);
        super.a(graphics);
    }

    @Override // defpackage.hc
    public final void a(int i) {
        if (this.a.a(i)) {
            acv.c[5] = false;
        }
    }

    @Override // defpackage.hc
    public final void b() {
        this.a.d();
        super.c();
    }

    @Override // defpackage.bg
    public final void c() {
    }
}
