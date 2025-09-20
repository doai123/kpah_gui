package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:dp.class */
public final class dp extends bg {
    public boolean a;
    public Vector b;
    public int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private boolean o;
    private int p;
    private int q;
    private int r;
    private int i = 0;
    private int s = 0;
    private int t = 0;

    public dp() {
        this.j = new s("Chọn", new ij(this));
        this.k = new s("", this.j.b);
        this.l = new s("Đóng", new ik(this));
    }

    public final void a() {
        if (this.b != null) {
            this.c = abj.au.nextInt(this.b.size());
            this.r = (this.c * aae.ao) - (aae.ao << 1);
            if (this.r < 0) {
                this.r = 0;
            }
            if (this.r > this.t) {
                this.r = this.t;
            }
        }
    }

    public final void a(Vector vector, int i) {
        if (vector.size() <= 0) {
            return;
        }
        this.b = vector;
        this.f = 0;
        this.g = 0;
        for (int i2 = 0; i2 < vector.size(); i2++) {
            int iA = d.j[0].a(((s) vector.elementAt(i2)).a);
            if (iA > this.f) {
                this.f = iA;
            }
            this.g += aae.ao;
        }
        this.f += 10;
        if (this.f < 100) {
            this.f = 100;
        }
        if (this.g > (aae.ao << 2)) {
            this.g = aae.ao << 2;
        }
        this.g += 4;
        this.e = (acv.n - 27) - this.g;
        if (i == 0) {
            this.d = 2;
        } else if (i == 1) {
            this.d = (acv.m - this.f) - 2;
        } else if (i == 2) {
            this.d = (acv.m >> 1) - (this.f >> 1);
            this.e = (acv.n - this.g) >> 1;
        } else {
            this.d = (acv.m >> 1) - (this.f >> 1);
        }
        if (acv.n < 200) {
            this.e += 10;
        }
        this.h = acv.n - aae.ao;
        this.a = true;
        this.c = 0;
        this.t = (this.b.size() - 4) * aae.ao;
        if (this.t < 0) {
            this.t = 0;
        }
        this.c = 0;
        this.s = 0;
        this.r = 0;
        if (acv.A) {
            acv.f();
        }
    }

    private void a(int i) {
        this.c += i;
        if (this.c < 0) {
            this.c = this.b.size() - 1;
        }
        if (this.c > this.b.size() - 1) {
            this.c = 0;
        }
        this.r = (this.c * aae.ao) - (aae.ao << 1);
        if (this.r < 0) {
            this.r = 0;
        }
        if (this.r > this.t) {
            this.r = this.t;
        }
    }

    public final void b() {
        if (acv.b(2)) {
            a(-1);
        } else if (acv.b(8)) {
            a(1);
        }
        if (acv.f && acv.a(this.d, this.e, this.f, this.g)) {
            if (!this.o) {
                this.i = this.s;
                this.o = true;
                this.s = this.r;
            }
            int i = ((this.r + acv.k) - (this.h + 2)) / aae.ao;
            int size = i;
            if (i < 0) {
                size = 0;
            }
            if (size > this.b.size() - 1) {
                size = this.b.size() - 1;
            }
            this.c = size;
            if (Math.abs(acv.D - acv.k) != 0) {
                this.r = this.i + (acv.D - acv.k);
                if (this.r < 0) {
                    this.r = 0;
                }
                if (this.r > this.t) {
                    this.r = this.t;
                }
                this.c = -1;
            }
        }
        if (acv.g) {
            this.o = false;
            if (acv.a(this.d, this.e, this.f, this.g)) {
                acv.g = false;
                int i2 = ((this.r + acv.k) - (this.h + 2)) / aae.ao;
                int size2 = i2;
                if (i2 < 0) {
                    size2 = 0;
                }
                if (size2 > this.b.size() - 1) {
                    size2 = this.b.size() - 1;
                }
                if (Math.abs(acv.D - acv.k) <= 10 && this.s == this.r) {
                    this.c = size2;
                    if (this.c != -1 && this.k != null) {
                        this.k.b.a();
                    }
                }
            }
        }
        super.c();
    }

    public final void b(Graphics graphics) {
        acv.a(graphics);
        if (this.s != this.r) {
            this.p = (this.r - this.s) << 2;
            this.q += this.p;
            this.s += this.q >> 4;
            this.q &= 15;
            if (this.s < 0) {
                this.s = 0;
            }
        }
        graphics.setColor(11908533);
        graphics.fillRect(this.d - 2, this.e - 2, this.f + 4, this.g + 5);
        graphics.setColor(2181450);
        graphics.fillRect(this.d, this.h, this.f, this.g);
        graphics.setClip(this.d - 2, this.e, this.f + 5, this.g + 3);
        graphics.translate(this.d + 5, this.h + 2);
        for (int i = 0; i < this.b.size(); i++) {
            d dVar = d.h;
            if (this.c != -1 && i == this.c) {
                graphics.setColor(11495168);
                graphics.fillRect(-3, (i * aae.ao) - this.s, this.f - 4, aae.ao);
                dVar = d.j[0];
            }
            if (acv.A) {
                d.b.a(graphics, ((s) this.b.elementAt(i)).a, acv.o, (3 + (i * aae.ao)) - this.s, 2);
            } else {
                dVar.a(graphics, ((s) this.b.elementAt(i)).a, 0, (3 + (i * aae.ao)) - this.s, 0);
            }
        }
        super.a(graphics);
    }

    public final void d() {
        if (this.h > this.e) {
            int i = (this.h - this.e) >> 1;
            int i2 = i;
            if (i < 1) {
                i2 = 1;
            }
            this.h -= i2;
        }
        this.h = this.e;
    }
}
