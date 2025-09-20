package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:po.class */
public final class po extends aae {
    private static int I;
    private static int J;
    private static int K;
    private static int L;
    private int P;
    private int Q;
    private int R;
    private int S;
    public int b;
    private int U;
    private int V;
    private int W;
    private int X;
    public aae c;
    public boolean e;
    public byte f;
    private byte aa;
    public boolean g;
    private boolean ab;
    public boolean h;
    public boolean i;
    public boolean o;
    private int ac;
    public int p;
    public int q;
    private s ad;
    s s;
    s t;
    private s ae;
    s u;
    private boolean[] af;
    public boolean[] v;
    private Vector ag;
    private short ah;
    private byte ai;
    private byte aj;
    private Vector ak;
    private Vector al;
    static ql w;
    public ql x;
    public ql y;
    public ql z;
    public ql A;
    private int[] ar;
    private int[] as;
    private int[] at;
    private int[] au;
    boolean C;
    private boolean av;
    private int aw;
    private String ax;
    private Vector ay;
    private int az;
    private int aA;
    private int aB;
    public byte D;
    public byte E;
    public byte F;
    private static Vector M = new Vector();
    private static gz am = null;
    private static gz ap = null;
    private static gz aq = null;
    static gz B = null;
    public static Vector G = new Vector();
    public static boolean H = true;
    private static short aC = -1;
    private static short aD = -1;
    private static short aE = -1;
    private static byte aF = 0;
    private static byte aG = 1;
    private mm N = new mm();
    public mm a = new mm();
    private mm O = new mm();
    private int T = 28;
    public String[] d = {""};
    private String Y = "Cộng thuộc tính";
    private Vector Z = new Vector();
    public int r = 22;

    public final void e() {
        this.N.a();
        this.ag.removeAllElements();
        this.O.a();
        this.a.a();
        this.ak.removeAllElements();
        this.al.removeAllElements();
        this.Z.removeAllElements();
        M.removeAllElements();
        this.b = 0;
        this.W = 0;
        this.av = false;
        this.g = false;
        this.D = (byte) 0;
        this.U = 0;
        this.X = 0;
        if (acv.K) {
            this.D = (byte) -1;
            this.U = -1;
            this.X = -1;
        }
        this.X = 0;
        if (acv.K) {
            this.X = -1;
        }
    }

    public final void a(byte b, boolean z) {
        this.f = (byte) 5;
        int i = (K + (I / 2)) - 44;
        if (acv.K) {
            i = (K + (I / 4)) - 44;
        }
        int i2 = L + 27 + ((this.V - 28) / 2);
        this.t.a = "Nghiền";
        this.Y = "Nghiền Bột";
        this.D = (byte) 1;
        this.ar = new int[5];
        this.at = new int[4];
        this.au = new int[4];
        this.as = new int[5];
        this.ar[0] = (i + 44) - 11;
        this.ar[1] = this.ar[0] - 48;
        this.ar[3] = this.ar[0] + 48;
        this.ar[2] = this.ar[0];
        this.as[0] = (i2 - (this.r / 2)) + 3;
        if (this.as[0] - (2 * this.r) < L + 27) {
            this.as[0] = L + 27 + (2 * this.r);
        }
        this.as[2] = this.as[0] - (2 * this.r);
        this.as[1] = this.as[0] + 28;
        this.as[3] = this.as[0] + 28;
        this.at[0] = this.ar[0];
        this.at[1] = this.ar[1];
        this.at[2] = this.ar[2];
        this.at[3] = this.ar[3];
        this.au[0] = this.as[0];
        this.au[1] = this.as[1];
        this.au[2] = this.as[2];
        this.au[3] = this.as[3];
        this.aw = (i + 44) - 1;
        if (acv.r) {
            this.as[2] = (this.as[0] - (2 * this.r)) + 4;
            this.ar[4] = this.ar[0];
            this.as[4] = this.as[0] + 40;
        } else {
            this.ar[4] = this.ar[0];
            this.as[4] = this.as[0] + 50;
        }
        this.ac = this.au[0];
        this.p = this.r;
        this.q = 0;
        new StringBuffer("TYPE SCREENDAPDO ").append(5).toString();
        this.C = false;
        this.j = this.t;
        h();
        a(true, false);
    }

    public po() {
        new Vector();
        this.af = new boolean[6];
        this.v = new boolean[6];
        this.ag = new Vector();
        this.ah = (short) 0;
        this.ai = (byte) 0;
        this.aj = (byte) 1;
        this.ak = new Vector();
        this.al = new Vector();
        this.ax = "Thong bao";
        this.ay = new Vector();
        this.az = 15;
        this.aA = -1;
        this.F = (byte) 5;
        I = acv.m - 10;
        J = (acv.n - aae.ao) - 10;
        if (I > 176) {
            I = 176;
        }
        if (J > 220) {
            J = 220;
        }
        if (acv.m >= 320 && acv.K) {
            I = 300;
        }
        K = (acv.m / 2) - (I / 2);
        int i = ((acv.n - aae.ao) / 2) - (J / 2);
        L = i;
        if (i < 5) {
            L = 5;
        }
        if (K < 5) {
            K = 5;
        }
        this.R = I;
        if (acv.K && I == 300) {
            this.P = K + (I / 2);
            this.Q = L + 55;
            this.R = (I / 2) - 8;
            this.S = J - 54;
        }
        this.V = J - 54;
        this.u = new s("Đập", new ft(this));
        this.ae = new s("Xin chờ", new ed(this));
        this.t = new s("Nghiền", new ee(this));
        this.ad = new s("Đóng", new ea(this));
        boolean z = acv.K;
        this.s = new s("", new eb(this));
        this.l = this.ad;
        this.k = this.s;
        this.U = 0;
        if (acv.K) {
            this.U = -1;
            this.D = (byte) -1;
            this.X = -1;
        }
        this.X = 0;
        if (acv.K) {
            this.X = -1;
        }
    }

    @Override // defpackage.aae
    public final void a_(int i, int i2, int i3) {
        acv.g();
        this.ah = (short) i;
        this.ai = (byte) i2;
        this.aj = (byte) i3;
        int i4 = vipp.b[0][10] / 2;
        this.k = this.ae;
        this.t.a = "";
        this.ak.addElement(new di((this.ar[2] + i4) - 4, (this.ac + (this.r / 2)) - 10, 54));
        for (int i5 = 0; i5 < this.ar.length; i5++) {
            if (i5 % 4 != 0) {
                this.al.addElement(new gc((this.ar[i5] + i4) - 4, (this.as[i5] + i4) - 10, (this.ar[2] + i4) - 4, (this.ac + (this.r / 2)) - 10, 40, 2));
            }
        }
        this.h = true;
    }

    private void b(Graphics graphics) {
        for (int i = 0; i < this.al.size(); i++) {
            ((gc) this.al.elementAt(i)).a(graphics);
        }
    }

    private void c(Graphics graphics) {
        acv.a(graphics);
        for (int i = 0; i < this.ak.size(); i++) {
            ((di) this.ak.elementAt(i)).a(graphics);
        }
    }

    protected final void f() throws IOException {
        if (this.f == 6) {
            if (hw.bv.size() == 0 || this.b < 0 || this.b > G.size() - 1) {
                return;
            }
            if (this.F == 2) {
                if (B == null) {
                    return;
                }
                xv xvVarA = yi.a(B.a);
                this.d = d.j[0].a(new StringBuffer(String.valueOf(ql.a(xvVarA.j, "0"))).append(ql.a(xvVarA.k, "0")).toString(), this.R - 10);
            }
            if (this.F != 2) {
                ql qlVar = (ql) G.elementAt(this.b);
                if (!qlVar.F) {
                    qlVar.F = true;
                    go.a().a(qlVar.i, acv.s.t.cH);
                }
                this.d = d.j[0].a(qlVar.a(false), this.R - 10);
            }
        }
        if (this.f == 5) {
            if (hw.bv.size() == 0 || this.b < 0 || this.b > G.size() - 1) {
                return;
            }
            ql qlVar2 = (ql) G.elementAt(this.b);
            if (!qlVar2.F) {
                qlVar2.F = true;
                go.a().a(qlVar2.i, acv.s.t.cH);
            }
            this.d = d.j[0].a(qlVar2.a(false), this.R - 10);
        }
        if (!acv.K && G.size() > 0) {
            if (this.d.length == 1) {
                this.S = 35;
                this.Q = (acv.n / 2) - (d.j[0].b() / 2);
            } else {
                this.S = (this.d.length * aae.ao) + 8;
                this.Q = (acv.n / 2) - ((this.d.length * (aae.ao - 3)) / 2);
            }
            if (this.Q < L) {
                this.Q = L;
            }
            if (this.S > 150) {
                this.S = 150;
            }
            this.P = K;
        }
        if (acv.K) {
            return;
        }
        this.e = true;
        this.k = null;
        this.j = null;
    }

    private void d(Graphics graphics) {
        graphics.setColor(25695);
        int i = acv.K ? -27 : 10;
        graphics.fillRect(this.P + 2, this.Q + i, this.R, this.S - 8);
        graphics.setColor(16774720);
        graphics.drawRect(this.P + 2, this.Q + i, this.R, this.S - 8);
    }

    private void e(Graphics graphics) {
        acv.a(graphics);
        if (I >= 300) {
            d(graphics);
            if (!this.e && !acv.K) {
                return;
            }
        } else if (!this.e && !acv.K) {
            return;
        } else {
            d(graphics);
        }
        int i = acv.K ? 24 : 0;
        this.a.a(this.d.length, aae.ao - 2, this.P, this.Q - i, this.R - 2, this.S - 10, true, 0);
        this.a.a(graphics, this.P, (this.Q + (acv.K ? 2 : 10)) - i, this.R - 2, this.S - 15);
        for (int i2 = 0; i2 < this.d.length; i2++) {
            if (!this.d[i2].equals("")) {
                byte bCharAt = (byte) (this.d[i2].charAt(0) - '0');
                int i3 = 1;
                if (!nu.a(this.d[i2].charAt(0))) {
                    bCharAt = 0;
                    i3 = 0;
                }
                d.j[bCharAt >= 5 ? (byte) 0 : bCharAt].a(graphics, this.d[i2].substring(i3), this.P + 8, ((this.Q + (i2 * (aae.ao - 3))) + (acv.K ? 6 : 14)) - (i + (acv.K ? 2 : 0)), 0);
            }
        }
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        if (this.c != null) {
            this.c.a(graphics);
        }
        if (this.f == 5) {
            yi.a(graphics, K, L, I, J, 25, this.Y, false, this.V - 28);
            acv.a(graphics);
            this.N.a(G.size(), this.T, K, L + 28 + this.V, I - 2, 27, false, 0);
            this.N.a(graphics, K + 2, L + 23 + this.V, I - 4, 31);
            for (int i = 0; i < G.size(); i++) {
                if (this.b == i) {
                    graphics.setColor(6513507);
                    graphics.fillRect(K + (this.T * i), L + 23 + this.V, this.T, 28);
                }
                ql qlVar = (ql) G.elementAt(i);
                qlVar.a(graphics, K + (this.T * i) + (this.T / 2), L + 36 + this.V);
                graphics.setColor(14527502);
                graphics.fillRect(K + (this.T * i), L + 22 + this.V, 1, 29);
                if (w != null && w.i == qlVar.i) {
                    graphics.setColor(3268607);
                    graphics.drawRect(K + (this.T * i) + 1, L + 23 + this.V, this.T - 2, 28);
                    graphics.drawRect(K + (this.T * i) + 2, L + 24 + this.V, this.T - 4, 26);
                }
            }
            graphics.setColor(14527502);
            graphics.fillRect(K + (this.T * G.size()), L + 22 + this.V, 1, 29);
            acv.a(graphics);
        } else if (this.f == 6) {
            yi.a(graphics, K, L, I, J, 25, this.Y, false, this.V - 28);
            acv.a(graphics);
            if (this.F != 2) {
                this.N.a(G.size(), this.T, K, L + 28 + this.V, I - 2, 27, false, 0);
                this.N.a(graphics, K + 2, L + 23 + this.V, I - 4, 31);
                for (int i2 = 0; i2 < G.size(); i2++) {
                    if (this.b == i2) {
                        graphics.setColor(6513507);
                        graphics.fillRect(K + (this.T * i2), L + 23 + this.V, this.T, 28);
                    }
                    ((ql) G.elementAt(i2)).a(graphics, K + (this.T * i2) + (this.T / 2), L + 36 + this.V);
                    graphics.setColor(14527502);
                    graphics.fillRect(K + (this.T * i2), L + 22 + this.V, 1, 29);
                }
                graphics.setColor(14527502);
                graphics.fillRect(K + (this.T * G.size()), L + 22 + this.V, 1, 29);
            }
            if (B != null && this.F == 2) {
                graphics.setColor(6513507);
                graphics.fillRect(K + 3, L + 23 + this.V, this.T - 3, 28);
                yi.a(graphics, yi.a(B.a).l, K + (this.T / 2), L + 36 + this.V);
                d.i[3].a(graphics, new StringBuffer(String.valueOf(B.c)).toString(), K + (this.T / 2) + (this.r / 2), ((L + 50) + this.V) - d.i[3].b(), 1);
                graphics.setColor(14527502);
                graphics.fillRect(K + this.T, L + 22 + this.V, 1, 29);
            }
            acv.a(graphics);
            graphics.setColor(15338765);
            graphics.fillRect(this.ar[this.F] - 1, this.as[this.F] - 11, this.r + 2, this.r + 2);
        }
        acv.a(graphics);
        f(graphics);
        b(graphics);
        c(graphics);
        if (this.f == 5) {
            b(graphics);
            graphics.setClip(this.ar[4] + 4, (this.as[4] - 15) + this.p + 3, this.r, this.r);
            if (this.ai == 0) {
                yi.e(graphics, sc.l[this.ah].e, this.ar[4] + 4, this.as[4] - 6, 0);
            } else {
                ko.a(graphics, (short) (this.ah + 6500), this.ar[4] + 12, this.as[4] + 2, 3);
                d.i[3].a(graphics, new StringBuffer(String.valueOf((int) this.aj)).toString(), this.ar[4] + 18, this.as[4] + 2, 1);
            }
        }
        for (int i3 = 0; i3 < this.Z.size(); i3++) {
            ((di) this.Z.elementAt(i3)).a(graphics);
        }
        e(graphics);
        super.a(graphics);
    }

    private void f(Graphics graphics) {
        if (this.f == 5) {
            for (int i = 0; i < this.ar.length; i++) {
                if (i % 4 == 0) {
                    graphics.setColor(16777215);
                    graphics.fillRect(this.ar[i], this.as[i] - 10, this.r, this.r);
                    graphics.setColor(6513507);
                    graphics.fillRect(this.ar[i] + 1, this.as[i] - 9, this.r - 2, this.r - 2);
                } else if (yi.c(10) != null) {
                    graphics.drawRegion(yi.c(10), 0, this.aa * vipp.b[1][10], vipp.b[0][10], vipp.b[1][10], 0, this.ar[i] - 3, this.as[i] - 10, 0);
                }
            }
        } else if (this.f == 6) {
            for (int i2 = 0; i2 < this.ar.length; i2++) {
                graphics.setColor(16777215);
                graphics.fillRect(this.ar[i2], this.as[i2] - 10, this.r, this.r);
                graphics.setColor(6513507);
                graphics.fillRect(this.ar[i2] + 1, this.as[i2] - 9, this.r - 2, this.r - 2);
            }
        }
        if (this.f != 1) {
            if (w != null && this.f != 5 && this.f != 6) {
                w.a(graphics, this.ar[0] + 10, this.as[0]);
            }
            if (this.f == 6) {
                if (w != null) {
                    w.a(graphics, this.ar[5] + (this.r / 2), this.as[5] + 1);
                    this.af[5] = true;
                }
                if (this.x != null) {
                    this.x.a(graphics, this.ar[1] + (this.r / 2), this.as[1] + 1);
                    this.af[0] = true;
                }
                if (this.v[1]) {
                    yi.a(graphics, yi.a(B.a).l, this.ar[2] + (this.r / 2), this.as[2]);
                    this.af[1] = true;
                }
                if (this.y != null) {
                    this.y.a(graphics, this.ar[3] + (this.r / 2), this.as[3] + 1);
                    this.af[2] = true;
                }
                if (this.z != null) {
                    this.z.a(graphics, this.ar[4] + (this.r / 2), this.as[4] + 1);
                    this.af[3] = true;
                }
                if (this.A != null) {
                    this.A.a(graphics, this.ar[6] + (this.r / 2), this.as[6] + 1);
                    this.af[4] = true;
                }
            }
            if (w == null || this.f != 5) {
                return;
            }
            acv.a(graphics);
            graphics.setClip(this.ar[0], ((this.as[0] - (this.r / 4)) + this.q) - 5, this.r, this.r);
            w.a(graphics, this.ar[0] + 11, this.as[0] + 1);
        }
    }

    @Override // defpackage.aae
    public final void d() throws NumberFormatException, IOException {
        if (this.g && acv.l % 2 == 0 && this.p > 0) {
            this.p--;
            this.q++;
        }
        int i = vipp.b[0][10] / 2;
        for (int i2 = 0; i2 < this.al.size(); i2++) {
            gc gcVar = (gc) this.al.elementAt(i2);
            if (gcVar != null && this.f == 5) {
                if (this.p > 4) {
                    int i3 = vipp.b[0][10] / 2;
                    for (int i4 = 0; i4 < 2; i4++) {
                        this.ak.addElement(new te((this.ar[2] + i3) - 4, (this.ac + (this.r / 2)) - 10, i4 * 2, (this.as[4] + (this.r / 2)) - 10, 0));
                    }
                }
                if (acv.l % 2 == 0) {
                    this.ak.addElement(new di((this.ar[2] + i) - 4, (this.ac + (this.r / 2)) - 10, 54));
                }
            }
            gcVar.b();
            if (acv.l % 2 == 0) {
                this.ak.addElement(new di(gcVar.a, gcVar.b, 54));
            }
            if (gcVar.e) {
                this.al.removeElement(gcVar);
                this.ab = true;
                this.i = true;
            }
        }
        for (int i5 = 0; i5 < this.ak.size(); i5++) {
            di diVar = (di) this.ak.elementAt(i5);
            if (diVar != null) {
                diVar.a();
            }
            if (diVar.i && diVar.g == -1) {
                this.g = true;
                this.ak.removeElement(diVar);
            }
            if (diVar.i) {
                this.ak.removeElement(diVar);
            }
        }
        if (this.f == 6 && this.o) {
            this.k = this.ae;
            this.u.a = "";
            if (this.az >= 0) {
                this.az--;
            }
            if (this.az < 0 && this.al.size() <= 0) {
                this.az = 15;
                g();
                this.o = false;
            }
        }
        if (acv.K && G.size() > 0) {
            f();
        }
        if (this.aA >= 0) {
            this.aA--;
        }
        if (this.aA < 0 && this.i && acv.l % 15 == 0 && this.aB < 3 && this.f == 6) {
            for (int i6 = 1; i6 < this.ar.length; i6++) {
                this.Z.addElement(new pn(this.ar[i6] + (this.r / 2), this.as[i6], this.ar[0] + (this.r / 2), this.as[0]));
            }
            this.aB++;
        }
        for (int i7 = 0; i7 < this.Z.size(); i7++) {
            di diVar2 = (di) this.Z.elementAt(i7);
            diVar2.a();
            if (diVar2.i) {
                for (int i8 = 0; i8 < 10; i8++) {
                    this.ak.addElement(new te(this.ar[0] + (this.r / 2), this.as[0], 0, this.as[0] + 80, -1));
                }
                this.ak.addElement(new di(this.ar[0] + (this.r / 2), this.as[0], 50));
                this.ay.addElement(diVar2);
            }
        }
        for (int i9 = 0; i9 < this.ay.size(); i9++) {
            this.Z.removeElement(this.ay.elementAt(i9));
        }
        this.ay.removeAllElements();
        if (this.f == 5 || this.f == 6) {
            this.D = (byte) 1;
        }
        this.aa = (byte) (this.aa + 1);
        if (this.aa >= 3) {
            this.aa = (byte) 0;
        }
        if (this.ab && this.ak.size() <= 0 && this.f == 5) {
            if (this.az >= 0) {
                this.az--;
            }
            if (this.az < 0) {
                w = null;
                this.ab = false;
                this.h = false;
                this.az = 15;
                this.t.a = "Nghiền";
                this.k = this.s;
                h();
            }
        }
        if (this.c != null) {
            this.c.d();
        }
        if (this.E > 0) {
            this.E = (byte) (this.E - 1);
        }
        if (this.E <= 0) {
            this.E = (byte) 0;
        }
        boolean z = false;
        boolean z2 = false;
        if (acv.w == null) {
            if (acv.K) {
                if (this.a.f) {
                    this.N.f = false;
                    this.O.f = false;
                } else if (this.N.f) {
                    this.a.f = false;
                    this.O.f = false;
                } else if (this.O.f) {
                    this.N.f = false;
                    this.a.f = false;
                }
                if (this.N.f && !acv.u.a && this.E == 0) {
                    this.D = (byte) 1;
                    aca acaVarB = this.N.b();
                    if (acaVarB.a || acaVarB.c) {
                        this.b = acaVarB.b;
                        this.U = acaVarB.b;
                        z = true;
                        if (this.l != null && this.e && acv.j()) {
                            this.l.b.a();
                        }
                    }
                }
                this.N.c();
                if (this.O.f && !acv.u.a && this.E == 0) {
                    this.D = (byte) 0;
                    aca acaVarB2 = this.O.b();
                    if (acaVarB2.a || acaVarB2.c) {
                        this.W = acaVarB2.b;
                        this.X = acaVarB2.b;
                        z2 = true;
                        if (this.l != null && this.e && acv.j()) {
                            this.l.b.a();
                        }
                    }
                }
                this.O.c();
                if (this.a.f && !acv.u.a) {
                    this.a.b();
                }
                this.a.c();
                if (!acv.f) {
                    if (this.N.f && z) {
                        if (this.b > -1 && this.b <= G.size() - 1) {
                            if (this.U != -1) {
                                this.b = this.U;
                            }
                            this.s.b.a();
                        }
                    } else if (this.O.f && z2 && this.W > -1 && this.W <= M.size() - 1) {
                        if (this.X != -1) {
                            this.W = this.X;
                        }
                        this.s.b.a();
                    }
                    this.a.f = false;
                    this.N.f = false;
                    this.O.f = false;
                }
            } else if (this.e) {
                this.a.b();
                this.a.c();
            } else {
                aca acaVarB3 = this.N.b();
                if (acaVarB3.a || acaVarB3.c) {
                    this.b = acaVarB3.b;
                    this.N.a(this.b * (this.T + 2));
                }
                this.N.c();
                aca acaVarB4 = this.O.b();
                if (acaVarB4.a || acaVarB4.c) {
                    this.W = acaVarB4.b;
                    this.O.a(this.W * (this.T + 2));
                }
                this.O.c();
            }
        }
        if (acv.g && this.f == 6) {
            acv.g = false;
            for (int i10 = 1; i10 < this.ar.length; i10++) {
                if (acv.j >= this.ar[i10] && acv.j <= this.ar[i10] + this.r && acv.k >= this.as[i10] - 10 && acv.k <= (this.as[i10] - 10) + this.r) {
                    this.F = (byte) i10;
                    this.b = 0;
                    this.N.a(this.T);
                }
            }
        }
        super.d();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        if (!this.e) {
            if (acv.c[2] && this.f != 5) {
                acv.c[2] = false;
                this.F = (byte) (this.F - 1);
                if (this.x != null) {
                    this.ag.addElement(this.x);
                }
                if (this.y != null) {
                    this.ag.addElement(this.y);
                }
                if (this.z != null) {
                    this.ag.addElement(this.z);
                }
                if (w != null) {
                    this.ag.addElement(w);
                }
                if (this.A != null) {
                    this.ag.addElement(this.A);
                }
                if (this.F < 1) {
                    this.F = (byte) 6;
                }
                if (this.f == 6) {
                    this.b = 0;
                    this.N.a(this.T);
                }
            } else if (acv.c[8]) {
                acv.c[8] = false;
                if (this.x != null) {
                    this.ag.addElement(this.x);
                }
                if (this.y != null) {
                    this.ag.addElement(this.y);
                }
                if (this.z != null) {
                    this.ag.addElement(this.z);
                }
                if (w != null) {
                    this.ag.addElement(w);
                }
                if (this.A != null) {
                    this.ag.addElement(this.A);
                }
                this.F = (byte) (this.F + 1);
                if (this.F > 6) {
                    this.F = (byte) 1;
                }
                if (this.f == 6) {
                    this.b = 0;
                    this.N.a(this.T);
                }
            }
            if (acv.c[4]) {
                acv.c[4] = false;
                this.b--;
                if (this.b < 0) {
                    this.b = G.size() - 1;
                }
                this.N.a(this.b * this.T);
            } else if (acv.c[6]) {
                acv.c[6] = false;
                this.b++;
                if (this.b > G.size() - 1) {
                    this.b = 0;
                }
                this.N.a(this.b * this.T);
            }
        } else if (acv.c[2] && this.f != 5) {
            acv.c[2] = false;
            this.a.a -= 50;
            if (this.a.a < 0) {
                this.a.a = 0;
            }
        } else if (acv.c[8]) {
            acv.c[8] = false;
            this.a.a += 50;
            if (this.a.a > this.a.c) {
                this.a.a = this.a.c;
            }
        }
        super.c();
    }

    private void a(boolean z, boolean z2) {
        M.removeAllElements();
        G.removeAllElements();
        Vector vector = sc.g;
        int size = vector.size();
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        for (int i = 0; i < size; i++) {
            gz gzVar = (gz) vector.elementAt(i);
            xv xvVarA = yi.a(gzVar.a);
            if (this.f == 0) {
                if (xvVarA.h == xv.b) {
                    if (am != null && am.a == gzVar.a && !am.d) {
                        am = gzVar;
                        z3 = true;
                    }
                    M.addElement(gzVar);
                }
            } else if (this.f == 2) {
                if (xvVarA.h == xv.c) {
                    if (am != null && am.a == gzVar.a && !am.d) {
                        am = gzVar;
                    }
                    M.addElement(gzVar);
                }
            } else if (this.f == 3) {
                if (xvVarA.h == xv.d) {
                    if (am != null && am.a == gzVar.a && !am.d) {
                        am = gzVar;
                    }
                    M.addElement(gzVar);
                }
            } else if (xvVarA.h == 0) {
                if (am != null && am.a == gzVar.a && !am.d) {
                    am = gzVar;
                    z3 = true;
                }
                if (ap != null && ap.a == gzVar.a && !ap.d) {
                    ap = gzVar;
                    z4 = true;
                }
                if (aq != null && aq.a == gzVar.a && !aq.d) {
                    aq = gzVar;
                    z5 = true;
                }
                if (this.f == 6) {
                    B = gzVar;
                }
                M.addElement(gzVar);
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
            if (this.f == 0) {
                if (xvVarA2.h == xv.b) {
                    if (am != null && am.a == gzVar2.a && am.d) {
                        am = gzVar2;
                        z6 = true;
                    }
                    M.addElement(gzVar2);
                    gzVar2.d = true;
                }
            } else if (this.f == 2) {
                if (xvVarA2.h == xv.c) {
                    if (am != null && am.a == gzVar2.a && am.d) {
                        am = gzVar2;
                    }
                    M.addElement(gzVar2);
                    gzVar2.d = true;
                }
            } else if (this.f == 3) {
                if (xvVarA2.h == xv.d) {
                    if (am != null && am.a == gzVar2.a && am.d) {
                        am = gzVar2;
                    }
                    M.addElement(gzVar2);
                    gzVar2.d = true;
                }
            } else if (xvVarA2.h == 0) {
                if (am != null && am.a == gzVar2.a && am.d) {
                    am = gzVar2;
                    z6 = true;
                }
                if (ap != null && ap.a == gzVar2.a && ap.d) {
                    ap = gzVar2;
                    z7 = true;
                }
                if (aq != null && aq.a == gzVar2.a && aq.d) {
                    aq = gzVar2;
                    z8 = true;
                }
                M.addElement(gzVar2);
                gzVar2.d = true;
            }
        }
        if (this.f == 0) {
            if (!z3 && !z6) {
                am = null;
            }
            if (!z4 && !z7) {
                ap = null;
            }
            if (!z5 && !z8) {
                aq = null;
            }
        }
        if (this.f == 0) {
            G = ql.c(aG);
        } else if (this.f == 2) {
            G = ql.a(aG, 1);
        } else if (this.f == 3) {
            G = ql.d(0);
        } else {
            G = ql.g();
        }
        for (int i3 = 0; i3 < G.size(); i3++) {
            ql qlVar = (ql) G.elementAt(i3);
            if (0 == qlVar.i) {
                w = qlVar;
                return;
            }
        }
    }

    private void g() {
        am = null;
        this.u.a = "Đập";
        this.k = this.s;
        this.i = false;
        this.aB = 0;
        this.x = null;
        B = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.ag.removeAllElements();
        for (int i = 0; i < this.af.length; i++) {
            this.af[i] = false;
            this.v[i] = false;
        }
        w = null;
        a(true, false);
    }

    private void h() {
        if (this.f == 5) {
            this.k = this.s;
        }
        this.i = false;
        this.aB = 0;
        this.o = false;
        g();
        this.F = (byte) 5;
        this.h = false;
        ap = null;
        aq = null;
        w = null;
        a(true, false);
    }

    @Override // defpackage.aae
    public final void a() {
        super.a();
    }

    @Override // defpackage.aae
    public final void a(aae aaeVar) {
        this.c = aaeVar;
        super.a(aaeVar);
    }

    static boolean a(po poVar) {
        for (int i = 0; i < poVar.af.length; i++) {
            if (!poVar.af[i]) {
                return false;
            }
        }
        return true;
    }

    static void b(po poVar) {
        poVar.al.addElement(new gc(poVar.ar[6] + (poVar.r / 2), poVar.as[6], poVar.ar[1] + (poVar.r / 2), poVar.as[1], 100, 3, 3));
        for (int i = 1; i < poVar.ar.length - 1; i++) {
            poVar.al.addElement(new gc(poVar.ar[i] + (poVar.r / 2), poVar.as[i], poVar.ar[i + 1] + (poVar.r / 2), poVar.as[i + 1], 100, 3, 6 + (i << 1)));
            poVar.aA = 6 + (i << 1);
        }
    }

    static boolean a(po poVar, ql qlVar) {
        switch (poVar.F) {
            case 1:
                if (w == null || w.i != qlVar.i) {
                    if (poVar.y == null || poVar.y.i != qlVar.i) {
                        if (poVar.z == null || poVar.z.i != qlVar.i) {
                            if (poVar.A == null || poVar.A.i != qlVar.i) {
                            }
                        }
                    }
                }
                break;
            case 3:
                if (w == null || w.i != qlVar.i) {
                    if (poVar.x == null || poVar.x.i != qlVar.i) {
                        if (poVar.z == null || poVar.z.i != qlVar.i) {
                            if (poVar.A == null || poVar.A.i != qlVar.i) {
                            }
                        }
                    }
                }
                break;
            case 4:
                if (w == null || w.i != qlVar.i) {
                    if (poVar.y == null || poVar.y.i != qlVar.i) {
                        if (poVar.x == null || poVar.x.i != qlVar.i) {
                            if (poVar.A == null || poVar.A.i != qlVar.i) {
                            }
                        }
                    }
                }
                break;
            case 5:
                if (poVar.x == null || poVar.x.i != qlVar.i) {
                    if (poVar.y == null || poVar.y.i != qlVar.i) {
                        if (poVar.z == null || poVar.z.i != qlVar.i) {
                            if (poVar.A == null || poVar.A.i != qlVar.i) {
                            }
                        }
                    }
                }
                break;
            case 6:
                if (w == null || w.i != qlVar.i) {
                    if (poVar.y == null || poVar.y.i != qlVar.i) {
                        if (poVar.z == null || poVar.z.i != qlVar.i) {
                            if (poVar.x == null || poVar.x.i != qlVar.i) {
                            }
                        }
                    }
                }
                break;
        }
        return true;
    }
}
