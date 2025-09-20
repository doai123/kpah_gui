package defpackage;

import java.io.IOException;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:bs.class */
public final class bs extends aae {
    private static bs b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int[] h;
    private int g = 10000;
    String[] a = null;
    private short o = 20;
    private short i = 20;
    private short p = (short) (acv.m - (this.i << 1));
    private short q = (short) ((acv.n - (this.o << 1)) - aae.an);

    public static bs e() {
        if (b != null) {
            return b;
        }
        bs bsVar = new bs();
        b = bsVar;
        return bsVar;
    }

    public bs() throws IOException {
        this.l = new s("Đóng", new su(this));
        go.a().q(0);
        acv.h();
    }

    public final void a(String str) {
        this.a = d.j[0].a(str, acv.m - 30);
        int i = 0;
        this.h = new int[this.a.length];
        for (int i2 = 0; i2 < this.a.length; i2++) {
            if (this.a[i2].startsWith("x0")) {
                this.a[i2] = this.a[i2].substring(3);
                i = 0;
            } else if (this.a[i2].startsWith("x1")) {
                this.a[i2] = this.a[i2].substring(3);
                i = 1;
            }
            this.h[i2] = i;
        }
        this.g = (this.a.length * 13) - (this.q - 35);
        acv.g();
    }

    @Override // defpackage.aae
    public final boolean a(int i) {
        return super.a(i);
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        acv.s.a(graphics);
        graphics.translate(this.i, this.o);
        yi.d(graphics, 0, 0, this.p, this.q);
        d.b.a(graphics, "Hướng dẫn", this.p / 2, 6, 2);
        graphics.translate(0, 30);
        graphics.setClip(0, -2, this.p - 4, this.q - 32);
        graphics.translate(0, -this.d);
        if (this.a != null) {
            int i = this.d / 13;
            int i2 = i + ((this.q - 35) / 13) + 2;
            int length = i2;
            if (i2 > this.a.length) {
                length = this.a.length;
            }
            for (int i3 = i; i3 < length; i3++) {
                (this.h[i3] == 0 ? d.h : d.j[0]).a(graphics, this.a[i3], 7, i3 * 13, 0);
            }
        }
        super.a(graphics);
    }

    @Override // defpackage.aae
    public final void a() {
        super.a();
    }

    @Override // defpackage.aae
    public final void d() {
        boolean z = false;
        if (this.d != this.c) {
            this.f = (this.c - this.d) << 2;
            this.e += this.f;
            this.d += this.e >> 4;
            this.e &= 15;
        }
        if (acv.e[8]) {
            this.c += 13;
            z = true;
        }
        if (acv.e[2]) {
            this.c -= 13;
            z = true;
        }
        if (z) {
            if (this.c > this.g) {
                this.c = this.g;
            }
            if (this.c < 0) {
                this.c = 0;
            }
        }
        super.d();
    }

    static void a(bs bsVar) {
        b = null;
    }
}
