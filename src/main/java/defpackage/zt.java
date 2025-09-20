package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:zt.class */
public final class zt extends aae {
    private static zt c;
    private Vector d;
    private short e;
    private short f;
    private aae g;
    private String p;
    private static int r;
    private static int s;
    private static int t;
    private static int u;
    private static int v;
    private static int w = 0;
    private static int x = 0;
    private int h = 0;
    private int i = -1;
    private short o = -1;
    private String q = "";
    int a = 0;
    int b = 1;

    public static zt e() {
        if (c != null) {
            return c;
        }
        zt ztVar = new zt();
        c = ztVar;
        return ztVar;
    }

    @Override // defpackage.aae
    public final void a() {
        if (this.g == null) {
            this.g = acv.q;
        }
        super.a();
    }

    public zt() {
        this.l = new s("Đóng", new o(this));
        this.j = new s("Menu", new r(this));
        this.e = (short) 150;
        this.f = (short) 170;
        x = ((this.f - 30) / 2) / 14;
    }

    public final void a(String str, String str2) {
        this.p = str;
        this.h = 2;
        this.d = new Vector();
        String[] strArrA = d.j[0].a(str2, this.e - 15);
        for (String str3 : strArrA) {
            this.d.addElement(str3);
        }
        f();
    }

    private void f() {
        int size = ((this.d.size() * 14) - (this.f - 25)) + 20;
        v = size;
        if (size < 0) {
            v = 0;
        }
        r = 0;
        s = 0;
        w = x;
    }

    public final void a(zy zyVar) {
        this.p = zyVar.b.toUpperCase();
        this.h = 0;
        this.o = zyVar.a;
        this.d = new Vector();
        this.q = zyVar.e;
        this.d.addElement(new StringBuffer("Bang chủ: ").append(zyVar.c).toString());
        this.d.addElement(new StringBuffer("Cấp độ: ").append((int) zyVar.g).toString());
        this.d.addElement(new StringBuffer("Xu: ").append(acv.a(zyVar.i)).toString());
        this.d.addElement(new StringBuffer("Thành viên: ").append((int) zyVar.h).toString());
        this.d.addElement(new StringBuffer("Điểm cống hiến: ").append(zyVar.l).toString());
        this.d.addElement(new StringBuffer("Điểm kinh ngiệm: ").append(zyVar.j).toString());
        this.d.addElement(new StringBuffer("Thành lập: ").append(zyVar.d).toString());
        this.i = zyVar.m;
        if (zyVar.k) {
            for (String str : d.j[0].a(zyVar.f, this.e - 15)) {
                this.d.addElement(str);
            }
        }
        f();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        boolean z = false;
        if (acv.e[2]) {
            int i = w - 1;
            w = i;
            if (i < x) {
                w = x;
            }
            z = true;
        } else if (acv.e[8]) {
            z = true;
            if (s < v) {
                w++;
            }
            if (w > (this.d.size() - x) + 1) {
                w = (this.d.size() - x) + 1;
            }
        }
        if (z) {
            int i2 = (w * 14) - ((this.f - 25) / 2);
            r = i2;
            if (i2 < 0) {
                r = 0;
            }
            if (r > v) {
                r = v;
            }
        }
        if (s != r) {
            u = (r - s) << 2;
            t += u;
            s += t >> 4;
            t &= 15;
        }
        super.c();
        if (this.g != null) {
            this.g.d();
        }
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        if (this.g != null) {
            this.g.a(graphics);
        }
        acv.a(graphics);
        graphics.translate(acv.o - (this.e / 2), acv.p - (this.f / 2));
        yi.d(graphics, 0, 0, this.e, this.f);
        graphics.setClip(0, 0, this.e, this.f);
        d.c.a(graphics, this.p, this.e >> 1, 4, 2);
        graphics.setClip(0, 27, this.e, this.f - 30);
        graphics.translate(0, -s);
        if (this.h == 2) {
            int i = 34;
            if (this.o != -1) {
                ko.a(graphics, (short) (this.o + 1000), this.e / 2, 34);
                i = 34 + 6;
            }
            if (this.h == 0 && !this.q.equals("")) {
                int iA = d.h.a(this.q);
                if (iA > this.e) {
                    if (this.b == 1) {
                        this.a--;
                    } else {
                        this.a++;
                    }
                    if (Math.abs(this.a) > ((iA / 2) - (this.e / 2)) + 10) {
                        this.b = -this.b;
                    }
                }
                graphics.setClip(3, 0, this.e - 6, this.f);
                d.b.a(graphics, this.q, (this.e >> 1) + this.a, i, 2);
                i += 14;
            }
            for (int i2 = 0; i2 < this.d.size(); i2++) {
                d.h.a(graphics, (String) this.d.elementAt(i2), 5, i, 0);
                i += 14;
            }
        } else {
            int i3 = 34;
            if (this.i > -1) {
                graphics.drawRegion(yi.O, 0, this.i * 12, 12, 12, 0, 5, 34, 20);
                i3 = 34 + 15;
            }
            for (int i4 = 0; i4 < this.d.size(); i4++) {
                d.h.a(graphics, (String) this.d.elementAt(i4), 5, i3, 0);
                i3 += 14;
            }
        }
        super.a(graphics);
    }

    static aae a(zt ztVar) {
        return ztVar.g;
    }

    static void a(zt ztVar, aae aaeVar) {
        ztVar.g = null;
    }

    static Vector b(zt ztVar) {
        return ztVar.d;
    }

    static void c(zt ztVar) {
        c = null;
    }

    static int d(zt ztVar) {
        return ztVar.h;
    }

    static void a(zt ztVar, String str) {
        ztVar.q = str;
    }

    static short e(zt ztVar) {
        return ztVar.o;
    }
}
