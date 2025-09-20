package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:hx.class */
public final class hx extends aae {
    private static hx h;
    public static int b;
    private static int i;
    private static int o;
    private static int p;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int z;
    private int A;
    public aae d;
    public boolean f;
    private s D;
    private s E;
    s g;
    public static int a = 80;
    private static Vector q = new Vector();
    private mm r = new mm();
    private mm s = new mm();
    public mm c = new mm();
    private int y = 80;
    public String[] e = {""};
    private String[] B = {"Tab 1", "Tab 2", "Tab 3", "Tab 4"};
    private String C = "Cổ vật";

    public static hx e() {
        if (h != null) {
            return h;
        }
        hx hxVar = new hx();
        h = hxVar;
        return hxVar;
    }

    public final void a(abs absVar) {
        q = new Vector();
        int i2 = o + 6;
        int i3 = p + 55;
        try {
            int i4 = absVar.b().readByte();
            this.B = new String[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                this.B[i5] = absVar.b().readUTF();
                int i6 = absVar.b().readByte();
                Vector vector = new Vector();
                for (int i7 = 0; i7 < i6; i7++) {
                    ys ysVar = new ys(this);
                    ysVar.c = absVar.b().readUTF();
                    ysVar.f = new StringBuffer(String.valueOf(ysVar.c)).append("|").append(absVar.b().readUTF()).toString();
                    String[] strArrA = yg.a(absVar.b().readUTF(), "|");
                    ysVar.e = new String[strArrA.length + 1];
                    ysVar.e[0] = ysVar.c;
                    for (int i8 = 0; i8 < strArrA.length; i8++) {
                        ysVar.e[i8 + 1] = strArrA[i8];
                    }
                    ysVar.d = absVar.b().readByte();
                    ysVar.a = i2;
                    ysVar.b = i3 + (i7 * (a + 3));
                    vector.addElement(ysVar);
                }
                q.addElement(vector);
            }
        } catch (Exception unused) {
        }
    }

    public hx() {
        this.t = -1;
        b = acv.m - 10;
        i = (acv.n - aae.ao) - 10;
        if (b > 176) {
            b = 176;
        }
        if (i > 220) {
            i = 220;
        }
        if (acv.m >= 320 && acv.K) {
            b = 300;
        }
        o = (acv.m / 2) - (b / 2);
        int i2 = ((acv.n - aae.ao) / 2) - (i / 2);
        p = i2;
        if (i2 < 5) {
            p = 5;
        }
        if (o < 5) {
            o = 5;
        }
        this.w = b;
        if (acv.K && b == 300) {
            this.u = o + (b / 2);
            this.v = p + 55;
            this.w = (b / 2) - 8;
            this.x = i - 54;
        }
        new StringBuffer("H cell = ").append(i).append(" Hcanvas = ").append(acv.n).toString();
        this.D = new s("Đóng", new ds(this));
        this.g = new s(acv.K ? "" : "Xem", new dt(this));
        this.E = new s("", new dr(this));
        this.l = this.D;
        this.k = this.g;
        if (!acv.K) {
            this.t = 0;
        }
        a((abs) null);
    }

    protected final void f() {
        if (q.size() == 0 || this.A <= -1) {
            return;
        }
        Vector vector = (Vector) q.elementAt(this.A);
        if (this.t < 0 || this.t > vector.size() - 1) {
            return;
        }
        this.e = yg.a(((ys) vector.elementAt(this.t)).f, "|");
        if (!acv.K) {
            if (this.e.length == 1) {
                this.x = 35;
                this.v = (acv.n / 2) - (d.j[0].b() / 2);
            } else {
                this.x = (this.e.length * (aae.ao - 3)) + 5;
                this.v = (acv.n / 2) - ((this.e.length * (aae.ao - 3)) / 2);
            }
            if (this.v < p) {
                this.v = p;
            }
            if (this.x > 150) {
                this.x = 150;
            }
            this.u = o;
        }
        this.f = true;
        if (acv.K) {
            return;
        }
        this.k = this.E;
    }

    private void b(Graphics graphics) {
        graphics.setColor(25695);
        graphics.fillRect(this.u, this.v + (acv.K ? 0 : 10), this.w, this.x - 10);
        graphics.setColor(16774720);
        graphics.drawRect(this.u, this.v + (acv.K ? 0 : 10), this.w, this.x - 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x031e  */
    @Override // defpackage.aae, defpackage.bg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(javax.microedition.lcdui.Graphics r11) {
        /*
            Method dump skipped, instructions count: 872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx.a(javax.microedition.lcdui.Graphics):void");
    }

    @Override // defpackage.aae
    public final void d() {
        if (this.d != null) {
            this.d.d();
        }
        if (acv.w == null) {
            if (acv.K) {
                aca acaVarB = this.r.b();
                if (acaVarB.a || acaVarB.c) {
                    if (this.f) {
                        this.l.b.a();
                    }
                    this.t = acaVarB.b;
                    if (!this.r.d && !this.f && this.k != null) {
                        this.k.b.a();
                    }
                }
                this.r.c();
                aca acaVarB2 = this.s.b();
                if (acaVarB2.a || acaVarB2.c) {
                    this.z = acaVarB2.b;
                    this.s.a(this.z * (this.y + 2));
                    if (this.l != null && this.f) {
                        this.l.b.a();
                    }
                }
                this.s.c();
                this.c.b();
                this.c.c();
            } else if (this.f) {
                this.c.b();
                this.c.c();
            } else {
                aca acaVarB3 = this.r.b();
                if (acaVarB3.a || acaVarB3.c) {
                    this.t = acaVarB3.b;
                }
                this.r.c();
                aca acaVarB4 = this.s.b();
                if (acaVarB4.a || acaVarB4.c) {
                    this.z = acaVarB4.b;
                    this.s.a(this.z * (this.y + 2));
                }
                this.s.c();
            }
        }
        super.d();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        if (!this.f) {
            if (this.z > -1 && this.z < q.size()) {
                Vector vector = (Vector) q.elementAt(this.z);
                if (acv.c[2]) {
                    acv.c[2] = false;
                    this.t--;
                    if (this.t < 0) {
                        this.t = vector.size() - 1;
                    }
                    this.r.a(this.t * (a + 2));
                } else if (acv.c[8]) {
                    acv.c[8] = false;
                    this.t++;
                    if (this.t > vector.size() - 1) {
                        this.t = 0;
                    }
                    this.r.a(this.t * (a + 2));
                }
            }
            if (acv.c[4]) {
                acv.c[4] = false;
                this.z--;
                if (this.z < 0) {
                    this.z = this.B.length - 1;
                }
                this.s.a(this.z * (this.y + 2));
            } else if (acv.c[6]) {
                acv.c[6] = false;
                this.z++;
                if (this.z > this.B.length - 1) {
                    this.z = 0;
                }
                this.s.a(this.z * (this.y + 2));
            }
        } else if (acv.c[2]) {
            acv.c[2] = false;
            this.c.a -= 50;
            if (this.c.a < 0) {
                this.c.a = 0;
            }
        } else if (acv.c[8]) {
            acv.c[8] = false;
            this.c.a += 50;
            if (this.c.a > this.c.c) {
                this.c.a = this.c.c;
            }
        }
        super.c();
    }

    @Override // defpackage.aae
    public final void a() {
        super.a();
    }

    @Override // defpackage.aae
    public final void a(aae aaeVar) {
        this.d = aaeVar;
        super.a(aaeVar);
    }
}
