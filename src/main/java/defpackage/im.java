package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:im.class */
public final class im extends aae {
    private static im M;
    private int N;
    private int O;
    public int a;
    public int b;
    public int c;
    private int P;
    private int Q;
    private int R;
    private int S;
    private int T;
    public int e;
    public int f;
    private int U;
    private int V;
    private int Y;
    private String[] aa;
    private Vector ad;
    private boolean af;
    private int ag;
    private int ah;
    private static int ai;
    public static int q;
    private static int aj;
    private static int ak;
    private static int al;
    private static int am;
    private static int ap;
    private static int aq;
    private static int ar;
    private static int as;
    public static int r;
    public static int s;
    private static int at;
    private static int au;
    public static int t;
    public static int u;
    private static int av;
    public static byte[] v;
    private Vector ax;
    private int ay;
    public Vector y;
    private short[][] aA;
    private static byte aB;
    private static byte aC;
    public static hw A;
    private byte[] aD;
    private int aG;
    private int aH;
    private int aI;
    public byte[] C;
    private int aK;
    int D;
    Image G;
    private String[] aM;
    private boolean aN;
    private boolean aO;
    int I;
    int J;
    public short L;
    private static String[] W = null;
    private static int aw = 1;
    private static boolean aE = false;
    public static String E = "";
    public static String K = "";
    private static byte[] aQ = {12, -1, 0, 9, 2, 8, 1, 8, 10, 11};
    private static byte[] aR = {18, 19, 14, 20, 15, 21, 16, 22, 17, 23};
    private static byte[][] aS = {new byte[]{10, 11}, new byte[]{56, 11}, new byte[]{10, 32}, new byte[]{56, 32}, new byte[]{10, 52}, new byte[]{56, 52}, new byte[]{10, 73}, new byte[]{56, 94}, new byte[]{10, 94}, new byte[]{56, 94}};
    public int d = 7;
    private int[][] X = {new int[]{0, 1, 2}, new int[]{0, 1}};
    private String[] Z = {"Hành trang", "Trang bị", "Tiềm năng", "Kỹ năng", "Thông tin", "Nhóm", "Nhiệm vụ", "Học kỹ năng", "Trao đổi", "Gian hàng", "Gian hàng", "Áo", "Quần", "Nón", "Nhẫn", "Dây chuyền", "Giày", "Găng tay", "Ngọc bội", "Gian hàng", "Gian hàng", "Luyện đồ", "Kho đồ", "Gian hàng", "Gian hàng", "Khảm", "Hợp thành", "Nhiệm vụ", "Chế đồ", "Kỹ năng bang hội", "Kỹ năng cá nhân", "Trang bị thú", "Hợp đồ thú"};
    private String ab = "";
    private String ac = "";
    public Vector g = new Vector();
    public Vector h = new Vector();
    public boolean i = false;
    public boolean o = false;
    public boolean p = false;
    private boolean ae = false;
    public Vector w = new Vector();
    public Vector x = new Vector();
    public Vector z = new Vector();
    private ql[] az = new ql[5];
    private boolean aF = false;
    public Vector B = new Vector();
    private int aJ = 0;
    int F = -20;
    private int aL = -1;
    boolean H = false;
    private int aP = 0;

    /* JADX WARN: Type inference failed for: r0v14, types: [byte[], byte[][]] */
    static {
        int[] iArr = {9, 9, 9, 107, 107, 107, 107, 107, 107, 107, 9, 107, 9, 82, 9, 9, 9, 9, 9, 34};
        int[] iArr2 = {32, 73, 52, 11, 11, 11, 11, 11, 52, 32, 94, 94, 11, 92, 32, 52, 73, 94, 11, 92};
    }

    public static im e() {
        if (M != null) {
            return M;
        }
        im imVar = new im();
        M = imVar;
        return imVar;
    }

    @Override // defpackage.aae
    public final void a() {
        super.a();
        b();
        this.p = true;
    }

    @Override // defpackage.aae
    public final void b() {
        this.N = acv.o - 64;
        this.O = acv.p - 77;
        p();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [int[], int[][]] */
    public im() {
        this.J = 1;
        String[] strArr = {"Trắng", "Hoàn mỹ", "Đỏ", "Xanh"};
        new Vector();
        b();
        this.l = new s("Đóng", new yw(this));
        this.c = 0;
        u = 0;
        this.I = 0;
        this.J = 1;
    }

    private void a(Vector vector) {
        this.g = vector;
        this.d = 7;
        this.P = vector.size() / this.d;
        if (vector.size() % this.d != 0) {
            this.P++;
        }
        if (this.P < 5) {
            this.P = 5;
        }
        p();
        this.p = true;
        v();
    }

    private void p() {
        t = (this.d * this.e) - this.a;
        al = (this.P * this.f) - this.b;
        if (t < 0) {
            t = 0;
        }
        if (al < 0) {
            al = 0;
        }
    }

    /* JADX WARN: Type inference failed for: r1v34, types: [short[], short[][]] */
    /* JADX WARN: Type inference failed for: r1v97, types: [short[], short[][]] */
    public final void a(int i, boolean z, byte[] bArr) {
        this.o = z;
        if (z) {
            this.C = bArr;
        }
        v = bArr;
        u = i;
        this.c = 0;
        v();
        av = 0;
        this.j = null;
        this.ae = false;
        this.ad = null;
        this.aA = null;
        this.g.removeAllElements();
        this.U = 1;
        this.V = 35;
        if (v.length > 1) {
            this.ac = this.ab;
            this.ab = this.Z[v[u]];
        }
        this.aJ = 0;
        if (v[u] != 0) {
            this.D = u;
        }
        new StringBuffer("Tab duoc chon la tab : ").append((int) v[u]).toString();
        switch (v[u]) {
            case 0:
                this.ae = true;
                a(z());
                a(126, 90, 7, this.P, 18, 18);
                this.j = new s(E, new yy(this));
                break;
            case 1:
                this.U += 5;
                this.V -= 2;
                a(117, 104, 3, 5, 97, 21);
                Vector vector = new Vector();
                if (acv.s.t.aQ != -1) {
                    vector.addElement(new s("Thay đồ", new zd(this)));
                }
                if (acv.s.t.bL) {
                    vector.addElement(new s("Cất cuốc", new zh(this)));
                }
                if (vector.size() == 1) {
                    this.j = (s) vector.elementAt(0);
                    break;
                } else if (vector.size() == 2) {
                    this.j = new s("Chọn", new zm(this, vector));
                    break;
                }
                break;
            case 2:
                this.V += 13;
                a(124, 94, 1, 5, 125, 19);
                break;
            case 3:
                this.j = null;
                this.U += 5;
                this.V += 7;
                this.c = 0;
                a(114, 30, acv.s.t.v(), 1, 23, 20);
                break;
            case 4:
                this.k = null;
                this.ae = true;
                this.U -= 4;
                this.V -= 2;
                a(134, 95, 1, 10, 50, 12);
                break;
            case 5:
                this.ae = true;
                this.U -= 4;
                this.V -= 2;
                a(134, 95, 1, hw.bx.size(), 130, 32);
                break;
            case 6:
                this.ae = true;
                this.U -= 4;
                this.V -= 2;
                B();
                a(134, 95, 1, this.ax.size(), 130, 15);
                this.ax.removeAllElements();
                break;
            case 7:
                this.U += 5;
                this.V += 7;
                this.j = null;
                v();
                break;
            case 8:
                this.U += 9;
                this.V -= 5;
                this.ab = "Trao đổi";
                this.k = new s("Chọn", new xh(this));
                this.j = new s("Xong", new vc(this));
                break;
            case 9:
                this.ae = true;
                a(126, 90, 1, 1, 18, 18);
                a(acv.s.z, -1);
                a(this.g);
                g(-1);
                break;
            case 10:
                this.ae = true;
                a(126, 90, 1, 1, 18, 18);
                b(acv.s.z);
                a(this.g);
                this.j = new s("Mua", new wx(this));
                break;
            case 11:
            case 12:
            case 13:
                this.ae = true;
                a(126, 90, 1, 1, 18, 18);
                a(acv.s.z, v[u] - 11);
                a(this.g);
                g(v[u] - 11);
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                this.ae = true;
                a(126, 90, 1, 1, 18, 18);
                a(acv.s.z, v[u] - 6);
                a(this.g);
                g(v[u] - 6);
                break;
            case 19:
                this.ae = true;
                a(126, 90, 1, 1, 18, 18);
                A();
                a(this.g);
                break;
            case 20:
                this.ae = true;
                a(126, 90, 1, 1, 18, 18);
                a(this.g);
                this.j = new s("Mua", new zj(this));
                this.ab = new StringBuffer(String.valueOf(this.ab)).append(" ").append(u + 1).toString();
                break;
            case 21:
                this.U++;
                this.V -= 6;
                a(this.g);
                a(126, 110, 3, 5, 20, 23);
                v();
                t();
                break;
            case 22:
            case 23:
                this.ae = true;
                this.U += 9;
                this.V = this.V;
                this.c = 0;
                c(0);
                a(108, 90, 6, this.P, 18, 18);
                v();
                break;
            case 24:
                this.ae = true;
                a(126, 90, 7, this.P, 18, 18);
                a(s());
                this.j = new s("Mua", new sv(this));
                break;
            case 25:
                this.p = false;
                this.U++;
                this.V -= 4;
                a(this.g);
                a(126, 110, 3, 5, 20, 23);
                this.ab = "Đục lỗ";
                a(false, 2, 0);
                this.k = new s("", new xk(this));
                t();
                break;
            case 26:
                this.U++;
                this.V -= 4;
                a(126, 108, 5, 1, 20, 18);
                this.aA = new short[]{new short[]{(short) ((this.a / 2) - 44), 20}, new short[]{(short) ((this.a / 2) + 26), 20}, new short[]{(short) ((this.a / 2) - 10), 43}, new short[]{(short) ((this.a / 2) - 44), 65}, new short[]{(short) ((this.a / 2) + 26), 65}};
                a(true, 1, 0);
                this.y = new Vector();
                this.k = new s("Chọn", new xj(this));
                this.j = new s("Hợp", new sq(this));
                break;
            case 27:
                this.ae = true;
                this.U -= 4;
                this.V -= 2;
                if (this.ax == null) {
                    this.ax = new Vector();
                }
                a(134, 95, 1, this.ax.size(), 130, 15);
                this.j = new s("Hủy", new rt(this));
                break;
            case 28:
                this.U++;
                this.V -= 4;
                int size = this.y.size() / 2;
                int i2 = size;
                if (size < 6) {
                    i2 = 6;
                }
                a(126, 108, i2, 3, 20, 18);
                this.k = new s("Chọn", new rr(this));
                this.j = new s("Xong", new rw(this));
                break;
            case 29:
                a(r());
                int i3 = 0;
                for (int i4 = 0; i4 < acv.s.aY.length; i4++) {
                    if (acv.s.aY[i4].a > 0) {
                        i3++;
                    }
                }
                for (int i5 = 0; i5 < acv.s.aZ.length; i5++) {
                    if (acv.s.aZ[i5].a > 0) {
                        i3++;
                    }
                }
                if (i3 < 5) {
                    i3 = 5;
                }
                a(126, 100, 1, i3, 126, 20);
                this.p = true;
                break;
            case 30:
                a(r());
                a(126, 100, 1, 6, 126, 20);
                this.p = true;
                break;
            case 31:
                this.U += 5;
                this.V -= 2;
                a(117, 104, 2, 5, 97, 21);
                break;
            case 32:
                this.U++;
                this.V -= 4;
                a(126, 108, 5, 1, 20, 18);
                this.aA = new short[]{new short[]{(short) ((this.a / 2) - 44), 0}, new short[]{(short) ((this.a / 2) + 26), 0}, new short[]{(short) ((this.a / 2) - 10), 20}, new short[]{(short) ((this.a / 2) - 44), (short) this.aK}, new short[]{(short) ((this.a / 2) + 26), (short) this.aK}};
                for (int i6 = 0; i6 < this.az.length; i6++) {
                    this.az[i6] = null;
                }
                q();
                this.y = new Vector();
                this.k = new s("", new rv(this));
                this.j = new s("Hợp", new ze(this));
                break;
            case 127:
                this.ae = true;
                a(126, 90, 1, 1, 18, 18);
                a(acv.s.z, -1);
                a(this.g);
                this.j = new s("Mua", new vf(this, -1));
                break;
        }
        if (this.c >= (this.P * this.d) - 1) {
            this.c = 0;
        }
        this.aK = this.B.size() + 1;
        if (this.aK < 42) {
            this.aK = 42;
        }
    }

    private void a(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.d = i3;
        this.P = i4;
        this.e = i5;
        this.f = i6;
        p();
        ai = 0;
        r = 0;
        q = 0;
        s = 0;
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        if (this.i) {
            if (acv.e[2]) {
                if (this.T >= 100) {
                    int i = am - 10;
                    am = i;
                    if (i < 0) {
                        am = 0;
                    }
                } else {
                    n();
                }
                acv.c[2] = false;
            } else if (acv.e[8]) {
                if (this.T >= 100) {
                    int i2 = am + 10;
                    am = i2;
                    if (i2 > as) {
                        am = as;
                    }
                } else {
                    n();
                }
                acv.c[8] = false;
            }
            acv.b(2);
            acv.b(8);
            if (acv.f && acv.a(this.Q, this.R, this.S - 1, (this.T - 1) + (this.ay * 15))) {
                if (!this.af) {
                    this.ah = ap;
                    this.af = true;
                }
                int i3 = this.ah + (acv.D - acv.k);
                am = i3;
                if (i3 < 0) {
                    am = 0;
                }
                if (am > as) {
                    am = as;
                }
            }
            if (acv.g) {
                this.af = false;
                acv.g = false;
                if (!acv.a(this.Q, this.R, this.S - 1, (this.T - 1) + (this.ay * 15)) && Math.abs(acv.D - acv.k) < 10 && Math.abs(acv.E - acv.j) < 10) {
                    n();
                }
            }
        }
        if (acv.c[4] || acv.c[6]) {
            n();
        }
        if (acv.g && Math.abs(acv.k - acv.D) <= 10 && Math.abs(acv.j - acv.E) <= 10) {
            if (acv.a(this.N - 5, this.O, 30, 35)) {
                this.p = true;
                acv.c[4] = true;
            }
            if (acv.a(this.N + 104, this.O, 30, 35)) {
                this.p = true;
                acv.c[6] = true;
            }
        }
        if (this.p) {
            if (acv.b(8)) {
                this.p = false;
                v();
                acv.e[8] = false;
                if (v[u] == 1) {
                    this.c = 0;
                }
            } else if (!acv.b(4)) {
                acv.b(6);
            }
        } else if (v[u] != 26 && q == 0 && this.d != 0 && this.c / this.d == 0 && acv.b(2) && v[u] != 32) {
            this.p = true;
            this.k = null;
        }
        if (acv.a(this.N + this.U, this.O + this.V, this.a, this.b)) {
            if (v[u] == 26 && acv.g) {
                int length = this.aA.length;
                for (int i4 = 0; i4 < length; i4++) {
                    if (acv.a(((this.N + this.U) + this.aA[i4][0]) - 3, ((this.O + this.V) + this.aA[i4][1]) - 3, 23, 23)) {
                        acv.g = false;
                        this.c = i4;
                        if (this.P != 1) {
                            this.P = 1;
                            this.d = 5;
                            ai = 0;
                            r = 0;
                            q = 0;
                            s = 0;
                        }
                    }
                }
            }
            if (v[u] == 32) {
                if (acv.k < this.O + this.V + this.aA[1][1] || acv.k > this.aA[1][1] + 65 + this.O + this.V) {
                    if (acv.a(this.U + this.N, ((this.O + this.V) + (4 * this.f)) - 5, 120, 20)) {
                        acv.g = false;
                        this.c = (((acv.k - (((this.O + this.V) + (4 * this.f)) - 5)) / this.f) * 6) + ((acv.j - ((this.U + this.N) + 5)) / 20) + 6;
                        if (this.c < 6) {
                            this.c = 6;
                        } else if (this.c > 11) {
                            this.c = 11;
                        }
                        if (this.P != 1) {
                            this.P = 1;
                            this.d = 6;
                            ai = 0;
                            r = 0;
                            q = 0;
                            s = 0;
                        }
                        y();
                    }
                } else if (acv.g) {
                    int length2 = this.aA.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        if (acv.a(((this.N + this.U) + this.aA[i5][0]) - 3, ((this.O + this.V) + this.aA[i5][1]) - 3, 23, 23)) {
                            acv.g = false;
                            this.c = i5;
                            if (this.P != 1) {
                                this.P = 1;
                                this.d = 5;
                                ai = 0;
                                r = 0;
                                q = 0;
                                s = 0;
                            }
                            y();
                        }
                    }
                }
            }
            if (acv.f && v[u] != 1 && !this.i) {
                if (!this.af) {
                    this.ag = q;
                    this.ah = s;
                    this.af = true;
                    int i6 = ((ai + acv.k) - (this.O + this.V)) / this.f;
                    int i7 = ((r + acv.j) - (this.N + this.U)) / this.e;
                    if (v[u] != 3) {
                        z = v[u] != 32;
                        v();
                        if (i6 == 5 && this.P != 5 && v[u] == 26) {
                            this.c = 3;
                            b(1, false);
                        } else if (i6 != 4 && (v[u] == 21 || v[u] == 25)) {
                            int i8 = i7;
                            if (i8 <= 0 || i8 >= 5) {
                                if (i8 == 5) {
                                    i8 = 2;
                                }
                                this.c = (i6 * this.d) + i8;
                            } else {
                                this.c = 1;
                            }
                        } else if (i6 == 5 && this.P != 5 && v[u] == 32) {
                            this.c = 3;
                            b(1, true);
                        } else {
                            if ((v[u] == 21 || v[u] == 25) && i6 == 4 && this.c / this.d != 4) {
                                this.c = 10;
                                e(1);
                            }
                            if (v[u] != 32) {
                                this.c = (i6 * this.d) + i7;
                            }
                        }
                    }
                }
                this.aO = true;
                this.aN = true;
                ai = this.ag + (acv.D - acv.k);
                if (v[u] != 32 || acv.k >= this.aA[1][1] + 70 + this.O + this.V) {
                    r = this.ah + (acv.E - acv.j);
                }
                if (ai < -10) {
                    ai = -10;
                }
                if (ai > al + 10) {
                    ai = al + 10;
                }
                if (r < -10) {
                    r = -10;
                }
                if (r > t + 10) {
                    r = t + 10;
                }
            }
            if (acv.g) {
                this.F = -20;
                this.p = false;
                acv.g = false;
                this.af = false;
                if (v[u] != 1) {
                    if (v[u] == 3) {
                        int i9 = ((r + acv.j) - (this.N + this.U)) / this.e;
                        int length3 = i9;
                        if (i9 < 0) {
                            length3 = 0;
                        } else if (length3 > qz.k[acv.s.t.aP].length - 1) {
                            length3 = qz.k[acv.s.t.aP].length - 1;
                        }
                        if (this.c != length3) {
                            this.c = length3;
                        } else {
                            v();
                            if (this.k != null) {
                                this.k.b.a();
                            }
                        }
                    } else if (v[u] != 32) {
                        v();
                        if (this.k != null) {
                            this.k.b.a();
                        }
                    } else if (acv.k >= this.aA[1][1] + 90 + this.O + this.V && Math.abs(acv.E - acv.j) <= 10) {
                        int i10 = ((ai + acv.k) - (this.O + this.V)) / this.f;
                        int i11 = ((r + acv.j) - (this.N + this.U)) / this.e;
                        this.d = this.z.size() + this.x.size();
                        if (this.d < 6) {
                            this.d = 6;
                        }
                        this.P = 5;
                        int i12 = (this.d * 20) - (this.a - 8);
                        t = i12;
                        if (i12 < 0) {
                            t = 0;
                        }
                        this.c = ((i10 - 1) * this.d) + i11;
                        if (this.k != null) {
                            this.k.b.a();
                        }
                    }
                } else if (acv.j >= this.N + 33 && acv.j <= this.N + 53) {
                    this.c = 4;
                    if (Math.abs(acv.D - acv.k) < 10 && Math.abs(acv.E - acv.j) < 10) {
                        v();
                        if (this.k != null) {
                            this.k.b.a();
                        }
                    }
                } else if (acv.j > this.N + 80 && acv.j <= this.N + 96) {
                    this.c = 1;
                    if (Math.abs(acv.D - acv.k) < 10 && Math.abs(acv.E - acv.j) < 10) {
                        v();
                        if (this.k != null) {
                            this.k.b.a();
                        }
                    }
                } else if (acv.j > this.N && acv.j <= this.N + 30) {
                    this.c = (((acv.k - (this.O + this.V)) / this.f) * this.d) + ((acv.j - (this.N + this.U)) / this.e);
                    if (this.c > 12) {
                        this.c = 12;
                    }
                    if (Math.abs(acv.D - acv.k) < 10 && Math.abs(acv.E - acv.j) < 10) {
                        v();
                        if (this.k != null) {
                            this.k.b.a();
                        }
                    }
                } else if (acv.j > this.N + 100 && acv.j <= this.N + 120) {
                    this.c = (((acv.k - (this.O + this.V)) / this.f) * this.d) + ((acv.j - (this.N + this.U)) / this.e) + 1;
                    if (this.c > 14) {
                        this.c = 14;
                    }
                    if (Math.abs(acv.D - acv.k) < 10 && Math.abs(acv.E - acv.j) < 10) {
                        v();
                        if (this.k != null) {
                            this.k.b.a();
                        }
                    }
                }
            }
        } else {
            this.af = false;
            if (v[u] == 3 && !this.aN && acv.a(this.N + this.U, this.O + this.V + 30, this.a, 65)) {
                if (acv.f) {
                    if (!this.aO) {
                        this.ag = q;
                        this.aO = true;
                        v();
                    }
                    int i13 = this.ag + (acv.D - acv.k);
                    ai = i13;
                    if (i13 < -10) {
                        ai = -10;
                    }
                    if (ai > al + 10) {
                        ai = al + 10;
                    }
                }
                if (acv.g) {
                    acv.g = false;
                    this.aO = false;
                }
            }
        }
        if (!acv.f) {
            this.aN = false;
        }
        if (acv.b(2)) {
            this.F = -20;
            if (v[u] == 32) {
                b(-1, true);
            } else if (v[u] == 26) {
                b(-1, false);
            } else {
                if (v[u] == 8) {
                    d(-1);
                } else if (v[u] == 21 || v[u] == 25) {
                    e(-1);
                }
                if (v[u] == 1) {
                    this.c = new byte[]{0, 4, 2, 0, 12, 2, 3, 2, 5, 6, 6, 8, 9, 9, 11}[this.c];
                    z = true;
                    v();
                } else if (this.c / this.d > 0) {
                    z = true;
                    this.c -= this.d;
                    v();
                }
            }
        } else if (acv.b(4)) {
            if (v[u] == 32) {
                this.c--;
                z = true;
                if (this.c < 0) {
                    this.c = 0;
                }
                if (this.c == 5) {
                    this.c = 6;
                }
                if (this.c > 12 && this.c < this.c % this.d) {
                    this.c = (this.P * this.d) - 1;
                }
            } else if (v[u] == 1) {
                z = true;
                this.c = new byte[]{0, 4, 1, 3, 12, 1, 6, 6, 1, 9, 9, 1, 12, 12, 1}[this.c];
                v();
            } else if (this.d > 1 && this.c % this.d > 0) {
                if ((v[u] != 22 && v[u] != 23) || !c(-1)) {
                    z = true;
                }
                this.c--;
                v();
            }
        } else if (acv.b(6)) {
            if (v[u] == 32) {
                this.c++;
                z = true;
                if (this.c == 12) {
                    this.c = 11;
                }
                if (this.c == 5) {
                    this.c = 4;
                }
                if (this.c > 12 && this.c > (this.P * this.d) - 1) {
                    this.c = (this.P - 1) * this.d;
                }
            } else if (v[u] == 1) {
                z = true;
                this.c = new byte[]{4, 2, 2, 4, 1, 5, 4, 4, 8, 4, 9, 11, 4, 12, 14}[this.c];
                v();
            } else if (this.d > 1 && this.c < (this.P * this.d) - 1) {
                if ((v[u] != 22 && v[u] != 23) || !c(1)) {
                    z = true;
                }
                this.c++;
                v();
            }
        } else if (acv.b(8)) {
            this.F = -20;
            if (v[u] == 32) {
                b(1, true);
            } else if (v[u] == 26) {
                b(1, false);
            } else {
                if (v[u] == 8) {
                    d(1);
                }
                if (v[u] == 1) {
                    this.c = new byte[]{3, 2, 5, 6, 1, 8, 9, 2, 11, 12, 14, 14, 4, 13, 14}[this.c];
                    z = true;
                    v();
                } else if (this.c / this.d < this.P - 1) {
                    if (v[u] == 21 || v[u] == 25) {
                        e(1);
                    }
                    z = true;
                    this.c += this.d;
                    v();
                }
            }
        }
        if (this.g.size() == 0 && v[u] != 22 && v[u] != 23) {
            if (acv.e[2]) {
                z = false;
                int i14 = ai - 10;
                ai = i14;
                if (i14 < 0) {
                    ai = 0;
                }
            } else if (acv.e[8]) {
                z = false;
                int i15 = ai + 10;
                ai = i15;
                if (i15 > al) {
                    ai = al;
                }
            }
        }
        if (z) {
            int i16 = ((this.c / this.d) * this.f) - (this.b / 2);
            ai = i16;
            if (i16 < 0) {
                ai = 0;
            }
            if (ai > al) {
                ai = al;
            }
            if (v[u] != 32 || this.c > 4) {
                r = ((this.c % this.d) * this.e) - (this.a / 2);
            }
            if (r < 0) {
                r = 0;
            }
            if (r > t) {
                r = t;
            }
        }
        super.c();
    }

    private void q() {
        this.z = new Vector();
        int size = this.B.size();
        for (int i = 0; i < size; i++) {
            ql qlVar = (ql) this.B.elementAt(i);
            yc ycVarB = yi.b((int) qlVar.r);
            if ((ycVarB.c == 14 || ycVarB.c == 15 || ycVarB.c == 16 || ycVarB.c == 17 || ycVarB.c == 18) && qlVar.K == 0) {
                this.z.addElement(qlVar);
            }
        }
    }

    private Vector r() {
        Vector vector = new Vector();
        int i = 0;
        int length = acv.s.aY.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2;
            if (acv.s.aY[i2].a > 0) {
                vector.addElement(new ry(this, "", new sa(this), i3, i));
                i++;
            }
        }
        int length2 = acv.s.aZ.length;
        for (int i4 = 0; i4 < length2; i4++) {
            int i5 = i4;
            if (acv.s.aZ[i4].a > 0) {
                vector.addElement(new sj(this, "", new sg(this), i5, i));
                i++;
            }
        }
        return vector;
    }

    protected final void f() {
        if (this.y.size() == 0) {
            return;
        }
        Vector vector = null;
        byte[][] bArr = new byte[vector.size()][6];
        int size = this.y.size();
        for (int i = 0; i < size; i++) {
            gz gzVar = (gz) this.y.elementAt(i);
            Vector vector2 = null;
            int size2 = vector2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                Vector vector3 = null;
                int i3 = gzVar.a - ((kq) vector3.elementAt(i2)).b;
                if (i3 <= 5) {
                    bArr[i2][i3] = (byte) gzVar.c;
                    break;
                }
                i2++;
            }
        }
        acv.b("Bạn có muốn hoàn thành không ?", new si(this, bArr));
    }

    protected final void g() {
        boolean z = this.c / this.d < 2;
        gz gzVar = null;
        if (z) {
            if (this.c < this.y.size()) {
                gzVar = (gz) this.y.elementAt(this.c);
            }
        } else if (this.c % this.d < this.x.size()) {
            gzVar = (gz) this.x.elementAt(this.c % this.d);
        }
        if (gzVar == null) {
            return;
        }
        gz gzVar2 = gzVar;
        int i = ((this.c % this.d) * this.e) - s;
        int i2 = (this.c / this.d) * this.e;
        short s2 = gzVar.a;
        Vector vector = new Vector();
        vector.addElement(new s(!z ? "Bỏ vào" : "Lấy ra", new sl(this, z, gzVar2)));
        vector.addElement(new s("Thông tin", new sk(this, s2, i, i2)));
        acv.u.a(vector, 2);
    }

    public final void h() {
        int size = A.aU.size();
        for (int i = 0; i < size; i++) {
            yi.b((int) ((ql) A.aU.elementAt(i)).r);
        }
    }

    private s a(gz gzVar, int i, int i2) {
        return new s("Thông tin", new sr(this, gzVar, i, i2));
    }

    private Vector s() {
        Vector vector = new Vector();
        int size = this.w.size();
        for (int i = 0; i < size; i++) {
            int i2 = i;
            vector.addElement(new sw(this, "", new sx(this, i2), i2));
        }
        return vector;
    }

    private void a(boolean z, int i, int i2) {
        this.x.removeAllElements();
        Vector vector = i2 == 0 ? sc.g : sc.h;
        Vector vector2 = vector;
        int size = vector.size();
        for (int i3 = 0; i3 < size; i3++) {
            gz gzVar = (gz) vector2.elementAt(i3);
            xv xvVarA = yi.a(gzVar.a);
            if (z) {
                if (xvVarA.i == i) {
                    this.x.addElement(gzVar);
                }
            } else if (xvVarA.h == i) {
                this.x.addElement(gzVar);
            }
        }
        if (this.x.size() == 0) {
            acv.a("Không có nguyên liệu.", new ta(this));
        }
    }

    private void t() {
        this.j = new s(v[u] == 21 ? "Đập" : "Xong", new sz(this));
    }

    public final void i() throws IOException {
        int i = this.c / this.d;
        int i2 = this.c % this.d;
        if (i != 4) {
            if (i2 == 1) {
                a(((ql) this.B.elementAt(this.aL)).a(this.o), 50, 2 * this.e);
                return;
            }
            xv xvVarA = yi.a(((dq) sc.f.elementAt((i << 1) + (i2 / 2))).b);
            a(new StringBuffer(String.valueOf(ql.a(xvVarA.j, "0"))).append(ql.a(xvVarA.k, "0")).toString(), i2 * 50, i * this.e);
            return;
        }
        if (i2 < this.B.size()) {
            a((ql) this.B.elementAt(i2), this.o, i2 * this.e, 4 * this.e);
            return;
        }
        int size = this.x.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == i2 - this.B.size()) {
                xv xvVarA2 = yi.a(((gz) this.x.elementAt(i3)).a);
                a(new StringBuffer(String.valueOf(ql.a(xvVarA2.j, "0"))).append(ql.a(xvVarA2.k, "0")).toString(), (i2 * this.e) - s, 4 * this.e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean u() {
        byte[] bArr = {new byte[]{4, 5}, new byte[]{4, 5}, new byte[]{4, 5, 6, 7}, new byte[]{4, 5}, new byte[]{4, 5}};
        int length = bArr[acv.s.t.aP].length;
        for (int i = 0; i < length; i++) {
            if (this.c == bArr[acv.s.t.aP][i]) {
                return true;
            }
        }
        return false;
    }

    protected final void a(int i, boolean z) {
        Vector vector = new Vector();
        for (int i2 = 0; i2 < 3; i2++) {
            vector.addElement(new s(new StringBuffer("Phím số ").append(1 + (i2 << 1)).toString(), new tr(this, i2, i, z)));
        }
        acv.u.a(vector, 2);
    }

    public final void a(sc scVar, vh vhVar, int i, boolean z) throws IOException {
        Vector vector = new Vector();
        if (z) {
            vector.addElement(new s("Cho mình", new to(this, scVar, i)));
            vector.addElement(new s("Cho bạn", new tv(this, vhVar, i)));
        } else {
            go.a().a(scVar.cH, (byte) 0, (byte) i, (short) 0);
        }
        acv.u.a(vector, 2);
    }

    private void v() {
        this.aM = null;
        switch (v[u]) {
            case 1:
                this.k = new s("", new tu(this));
                break;
            case 2:
                this.k = new s("", new tw(this));
                break;
            case 3:
                int length = ((acv.s.t.i(this.c).length + 1) * 12) - 72;
                al = length;
                if (length < 0) {
                    al = 0;
                }
                this.k = new s("", new uc(this));
                break;
            case 4:
                this.aM = new String[17];
                sc scVar = acv.s.t;
                this.aM[0] = new StringBuffer("Nhân vật: ").append(scVar.an).toString();
                this.aM[1] = new StringBuffer("Level: ").append((int) scVar.N).append("+").append(scVar.R()).toString();
                this.aM[2] = new StringBuffer("HP: ").append(scVar.v).append("/").append(scVar.w).toString();
                this.aM[3] = new StringBuffer("MP: ").append(scVar.bA).append("/").append(scVar.bz).toString();
                this.aM[4] = new StringBuffer("Tấn công: ").append(scVar.H()).toString();
                this.aM[5] = new StringBuffer("Thủ vật lý: ").append(scVar.L).toString();
                this.aM[6] = new StringBuffer("Thủ ma pháp: ").append(scVar.M).toString();
                this.aM[7] = new StringBuffer("Chính xác: ").append((int) scVar.E).toString();
                this.aM[8] = new StringBuffer("Né tránh: ").append((int) scVar.F).toString();
                this.aM[9] = new StringBuffer("Bạo kích: ").append(scVar.bY > 0 ? new StringBuffer(String.valueOf(scVar.bY / 10)).append(".").append(scVar.bY % 10).toString() : "0").append("%").toString();
                this.aM[10] = new StringBuffer("Chí mạng: ").append((int) scVar.G).toString();
                this.aM[11] = new StringBuffer("Cống hiến: ").append(scVar.cB).append(" điểm.").toString();
                this.aM[12] = new StringBuffer("Liên trảm: ").append(scVar.ca).append(" điểm.").toString();
                this.aM[13] = new StringBuffer("Công trạng: ").append(scVar.bZ).append(" điểm.").toString();
                this.aM[14] = new StringBuffer("Điểm hoạt động: ").append(scVar.cb).append(" điểm.").toString();
                this.aM[15] = new StringBuffer("Điểm đấu trường: ").append(scVar.cC).append(" điểm.").toString();
                this.aM[16] = scVar.cD.equals("") ? "Độc thân" : scVar.cD;
                this.P = this.aM.length + 1;
                p();
                break;
            case 5:
                this.k = new s("", new ua(this));
                break;
            case 6:
                this.k = new s("", new ue(this));
                break;
            case 7:
                this.ad = new Vector();
                Vector vector = (Vector) abj.A.elementAt(acv.s.t.aP);
                byte b = hw.aT[((bt) vector.elementAt(this.c)).c];
                this.ad.addElement(new StringBuffer("`").append(((bt) vector.elementAt(this.c)).a).toString());
                if (b == -1) {
                    this.ad.addElement(new StringBuffer("`Phí: ").append(((bt) vector.elementAt(this.c)).d).append(" xu").toString());
                }
                for (String str : d.h.a(((bt) vector.elementAt(this.c)).b, 130)) {
                    this.ad.addElement(str);
                }
                a(114, 30, vector.size(), 1, 23, 20);
                int size = (this.ad.size() * 12) - 72;
                al = size;
                if (size < 0) {
                    al = 0;
                }
                this.k = new s("", new ud(this, vector));
                break;
            case 8:
                break;
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 24:
            default:
                int i = this.c + (v[u] == 0 ? 0 * this.aK : 0);
                this.k = null;
                if (!this.p && i < this.g.size()) {
                    this.k = (s) this.g.elementAt(i);
                    break;
                }
                break;
            case 21:
            case 25:
                this.k = new s("", new uf(this));
                break;
            case 22:
            case 23:
                this.k = new s("", new sy(this));
                break;
            case 26:
                break;
            case 27:
                break;
            case 28:
                w();
                break;
            case 29:
                break;
            case 30:
                break;
            case 31:
                this.k = new s("", new uj(this));
                break;
            case 32:
                break;
        }
    }

    private void w() {
        int i = this.c % this.d;
        if (this.c / this.d == 1) {
            int size = this.y.size() / 2;
            int i2 = size;
            if (size < 6) {
                i2 = 6;
            }
            this.d = i2;
            if (this.d < 6) {
                this.d = 6;
            }
            if (i >= this.d) {
                i = this.d - 1;
            }
            this.c = this.d + i;
        } else if (this.c / this.d == 2) {
            this.d = this.x.size();
            if (this.d < 6) {
                this.d = 6;
            }
            if (i >= this.d) {
                i = this.d - 1;
            }
            this.c = (2 * this.d) + i;
        }
        p();
        if (s > t) {
            int i3 = t;
            r = i3;
            s = i3;
        }
    }

    protected final void j() {
        if (this.i) {
            n();
            return;
        }
        if ((this.c / this.d) + 1 != this.P) {
            Vector vector = new Vector();
            Object objElementAt = null;
            int i = this.c % this.d;
            if (i <= 2) {
                int i2 = ((this.c / this.d) * 3) + i;
                Vector vector2 = acv.s.t.j;
                if (i2 < vector2.size()) {
                    Object objElementAt2 = vector2.elementAt(i2);
                    objElementAt = objElementAt2;
                    vector.addElement(new s("Hủy", new yk(this, vector2, i2, objElementAt2)));
                }
            } else {
                int i3 = ((this.c / this.d) * 3) + (i - 3);
                if (i3 < acv.s.t.k.size()) {
                    objElementAt = acv.s.t.k.elementAt(i3);
                }
            }
            if (objElementAt != null) {
                vector.addElement(new s("Thông tin", new ym(this, objElementAt, i * 18, (this.c / this.d) * 18)));
            }
            acv.u.a(vector, 3);
            return;
        }
        Vector vector3 = new Vector();
        if (this.c % this.d < this.B.size()) {
            boolean z = false;
            ql qlVar = (ql) this.B.elementAt(this.c % this.d);
            Vector vector4 = acv.s.t.j;
            int size = vector4.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                if ((vector4.elementAt(i4) instanceof ql) && ((ql) vector4.elementAt(i4)).i == qlVar.i) {
                    z = true;
                    break;
                }
                i4++;
            }
            if (!z) {
                vector3.addElement(new s("Giao dịch", new ui(this, qlVar)));
            }
            vector3.addElement(new s("Thông tin", new yf(this, qlVar)));
        } else {
            int size2 = (this.c % this.d) - this.B.size();
            int i5 = 0;
            int length = sc.l.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                int i7 = i6;
                if (sc.l[i6].a - sc.l[i6].b > 0 && sc.l[i6].f) {
                    int i8 = i5;
                    if (i5 == size2) {
                        vector3.addElement(new s("Giao dịch", new yd(this, i7)));
                        vector3.addElement(new s("Thông tin", new yl(this, i7, i8)));
                        break;
                    }
                    i5++;
                }
                i6++;
            }
        }
        acv.u.a(vector3, 3);
    }

    protected final void k() {
    }

    protected final void l() {
        if (hw.bx.size() > 0) {
            sc scVar = acv.s.t;
            Vector vector = new Vector();
            if (scVar.cH == scVar.cK) {
                vector.addElement(new s("Đuổi", new yo(this)));
                vector.addElement(new s("Giải tán", new yn(this)));
            } else {
                vector.addElement(new s("Rời nhóm", new yq(this)));
            }
            acv.u.a(vector, 2);
        }
    }

    private void b(int i, boolean z) {
        if (i == -1) {
            if (this.P != 1) {
                this.P = 1;
                this.c = 6;
                this.d = 5;
                ai = 0;
                r = 0;
                q = 0;
                s = 0;
                return;
            }
            if (this.c == 2) {
                this.c = 0;
                return;
            }
            if (this.c == 3) {
                this.c = 2;
                return;
            }
            if (this.c == 4) {
                this.c = 1;
                return;
            } else {
                if (this.c < 6 || this.c >= 12) {
                    return;
                }
                this.c = 4;
                return;
            }
        }
        if (this.c != 3 && this.c != 4) {
            if (this.c == 2) {
                this.c = 3;
                return;
            }
            if (this.c == 0) {
                this.c = 2;
                return;
            }
            if (this.c == 1) {
                this.c = 4;
                return;
            } else {
                if (this.c < 6 || this.c >= 12) {
                    return;
                }
                b(-1);
                return;
            }
        }
        if (z) {
            this.c = 6;
            this.d = 6;
            ai = 0;
            r = 0;
            q = 0;
            s = 0;
            return;
        }
        this.d = this.x.size();
        if (this.d < 6) {
            this.d = 6;
        }
        this.P = 5;
        this.c = (this.P - 1) * this.d;
        int i2 = (this.d * 20) - (this.a - 8);
        t = i2;
        if (i2 < 0) {
            t = 0;
        }
        ai = 0;
        r = 0;
        q = 0;
        s = 0;
    }

    private boolean c(int i) {
        int i2 = q;
        int size = v[u] == 22 ? hw.by.size() : this.w.size();
        if (this.B.size() + sc.g.size() < size) {
            this.P = (size / 3) + 1;
        } else {
            this.P = ((this.B.size() + sc.g.size()) / 3) + 1;
        }
        if (this.P < 5) {
            this.P = 5;
        }
        if ((this.c % this.d != 2 || i != 1) && (this.c % this.d != 3 || i != -1)) {
            int i3 = (this.P * this.e) - this.b;
            al = i3;
            if (i3 >= 0) {
                return false;
            }
            al = 0;
            return false;
        }
        if (i == -1) {
            al = ((((this.B.size() + sc.g.size()) / 3) + 1) * this.e) - this.b;
        } else {
            al = (((size / 3) + 1) * this.e) - this.b;
        }
        if (al < 0) {
            al = 0;
        }
        int i4 = (this.c / this.d) - (q / this.e);
        int i5 = this.aP;
        ai = i5;
        q = i5;
        this.c = (((q / this.e) + i4) * this.d) + (this.c % this.d);
        this.aP = i2;
        return true;
    }

    private void d(int i) {
        int i2 = (this.c % this.d) - (s / 18);
        int i3 = i2;
        if (i2 < 0) {
            i3 = 0;
        }
        int i4 = this.c / this.d;
        if ((this.c / this.d) + 2 == this.P && i == 1) {
            int i5 = 0;
            for (int i6 = 0; i6 < sc.l.length; i6++) {
                if (sc.l[i6].a - sc.l[i6].b > 0 && sc.l[i6].f) {
                    i5++;
                }
            }
            this.d = this.B.size() + i5;
            if (this.d < 6) {
                this.d = 6;
            }
            t = (this.d * 18) - this.a;
        } else {
            this.d = 6;
            t = 0;
        }
        if (i3 >= this.d) {
            i3 = this.d - 1;
        }
        this.c = (i4 * this.d) + i3;
        ai = 0;
        r = 0;
        q = 0;
        s = 0;
    }

    private void e(int i) {
        int i2 = (this.c % this.d) - (s / 20);
        int i3 = i2;
        if (i2 < 0) {
            i3 = 0;
        }
        int i4 = this.c / this.d;
        if (i4 + 2 == 5 && i == 1) {
            this.d = this.B.size() + this.x.size();
            if (this.d < 6) {
                this.d = 6;
            }
            int i5 = ((this.d * 20) - this.a) + 6;
            t = i5;
            if (i5 < 0) {
                t = 0;
            }
        } else {
            this.d = 3;
            t = 0;
        }
        if (i3 >= this.d) {
            i3 = this.d - 1;
        }
        this.c = (i4 * this.d) + i3;
        ai = 0;
        r = 0;
        q = 0;
        s = 0;
    }

    @Override // defpackage.aae
    public final void d() throws NumberFormatException, IOException {
        acv.s.d();
        if (q != ai) {
            ak = (ai - q) << 2;
            aj += ak;
            q += aj >> 4;
            aj &= 15;
        }
        if (s != r) {
            au = (r - s) << 2;
            at += au;
            s += at >> 4;
            at &= 15;
        }
        if (Math.abs(ai - q) < 15 && q < 0) {
            ai = 0;
        }
        if (Math.abs(ai - q) < 10 && q > al) {
            ai = al;
        }
        if (0 != av) {
            int i = av + ((0 - av) / 2);
            av = i;
            if (yg.d(i) <= 1) {
                av = 0;
            }
        }
        if (ap != am) {
            ar = (am - ap) << 2;
            aq += ar;
            ap += aq >> 4;
            aq &= 15;
        }
        if (v[u] == 31 && A != null && A.aZ != null && acv.l % A.aR == 0) {
            this.Y++;
            if (this.Y > this.X[A.bq == 3 ? (char) 0 : (char) 1].length - 1) {
                this.Y = 0;
            }
        }
        if (acv.u.a) {
            n();
        }
        if (v[u] != 0 || this.g == null || this.g.size() <= 0) {
            return;
        }
        this.aG = acv.s.t.e - 1;
        if (this.aG <= 0) {
            this.aG = 0;
        }
        this.aH = this.g.size() % this.aK;
        this.aI = this.g.size();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        acv.s.a(graphics);
        graphics.translate(this.N, this.O);
        yi.a(graphics, -10, -10);
        if (this.ae) {
            int i = acv.n < 196 ? 126 : 139;
            d.i[0].a(graphics, new StringBuffer(String.valueOf(acv.s.t.bs)).append("$").toString(), 122, i, 1);
            d.i[1].a(graphics, new StringBuffer(String.valueOf(acv.s.t.aW)).append("l").toString(), 5, i, 0);
            if (acv.s.t.aX > -1) {
                if (acv.n > 190) {
                    d.i[1].a(graphics, new StringBuffer(String.valueOf(acv.s.t.aX)).append("lk").toString(), 63, 130, 2);
                } else {
                    d.i[1].a(graphics, new StringBuffer(String.valueOf(acv.s.t.aX)).append("lk").toString(), 5, 28, 0);
                }
            }
        }
        graphics.drawImage(yi.D, 6 - aC, 18, 3);
        graphics.drawRegion(yi.D, 0, 0, 11, 7, 2, 122 + aB, 19, 3);
        if (aC > 0) {
            aC = (byte) (aC - 1);
        }
        if (aB > 0) {
            aB = (byte) (aB - 1);
        }
        graphics.setColor(7961465);
        graphics.fillRect(21, 11, 88, 16);
        graphics.fillRect(20, 12, 90, 14);
        graphics.setColor(this.p ? 30611 : 2368548);
        graphics.fillRect(21, 12, 88, 14);
        graphics.setClip(21, 11, 88, 16);
        graphics.translate(-av, 0);
        int iA = d.j[0].a(this.ab);
        if (iA > 88) {
            this.I -= this.J;
            if (yg.d(this.I) > ((iA - 88) / 2) + 5) {
                this.J = -this.J;
            }
        }
        d.j[0].a(graphics, K, 66 + this.I, 12, 2);
        if (av != 0) {
            d.j[0].a(graphics, this.ac, 66 + (100 * aw), 12, 2);
        }
        graphics.translate(av, 0);
        graphics.translate(this.U, this.V);
        graphics.setClip(-100, -100, 300, 300);
        graphics.setClip(0, 0, (this.d * this.e) + 1, (5 * this.f) + 1);
        graphics.translate(0, -q);
        int i2 = q / this.f;
        int i3 = i2;
        if (i2 < 0) {
            i3 = 0;
        }
        int i4 = i3 + (this.a / this.f);
        if (v[u] == 0 && i4 > this.aK) {
            i4 = this.aK;
        }
        for (int i5 = i3; i5 < i4; i5++) {
            for (int i6 = 0; i6 < this.d; i6++) {
                int i7 = i6 * this.e;
                int i8 = i5 * this.f;
                graphics.setColor(6513507);
                graphics.drawRect(i7, i8, this.e, this.f);
                graphics.setColor(8684162);
                graphics.drawRect(i7 + 1, i8 + 1, this.e - 2, this.f - 2);
            }
        }
        if (!this.p) {
            graphics.setColor(10595790);
            graphics.fillRect(((this.c % this.d) * this.e) + 1, ((this.c / this.d) * this.f) + 1, this.e - 2, this.f - 2);
        }
        c(graphics);
        if (this.i) {
            acv.a(graphics);
            b(graphics);
        }
        super.a(graphics);
    }

    private int x() {
        int i = -1;
        for (int i2 = 0; i2 < this.az.length; i2++) {
            if (this.az[i2] == null) {
                i++;
            }
        }
        return i;
    }

    public final void b(int i) {
        this.d = this.z.size() + this.x.size();
        if (this.d < 6) {
            this.d = 6;
        }
        this.P = 5;
        if (i == -1) {
            this.c = (this.P - 1) * this.d;
        } else {
            this.c -= this.P;
            if (this.c > (this.P * this.d) - 1) {
                this.c = (this.P * this.d) - 1;
            }
            if (this.c < (this.P - 1) * this.d) {
                this.c = (this.P - 1) * this.d;
            }
            int i2 = ((this.c % this.d) * this.e) - (this.a / 2);
            r = i2;
            if (i2 < 0) {
                r = 0;
            }
            if (r > t) {
                r = t;
            }
            s = r;
        }
        int i3 = (this.d * 20) - (this.a - 8);
        t = i3;
        if (i3 < 0) {
            t = 0;
        }
        if (i == -1) {
            ai = 0;
            r = 0;
            q = 0;
            s = 0;
        }
    }

    public final void m() throws IOException {
        a((ql) this.z.elementAt(this.c % this.d), false, ((this.c % this.d) * 20) + 4, 86);
    }

    private void y() {
        ql qlVar;
        gz gzVar;
        if (this.i) {
            return;
        }
        Vector vector = new Vector();
        if (this.P != 1) {
            if (this.c % this.d >= 0 && this.c % this.d < this.z.size()) {
                ql qlVar2 = (ql) this.z.elementAt(this.c % this.d);
                if (x() > -1) {
                    vector.addElement(new s("Bỏ vào", new yp(this, qlVar2)));
                }
                vector.addElement(new s("Thông tin ", new yr(this)));
            } else if ((this.c - this.z.size()) % this.d >= 0 && (this.c - this.z.size()) % this.d < this.x.size()) {
                gz gzVar2 = (gz) this.x.elementAt((this.c - this.z.size()) % this.d);
                vector.addElement(new s("Bỏ vào", new zc(this, gzVar2)));
                vector.addElement(a(gzVar2, ((this.c % this.d) * 20) + 4, 86));
            }
        } else if (this.c > 5) {
            if (this.c % 6 >= 0 && this.c % 6 < this.y.size() && (gzVar = (gz) this.y.elementAt(this.c % 6)) != null) {
                vector.addElement(new s("Lấy ra", new za(this, gzVar)));
            }
        } else if (this.c >= 0 && this.c < this.az.length && (qlVar = this.az[this.c]) != null) {
            vector.addElement(new s("Lấy ra", new zg(this, qlVar)));
        }
        acv.u.a(vector, 2);
    }

    final int a(boolean z) {
        int i = 0;
        if (z) {
            for (int i2 = 0; i2 < this.az.length; i2++) {
                if (this.az[i2] != null) {
                    i++;
                }
            }
        } else {
            int size = this.y.size();
            for (int i3 = 0; i3 < size; i3++) {
                i += ((gz) this.y.elementAt(i3)).c;
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    private static String f(int i) {
        Object Replace;
        String strReplace = "";
        if (i == 0 && abj.ba != null) {
            strReplace = abj.ba.a().replace((char) 194, (char) 226).replace((char) 212, (char) 244);
        }
        if (abj.bb != null && i == 1) {
            try {
                strReplace = abj.bb.a().replace((char) 194, (char) 226).replace((char) 212, (char) 244);
            } catch (Exception e) {
            }
        }
        if (abj.bc != null && (Replace = i) == 2) {
            try {
                Replace = abj.bc.a().replace((char) 194, (char) 226).replace((char) 212, (char) 244);
                strReplace = Replace;
            } catch (Exception e2) {
                Replace.printStackTrace();
            }
        }
        return strReplace;
    }

    private void b(Graphics graphics) {
        graphics.setColor(25695);
        graphics.fillRect(this.Q, this.R, this.S, this.T + (this.ay * 15));
        graphics.setColor(16774720);
        graphics.drawRect(this.Q, this.R, this.S - 1, (this.T - 1) + (this.ay * 15));
        int i = 0;
        graphics.setClip(this.Q, this.R, this.S, (this.T + (this.ay * 15)) - 2);
        graphics.translate(0, -ap);
        for (int i2 = 0; i2 < this.aa.length + this.ay; i2++) {
            if (i2 == 1 && this.aD != null && this.aD.length > 0) {
                for (int i3 = 0; i3 < this.aD.length; i3++) {
                    graphics.drawImage(yi.M, this.Q + 12 + (i3 * 20), this.R + 12 + i, 3);
                    if (this.aD[i3] != -1) {
                        yi.a(graphics, this.aD[i3], this.Q + 12 + (i3 * 20), this.R + 12 + i);
                    }
                }
                i += 18;
            }
            if (!this.aa[i2].equals("")) {
                byte bCharAt = (byte) (this.aa[i2].charAt(0) - '0');
                int i4 = 1;
                char cCharAt = this.aa[i2].charAt(0);
                if (!(cCharAt >= '0' && cCharAt <= '9')) {
                    bCharAt = 0;
                    i4 = 0;
                }
                d.j[bCharAt >= 6 ? (byte) 0 : bCharAt].a(graphics, this.aa[i2].substring(i4), this.Q + 4, this.R + 4 + i, 0);
                i += 15;
            }
        }
        if (this.ay < 0) {
            this.ay++;
        }
    }

    private void c(Graphics graphics) {
        s sVar;
        try {
            int i = (q / this.f) * this.d;
            int i2 = i;
            if (i < 0) {
                i2 = 0;
            }
            int i3 = i2 + (this.d * this.P);
            int i4 = i3;
            if (i3 > this.aK) {
                i4 = this.aK;
            }
            if ((0 * this.aK) + this.aK > this.aI) {
                i4 = this.aH;
            }
            for (int i5 = i2; i5 < i4; i5++) {
                int i6 = i5 + (0 * this.aK);
                if (i6 < this.g.size() && (sVar = (s) this.g.elementAt(i6)) != null) {
                    sVar.a(graphics, ((i5 % this.d) * this.e) + (this.e / 2), ((i5 / this.d) * this.f) + (this.f / 2));
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void n() {
        this.i = false;
        this.aD = null;
    }

    private void a(String str, int i, int i2) {
        if (this.i) {
            this.ay = 0;
            n();
            return;
        }
        this.i = true;
        String strReplace = str.replace((char) 194, (char) 226);
        this.S = 125;
        this.Q = (((i + this.N) + this.U) - (this.S / 2)) + 9;
        this.R = i2 + this.O + this.V + 18;
        this.aa = d.b.a(strReplace, this.S - 10);
        this.T = (this.aa.length * 15) + 8 + (this.aD != null ? 16 : 0);
        this.Q -= s;
        if (1 + this.Q + this.S > acv.m) {
            this.Q = (acv.m - this.S) - 1;
        } else if (1 + this.Q < 0) {
            this.Q = -1;
        }
        this.R -= q;
        if (this.ay == 0) {
            this.ay = -(this.aa.length - 1);
        }
        am = 0;
        ap = 0;
        as = 0;
        if (this.T > 100) {
            int i3 = this.T - 100;
            as = i3;
            if (i3 < 0) {
                as = 0;
            }
            this.T = 100;
        }
        if (this.R + this.T > acv.n - 20) {
            this.R = (acv.n - 20) - this.T;
        }
    }

    private Vector z() {
        Vector vector = new Vector();
        int i = 0;
        int size = this.B.size();
        for (int i2 = 0; i2 < size; i2++) {
            ql qlVar = (ql) this.B.elementAt(i2);
            vector.addElement(new zl(this, "", new zn(this, qlVar, i), qlVar));
            i++;
        }
        return vector;
    }

    protected final void a(short s2, int i, int i2) {
        xv xvVarA = yi.a(s2);
        String string = new StringBuffer(String.valueOf(ql.a(xvVarA.j, "0"))).append(ql.a(xvVarA.k, "0")).toString();
        if (this.o) {
            string = new StringBuffer(String.valueOf(string)).append(ql.a(new StringBuffer("Giá bán lại: ").append(xvVarA.r / 5).toString(), "0")).toString();
        }
        a(string, i, i2);
    }

    protected final void a(dq dqVar, int i, int i2) {
        xv xvVarA = yi.a(dqVar.b);
        String string = new StringBuffer(String.valueOf(ql.a(xvVarA.j, "0"))).append(ql.a(xvVarA.k, "0")).toString();
        if (this.o) {
            string = new StringBuffer(String.valueOf(string)).append(ql.a(new StringBuffer("Giá bán : ").append(dqVar.c).toString(), "0")).toString();
        }
        a(string, i, i2);
    }

    private void a(ql qlVar, boolean z, int i, int i2) throws IOException {
        this.aD = null;
        if (qlVar.J > 0) {
            this.aD = new byte[qlVar.J];
            for (int i3 = 0; i3 < qlVar.J; i3++) {
                this.aD[i3] = -1;
            }
            byte b = 0;
            int i4 = 0;
            while (true) {
                if (i4 >= qlVar.H.size()) {
                    break;
                }
                zu zuVar = (zu) qlVar.H.elementAt(i4);
                if (zuVar.a(false) == 3) {
                    for (int i5 = 0; i5 < qlVar.I; i5++) {
                        byte b2 = b;
                        b = (byte) (b2 + 1);
                        this.aD[b2] = yi.ad[zuVar.c() - 10];
                    }
                } else {
                    i4++;
                }
            }
        }
        a(qlVar.a(z), i, i2);
        if (qlVar.F) {
            return;
        }
        qlVar.F = true;
        go.a().a(qlVar.i, A == null ? acv.s.t.cH : A.cH);
    }

    private void a(Vector vector, int i) {
        this.g.removeAllElements();
        int i2 = 0;
        int size = vector.size();
        for (int i3 = 0; i3 < size; i3++) {
            ql qlVar = (ql) acv.s.z.elementAt(i3);
            if (yi.b((int) qlVar.r).c == i || i == -1) {
                int i4 = i2;
                i2++;
                this.g.addElement(new ve(this, "", new uy(this, qlVar, i4), qlVar));
            }
        }
    }

    private void g(int i) {
        this.j = new s("Mua", new wz(this, i));
    }

    private void b(Vector vector) {
        this.g.removeAllElements();
        int size = vector.size();
        for (int i = 0; i < size; i++) {
            xv xvVar = (xv) vector.elementAt(i);
            int i2 = i;
            if (xvVar.q) {
                this.g.addElement(new xb(this, "", new xg(this, xvVar, i2), xvVar));
            }
        }
    }

    private void A() {
        this.g.removeAllElements();
        int size = acv.s.z.size();
        for (int i = 0; i < size; i++) {
            ql qlVar = (ql) acv.s.z.elementAt(i);
            this.g.addElement(new xi(this, "", new xc(this, qlVar), qlVar));
        }
    }

    public final void o() throws IOException {
        if (this.h.size() > 0) {
            if (v[u] == 10) {
                go.a().a(this.h);
            } else if (v[u] == 19) {
                go.a().c(this.h);
            } else {
                go.a().b(this.h);
            }
            this.h.removeAllElements();
        }
        if (v[u] != 21 && v[u] != 25) {
            if (v[u] == 22) {
                acv.s.G.i();
                return;
            } else {
                if (v[u] == 8) {
                    acv.s.G.j((int) acv.s.t.cH);
                    acv.s.t.bJ = false;
                    return;
                }
                return;
            }
        }
        if (v[u] == 21) {
            go.a().f(-1);
        } else {
            go.a().s(-1);
        }
        int size = sc.f.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            gz gzVarA = gz.a(((dq) sc.f.elementAt(i)).b);
            if (gzVarA != null) {
                gzVarA.c++;
                break;
            }
            i++;
        }
        sc.f.removeAllElements();
        acv.s.t.bM = null;
        this.aL = -1;
    }

    private void B() {
        this.ax = new Vector();
        String strF = f(0);
        String strF2 = f(1);
        String strF3 = f(2);
        if (!strF.equals("")) {
            String[] strArrA = yg.a(strF, "|");
            this.ax.addElement(abj.ba.i);
            for (String str : strArrA) {
                this.ax.addElement(str);
            }
        }
        if (!strF2.equals("")) {
            String[] strArrA2 = yg.a(strF2, "|");
            this.ax.addElement(abj.bb.i);
            for (String str2 : strArrA2) {
                this.ax.addElement(str2);
            }
        }
        if (strF3.equals("")) {
            return;
        }
        String[] strArrA3 = yg.a(strF3, "|");
        this.ax.addElement(abj.bc.i);
        for (String str3 : strArrA3) {
            this.ax.addElement(str3);
        }
    }

    static void a(im imVar, String[] strArr) {
        imVar.aM = null;
    }

    static void a(im imVar, Vector vector) {
        imVar.ax = null;
    }

    static void a(im imVar) {
        Vector vector = new Vector();
        int i = imVar.c / imVar.d;
        int i2 = imVar.c % imVar.d;
        int i3 = (i << 1) + (i2 / 2);
        if ((i == 4 && (imVar.aL == -1 || i2 >= imVar.B.size())) || (i != 4 && ((i2 == 1 && imVar.aL != -1) || (i2 != 1 && i3 < sc.f.size())))) {
            vector.addElement(new s(i != 4 ? "Lấy ra" : "Bỏ vào", new tf(imVar, i, i2)));
        }
        if (i == 4 || ((i2 != 1 && i3 < sc.f.size()) || (imVar.aL != -1 && i2 == 1))) {
            vector.addElement(new s("Thông tin", new th(imVar)));
        }
        acv.u.a(vector, 3);
    }

    static void b(im imVar) {
        Vector vector = new Vector();
        if (imVar.P != 1) {
            if (imVar.c % imVar.d < imVar.x.size()) {
                gz gzVar = (gz) imVar.x.elementAt(imVar.c % imVar.d);
                vector.addElement(new s("Bỏ vào", new so(imVar, gzVar)));
                vector.addElement(imVar.a(gzVar, ((imVar.c % imVar.d) * 20) + 4, 86));
            }
        } else if (imVar.c < imVar.y.size()) {
            dq dqVar = (dq) imVar.y.elementAt(imVar.c);
            vector.addElement(new s("Lấy ra", new sm(imVar, dqVar)));
            gz gzVar2 = new gz();
            gzVar2.a = dqVar.b;
            vector.addElement(imVar.a(gzVar2, imVar.aA[imVar.c][0], imVar.aA[imVar.c][1]));
        }
        acv.u.a(vector, 2);
    }

    static void c(im imVar) {
        imVar.y();
    }

    static void a(im imVar, gz gzVar) {
        gzVar.c--;
        if (gzVar.c <= 0) {
            imVar.y.removeElement(gzVar);
        }
        boolean z = false;
        int size = imVar.x.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            gz gzVar2 = (gz) imVar.x.elementAt(i);
            if (gzVar2.a == gzVar.a) {
                gzVar2.c++;
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            return;
        }
        gz gzVar3 = new gz(gzVar.a);
        gz.a(gzVar, gzVar3);
        gzVar3.c = 1;
        imVar.x.addElement(gzVar);
    }

    static void d(im imVar) {
        imVar.w();
    }

    static void a(im imVar, String str, int i, int i2) {
        imVar.a(str, i, i2);
    }

    static void a(im imVar, ql qlVar, boolean z, int i, int i2) throws IOException {
        imVar.a(qlVar, z, i, i2);
    }

    static void a(im imVar, int i) {
        imVar.aL = i;
    }

    static int e(im imVar) {
        return imVar.aL;
    }

    static void f(im imVar) throws IOException {
        int i = 0;
        if (imVar.c % 3 != 1) {
            int i2 = ((imVar.c / 3) << 1) + ((imVar.c % 3) - (imVar.c % 3 > 0 ? 1 : 0));
            int size = A.aU.size();
            for (int i3 = 0; i3 < size; i3++) {
                ql qlVar = (ql) A.aU.elementAt(i3);
                yc ycVarB = yi.b((int) qlVar.r);
                if (ycVarB.c == aQ[i2] || (aQ[i2] == -1 && ycVarB.c > 2 && ycVarB.c < 8)) {
                    i++;
                    if (i2 != 7 || i != 1) {
                        imVar.a(qlVar, false, aS[i2][0] + 5, aS[i2][1] - 2);
                        return;
                    }
                }
            }
            return;
        }
        if (A.bL && imVar.c != 4) {
            int i4 = ((imVar.c / 3) << 1) + ((imVar.c % 3) - (imVar.c % 3 > 0 ? 1 : 0));
            int size2 = A.aU.size();
            for (int i5 = 0; i5 < size2; i5++) {
                ql qlVar2 = (ql) A.aU.elementAt(i5);
                if (yi.b((int) qlVar2.r).c == 13) {
                    imVar.a(qlVar2, false, aS[i4][0] + 5, aS[i4][1] - 2);
                }
            }
            return;
        }
        if (v.length == 1) {
            if (imVar.c != 4) {
                Vector vector = new Vector();
                vector.addElement(new s("Thông tin", new ut(imVar)));
                vector.addElement(new s("Trang bị linh thú", new uu(imVar)));
                acv.u.a(vector, 3);
                return;
            }
            int size3 = A.aU.size();
            for (int i6 = 0; i6 < size3; i6++) {
                ql qlVar3 = (ql) A.aU.elementAt(i6);
                if (yi.b((int) qlVar3.r).c == 19) {
                    imVar.a(qlVar3, false, aS[9][0] + 5, aS[9][1] - 2);
                    return;
                }
            }
            return;
        }
        if (imVar.c != 4) {
            Vector vector2 = new Vector();
            vector2.addElement(new s("Linh thú", new ur(imVar)));
            vector2.addElement(new s("Thú cưng", new us(imVar)));
            acv.u.a(vector2, 3);
            return;
        }
        int size4 = A.aU.size();
        for (int i7 = 0; i7 < size4; i7++) {
            ql qlVar4 = (ql) A.aU.elementAt(i7);
            if (yi.b((int) qlVar4.r).c == 19) {
                imVar.a(qlVar4, false, aS[9][0] + 5, aS[9][1] - 2);
                return;
            }
        }
    }

    static void g(im imVar) {
        if (acv.s.t.aA == 0) {
            acv.a("Đã hết điểm tiềm năng để cộng. Xin đánh lên level để có điểm tiềm năng.");
        } else {
            acv.y.a("Nhập số", new va(imVar), 1, 10, true);
            acv.w = acv.y;
        }
    }

    static void h(im imVar) {
        if (hw.aT[imVar.c] == -1) {
            acv.a("Xin gặp Lâm tướng quân để học kỹ năng này");
            return;
        }
        Vector vector = new Vector();
        boolean z = false;
        boolean zU = imVar.u();
        if (zU) {
            z = qz.d[acv.s.t.aP][imVar.c - 4] == -1;
        }
        if (zU && !z) {
            vector.addElement(new s("Sử dụng", new tg(imVar, zU)));
        }
        if (!z) {
            vector.addElement(new s("Cho vào phím tắt", new tl(imVar, zU)));
        }
        vector.addElement(new s("Cộng", new tj(imVar)));
        acv.u.a(vector, 2);
    }

    static void i(im imVar) throws IOException {
        if (A.aV == null || A.aV.size() <= 0) {
            return;
        }
        int size = A.aV.size();
        for (int i = 0; i < size; i++) {
            ql qlVar = (ql) A.aV.elementAt(i);
            if (yi.b((int) qlVar.r).c == aR[imVar.c]) {
                imVar.a(qlVar, false, aS[0][0] + 5, aS[0][1] - 2);
                return;
            }
        }
    }

    static String b(im imVar, int i) {
        return "";
    }

    static ql[] j(im imVar) {
        return imVar.az;
    }

    static boolean k(im imVar) {
        if (imVar.h.size() < 100) {
            return false;
        }
        acv.a("Bạn chỉ được mua 100 vật phẩm một lần.");
        return true;
    }
}
