package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:b.class */
public final class b extends aae {
    public static b a;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    public int b;
    public int c;
    private Vector i = new Vector();
    private boolean o;
    private int p;

    @Override // defpackage.aae
    public final void a() {
        super.a();
        b();
    }

    @Override // defpackage.aae
    public final void b() {
        this.i = new Vector();
        for (int i = 0; i < abj.ar.size(); i++) {
            ck ckVar = (ck) abj.ar.elementAt(i);
            ckVar.b = d.h.a(ckVar.a, acv.m - 44);
            this.i.addElement(ckVar);
            this.c += ckVar.b.length;
        }
        this.h = ((this.c * 15) - (acv.n - 60)) + 35;
        if (this.h < 0) {
            this.h = 0;
        }
        this.d = 0;
        this.e = 0;
    }

    public b() {
        this.l = new s("Đóng", new bu(this));
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        acv.s.a(graphics);
        yi.d(graphics, 20, 20, acv.m - 40, acv.n - 60);
        d.b.a(graphics, "Kênh thế giới", acv.m / 2, 26, 2);
        graphics.setClip(20, 46, acv.m - 40, acv.n - 90);
        graphics.translate(20, 47);
        graphics.translate(0, -this.e);
        if (this.i.size() > 0) {
            yi.b(graphics, 4, (this.b * 15) + 2, acv.m - 49, 15);
        }
        int i = 2;
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            ck ckVar = (ck) this.i.elementAt(i2);
            for (int i3 = 0; i3 < ckVar.b.length; i3++) {
                d.h.a(graphics, ckVar.b[i3], 8, i, 0);
                i += 15;
            }
        }
        acv.a(graphics);
        graphics.setClip(0, 0, acv.m, acv.n);
        super.a(graphics);
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        boolean z = false;
        if (acv.a(20, 20, acv.m - 40, acv.n - 60)) {
            if (acv.f) {
                if (!this.o) {
                    this.p = this.e;
                    this.o = true;
                }
                if (Math.abs(acv.D - acv.k) != 0) {
                    this.d = this.p + (acv.D - acv.k);
                    if (this.d < 0) {
                        this.d = 0;
                    }
                    if (this.d > this.h) {
                        this.d = this.h;
                    }
                }
            }
            if (acv.g) {
                acv.g = false;
                this.b = ((this.d + acv.k) - 47) / 15;
                if (this.b > this.c - 1) {
                    this.b = this.c - 1;
                }
                if (this.b < 0) {
                    this.b = 0;
                }
                this.o = false;
            }
        }
        if (acv.c[8]) {
            acv.c[8] = false;
            this.b++;
            if (this.b > this.c - 1) {
                this.b = this.c - 1;
            }
            z = true;
        } else if (acv.c[2]) {
            acv.c[2] = false;
            this.b--;
            if (this.b < 0) {
                this.b = 0;
            }
            z = true;
        }
        if (this.e != this.d) {
            this.g = (this.d - this.e) << 2;
            this.f += this.g;
            this.e += this.f >> 4;
            this.f &= 15;
            if (this.e < 0) {
                this.e = 0;
            }
            if (this.e > this.h) {
                this.e = this.h;
            }
        }
        if (z) {
            this.d = (this.b * 15) - ((acv.n - 60) / 5);
        }
        super.c();
    }

    @Override // defpackage.aae
    public final void d() throws NumberFormatException, IOException {
        acv.s.d();
        super.d();
    }
}
