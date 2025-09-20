package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:xy.class */
public final class xy extends aae {
    private static xy c;
    private static int d;
    private static int e;
    private static int f;
    private static int g;
    private static int h;
    private int i;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    public int a;
    private aae v;
    public Vector b;
    private String w;

    public static xy e() {
        if (c != null) {
            return c;
        }
        xy xyVar = new xy();
        c = xyVar;
        return xyVar;
    }

    @Override // defpackage.aae
    public final void a() {
        this.v = acv.q;
        super.a();
    }

    public xy() {
        this.l = new s("Đóng", new eg(this));
        this.k = new s("Chọn", new eh(this));
    }

    public final void a(int i, int i2, int i3, int i4, int i5) {
        this.i = 20;
        this.o = 20;
        this.r = i3;
        this.s = i4;
        this.t = i5;
        this.u = (this.r - 6) / i5;
        int i6 = ((this.r - 6) - (this.u * i5)) / 2;
        this.q = i6;
        this.p = i6;
    }

    public final void a(Vector vector, String str) {
        this.w = str;
        this.b = vector;
        int i = 0;
        if (vector.size() % this.t != 0) {
            i = 1;
        }
        int size = (((vector.size() / this.t) + i) * this.u) - (this.s - 32);
        h = size;
        if (size < 0) {
            h = 0;
        }
    }

    @Override // defpackage.aae
    public final void d() {
        if (e != d) {
            g = (d - e) << 2;
            f += g;
            e += f >> 4;
            f &= 15;
        }
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        boolean z = false;
        if (acv.b(2)) {
            z = true;
            if (this.a / this.t > 0) {
                this.a -= this.t;
            }
        } else if (acv.b(4)) {
            z = true;
            this.a--;
            if (this.a < 0) {
                this.a = 0;
            }
        } else if (acv.b(6)) {
            z = true;
            this.a++;
            if (this.a >= this.b.size()) {
                this.a = this.b.size() - 1;
            }
        } else if (acv.b(8)) {
            z = true;
            if (this.a / this.t < this.b.size() / this.t && this.a + this.t < this.b.size()) {
                this.a += this.t;
            }
        }
        if (z) {
            int i = ((this.a / this.t) * this.u) - ((this.s - 31) / 2);
            d = i;
            if (i < 0) {
                d = 0;
            }
            if (d > h) {
                d = h;
            }
        }
        super.c();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        this.v.a(graphics);
        acv.a(graphics);
        yi.d(graphics, this.i, this.o, this.r, this.s);
        d.c.a(graphics, this.w, this.i + (this.r / 2), this.o + 2, 2);
        graphics.translate(this.i + 3 + this.p, this.o + 26 + this.q);
        graphics.setClip(0, 0, this.r - (this.p << 1), (this.s - 30) - this.q);
        graphics.translate(0, -e);
        yi.b(graphics, (this.a % this.t) * this.u, (this.a / this.t) * this.u, this.u, this.u);
        int i = (e / this.u) * this.t;
        int i2 = i;
        if (i <= 0) {
            i2 = 0;
        }
        int i3 = i2 + ((((this.s - 31) / this.u) + 2) * this.t);
        int size = i3;
        if (i3 > this.b.size()) {
            size = this.b.size();
        }
        for (int i4 = i2; i4 < size; i4++) {
            s sVar = (s) this.b.elementAt(i4);
            if (sVar != null) {
                graphics.setColor(yi.W[0]);
                graphics.drawRect((i4 % this.t) * this.u, (i4 / this.t) * this.u, this.u, this.u);
                sVar.a(graphics, ((i4 % this.t) * this.u) + (this.u / 2), ((i4 / this.t) * this.u) + (this.u / 2));
            }
        }
        super.a(graphics);
    }

    static aae a(xy xyVar) {
        return xyVar.v;
    }

    static void a(xy xyVar, String str) {
        xyVar.w = null;
    }

    static void a(xy xyVar, aae aaeVar) {
        xyVar.v = null;
    }
}
