package defpackage;

import java.io.IOException;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:sh.class */
public final class sh extends aae {
    private static sh e;
    private Image f;
    private Image g;
    private Image h;
    private aab i;
    private int o;
    private int p;
    private int q;
    private int r;
    public int a;
    private int s;
    private int t;
    private kt u;
    private boolean v;
    private boolean w;
    public aae b;
    private s y;
    private s z;
    private s A;
    private s B;
    private s C;
    private s D;
    private boolean[] G;
    private Vector H;
    public boolean c;
    private static int[] J = new int[3];
    private static int[] K = new int[3];
    public static byte[] d = null;
    private boolean x = false;
    private Vector E = new Vector();
    private long F = 0;
    private Random I = new Random(System.currentTimeMillis());
    private byte L = -1;

    public static sh e() {
        if (e != null) {
            return e;
        }
        sh shVar = new sh();
        e = shVar;
        return shVar;
    }

    @Override // defpackage.aae
    public final void a() {
        acv.e[5] = false;
        super.a();
        f();
        this.j = this.B;
    }

    public sh() {
        acf.b("/qs/qs");
        this.g = acf.a("8Chars");
        this.h = acf.a("q");
        this.i = aab.a("st", 11, 11);
        this.f = acf.a("wood21");
        acf.a();
        if (acv.m < 200) {
            this.o = 80;
        } else {
            this.o = 90;
        }
        this.u = new kt(acv.m, acv.p + 1);
        this.q = 30;
        this.s = 360 / this.q;
        this.y = new s("Bắt đầu", new m(this));
        this.z = new s("Xin chờ", new k(this));
        this.A = new s("Đóng", new ab(this));
        this.B = new s("", new aa(this));
        this.D = new s("Chọn lại", new y(this));
        this.C = new s("Tiếp tục", new w(this));
        this.k = this.y;
        this.l = this.A;
        this.a = 90;
        this.G = new boolean[3];
        this.H = new Vector();
    }

    protected final void f() {
        this.w = false;
        this.v = false;
        this.k = this.y;
        this.l = this.A;
        this.F = 0L;
        for (int i = 0; i < 3; i++) {
            this.G[i] = false;
        }
        this.H.removeAllElements();
        this.E.removeAllElements();
        this.L = (byte) -1;
    }

    @Override // defpackage.aae
    public final void d() {
        if (this.b != null) {
            this.b.d();
        }
        if (this.r > 0) {
            this.p -= this.r;
            if (this.p < 0) {
                this.p += 7200;
            }
            if (this.r >= 10) {
                this.r--;
            } else if ((this.p / 20) % 30 == 0) {
                this.r = 0;
            }
        } else if (this.v) {
            J = new int[d.length];
            K = new int[d.length];
            this.v = false;
            this.w = true;
            this.x = false;
            this.F = System.currentTimeMillis() / 100;
            int i = 0;
            while (i < d.length) {
                int iC = yg.c(i == 0 ? 150 : i == 1 ? 180 : 210);
                int iB = (this.o * yg.b(iC)) >> 10;
                int i2 = (-(this.o * yg.a(iC))) >> 10;
                J[i] = this.u.a + iB;
                K[i] = this.u.b + i2;
                i++;
            }
        }
        if (this.L == 2 && this.H.size() == 0) {
            String string = "Bạn nhận được: ";
            if (d != null) {
                for (int i3 = 0; i3 < d.length; i3++) {
                    if ((System.currentTimeMillis() / 100) - this.F > (i3 + 1) * 5) {
                        string = new StringBuffer(String.valueOf(string)).append("\n").append(((aag) km.b.elementAt(d[i3])).d).toString();
                    }
                }
            }
            acv.a(string);
            this.L = (byte) 3;
        }
        if (this.w) {
            if (this.k == this.z) {
                int i4 = 0;
                for (int i5 = 0; i5 < this.G.length; i5++) {
                    if (this.G[i5]) {
                        i4++;
                    }
                }
                if (i4 == 3) {
                    this.k = this.A;
                    this.j = this.C;
                    this.l = this.D;
                }
            }
            for (int i6 = 0; i6 < this.H.size(); i6++) {
                ec ecVar = (ec) this.H.elementAt(i6);
                ecVar.a += ecVar.c;
                if (ecVar.c > 1 || ecVar.c < -1) {
                    int i7 = ecVar.c;
                    int i8 = ecVar.c;
                    int i9 = ecVar.c;
                    ecVar.c = i7 - (i8 / (i9 < 0 ? -i9 : i9));
                }
                ecVar.b += ecVar.e;
                ecVar.e++;
                ecVar.f++;
                if (ecVar.f > 20) {
                    this.H.removeElement(ecVar);
                }
            }
            if (d != null) {
                for (int i10 = 0; i10 < d.length; i10++) {
                    if (!this.G[i10] && (System.currentTimeMillis() / 100) - this.F > (i10 + 1) * 5) {
                        this.G[i10] = true;
                        a(J[i10], K[i10]);
                    }
                }
            }
        }
    }

    private void a(int i, int i2) {
        for (int i3 = 0; i3 < 10; i3++) {
            int i4 = 1;
            if (i3 % 2 == 0) {
                i4 = -1;
            }
            ec ecVar = new ec(i, i2);
            ecVar.f = 0;
            ecVar.c = i4 * (this.I.nextInt(80) / 10);
            ecVar.e = (-this.I.nextInt(70)) / 10;
            this.H.addElement(ecVar);
        }
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() throws IOException {
        if (!this.w) {
            if (acv.i() == 1) {
                if (acv.f) {
                    this.x = true;
                    acv.e[5] = true;
                }
                if (acv.H) {
                    acv.d[5] = true;
                }
            }
            if (acv.e[5] && !this.v && this.x) {
                if (this.a < 270) {
                    this.a += 3;
                }
            } else if (this.a > 90 && this.c) {
                this.a -= 3;
            }
            if (acv.d[5]) {
                if (this.a > 90 && !this.v && this.x) {
                    this.t = this.a;
                    go.a().v(km.c);
                    this.k = this.z;
                }
                acv.d[5] = false;
            }
        }
        super.c();
    }

    public final void g() {
        this.k = this.z;
        this.r = 100 + (this.t - 90);
        this.v = true;
        this.l = this.B;
        this.c = true;
        acv.g();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        aag aagVar;
        if (this.b != null) {
            this.b.a(graphics);
        }
        acv.a(graphics);
        int i = this.p / 20;
        for (int i2 = 0; i2 < this.s; i2++) {
            int i3 = i + (i2 * this.q);
            int i4 = i3;
            if (i3 > 360) {
                i4 -= 360;
            }
            if (i4 >= 82 && i4 <= 278) {
                int iC = yg.c(i4);
                graphics.drawImage(this.f, this.u.a + ((this.o * yg.b(iC)) >> 10), this.u.b + ((-(this.o * yg.a(iC))) >> 10), 3);
            }
        }
        if (this.w && d != null) {
            for (int i5 = 0; i5 < d.length; i5++) {
                if ((System.currentTimeMillis() / 100) - this.F > (i5 + 1) * 5) {
                    ((aag) km.b.elementAt(d[i5])).a(graphics, J[i5], K[i5]);
                }
            }
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.s; i7++) {
            int i8 = i + (i7 * this.q);
            int i9 = i8;
            if (i8 > 360) {
                i9 -= 360;
            }
            if (i9 >= 82 && i9 <= 278) {
                int iC2 = yg.c(i9);
                int iB = (this.o * yg.b(iC2)) >> 10;
                int i10 = (-(this.o * yg.a(iC2))) >> 10;
                long jCurrentTimeMillis = (System.currentTimeMillis() / 100) - this.F;
                if (!this.w || i9 < 150 || i9 > 210 || (jCurrentTimeMillis <= (i6 + 1) * 5 && jCurrentTimeMillis > ((i6 + 1) * 5) - 5)) {
                    graphics.drawImage(this.h, this.u.a + iB, this.u.b + i10, 3);
                } else {
                    i6++;
                }
            }
        }
        graphics.setColor(9013127);
        graphics.fillRect(this.u.a - 18, this.u.b - 18, 18, 36);
        graphics.drawRegion(this.g, 0, 0, this.g.getWidth(), this.g.getHeight(), 0, this.u.a, this.u.b, 40);
        graphics.drawRegion(this.g, 0, 0, this.g.getWidth(), this.g.getHeight(), 1, this.u.a, this.u.b, 24);
        if (km.c >= 0 && km.c < km.b.size() && (aagVar = (aag) km.b.elementAt(km.c)) != null) {
            aagVar.a(graphics, (this.u.a - this.g.getWidth()) + 28, this.u.b);
        }
        int iC3 = yg.c(this.a);
        int iB2 = (((this.o / 3) + 2) * yg.b(iC3)) >> 10;
        int i11 = (-(((this.o / 3) + 2) * yg.a(iC3))) >> 10;
        int i12 = this.a + 90;
        int i13 = i12;
        if (i12 > 360) {
            i13 -= 360;
        }
        int iC4 = yg.c(i13);
        int iB3 = (6 * yg.b(iC4)) >> 10;
        int i14 = (-(6 * yg.a(iC4))) >> 10;
        int i15 = this.a - 90;
        int i16 = i15;
        if (i15 < 0) {
            i16 += 360;
        }
        int iC5 = yg.c(i16);
        int iB4 = (6 * yg.b(iC5)) >> 10;
        int i17 = (-(6 * yg.a(iC5))) >> 10;
        graphics.setColor(13935404);
        graphics.fillTriangle(this.u.a + iB2, this.u.b + i11, this.u.a + iB3, this.u.b + i14, this.u.a + iB4, this.u.b + i17);
        graphics.fillRoundRect(this.u.a - 6, this.u.b - 6, 12, 12, 12, 12);
        if (this.w || this.r > 0) {
            for (int i18 = 0; i18 < this.H.size(); i18++) {
                ec ecVar = (ec) this.H.elementAt(i18);
                int i19 = ecVar.f / 5;
                if (i19 < 4) {
                    this.i.a(i19, ecVar.a, ecVar.b, 0, 3, graphics);
                }
                this.L = (byte) (this.L + 1);
                if (this.L >= 2) {
                    this.L = (byte) 2;
                }
            }
        }
        super.a(graphics);
    }

    static void a(sh shVar, boolean z) {
        shVar.x = true;
    }

    static s a(sh shVar) {
        return shVar.y;
    }

    static s b(sh shVar) {
        return shVar.B;
    }

    static s c(sh shVar) {
        return shVar.A;
    }
}
