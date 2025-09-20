package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:km.class */
public final class km extends aae {
    private static km e;
    public aae a;
    private static int g;
    private static int h;
    private static int i;
    private static int o;
    public static int c;
    private static int q;
    public static Vector b = new Vector();
    private static int p = 8;
    public static short d = 32;
    private mm f = new mm();
    private int r = 20;

    public static km e() {
        if (e != null) {
            return e;
        }
        km kmVar = new km();
        e = kmVar;
        return kmVar;
    }

    public final void f() {
        this.f.a();
        b = new Vector();
        d = (short) 32;
        c = 0;
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        if (this.a != null) {
            this.a.a(graphics);
        }
        acv.a(graphics);
        yi.c(graphics, g, h, i, o);
        this.f.a(d / p, this.r, g + 5, h + 5, i, o - 5, true, 8);
        this.f.a(graphics, g + 5, h + 5, i, o - 3);
        int i2 = c / p;
        int i3 = c - (i2 * p);
        graphics.setColor(10595790);
        graphics.fillRect(g + (i3 * this.r) + 5, h + (i2 * this.r) + 5, this.r, this.r);
        byte b2 = 0;
        byte b3 = 0;
        for (int i4 = 0; i4 < b.size(); i4++) {
            aag aagVar = (aag) b.elementAt(i4);
            if (aagVar.b != 1) {
                break;
            }
            aagVar.a(graphics, g + (b2 * this.r) + (this.r / 2) + 5, h + (b3 * this.r) + (this.r / 2) + 5);
            byte b4 = (byte) (b2 + 1);
            b2 = b4;
            if (b4 >= p) {
                b2 = 0;
                b3 = (byte) (b3 + 1);
            }
        }
        for (int i5 = 0; i5 < q; i5++) {
            for (int i6 = 0; i6 < p; i6++) {
                graphics.setColor(8684162);
                graphics.drawRect(g + (i6 * this.r) + 5, h + (i5 * this.r) + 5, this.r, this.r);
            }
        }
        super.a(graphics);
    }

    @Override // defpackage.aae
    public final void a() {
        super.a();
        this.k = new s("Chọn", new kh(this));
        this.j = new s("Quay số", new kf(this));
        this.l = new s("Đóng", new kg(this));
        this.f.a();
    }

    protected static void g() {
        if (c >= b.size() || c < 0) {
            return;
        }
        aag aagVar = (aag) b.elementAt(c);
        if (aagVar.b == 1) {
            acv.a(aagVar.e == null ? new String[]{aagVar.d} : aagVar.e);
        }
    }

    public km() {
        g = ((acv.m / 2) - 80) - 10;
        h = (acv.p - 40) - 10;
        i = 170;
        o = 90;
    }

    @Override // defpackage.aae
    public final void d() {
        if (this.a != null) {
            this.a.d();
        }
        if (acv.w == null) {
            aca acaVarB = this.f.b();
            if (acaVarB.a || acaVarB.c) {
                c = acaVarB.b;
            }
            q = d / p;
            this.f.c();
        }
        super.d();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        if (acv.c[2]) {
            acv.c[2] = false;
            if (c >= 0 && c < p) {
                c = 0;
            } else if (c - p >= 0) {
                c -= p;
            }
            this.f.a((c / p) * this.r);
        } else if (acv.c[8]) {
            acv.c[8] = false;
            if (c + p <= d - 1) {
                c += p;
            }
            this.f.a((c / p) * this.r);
        } else if (acv.c[4]) {
            acv.c[4] = false;
            int i2 = c - 1;
            c = i2;
            if (i2 < 0) {
                c = d - 1;
            }
            this.f.a((c / p) * this.r);
        } else if (acv.c[6]) {
            acv.c[6] = false;
            int i3 = c + 1;
            c = i3;
            if (i3 > d) {
                c = 0;
            }
            this.f.a((c / p) * this.r);
        }
        super.c();
    }
}
