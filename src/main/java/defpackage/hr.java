package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:hr.class */
public final class hr extends aae {
    private static hr J;
    private static int K;
    private static int L;
    private static int M;
    private static int N;
    private int Q;
    private int R;
    private int S;
    private int T;
    public int c;
    private int V;
    private int W;
    public int d;
    private int X;
    public aae e;
    public boolean h;
    public byte i;
    private s Y;
    private s Z;
    s o;
    s p;
    s q;
    private int aa;
    static ql r;
    private int[] ab;
    private int[] ac;
    private int[] ad;
    boolean v;
    boolean w;
    private int ae;
    public byte y;
    public byte z;
    private int af;
    public static boolean B;
    public static boolean C;
    public static boolean D;
    public static short I;
    s yy;
    s xx;
    s mm;
    public static Vector a = new Vector();
    static gz s = null;
    static gz t = null;
    static gz u = null;
    public static Vector A = new Vector();
    public static boolean E = true;
    public static short F = -1;
    public static short G = -1;
    public static short H = -1;
    private static byte ag = 0;
    private static byte ah = 1;
    private mm O = new mm();
    public mm b = new mm();
    private mm P = new mm();
    private int U = 28;
    public String[] f = {""};
    public String g = "Cộng thuộc tính";
    String x = "Thong bao";

    public static hr e() {
        if (J != null) {
            return J;
        }
        hr hrVar = new hr();
        J = hrVar;
        return hrVar;
    }

    public final void f() {
        this.O.a();
        this.P.a();
        this.b.a();
        a = new Vector();
        this.c = 0;
        this.d = 0;
        this.w = false;
        a(this.i, false);
        this.y = (byte) 0;
        this.V = 0;
        this.X = 0;
        if (acv.K) {
            this.y = (byte) -1;
            this.V = -1;
            this.X = -1;
        }
        this.X = 0;
        if (acv.K) {
            this.X = -1;
        }
    }

    public final void a(byte b, boolean z) {
        int i = (M + (K / 2)) - 44;
        int i2 = (N + (L / 2)) - 35;
        if (acv.K) {
            i = (M + (K / 4)) - 44;
        }
        if (b == 0) {
            this.ab = new int[2];
            this.ad = new int[2];
            this.ac = new int[2];
            this.ab[0] = i;
            this.ab[1] = i + 44 + 22;
            this.ac[0] = i2;
            this.ac[1] = i2;
            this.ad[0] = this.ab[0];
            this.ad[1] = this.ab[1];
        } else if (b == 1) {
            this.p.a = "Đập";
            this.ab = new int[4];
            this.ad = new int[4];
            this.ac = new int[4];
            this.ab[1] = i - 22;
            this.ab[2] = (i + 44) - 11;
            this.ab[3] = i + 44 + 22 + 22;
            this.ab[0] = (i + 44) - 11;
            this.ac[1] = i2 + 11;
            this.ac[2] = i2 + 11;
            this.ac[3] = i2 + 11;
            this.ac[0] = i2 - 18;
            this.ad[0] = this.ab[0];
            this.ad[1] = this.ab[1];
            this.ad[2] = this.ab[2];
            this.ad[3] = this.ab[3];
            this.ae = (i + 44) - 1;
        } else if (b == 4) {
            this.ab = new int[3];
            this.ad = new int[3];
            this.ac = new int[3];
            this.ab[1] = i + 44 + 20;
            this.ab[0] = (i + 44) - 11;
            this.ab[2] = (i + 44) - 42;
            this.ac[1] = i2 + 22;
            this.ac[0] = i2 - 11;
            this.ac[2] = i2 + 22;
            this.ad[0] = this.ab[0];
            this.ad[1] = this.ab[1];
            this.ad[2] = this.ab[1];
            this.ae = (i + 44) - 1;
        } else {
            this.ab = new int[2];
            this.ad = new int[2];
            this.ac = new int[2];
            this.ab[1] = (i + 44) - 11;
            this.ab[0] = (i + 44) - 11;
            this.ac[1] = i2 + 11;
            this.ac[0] = i2 - 18;
            this.ad[0] = this.ab[0];
            this.ad[1] = this.ab[1];
            this.ae = (i + 44) - 1;
        }
        new StringBuffer("TYPE SCREENDAPDO ").append((int) b).toString();
        this.aa = 0;
        if (z) {
            this.y = (byte) 0;
            if (acv.K) {
                this.y = (byte) -1;
            }
            if (b == 1) {
                this.j = this.p;
            }
            if (b == 0) {
                this.j = this.xx;
            }
            if (b == 2) {
                this.j = this.mm;
            }
            if (b == 3) {
                this.j = this.mm;
            }
            if (b == 4) {
                this.j = this.yy;
            }
            this.h = false;
            this.b.a();
            this.v = false;
        } else {
            this.v = false;
            if (b == 1) {
                this.j = this.p;
            }
            if (b == 0) {
                this.j = this.xx;
            }
            if (b == 2) {
                this.j = this.mm;
            }
            if (b == 3) {
                this.j = this.mm;
            }
            if (b == 4) {
                this.j = this.yy;
            }
        }
        abbb.zz = b;
        this.i = b;
        j();
        a(true, false);
    }

    public hr() {
        K = acv.m - 10;
        L = (acv.n - aae.ao) - 10;
        if (K > 176) {
            K = 176;
        }
        if (L > 220) {
            L = 220;
        }
        if (acv.m >= 320 && acv.K) {
            K = 300;
        }
        M = (acv.m / 2) - (K / 2);
        int i = ((acv.n - aae.ao) / 2) - (L / 2);
        N = i;
        if (i < 5) {
            N = 5;
        }
        if (M < 5) {
            M = 5;
        }
        this.S = K;
        if (acv.K && K == 300) {
            this.Q = M + (K / 2);
            this.R = N + 55;
            this.S = (K / 2) - 8;
            this.T = L - 54;
        }
        this.W = L - 54;
        this.Y = new s("Đóng", new pb(this));
        boolean z = acv.K;
        this.o = new s("", new pa(this));
        this.p = new s("Đập", new ou(this));
        this.xx = new s("Đập", new xxx(this));
        this.yy = new s("Đập", new ggg(this));
        this.mm = new s("Đập", new zzz(this));
        this.q = new s("Tiếp tục", new fq(this));
        this.Z = new s("", new fr(this));
        this.l = this.Y;
        this.k = this.o;
        this.V = 0;
        if (acv.K) {
            this.V = -1;
            this.y = (byte) -1;
            this.X = -1;
        }
        this.X = 0;
        if (acv.K) {
            this.X = -1;
        }
    }

    protected final void g() {
        int i = (M + (K / 2)) - 44;
        if (acv.K) {
            i = (M + (K / 4)) - 44;
        }
        int[] iArr = this.ad;
        int i2 = (i + 44) - 11;
        this.ad[1] = i2;
        iArr[0] = i2;
        this.aa = 10;
        this.v = true;
    }

    protected final void h() throws IOException {
        if (this.y == 1) {
            if (hw.bv.size() == 0 || this.c < 0 || this.c > A.size() - 1) {
                return;
            }
            ql qlVar = (ql) A.elementAt(this.c);
            if (!qlVar.F) {
                qlVar.F = true;
                go.a().a(qlVar.i, acv.s.t.cH);
            }
            this.f = d.j[0].a(qlVar.a(false), this.S - 10);
        } else if (this.y == 0) {
            if (a.size() <= 0) {
                return;
            }
            xv xvVarA = yi.a(((gz) a.elementAt(this.d)).a);
            this.f = d.j[0].a(new StringBuffer(String.valueOf(ql.a(xvVarA.j, "0"))).append(ql.a(xvVarA.k, "0")).toString(), this.S - 10);
        }
        if (!acv.K) {
            if (this.f.length == 1) {
                this.T = 35;
                this.R = (acv.n / 2) - (d.j[0].b() / 2);
            } else {
                this.T = (this.f.length * aae.ao) + 8;
                this.R = (acv.n / 2) - ((this.f.length * (aae.ao - 3)) / 2);
            }
            if (this.R < N) {
                this.R = N;
            }
            if (this.T > 150) {
                this.T = 150;
            }
            this.Q = M;
        }
        this.h = true;
        if (!acv.K) {
            this.k = this.Z;
        }
        this.j = this.Z;
    }

    private void b(Graphics graphics) {
        graphics.setColor(25695);
        int i = acv.K ? -27 : 10;
        graphics.fillRect(this.Q + 2, this.R + i, this.S, this.T - 8);
        graphics.setColor(16774720);
        graphics.drawRect(this.Q + 2, this.R + i, this.S, this.T - 8);
    }

    private void c(Graphics graphics) {
        acv.a(graphics);
        if (K >= 300) {
            b(graphics);
            if (!this.h) {
                return;
            }
        } else if (!this.h) {
            return;
        } else {
            b(graphics);
        }
        int i = acv.K ? 24 : 0;
        this.b.a(this.f.length, aae.ao - 2, this.Q, this.R - i, this.S - 2, this.T - 10, true, 0);
        this.b.a(graphics, this.Q, (this.R + (acv.K ? 2 : 10)) - i, this.S - 2, this.T - 15);
        for (int i2 = 0; i2 < this.f.length; i2++) {
            if (!this.f[i2].equals("")) {
                byte bCharAt = (byte) (this.f[i2].charAt(0) - '0');
                int i3 = 1;
                if (!nu.a(this.f[i2].charAt(0))) {
                    bCharAt = 0;
                    i3 = 0;
                }
                d.j[bCharAt >= 5 ? (byte) 0 : bCharAt].a(graphics, this.f[i2].substring(i3), this.Q + 8, ((this.R + (i2 * (aae.ao - 3))) + (acv.K ? 6 : 14)) - (i + (acv.K ? 2 : 0)), 0);
            }
        }
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        if (this.e != null) {
            this.e.a(graphics);
        }
        yi.a(graphics, M, N, K, L, 25, this.g, true, this.W - 28);
        acv.a(graphics);
        this.O.a(hw.bv.size(), this.U, M, N + 28 + this.W, K - 2, 27, false, 0);
        this.O.a(graphics, M + 2, N + 23 + this.W, K - 4, 31);
        for (int i = 0; i < A.size(); i++) {
            if (this.c == i && this.y == 1) {
                graphics.setColor(6513507);
                graphics.fillRect(M + (this.U * i), N + 23 + this.W, this.U, 28);
            }
            ql qlVar = (ql) A.elementAt(i);
            qlVar.a(graphics, M + (this.U * i) + (this.U / 2), N + 36 + this.W);
            graphics.setColor(14527502);
            graphics.fillRect(M + (this.U * i), N + 22 + this.W, 1, 29);
            if (r != null && r.i == qlVar.i) {
                graphics.setColor(3268607);
                graphics.drawRect(M + (this.U * i) + 1, N + 23 + this.W, this.U - 2, 28);
                graphics.drawRect(M + (this.U * i) + 2, N + 24 + this.W, this.U - 4, 26);
            }
        }
        graphics.setColor(14527502);
        graphics.fillRect(M + (this.U * A.size()), N + 22 + this.W, 1, 29);
        acv.a(graphics);
        int i2 = !acv.K ? K - 2 : (K - 2) - this.S;
        this.P.a(a.size(), this.U + 2, M, N + this.W, i2, 27, false, 0);
        this.P.a(graphics, M + 2, ((N + 23) + this.W) - 28, i2 - 2, 31);
        for (int i3 = 0; i3 < a.size(); i3++) {
            if (this.d == i3 && this.y == 0) {
                graphics.setColor(6513507);
                graphics.fillRect(M + (this.U * i3), ((N + 24) + this.W) - 28, this.U, 26);
            }
            gz gzVar = (gz) a.elementAt(i3);
            if (gzVar.d) {
                graphics.setColor(3276851);
                graphics.fillRect(M + (this.U * i3), ((N + 24) + this.W) - 28, this.U, 26);
                if (this.d == i3 && this.y == 0) {
                    graphics.setColor(6513507);
                    graphics.fillRect(M + (this.U * i3), ((N + 24) + this.W) - 28, this.U, 26);
                }
            }
            if (s != null && s.a == gzVar.a && s.d == gzVar.d) {
                graphics.setColor(3268607);
                graphics.drawRect(M + (this.U * i3) + 1, ((N + 24) + this.W) - 28, this.U - 2, 25);
                graphics.drawRect(M + (this.U * i3) + 2, ((N + 24) + this.W) - 27, this.U - 4, 23);
            }
            if (t != null && t.a == gzVar.a && t.d == gzVar.d) {
                graphics.setColor(238149631);
                graphics.drawRect(M + (this.U * i3) + 1, ((N + 24) + this.W) - 28, this.U - 2, 25);
                graphics.drawRect(M + (this.U * i3) + 2, ((N + 24) + this.W) - 27, this.U - 4, 23);
            }
            if (u != null && u.a == gzVar.a && u.d == gzVar.d) {
                graphics.setColor(238149631);
                graphics.drawRect(M + (this.U * i3) + 1, ((N + 24) + this.W) - 28, this.U - 2, 25);
                graphics.drawRect(M + (this.U * i3) + 2, ((N + 24) + this.W) - 27, this.U - 4, 23);
            }
            yi.a(graphics, yi.a(gzVar.a).l, M + (this.U * i3) + (this.U / 2), (((N + 24) + this.W) - 28) + 13);
            d.i[3].a(graphics, new StringBuffer(String.valueOf(gzVar.c)).toString(), ((M + (this.U * i3)) + this.U) - 1, ((N + 22) + this.W) - d.i[3].b(), 1);
            graphics.setColor(14527502);
            graphics.fillRect(M + (this.U * i3), ((N + 22) + this.W) - 28, 1, 29);
        }
        graphics.fillRect(M + (this.U * a.size()), ((N + 22) + this.W) - 28, 1, 28);
        acv.a(graphics);
        d(graphics);
        c(graphics);
        super.a(graphics);
    }

    private void d(Graphics graphics) {
        for (int i = 0; i < this.ab.length; i++) {
            graphics.setColor(16777215);
            graphics.fillRect(this.ab[i], this.ac[i], 22, 22);
            if (this.aa % 2 == 0) {
                graphics.setColor(6513507);
                graphics.fillRect(this.ab[i] + 1, this.ac[i] + 1, 20, 20);
            }
        }
        if (this.i != 1) {
            if (s != null) {
                yi.a(graphics, yi.a(s.a).l, this.ab[1] + 10, this.ac[1] + 10);
            }
            if (r != null) {
                r.a(graphics, this.ab[0] + 10, this.ac[0] + 10);
            }
            if (this.i == 4 && t != null) {
                yi.a(graphics, yi.a(t.a).l, this.ab[2] + 10, this.ac[2] + 10);
            }
        } else if (this.i == 1) {
            if (s != null) {
                yi.a(graphics, yi.a(s.a).l, this.ab[2] + 10, this.ac[2] + 10);
            }
            if (t != null) {
                yi.a(graphics, yi.a(t.a).l, this.ab[1] + 10, this.ac[1] + 10);
            }
            if (u != null) {
                yi.a(graphics, yi.a(u.a).l, this.ab[3] + 10, this.ac[3] + 10);
            }
            if (r != null) {
                r.a(graphics, this.ab[0] + 10, this.ac[0] + 10);
            }
        }
        if (this.i == 0 || !this.w || this.x.equals("")) {
            return;
        }
        int i2 = (N + this.W) - 24;
        graphics.setColor(16777215);
        graphics.fillRect(this.ae - 60, i2 - 3, 120, 20);
        graphics.setColor(3222312);
        graphics.fillRect(this.ae - 59, i2 - 2, 118, 18);
        d.j[0].a(graphics, this.x, this.ae, i2, 2);
    }

    @Override // defpackage.aae
    public final void d() {
        if (this.e != null) {
            this.e.d();
        }
        this.aa--;
        if (this.aa < 0) {
            this.aa = 0;
        }
        if (this.aa <= 0) {
            if (this.ab[0] != this.ad[0]) {
                if (((this.ad[0] - this.ab[0]) >> 1) == 0) {
                    this.ab[0] = this.ad[0];
                } else {
                    int[] iArr = this.ab;
                    iArr[0] = iArr[0] + ((this.ad[0] - this.ab[0]) >> 1);
                }
            }
            if (this.ab[1] != this.ad[1]) {
                if (((this.ad[1] - this.ab[1]) >> 1) == 0) {
                    this.ab[1] = this.ad[1];
                } else {
                    int[] iArr2 = this.ab;
                    iArr2[1] = iArr2[1] + ((this.ad[1] - this.ab[1]) >> 1);
                }
            }
        }
        if (this.z > 0) {
            this.z = (byte) (this.z - 1);
        }
        if (this.z <= 0) {
            this.z = (byte) 0;
        }
        boolean z = false;
        boolean z2 = false;
        if (acv.w == null) {
            if (acv.K) {
                if (this.b.f) {
                    this.O.f = false;
                    this.P.f = false;
                } else if (this.O.f) {
                    this.b.f = false;
                    this.P.f = false;
                } else if (this.P.f) {
                    this.O.f = false;
                    this.b.f = false;
                }
                if (this.O.f && !acv.u.a && this.z == 0) {
                    this.y = (byte) 1;
                    aca acaVarB = this.O.b();
                    if (acaVarB.a || acaVarB.c) {
                        this.c = acaVarB.b;
                        this.V = acaVarB.b;
                        z = true;
                        if (this.l != null && this.h && acv.j()) {
                            this.l.b.a();
                        }
                    }
                }
                this.O.c();
                if (this.P.f && !acv.u.a && this.z == 0) {
                    this.y = (byte) 0;
                    aca acaVarB2 = this.P.b();
                    if (acaVarB2.a || acaVarB2.c) {
                        this.d = acaVarB2.b;
                        this.X = acaVarB2.b;
                        z2 = true;
                        if (this.l != null && this.h && acv.j()) {
                            this.l.b.a();
                        }
                    }
                }
                this.P.c();
                if (this.b.f && !acv.u.a) {
                    this.b.b();
                }
                this.b.c();
                if (!acv.f) {
                    if (this.O.f && z) {
                        if (this.c > -1 && this.c <= A.size() - 1) {
                            if (this.V != -1) {
                                this.c = this.V;
                            }
                            this.o.b.a();
                        }
                    } else if (this.P.f && z2 && this.d > -1 && this.d <= a.size() - 1) {
                        if (this.X != -1) {
                            this.d = this.X;
                        }
                        this.o.b.a();
                    }
                    this.b.f = false;
                    this.O.f = false;
                    this.P.f = false;
                }
            } else if (this.h) {
                this.b.b();
                this.b.c();
            } else {
                aca acaVarB3 = this.O.b();
                if (acaVarB3.a || acaVarB3.c) {
                    this.c = acaVarB3.b;
                    this.O.a(this.c * (this.U + 2));
                }
                this.O.c();
                aca acaVarB4 = this.P.b();
                if (acaVarB4.a || acaVarB4.c) {
                    this.d = acaVarB4.b;
                    this.P.a(this.d * (this.U + 2));
                }
                this.P.c();
            }
        }
        super.d();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        if (!this.h) {
            if (acv.c[2]) {
                acv.c[2] = false;
                this.y = (byte) (this.y - 1);
                if (this.y < 0) {
                    this.y = (byte) 0;
                }
            } else if (acv.c[8]) {
                acv.c[8] = false;
                this.y = (byte) (this.y + 1);
                if (this.y > 1) {
                    this.y = (byte) 1;
                }
            }
            if (acv.c[4]) {
                acv.c[4] = false;
                if (this.y == 1) {
                    this.c--;
                    if (this.c < 0) {
                        this.c = A.size() - 1;
                    }
                    this.O.a(this.c * this.U);
                } else if (this.y == 0) {
                    this.d--;
                    if (this.d < 0) {
                        this.d = a.size() - 1;
                    }
                    this.P.a(this.d * this.U);
                } else {
                    this.af--;
                    if (this.af < 0) {
                        this.af = this.ab.length - 1;
                    }
                }
            } else if (acv.c[6]) {
                acv.c[6] = false;
                if (this.y == 1) {
                    this.c++;
                    if (this.c > A.size() - 1) {
                        this.c = 0;
                    }
                    this.O.a(this.c * this.U);
                } else if (this.y == 0) {
                    this.d++;
                    if (this.d > a.size() - 1) {
                        this.d = 0;
                    }
                    this.P.a(this.d * this.U);
                } else {
                    this.af--;
                    if (this.af < 0) {
                        this.af = this.ab.length - 1;
                    }
                }
            }
        } else if (acv.c[2]) {
            acv.c[2] = false;
            this.b.a -= 50;
            if (this.b.a < 0) {
                this.b.a = 0;
            }
        } else if (acv.c[8]) {
            acv.c[8] = false;
            this.b.a += 50;
            if (this.b.a > this.b.c) {
                this.b.a = this.b.c;
            }
        }
        super.c();
    }

    public static boolean b(int i) {
        return i >= 0 && i <= 4;
    }

    public static boolean c(int i) {
        return (i >= 5 && i <= 7) || i == 155 || i == 156;
    }

    public static boolean d(int i) {
        return (i >= 8 && i <= 11) || i == 66 || i == 245 || i == 157 || i == 158;
    }

    public static boolean e(int i) {
        return i == xv.e;
    }

    public static boolean f(int i) {
        return i == xv.f;
    }

    private void a(boolean z, boolean z2) {
        a.removeAllElements();
        if (z) {
            A.removeAllElements();
        }
        Vector vector = sc.g;
        int size = vector.size();
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        for (int i = 0; i < size; i++) {
            gz gzVar = (gz) vector.elementAt(i);
            xv xvVarA = yi.a(gzVar.a);
            if (this.i == 0) {
                if (xvVarA.h == xv.b) {
                    if (s != null && s.a == gzVar.a && !s.d) {
                        s = gzVar;
                        z3 = true;
                    }
                    a.addElement(gzVar);
                }
            } else if (this.i == 2) {
                if (xvVarA.h == xv.c) {
                    if (s != null && s.a == gzVar.a && !s.d) {
                        s = gzVar;
                    }
                    a.addElement(gzVar);
                }
            } else if (this.i == 3) {
                if (xvVarA.h == xv.d) {
                    if (s != null && s.a == gzVar.a && !s.d) {
                        s = gzVar;
                    }
                    a.addElement(gzVar);
                }
            } else if (this.i == 4) {
                if (xvVarA.h == xv.e || xvVarA.h == xv.f) {
                    if (s != null && s.a == gzVar.a && !s.d && xvVarA.h == xv.e) {
                        s = gzVar;
                        z3 = true;
                    }
                    if (t != null && t.a == gzVar.a && !t.d && xvVarA.h == xv.f) {
                        t = gzVar;
                        z4 = true;
                    }
                    a.addElement(gzVar);
                }
            } else if (xvVarA.h == 0) {
                if (s != null && s.a == gzVar.a && !s.d) {
                    s = gzVar;
                    z3 = true;
                } else if (s == null && z2 && F == gzVar.a && !B) {
                    s = gzVar;
                    z3 = true;
                }
                if (t != null && t.a == gzVar.a && !t.d) {
                    t = gzVar;
                    z4 = true;
                } else if (t == null && z2 && H == gzVar.a && !D) {
                    t = gzVar;
                    z4 = true;
                }
                if (u != null && u.a == gzVar.a && !u.d) {
                    u = gzVar;
                    z5 = true;
                } else if (u == null && z2 && G == gzVar.a && !C) {
                    u = gzVar;
                    z5 = true;
                }
                a.addElement(gzVar);
            }
        }
        Vector vector2 = sc.h;
        int size2 = vector2.size();
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        for (int i2 = 0; i2 < size2; i2++) {
            gz gzVar2 = (gz) vector2.elementAt(i2);
            xv xvVarA2 = yi.a(gzVar2.a);
            if (this.i == 0) {
                if (xvVarA2.h == xv.b) {
                    if (s != null && s.a == gzVar2.a && s.d) {
                        s = gzVar2;
                        z6 = true;
                    }
                    a.addElement(gzVar2);
                    gzVar2.d = true;
                }
            } else if (this.i == 2) {
                if (xvVarA2.h == xv.c) {
                    if (s != null && s.a == gzVar2.a && s.d) {
                        s = gzVar2;
                    }
                    a.addElement(gzVar2);
                    gzVar2.d = true;
                }
            } else if (this.i == 3) {
                if (xvVarA2.h == xv.d) {
                    if (s != null && s.a == gzVar2.a && s.d) {
                        s = gzVar2;
                    }
                    a.addElement(gzVar2);
                    gzVar2.d = true;
                }
            } else if (this.i == 4) {
                if (xvVarA2.h == xv.e || xvVarA2.h == xv.f) {
                    if (s != null && s.a == gzVar2.a && s.d && xvVarA2.h == xv.e) {
                        s = gzVar2;
                        z6 = true;
                    }
                    if (t != null && t.a == gzVar2.a && t.d && xvVarA2.h == xv.f) {
                        t = gzVar2;
                        z7 = true;
                    }
                    a.addElement(gzVar2);
                    gzVar2.d = true;
                }
            } else if (xvVarA2.h == 0) {
                if (s != null && s.a == gzVar2.a && s.d) {
                    s = gzVar2;
                    z6 = true;
                } else if (s == null && z2 && F == gzVar2.a && B) {
                    s = gzVar2;
                    z6 = true;
                }
                if (t != null && t.a == gzVar2.a && t.d) {
                    t = gzVar2;
                    z7 = true;
                } else if (t == null && z2 && H == gzVar2.a && D) {
                    t = gzVar2;
                    z7 = true;
                }
                if (u != null && u.a == gzVar2.a && u.d) {
                    u = gzVar2;
                    z8 = true;
                } else if (u == null && z2 && G == gzVar2.a && C) {
                    u = gzVar2;
                    z8 = true;
                }
                a.addElement(gzVar2);
                gzVar2.d = true;
            }
        }
        if (this.i == 0) {
            if (!z3 && !z6) {
                s = null;
            }
            if (!z4 && !z7) {
                t = null;
            }
            if (!z5 && !z8) {
                u = null;
            }
        }
        if (this.i == 0 || this.i == 4) {
            A = ql.c(ah);
        } else if (this.i == 2) {
            A = ql.a(ah, 1);
        } else if (this.i == 3) {
            A = ql.d(0);
        } else {
            A = ql.h();
        }
        for (int i3 = 0; i3 < A.size(); i3++) {
            ql qlVar = (ql) A.elementAt(i3);
            if (I == qlVar.i) {
                r = qlVar;
                return;
            }
        }
    }

    public final void g(int i) {
        ql qlVar;
        if (this.c >= A.size() || (qlVar = (ql) A.elementAt(this.c)) == null || qlVar.i != i) {
            return;
        }
        this.f = d.j[0].a(qlVar.a(false), this.S - 10);
    }

    public final void i() {
        a(false, true);
        this.w = true;
    }

    public final void j() {
        s = null;
        t = null;
        u = null;
        r = null;
        a(true, false);
    }

    @Override // defpackage.aae
    public final void a() {
        super.a();
    }

    @Override // defpackage.aae
    public final void a(aae aaeVar) {
        this.e = aaeVar;
        super.a(aaeVar);
    }
}
