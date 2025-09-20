package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:act.class */
public final class act extends aae {
    public static act a;
    private Vector c;
    private int d;
    private aae e;
    private int f = 60;
    private int g = 20;
    private int h = 10;
    private int i;
    private int o;
    private int p;
    private int q;
    private static int r;
    private static int s;
    private static int t;
    private static int u;
    private static int v;
    private static int x;
    private static int y;
    private yx z;
    private yx A;
    private bz B;
    private static int w = 0;
    public static byte b = 0;

    public static act e() {
        if (a != null) {
            return a;
        }
        act actVar = new act();
        a = actVar;
        return actVar;
    }

    @Override // defpackage.aae
    public final void a() {
        this.e = acv.q;
        h();
        b = (byte) 0;
        System.currentTimeMillis();
        super.a();
        b();
    }

    public act() {
        this.d = 1;
        this.j = new s("Menu", new bj(this));
        this.B = new bz();
        b();
        this.B.a = true;
        this.c = new Vector();
        this.A = new yx("Tin đến", null, null, false);
        this.d = 0;
        this.A.e = new Vector();
        this.c.addElement(this.A);
        h();
        f();
    }

    @Override // defpackage.aae
    public final void b() {
        this.i = acv.m - 48;
        this.o = acv.n - 64;
        this.q = 24;
        this.p = 24;
        this.B.f = this.p + 4;
        this.B.g = (this.q + this.o) - 25;
        this.B.i = 20;
        this.B.h = this.i - 8;
        f();
    }

    public final void f() {
        if (this.c == null || this.z == null) {
            return;
        }
        this.h = 20;
        this.f = ((this.i - (this.h * this.c.size())) + this.h) - 1;
        if (this.f < d.b.a(this.z.d) + 15) {
            this.f = d.b.a(this.z.d) + 15;
            this.h = (this.i - this.f) / (this.c.size() - 1);
        }
        if (this.c.size() == 1) {
            this.f = this.i - 1;
        }
    }

    public final void a(String str) {
        for (int i = 0; i < this.c.size(); i++) {
            yx yxVar = (yx) this.c.elementAt(i);
            if (yxVar.d.equals(str)) {
                yxVar.g = false;
                this.z = yxVar;
                this.d = i;
            }
        }
    }

    public final void a(String str, String str2) {
        yx yxVar;
        yx yxVar2;
        if (str2 == null || str2.equals(this.A.d)) {
            yxVar = this.A;
        } else {
            int i = 0;
            while (true) {
                if (i >= this.c.size()) {
                    yxVar2 = null;
                    break;
                }
                yx yxVar3 = (yx) this.c.elementAt(i);
                if (yxVar3.d.equals(str2)) {
                    yxVar2 = yxVar3;
                    break;
                }
                i++;
            }
            yxVar = yxVar2;
            if (this != acv.q) {
                b = (byte) 1;
            }
        }
        if (yxVar == null) {
            yx yxVar4 = new yx(str2, new s("Chat", new bm(this)), this.B.e, true);
            yxVar = yxVar4;
            yxVar4.e = new Vector();
            this.c.addElement(yxVar);
            f();
        }
        if (!str.equals("")) {
            for (String str3 : d.h.a(str, this.i - 20)) {
                yxVar.e.addElement(str3);
                if (yxVar.e.size() > 50) {
                    yxVar.e.removeElementAt(0);
                }
            }
        }
        if (yxVar == this.z) {
            if (w + 1 == this.z.e.size() - x) {
                int size = this.z.e.size() - x;
                w = size;
                r = (size * 14) - (y / 2);
            }
            int size2 = ((this.z.e.size() * 14) - y) + 50;
            v = size2;
            if (size2 < 0) {
                v = 0;
            }
        }
    }

    protected final void g() throws IOException {
        if (this.B.e().equals("")) {
            return;
        }
        System.currentTimeMillis();
        if (this.z.d.equals("Bang hội")) {
            go.a().e(this.B.e());
        } else {
            a(new StringBuffer(String.valueOf(acv.s.t.an)).append(": ").append(this.B.e()).toString(), this.z.d);
            go.a().b(this.z.d, this.B.e());
        }
        this.B.a("");
    }

    private void h() {
        this.z = (yx) this.c.elementAt(this.d);
        this.z.g = false;
        y = this.o - this.g;
        if (this.z.f) {
            y -= 21;
        }
        int size = ((this.z.e.size() * 14) - y) + 50;
        v = size;
        if (size < 0) {
            v = 0;
        }
        r = 0;
        s = 0;
        int i = ((y - 10) / 2) / 14;
        x = i;
        w = i;
        this.k = this.z.a;
        this.l = this.z.b;
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        graphics.translate(-graphics.getTranslateX(), -graphics.getTranslateY());
        this.e.a(graphics);
        acv.a(graphics);
        super.a(graphics);
        int i = this.p;
        int i2 = this.q;
        int i3 = this.i;
        int i4 = this.o;
        graphics.setColor(277044);
        graphics.fillRect(i, i2 + this.g, i3, i4 - this.g);
        for (int i5 = 0; i5 < 3; i5++) {
            graphics.setColor(yi.W[i5]);
            graphics.drawRect(i + i5, i2 + i5 + this.g, (i3 - (i5 << 1)) - 1, ((i4 - (i5 << 1)) - this.g) - 1);
        }
        for (int size = this.c.size() - 1; size > this.d; size--) {
            yx yxVar = (yx) this.c.elementAt(size);
            for (int i6 = 0; i6 < 3; i6++) {
                graphics.setColor(yi.W[i6]);
                graphics.drawRect(i + i6 + (size * this.h), i2 + i6, this.f - (i6 << 1), this.g - (i6 << 1));
            }
            yxVar.c++;
            if (yxVar.c > 10) {
                yxVar.c = 0;
            }
            if (!yxVar.g || yxVar.c < 5) {
                graphics.setClip(((i + (this.h * size)) + this.f) - this.h, i2, this.h - 2, this.g);
                graphics.drawImage(yi.C[2], (((i + (this.h * size)) + 3) + this.f) - 70, i2 + 3, 0);
                graphics.setClip(i, i2, i3, i4);
            } else {
                graphics.setColor(573098);
                graphics.fillRect(i + 3 + (this.h * size), i2 + 3, this.f - 5, this.g - 3);
            }
        }
        int i7 = 0;
        while (i7 <= this.d) {
            for (int i8 = 0; i8 < 3; i8++) {
                graphics.setColor(yi.W[i8]);
                graphics.drawRect(i + i8 + (i7 * this.h), i2 + i8, this.f - (i8 << 1), this.g - (i8 << 1));
            }
            yx yxVar2 = (yx) this.c.elementAt(i7);
            yxVar2.c++;
            if (yxVar2.c > 10) {
                yxVar2.c = 0;
            }
            if (yxVar2.g && yxVar2.c >= 5) {
                graphics.setColor(573098);
                graphics.fillRect(i + 3 + (this.h * i7), i2 + 3, this.f - 5, (this.g - 3) + (i7 == this.d ? 4 : 0));
            } else if (i7 == this.d) {
                graphics.setClip(i + (this.h * i7) + 3, i2, this.f - 5, this.g + 3);
                for (int i9 = 0; i9 < (this.f / 70) + 1; i9++) {
                    graphics.drawImage(yi.C[2], i + 3 + (this.h * i7) + (i9 * 70), i2 + 3, 0);
                }
            } else {
                graphics.setClip(i + (this.h * i7), i2, this.h, this.g);
                graphics.drawImage(yi.C[2], i + (this.h * i7) + 3, i2 + 3, 0);
            }
            graphics.setClip(i - 4, i2 - 4, i3 + 8, i4 + 9);
            i7++;
        }
        graphics.drawImage(yi.C[0], (i - 2) + (this.h * this.d), i2 - 2, 0);
        graphics.drawRegion(yi.C[0], 0, 0, 18, 19, 2, i + 3 + this.f + (this.h * this.d), i2 - 2, 24);
        int i10 = 0;
        while (i10 < 2) {
            for (int i11 = 0; i11 < 2; i11++) {
                graphics.setColor(yi.W[i10 == 0 ? i11 + 1 : 2 - i11]);
                graphics.fillRect(i + (this.d * this.h) + i11 + 1 + ((this.f - 3) * i10), ((i2 + this.g) - 8) + 6 + (i10 == 0 ? i11 : 1 - i11), 1, 3);
            }
            i10++;
        }
        graphics.setClip(0, 0, acv.m, acv.n);
        graphics.drawRegion(yi.C[0], 0, 0, 18, 19, 6, i - 2, i2 + i4 + 2, 36);
        graphics.drawRegion(yi.C[0], 0, 0, 18, 19, 3, i + i3 + 2, i2 + i4 + 2, 40);
        d.b.a(graphics, this.z.d, this.p + (this.f / 2) + (this.d * this.h), (this.q + (this.g / 2)) - 5, 2);
        if (this.z.f && !acv.u.a) {
            this.B.a(graphics);
        }
        graphics.setClip(this.p, this.q + this.g + 5, this.i - 3, y - 9);
        graphics.translate(0, -s);
        if (this.z.e.size() > 0) {
            int i12 = s / 14;
            int i13 = i12 + (y / 14) + 1;
            int size2 = i13;
            if (i13 >= this.z.e.size()) {
                size2 = this.z.e.size();
            }
            for (int i14 = i12; i14 < size2; i14++) {
                d.h.a(graphics, (String) this.z.e.elementAt(i14), this.p + 8, this.q + (i14 * 14) + this.g + 3, 0);
            }
        }
    }

    @Override // defpackage.aae
    public final boolean a(int i) {
        if (this.z.f && this.B.a && !acv.u.a) {
            this.B.a(i);
        }
        return super.a(i);
    }

    @Override // defpackage.aae
    public final void d() {
        this.e.d();
        if (s != r) {
            u = (r - s) << 2;
            t += u;
            s += t >> 4;
            t &= 15;
        }
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        if (this.z.f && !acv.u.a) {
            this.B.d();
        }
        boolean z = false;
        if (acv.b(4)) {
            this.d--;
            if (this.d < 0) {
                this.d = this.c.size() - 1;
            }
            h();
        } else if (acv.b(6)) {
            this.d++;
            if (this.d >= this.c.size()) {
                this.d = 0;
            }
            h();
        }
        if (acv.e[2]) {
            int i = w - 1;
            w = i;
            if (i < x) {
                w = x;
            }
            z = true;
        } else if (acv.e[8]) {
            if (s < v) {
                w++;
            }
            if (w > this.z.e.size() - x) {
                w = this.z.e.size() - x;
            }
            z = true;
        }
        if (z) {
            int i2 = (w * 14) - (y / 2);
            r = i2;
            if (i2 < 0) {
                r = 0;
            }
            if (r > v) {
                r = v;
            }
        }
        super.c();
    }

    static int a(act actVar) {
        return actVar.d;
    }

    static Vector b(act actVar) {
        return actVar.c;
    }

    static void a(act actVar, int i) {
        actVar.d = i;
    }

    static void c(act actVar) {
        actVar.h();
    }

    static aae d(act actVar) {
        return actVar.e;
    }
}
