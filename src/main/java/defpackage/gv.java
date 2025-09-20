package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:gv.class */
public final class gv extends aae {
    private static gv p;
    public aae a;
    int[] c;
    int[] d;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    s g;
    s h;
    s i;
    private s B;
    s o;
    private boolean C;
    private s D;
    public String b = "";
    private int z = 76;
    public mm e = new mm();
    public Vector f = new Vector();
    private String[] A = {""};
    private String E = null;

    public static gv e() {
        if (p != null) {
            return p;
        }
        gv gvVar = new gv();
        p = gvVar;
        return gvVar;
    }

    public gv() {
        i();
        this.B = new s("Đóng", new ae(this));
        this.i = new s("Thu hoạch", new ag(this));
        this.h = new s("Tăng tốc", new ah(this));
        this.g = new s(acv.K ? "" : "Xem", new ai(this));
        this.o = new s("Menu", new ak(this));
        this.D = new s("", new al(this));
        this.l = this.B;
        this.k = this.g;
        this.j = this.o;
        this.v = 300;
        this.w = 180;
        if (!acv.K) {
            this.v = 180;
        }
        this.x = (acv.m / 2) - (this.v / 2);
        this.y = (acv.n / 2) - (this.w / 2);
        this.t = 140;
        if (acv.K && this.v == 300) {
            this.r = this.x + (this.v / 2);
            this.s = this.y + 25;
            this.t = (this.v / 2) - 6;
            this.u = this.w - 36;
        }
    }

    protected final void f() {
        if (this.q < 0 || this.q > this.f.size() - 1) {
            return;
        }
        go.a().n(this.q, 1);
        this.f.elementAt(this.q);
    }

    public final void a(String str) {
        int i = acv.K ? this.t - 16 : 120;
        String[] strArrA = yg.a(str, "|");
        int length = 0;
        int i2 = 0;
        for (String str2 : strArrA) {
            length += d.j[0].a(str2, i).length;
        }
        String[] strArr = new String[length];
        for (String str3 : strArrA) {
            for (String str4 : d.j[0].a(str3, i)) {
                strArr[i2] = str4;
                i2++;
            }
        }
        this.A = strArr;
        if (!acv.K) {
            if (this.A.length == 1) {
                this.u = 35;
                this.s = (acv.n / 2) - (d.j[0].b() / 2);
            } else {
                this.u = (this.A.length * (aae.ao - 3)) + 5;
                this.s = (acv.n / 2) - ((this.A.length * (aae.ao - 3)) / 2);
            }
            if (this.s < 5) {
                this.s = 5;
            }
            if (this.u > 150) {
                this.u = 150;
            }
            this.r = (acv.m / 2) - 75;
        }
        this.C = true;
        if (acv.K) {
            return;
        }
        this.k = this.D;
        this.j = this.D;
    }

    protected final void g() {
        go.a().n(this.q, 2);
    }

    protected final void h() {
        go.a().n(this.q, 3);
    }

    public final void i() {
        this.c = new int[8];
        this.d = new int[8];
        int i = (acv.m / 2) - 75;
        int i2 = (acv.n / 2) - 75;
        this.c[0] = 10;
        this.d[0] = 72;
        this.c[1] = 43;
        this.d[1] = 62;
        this.c[2] = 20;
        this.d[2] = 28;
        this.c[3] = 52;
        this.d[3] = 17;
        this.c[4] = 70;
        this.d[4] = 56;
        this.c[5] = 82;
        this.d[5] = 7;
        this.c[6] = 106;
        this.d[6] = 22;
        this.c[7] = 112;
        this.d[7] = 64;
        int i3 = i2 + 12;
        if (!acv.K) {
            this.z = 0;
        }
        for (int i4 = 0; i4 < this.c.length; i4++) {
            int[] iArr = this.c;
            int i5 = i4;
            iArr[i5] = iArr[i5] + (i - this.z);
            int[] iArr2 = this.d;
            int i6 = i4;
            iArr2[i6] = iArr2[i6] + i3;
        }
        this.e.a();
        this.f = new Vector();
        this.q = 0;
        this.A = new String[]{""};
    }

    private void b(Graphics graphics) {
        graphics.setColor(25695);
        graphics.fillRect(this.r - 5, this.s + 10, this.t, this.u - 10);
        graphics.setColor(16774720);
        graphics.drawRect(this.r - 5, this.s + 10, this.t, this.u - 10);
        if (this.C || this.E == null || !acv.K) {
            return;
        }
        String[] strArrA = yg.a(this.E, "|");
        for (int i = 0; i < strArrA.length; i++) {
            d.j[0].a(graphics, strArrA[i], this.r, this.s + (i * 14) + 14, 0);
        }
    }

    private void c(Graphics graphics) {
        acv.a(graphics);
        if (this.v >= 300) {
            b(graphics);
            if (!this.C) {
                return;
            }
        } else if (!this.C) {
            return;
        } else {
            b(graphics);
        }
        this.e.a(this.A.length, aae.ao, this.r, this.s, this.t - 2, this.u - 10, true, 0);
        this.e.a(graphics, this.r - 3, this.s + 10, this.t - 2, this.u - 15);
        for (int i = 0; i < this.A.length; i++) {
            d.j[0].a(graphics, this.A[i], this.r, this.s + (i * (aae.ao - 3)) + 14, 0);
        }
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        if (this.a != null) {
            this.a.a(graphics);
        }
        yi.a(graphics, this.x, this.y, this.v, this.w, 0, this.b, false, 0);
        ko.b(graphics, (short) 8214, this.x + (acv.K ? this.z : this.v / 2), (acv.n / 2) + 12, 3);
        this.E = null;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            xl xlVar = (xl) this.f.elementAt(i3);
            if (xlVar != null) {
                if (this.q == i3) {
                    graphics.setColor(25695);
                    graphics.fillRect(xlVar.a, xlVar.b, 16, 30);
                    graphics.setColor(16774720);
                    graphics.drawRect(xlVar.a, xlVar.b, 16, 30);
                    i = xlVar.a;
                    i2 = xlVar.b;
                    String str = xlVar.d == 1 ? "héo" : "";
                    if (xlVar.d == 0) {
                        str = "xanh";
                    }
                    if (xlVar.d == 2) {
                        str = "chín";
                    }
                    this.E = new StringBuffer(String.valueOf(xlVar.e)).append("|Trạng thái: ").append(str).toString();
                }
                ko.b(graphics, (short) (xlVar.c + 8200), xlVar.a, xlVar.b, 0);
            }
        }
        c(graphics);
        if (this.E != null && !acv.K && !this.C) {
            int i4 = i;
            int i5 = i2;
            String[] strArrA = yg.a(this.E, "|");
            int iA = d.j[0].a(strArrA[0]);
            int iA2 = d.j[0].a(strArrA[1]);
            int i6 = iA < iA2 ? iA2 : iA;
            graphics.setColor(1593912);
            graphics.fillRect(((i4 + 16) - (i6 / 2)) - 3, i5 - 16, i6 + 5, 30);
            graphics.setColor(16772608);
            graphics.drawRect(((i4 + 16) - (i6 / 2)) - 3, i5 - 16, i6 + 5, 30);
            d.j[0].a(graphics, strArrA[0], i4 + 16, i5 - 15, 2);
            d.j[0].a(graphics, strArrA[1], i4 + 16, i5, 2);
        }
        super.a(graphics);
    }

    @Override // defpackage.aae
    public final void d() {
        if (this.a != null) {
            this.a.d();
        }
        if (acv.w == null) {
            this.e.b();
            this.e.c();
        }
        super.d();
    }

    private void j() {
        if (acv.c[2]) {
            acv.c[2] = false;
            this.e.a -= 50;
            if (this.e.a < 0) {
                this.e.a = 0;
                return;
            }
            return;
        }
        if (acv.c[8]) {
            acv.c[8] = false;
            this.e.a += 50;
            if (this.e.a > this.e.c) {
                this.e.a = this.e.c;
            }
        }
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        if (!this.C || acv.K) {
            if (acv.c[4]) {
                acv.c[4] = false;
                this.q--;
                if (this.q < 0) {
                    this.q = this.f.size() - 1;
                }
                if (acv.K) {
                    this.C = false;
                    this.e.a();
                }
            }
            if (acv.c[6]) {
                acv.c[6] = false;
                this.q++;
                if (this.q > this.f.size() - 1) {
                    this.q = 0;
                }
                if (acv.K) {
                    this.C = false;
                    this.e.a();
                }
            }
            if (acv.K) {
                j();
            }
        } else {
            j();
        }
        if ((acv.K || !this.C) && acv.g) {
            int i = 0;
            while (true) {
                if (i >= this.c.length) {
                    break;
                }
                if (acv.j < this.c[i] || acv.j > this.c[i] + 15 || acv.k < this.d[i] || acv.k > this.d[i] + 30) {
                    i++;
                } else {
                    acv.g = false;
                    this.C = false;
                    this.e.a();
                    this.q = i;
                    if (!this.C && this.k != null) {
                        this.k.b.a();
                    }
                }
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
        this.a = aaeVar;
        super.a(aaeVar);
    }

    static boolean a(gv gvVar) {
        return gvVar.C;
    }

    static void a(gv gvVar, boolean z) {
        gvVar.C = false;
    }

    static int b(gv gvVar) {
        return gvVar.q;
    }
}
