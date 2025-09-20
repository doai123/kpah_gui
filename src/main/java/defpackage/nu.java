package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:nu.class */
public final class nu extends aae {
    public static nu a;
    private int ap;
    private int aq;
    public int b;
    public int c;
    public int d;
    public int f;
    private int ar;
    private int as;
    private int at;
    private int au;
    public int g;
    public int h;
    private int av;
    private int aw;
    private int ax;
    public int o;
    private String[] aA;
    private Vector aC;
    private boolean aE;
    private int aF;
    private int aG;
    private static int aH;
    public static int v;
    private static int aI;
    private static int aJ;
    private static int aK;
    private static int aL;
    private static int aM;
    private static int aN;
    private static int aO;
    private static int aP;
    public static int w;
    public static int x;
    private static int aQ;
    private static int aR;
    public static int y;
    public static int z;
    private static int aS;
    public static byte[] A;
    private Vector aU;
    public int B;
    public int C;
    public short D;
    public Vector G;
    public Vector H;
    private short[][] aW;
    private static byte aX;
    private static byte aY;
    public static byte K;
    public static byte L;
    public static byte M;
    public static byte N;
    public static short P;
    public static short Q;
    public static hw R;
    private byte[] aZ;
    int U;
    private int ba;
    private int bb;
    public static byte V;
    public static byte W;
    public static byte X;
    public static byte Y;
    byte[] aa;
    int ab;
    Image ae;
    public int af;
    public int ag;
    public int ah;
    private String[] bd;
    private boolean be;
    private boolean bf;
    private boolean bg;
    int aj;
    int ak;
    public Image am;
    public static String[] i = null;
    private static int aT = 1;
    public static byte J = -1;
    public static short O = 0;
    public static boolean S = false;
    public static byte ad = 0;
    private static int[] bj = {9, 9, 9, 107, 107, 107, 107, 107, 107, 107, 9, 107, 9, 82, 9, 9, 9, 9, 9, 34};
    private static int[] bk = {32, 73, 52, 11, 11, 11, 11, 11, 52, 32, 94, 94, 11, 92, 32, 52, 73, 94, 11, 92};
    private static byte[] bl = {12, -1, 0, 9, 2, 8, 1, 8, 10, 11};
    private static byte[] bm = {18, 19, 14, 20, 15, 21, 16, 22, 17, 23};
    private static byte[][] bn = {new byte[]{10, 11}, new byte[]{56, 11}, new byte[]{10, 32}, new byte[]{56, 32}, new byte[]{10, 52}, new byte[]{56, 52}, new byte[]{10, 73}, new byte[]{56, 94}, new byte[]{10, 94}, new byte[]{56, 94}};
    public int e = 7;
    private int[][] ay = {new int[]{0, 1, 2}, new int[]{0, 1}};
    private String[] az = {"Hành trang", "Trang bị", "Tiềm năng", "Kỹ năng", "Thông tin", "Nhóm", "Nhiệm vụ", "Học kỹ năng", "Trao đổi", "Gian hàng", "Gian hàng", "Áo", "Quần", "Nón", "Nhẫn", "Dây chuyền", "Giày", "Găng tay", "Ngọc bội", "Gian hàng", "Gian hàng", "Luyện đồ", "Kho đồ", "Gian hàng", "Gian hàng", "Khảm", "Hợp thành", "Nhiệm vụ", "Chế đồ", "Kỹ năng bang hội", "Kỹ năng cá nhân", "Trang bị thú", "Hợp đồ thú"};
    public String p = "";
    private String aB = "";
    public Vector q = new Vector();
    public Vector r = new Vector();
    public boolean s = false;
    public boolean t = false;
    public boolean u = false;
    private boolean aD = false;
    public Vector E = new Vector();
    public Vector F = new Vector();
    public Vector I = new Vector();
    private ql[] aV = new ql[5];
    public boolean T = false;
    int Z = 0;
    int ac = -20;
    private int bc = -1;
    boolean ai = false;
    private int bh = 0;
    private String[] bi = {"Trắng", "Hoàn mỹ", "Đỏ", "Xanh"};
    public Vector al = new Vector();

    public static nu e() {
        if (a != null) {
            return a;
        }
        nu nuVar = new nu();
        a = nuVar;
        return nuVar;
    }

    @Override // defpackage.aae
    public final void a() {
        super.a();
        b();
        this.u = true;
    }

    @Override // defpackage.aae
    public final void b() {
        this.ap = acv.o - 64;
        this.aq = acv.p - 77;
        w();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [int[], int[][]] */
    public nu() {
        this.ak = 1;
        b();
        this.l = new s("Đóng", new fi(this));
        this.d = 0;
        z = 0;
        this.aj = 0;
        this.ak = 1;
    }

    public final void a(Vector vector) {
        this.q = vector;
        this.e = 7;
        this.f = vector.size() / this.e;
        if (vector.size() % this.e != 0) {
            this.f++;
        }
        if (this.f < 5) {
            this.f = 5;
        }
        if (A[z] == 0 && this.f > 6) {
            this.f = 6;
        }
        w();
        this.u = true;
        n();
    }

    public static int f() {
        return A[z];
    }

    private void w() {
        y = (this.e * this.g) - this.b;
        aK = (this.f * this.h) - this.c;
        if (y < 0) {
            y = 0;
        }
        if (aK < 0) {
            aK = 0;
        }
    }

    public final void g() {
        if (acv.q == e() && z == 0) {
            y();
            this.u = false;
        }
    }

    public final void a(int i2, boolean z2, byte[] bArr) {
        this.t = z2;
        if (z2) {
            this.aa = bArr;
        }
        A = bArr;
        z = i2;
        this.d = 0;
        n();
        y();
    }

    public final void a(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.b = i2;
        this.c = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        w();
        aH = 0;
        w = 0;
        v = 0;
        x = 0;
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        if (this.s) {
            if (acv.e[2]) {
                if (this.au >= 100) {
                    int i2 = aL - 10;
                    aL = i2;
                    if (i2 < 0) {
                        aL = 0;
                    }
                } else {
                    s();
                }
                acv.c[2] = false;
            } else if (acv.e[8]) {
                if (this.au >= 100) {
                    int i3 = aL + 10;
                    aL = i3;
                    if (i3 > aP) {
                        aL = aP;
                    }
                } else {
                    s();
                }
                acv.c[8] = false;
            }
            acv.b(2);
            acv.b(8);
            if (acv.f && acv.a(this.ar, this.as, this.at - 1, (this.au - 1) + (this.C * 15))) {
                if (!this.aE) {
                    this.aG = aM;
                    this.aE = true;
                }
                int i4 = this.aG + (acv.D - acv.k);
                aL = i4;
                if (i4 < 0) {
                    aL = 0;
                }
                if (aL > aP) {
                    aL = aP;
                }
            }
            if (acv.g) {
                this.aE = false;
                acv.g = false;
                if (!acv.a(this.ar, this.as, this.at - 1, (this.au - 1) + (this.C * 15)) && Math.abs(acv.D - acv.k) < 10 && Math.abs(acv.E - acv.j) < 10) {
                    s();
                }
            }
        }
        if (acv.c[4] || acv.c[6]) {
            s();
        }
        if (acv.g && Math.abs(acv.k - acv.D) <= 10 && Math.abs(acv.j - acv.E) <= 10) {
            if (acv.a(this.ap - 5, this.aq, 30, 35)) {
                this.u = true;
                acv.c[4] = true;
            }
            if (acv.a(this.ap + 104, this.aq, 30, 35)) {
                this.u = true;
                acv.c[6] = true;
            }
        }
        if (this.u) {
            if (acv.b(8)) {
                this.u = false;
                n();
                acv.e[8] = false;
                if (A[z] == 1) {
                    this.d = 0;
                }
            } else if (acv.b(4)) {
                int i5 = z - 1;
                z = i5;
                if (i5 < 0) {
                    z = A.length - 1;
                }
                if (A.length > 1) {
                    aY = (byte) 5;
                    aS = 100;
                    aT = 1;
                }
                y();
                n();
            } else if (acv.b(6)) {
                int i6 = z + 1;
                z = i6;
                if (i6 >= A.length) {
                    z = 0;
                }
                if (A.length > 1) {
                    aX = (byte) 5;
                    aT = -1;
                    aS = -100;
                }
                y();
                n();
            }
        } else if (A[z] != 26 && v == 0 && this.e != 0 && this.d / this.e == 0 && acv.b(2) && A[z] != 32) {
            this.u = true;
            this.k = null;
        }
        if (acv.a(this.ap + this.av, this.aq + this.aw, this.b, this.c)) {
            if (A[z] == 26 && acv.g) {
                int length = this.aW.length;
                for (int i7 = 0; i7 < length; i7++) {
                    if (acv.a(((this.ap + this.av) + this.aW[i7][0]) - 3, ((this.aq + this.aw) + this.aW[i7][1]) - 3, 23, 23)) {
                        acv.g = false;
                        this.d = i7;
                        if (this.f != 1) {
                            this.f = 1;
                            this.e = 5;
                            aH = 0;
                            w = 0;
                            v = 0;
                            x = 0;
                        }
                    }
                }
            }
            if (A[z] == 32) {
                if (acv.k < this.aq + this.aw + this.aW[1][1] || acv.k > this.aW[1][1] + 65 + this.aq + this.aw) {
                    if (acv.a(this.av + this.ap, ((this.aq + this.aw) + (4 * this.h)) - 5, 120, 20)) {
                        acv.g = false;
                        this.d = (((acv.k - (((this.aq + this.aw) + (4 * this.h)) - 5)) / this.h) * 6) + ((acv.j - ((this.av + this.ap) + 5)) / 20) + 6;
                        if (this.d < 6) {
                            this.d = 6;
                        } else if (this.d > 11) {
                            this.d = 11;
                        }
                        if (this.f != 1) {
                            this.f = 1;
                            this.e = 6;
                            aH = 0;
                            w = 0;
                            v = 0;
                            x = 0;
                        }
                        D();
                    }
                } else if (acv.g) {
                    int length2 = this.aW.length;
                    for (int i8 = 0; i8 < length2; i8++) {
                        if (acv.a(((this.ap + this.av) + this.aW[i8][0]) - 3, ((this.aq + this.aw) + this.aW[i8][1]) - 3, 23, 23)) {
                            acv.g = false;
                            this.d = i8;
                            if (this.f != 1) {
                                this.f = 1;
                                this.e = 5;
                                aH = 0;
                                w = 0;
                                v = 0;
                                x = 0;
                            }
                            D();
                        }
                    }
                }
            }
            if (acv.f && A[z] != 1 && !this.s) {
                if (this.aE) {
                    this.be = true;
                } else {
                    this.aF = v;
                    this.aG = x;
                    this.aE = true;
                    int i9 = ((aH + acv.k) - (this.aq + this.aw)) / this.h;
                    int i10 = ((w + acv.j) - (this.ap + this.av)) / this.g;
                    if (A[z] != 3) {
                        z = A[z] != 32;
                        n();
                        if (i9 == 5 && this.f != 5 && A[z] == 26) {
                            this.d = 3;
                            b(1, false);
                        } else if (i9 != 4 && (A[z] == 21 || A[z] == 25)) {
                            int i11 = i10;
                            if (i11 <= 0 || i11 >= 5) {
                                if (i11 == 5) {
                                    i11 = 2;
                                }
                                this.d = (i9 * this.e) + i11;
                            } else {
                                this.d = 1;
                            }
                        } else if (i9 == 5 && this.f != 5 && A[z] == 32) {
                            this.d = 3;
                            b(1, true);
                        } else {
                            if ((A[z] == 21 || A[z] == 25) && i9 == 4 && this.d / this.e != 4) {
                                this.d = 10;
                                g(1);
                            }
                            if (A[z] != 32) {
                                this.d = (i9 * this.e) + i10;
                            }
                        }
                    }
                }
                this.bg = true;
                this.bf = true;
                aH = this.aF + (acv.D - acv.k);
                if (A[z] != 32 || acv.k >= this.aW[1][1] + 70 + this.aq + this.aw) {
                    w = this.aG + (acv.E - acv.j);
                }
                if (aH < -10) {
                    aH = -10;
                }
                if (aH > aK + 10) {
                    aH = aK + 10;
                }
                if (w < -10) {
                    w = -10;
                }
                if (w > y + 10) {
                    w = y + 10;
                }
            }
            if (acv.g) {
                this.ac = -20;
                this.u = false;
                acv.g = false;
                this.aE = false;
                if (A[z] != 1) {
                    if (A[z] == 3) {
                        int i12 = ((w + acv.j) - (this.ap + this.av)) / this.g;
                        int length3 = i12;
                        if (i12 < 0) {
                            length3 = 0;
                        } else if (length3 > qz.k[acv.s.t.aP].length - 1) {
                            length3 = qz.k[acv.s.t.aP].length - 1;
                        }
                        if (this.d != length3) {
                            this.d = length3;
                        } else {
                            n();
                            if (this.k != null) {
                                this.k.b.a();
                            }
                        }
                    } else if (A[z] != 32) {
                        n();
                        if (this.k != null) {
                            this.k.b.a();
                        }
                    } else if (acv.k >= this.aW[1][1] + 90 + this.aq + this.aw && Math.abs(acv.E - acv.j) <= 10) {
                        int i13 = ((aH + acv.k) - (this.aq + this.aw)) / this.h;
                        int i14 = ((w + acv.j) - (this.ap + this.av)) / this.g;
                        this.e = this.I.size() + this.F.size();
                        if (this.e < 6) {
                            this.e = 6;
                        }
                        this.f = 5;
                        int i15 = (this.e * 20) - (this.b - 8);
                        y = i15;
                        if (i15 < 0) {
                            y = 0;
                        }
                        this.d = ((i13 - 1) * this.e) + i14;
                        if (this.k != null) {
                            this.k.b.a();
                        }
                    }
                } else if (acv.j >= this.ap + 33 && acv.j <= this.ap + 53) {
                    this.d = 4;
                    if (Math.abs(acv.D - acv.k) < 10 && Math.abs(acv.E - acv.j) < 10) {
                        n();
                        if (this.k != null) {
                            this.k.b.a();
                        }
                    }
                } else if (acv.j > this.ap + 80 && acv.j <= this.ap + 96) {
                    this.d = 1;
                    if (Math.abs(acv.D - acv.k) < 10 && Math.abs(acv.E - acv.j) < 10) {
                        n();
                        if (this.k != null) {
                            this.k.b.a();
                        }
                    }
                } else if (acv.j > this.ap && acv.j <= this.ap + 30) {
                    this.d = (((acv.k - (this.aq + this.aw)) / this.h) * this.e) + ((acv.j - (this.ap + this.av)) / this.g);
                    if (this.d > 12) {
                        this.d = 12;
                    }
                    if (Math.abs(acv.D - acv.k) < 10 && Math.abs(acv.E - acv.j) < 10) {
                        n();
                        if (this.k != null) {
                            this.k.b.a();
                        }
                    }
                } else if (acv.j > this.ap + 100 && acv.j <= this.ap + 120) {
                    this.d = (((acv.k - (this.aq + this.aw)) / this.h) * this.e) + ((acv.j - (this.ap + this.av)) / this.g) + 1;
                    if (this.d > 14) {
                        this.d = 14;
                    }
                    if (Math.abs(acv.D - acv.k) < 10 && Math.abs(acv.E - acv.j) < 10) {
                        n();
                        if (this.k != null) {
                            this.k.b.a();
                        }
                    }
                }
            }
        } else {
            this.aE = false;
            if (A[z] == 3 && !this.bf && acv.a(this.ap + this.av, this.aq + this.aw + 30, this.b, 65)) {
                this.be = false;
                if (acv.f) {
                    if (!this.bg) {
                        this.aF = v;
                        this.bg = true;
                        n();
                    }
                    int i16 = this.aF + (acv.D - acv.k);
                    aH = i16;
                    if (i16 < -10) {
                        aH = -10;
                    }
                    if (aH > aK + 10) {
                        aH = aK + 10;
                    }
                }
                if (acv.g) {
                    acv.g = false;
                    this.bg = false;
                }
            }
        }
        if (!acv.f) {
            this.bf = false;
        }
        if (acv.b(2)) {
            this.ac = -20;
            if (A[z] == 32) {
                b(-1, true);
            } else if (A[z] == 26) {
                b(-1, false);
            } else {
                if (A[z] == 8) {
                    f(-1);
                } else if (A[z] == 21 || A[z] == 25) {
                    g(-1);
                }
                if (A[z] == 1) {
                    this.d = new byte[]{0, 4, 2, 0, 12, 2, 3, 2, 5, 6, 6, 8, 9, 9, 11}[this.d];
                    z = true;
                    n();
                } else if (this.d / this.e > 0) {
                    z = true;
                    this.d -= this.e;
                    n();
                }
            }
        } else if (acv.b(4)) {
            if (A[z] == 32) {
                this.d--;
                z = true;
                if (this.d < 0) {
                    this.d = 0;
                }
                if (this.d == 5) {
                    this.d = 6;
                }
                if (this.d > 12 && this.d < this.d % this.e) {
                    this.d = (this.f * this.e) - 1;
                }
            } else if (A[z] == 1) {
                z = true;
                this.d = new byte[]{0, 4, 1, 3, 12, 1, 6, 6, 1, 9, 9, 1, 12, 12, 1}[this.d];
                n();
            } else if (this.e > 1 && this.d % this.e > 0) {
                if ((A[z] != 22 && A[z] != 23) || !b(-1)) {
                    z = true;
                }
                this.d--;
                n();
            }
        } else if (acv.b(6)) {
            if (A[z] == 32) {
                this.d++;
                z = true;
                if (this.d == 12) {
                    this.d = 11;
                }
                if (this.d == 5) {
                    this.d = 4;
                }
                if (this.d > 12 && this.d > (this.f * this.e) - 1) {
                    this.d = (this.f - 1) * this.e;
                }
            } else if (A[z] == 1) {
                z = true;
                this.d = new byte[]{4, 2, 2, 4, 1, 5, 4, 4, 8, 4, 9, 11, 4, 12, 14}[this.d];
                n();
            } else if (this.e > 1 && this.d < (this.f * this.e) - 1) {
                if ((A[z] != 22 && A[z] != 23) || !b(1)) {
                    z = true;
                }
                this.d++;
                n();
            }
        } else if (acv.b(8)) {
            this.ac = -20;
            if (A[z] == 32) {
                b(1, true);
            } else if (A[z] == 26) {
                b(1, false);
            } else {
                if (A[z] == 8) {
                    f(1);
                }
                if (A[z] == 1) {
                    this.d = new byte[]{3, 2, 5, 6, 1, 8, 9, 2, 11, 12, 14, 14, 4, 13, 14}[this.d];
                    z = true;
                    n();
                } else if (this.d / this.e < this.f - 1) {
                    if (A[z] == 21 || A[z] == 25) {
                        g(1);
                    }
                    z = true;
                    this.d += this.e;
                    n();
                }
            }
        }
        if (this.q.size() == 0 && A[z] != 22 && A[z] != 23) {
            if (acv.e[2]) {
                z = false;
                int i17 = aH - 10;
                aH = i17;
                if (i17 < 0) {
                    aH = 0;
                }
            } else if (acv.e[8]) {
                z = false;
                int i18 = aH + 10;
                aH = i18;
                if (i18 > aK) {
                    aH = aK;
                }
            }
        }
        if (z) {
            this.be = false;
            int i19 = ((this.d / this.e) * this.h) - (this.c / 2);
            aH = i19;
            if (i19 < 0) {
                aH = 0;
            }
            if (aH > aK) {
                aH = aK;
            }
            if (A[z] != 32 || this.d > 4) {
                w = ((this.d % this.e) * this.g) - (this.b / 2);
            }
            if (w < 0) {
                w = 0;
            }
            if (w > y) {
                w = y;
            }
        }
        super.c();
    }

    private void x() {
        this.I = new Vector();
        int size = hw.bv.size();
        for (int i2 = 0; i2 < size; i2++) {
            ql qlVar = (ql) hw.bv.elementAt(i2);
            yc ycVarB = yi.b((int) qlVar.r);
            if ((ycVarB.c == 14 || ycVarB.c == 15 || ycVarB.c == 16 || ycVarB.c == 17 || ycVarB.c == 18) && qlVar.K == K) {
                this.I.addElement(qlVar);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v26, types: [short[], short[][]] */
    /* JADX WARN: Type inference failed for: r1v89, types: [short[], short[][]] */
    private void y() {
        aS = 0;
        this.j = null;
        this.aD = false;
        this.aC = null;
        this.aW = null;
        this.q.removeAllElements();
        this.av = 1;
        this.aw = 35;
        if (A.length > 1) {
            this.aB = this.p;
            this.p = this.az[A[z]];
        }
        this.Z = 0;
        if (A[z] != 0) {
            this.ab = z;
        }
        new StringBuffer("Tab duoc chon la tab : ").append((int) A[z]).toString();
        switch (A[z]) {
            case 0:
                this.aD = true;
                a(F());
                a(126, 90, 7, this.f, 18, 18);
                if (acv.s.t.e <= 1) {
                    this.j = new s("Chọn", new fg(this));
                    break;
                } else {
                    this.j = new s("Menu", new es(this));
                    break;
                }
            case 1:
                this.av += 5;
                this.aw -= 2;
                a(117, 104, 3, 5, 97, 21);
                Vector vector = new Vector();
                if (acv.s.t.aQ != -1) {
                    vector.addElement(new s("Thay đồ", new ev(this)));
                }
                if (acv.s.t.bL) {
                    vector.addElement(new s("Cất cuốc", new fo(this)));
                }
                if (vector.size() == 1) {
                    this.j = (s) vector.elementAt(0);
                    break;
                } else if (vector.size() == 2) {
                    this.j = new s("Chọn", new ho(this, vector));
                    break;
                }
                break;
            case 2:
                this.aw += 13;
                a(124, 94, 1, 5, 125, 19);
                break;
            case 3:
                this.j = null;
                this.av += 5;
                this.aw += 7;
                this.d = 0;
                a(114, 30, acv.s.t.v(), 1, 23, 20);
                break;
            case 4:
                this.k = null;
                this.aD = true;
                this.av -= 4;
                this.aw -= 2;
                a(134, 95, 1, 10, 50, 12);
                break;
            case 5:
                this.aD = true;
                this.av -= 4;
                this.aw -= 2;
                a(134, 95, 1, hw.bx.size(), 130, 32);
                break;
            case 6:
                this.aD = true;
                this.av -= 4;
                this.aw -= 2;
                H();
                a(134, 95, 1, this.aU.size(), 130, 15);
                this.aU.removeAllElements();
                break;
            case 7:
                this.av += 5;
                this.aw += 7;
                this.j = null;
                n();
                break;
            case 8:
                this.av += 9;
                this.aw -= 5;
                this.p = "Trao đổi";
                this.k = new s("Chọn", new hg(this));
                this.j = new s("Xong", new vz(this));
                break;
            case 9:
                this.aD = true;
                a(126, 90, 1, 1, 18, 18);
                a(acv.s.z, -1);
                a(this.q);
                i(-1);
                break;
            case 10:
                this.aD = true;
                a(126, 90, 1, 1, 18, 18);
                b(acv.s.z);
                a(this.q);
                this.j = new s("Mua", new ws(this));
                break;
            case 11:
            case 12:
            case 13:
                this.aD = true;
                a(126, 90, 1, 1, 18, 18);
                a(acv.s.z, A[z] - 11);
                a(this.q);
                i(A[z] - 11);
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                this.aD = true;
                a(126, 90, 1, 1, 18, 18);
                a(acv.s.z, A[z] - 6);
                a(this.q);
                i(A[z] - 6);
                break;
            case 19:
                this.aD = true;
                a(126, 90, 1, 1, 18, 18);
                G();
                a(this.q);
                this.j = new s("Mua", new ru(this));
                break;
            case 20:
                this.aD = true;
                a(126, 90, 1, 1, 18, 18);
                E();
                a(this.q);
                this.j = new s("Mua", new nb(this));
                this.p = new StringBuffer(String.valueOf(this.p)).append(" ").append(z + 1).toString();
                break;
            case 21:
                this.av++;
                this.aw -= 6;
                a(this.q);
                a(126, 110, 3, 5, 20, 23);
                n();
                A();
                break;
            case 22:
            case 23:
                this.aD = true;
                this.av += 9;
                this.aw = this.aw;
                this.d = 0;
                b(0);
                a(108, 90, 6, this.f, 18, 18);
                n();
                this.j = new s(A[z] == 22 ? "Chuyển" : "Chọn", new qe(this));
                break;
            case 24:
                this.aD = true;
                a(126, 90, 7, this.f, 18, 18);
                a(k());
                this.j = new s("Mua", new qr(this));
                break;
            case 25:
                this.u = false;
                this.av++;
                this.aw -= 4;
                a(this.q);
                a(126, 110, 3, 5, 20, 23);
                if (S) {
                    a(false, 1, (int) Y);
                } else {
                    this.p = "Đục lỗ";
                    a(false, 2, (int) Y);
                }
                this.k = new s("", new hf(this));
                A();
                break;
            case 26:
                this.av++;
                this.aw -= 4;
                a(126, 108, 5, 1, 20, 18);
                this.aW = new short[]{new short[]{(short) ((this.b / 2) - 44), 20}, new short[]{(short) ((this.b / 2) + 26), 20}, new short[]{(short) ((this.b / 2) - 10), 43}, new short[]{(short) ((this.b / 2) - 44), 65}, new short[]{(short) ((this.b / 2) + 26), 65}};
                a(true, 1, 0);
                this.G = new Vector();
                this.k = new s("Chọn", new he(this));
                this.j = new s("Hợp", new re(this));
                break;
            case 27:
                this.aD = true;
                this.av -= 4;
                this.aw -= 2;
                if (this.aU == null) {
                    this.aU = new Vector();
                }
                a(134, 95, 1, this.aU.size(), 130, 15);
                this.j = new s("Hủy", new hb(this));
                break;
            case 28:
                this.av++;
                this.aw -= 4;
                int size = this.G.size() / 2;
                int i2 = size;
                if (size < 6) {
                    i2 = 6;
                }
                a(126, 108, i2, 3, 20, 18);
                this.k = new s("Chọn", new hl(this));
                this.j = new s("Xong", new hk(this));
                break;
            case 29:
                a(z());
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
                this.u = true;
                break;
            case 30:
                a(z());
                a(126, 100, 1, 6, 126, 20);
                this.u = true;
                break;
            case 31:
                this.av += 5;
                this.aw -= 2;
                a(117, 104, 2, 5, 97, 21);
                break;
            case 32:
                this.av++;
                this.aw -= 4;
                a(126, 108, 5, 1, 20, 18);
                this.aW = new short[]{new short[]{(short) ((this.b / 2) - 44), 0}, new short[]{(short) ((this.b / 2) + 26), 0}, new short[]{(short) ((this.b / 2) - 10), 20}, new short[]{(short) ((this.b / 2) - 44), 42}, new short[]{(short) ((this.b / 2) + 26), 42}};
                for (int i6 = 0; i6 < this.aV.length; i6++) {
                    this.aV[i6] = null;
                }
                x();
                this.G = new Vector();
                this.k = new s("", new hi(this));
                this.j = new s("Hợp", new ns(this));
                break;
            case 127:
                this.aD = true;
                a(126, 90, 1, 1, 18, 18);
                a(acv.s.z, -1);
                a(this.q);
                this.j = new s("Mua", new wn(this, -1));
                break;
        }
        if (this.d >= (this.f * this.e) - 1) {
            this.d = 0;
        }
    }

    private Vector z() {
        Vector vector = new Vector();
        int i2 = 0;
        int length = acv.s.aY.length;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i3;
            if (acv.s.aY[i3].a > 0) {
                vector.addElement(new ro(this, "", new hh(this), i4, i2));
                i2++;
            }
        }
        int length2 = acv.s.aZ.length;
        for (int i5 = 0; i5 < length2; i5++) {
            int i6 = i5;
            if (acv.s.aZ[i5].a > 0) {
                vector.addElement(new rk(this, "", new rm(this), i6, i2));
                i2++;
            }
        }
        return vector;
    }

    protected final void h() {
        if (this.G.size() == 0) {
            return;
        }
        byte[][] bArr = new byte[this.H.size()][6];
        int size = this.G.size();
        for (int i2 = 0; i2 < size; i2++) {
            gz gzVar = (gz) this.G.elementAt(i2);
            int size2 = this.H.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                int i4 = gzVar.a - ((kq) this.H.elementAt(i3)).b;
                if (i4 <= 5) {
                    bArr[i3][i4] = (byte) gzVar.c;
                    break;
                }
                i3++;
            }
        }
        acv.b("Bạn có muốn hoàn thành không ?", new rd(this, bArr));
    }

    protected final void i() {
        boolean z2 = this.d / this.e < 2;
        gz gzVar = null;
        if (z2) {
            if (this.d < this.G.size()) {
                gzVar = (gz) this.G.elementAt(this.d);
            }
        } else if (this.d % this.e < this.F.size()) {
            gzVar = (gz) this.F.elementAt(this.d % this.e);
        }
        if (gzVar == null) {
            return;
        }
        gz gzVar2 = gzVar;
        int i2 = ((this.d % this.e) * this.g) - x;
        int i3 = (this.d / this.e) * this.g;
        short s = gzVar.a;
        Vector vector = new Vector();
        vector.addElement(new s(!z2 ? "Bỏ vào" : "Lấy ra", new rc(this, z2, gzVar2)));
        vector.addElement(new s("Thông tin", new rb(this, s, i2, i3)));
        acv.u.a(vector, 2);
    }

    public final void j() {
        int size = R.aU.size();
        for (int i2 = 0; i2 < size; i2++) {
            yi.b((int) ((ql) R.aU.elementAt(i2)).r);
        }
    }

    private s a(gz gzVar, int i2, int i3) {
        return new s("Thông tin", new rf(this, gzVar, i2, i3));
    }

    public final Vector k() {
        Vector vector = new Vector();
        int size = this.E.size();
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = i2;
            vector.addElement(new qf(this, "", new qn(this, i3), i3));
        }
        return vector;
    }

    protected final void a(ql qlVar, short s) {
        s();
        acv.y.a("Nhập giá muốn bán: ", new qd(this, qlVar, s), 1, 10, true);
        acv.w = acv.y;
    }

    public final void a(ql qlVar, short s, int i2, boolean z2) throws IOException {
        go.a().a(this.af, this.ag, qlVar, s, i2, z2);
        acv.h();
    }

    public final void a(boolean z2, int i2, int i3) {
        this.F.removeAllElements();
        Vector vector = i3 == 0 ? sc.g : sc.h;
        Vector vector2 = vector;
        int size = vector.size();
        for (int i4 = 0; i4 < size; i4++) {
            gz gzVar = (gz) vector2.elementAt(i4);
            xv xvVarA = yi.a(gzVar.a);
            if (z2) {
                if (xvVarA.i == i2) {
                    this.F.addElement(gzVar);
                }
            } else if (xvVarA.h == i2) {
                this.F.addElement(gzVar);
            }
        }
        if (this.F.size() == 0) {
            acv.a("Không có nguyên liệu.", new qh(this));
        }
    }

    private void A() {
        this.j = new s(A[z] == 21 ? "Đập" : "Xong", new qg(this));
    }

    public final void l() {
        int i2 = this.d / this.e;
        int i3 = this.d % this.e;
        if (i2 != 4) {
            if (i3 == 1) {
                a(((ql) hw.bv.elementAt(this.bc)).a(this.t), 50, 2 * this.g);
                return;
            }
            xv xvVarA = yi.a(((dq) sc.f.elementAt((i2 << 1) + (i3 / 2))).b);
            String strA = ql.a(xvVarA.j, "0");
            if ((X == 1 && A[z] == 21) || (Y == 1 && A[z] == 25)) {
                strA = new StringBuffer(String.valueOf(strA)).append(" - Đã khóa").toString();
            }
            a(new StringBuffer(String.valueOf(strA)).append(ql.a(xvVarA.k, "0")).toString(), i3 * 50, i2 * this.g);
            return;
        }
        if (i3 < hw.bv.size()) {
            a((ql) hw.bv.elementAt(i3), this.t, i3 * this.g, 4 * this.g);
            return;
        }
        int size = this.F.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == i3 - hw.bv.size()) {
                xv xvVarA2 = yi.a(((gz) this.F.elementAt(i4)).a);
                String strA2 = ql.a(xvVarA2.j, "0");
                if ((X == 1 && A[z] == 21) || (Y == 1 && A[z] == 25)) {
                    strA2 = new StringBuffer(String.valueOf(strA2)).append(" - Đã khóa").toString();
                }
                a(new StringBuffer(String.valueOf(strA2)).append(ql.a(xvVarA2.k, "0")).toString(), (i3 * this.g) - x, 4 * this.g);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean m() {
        byte[] bArr = {new byte[]{4, 5}, new byte[]{4, 5}, new byte[]{4, 5, 6, 7}, new byte[]{4, 5}, new byte[]{4, 5}};
        int length = bArr[acv.s.t.aP].length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.d == bArr[acv.s.t.aP][i2]) {
                return true;
            }
        }
        return false;
    }

    protected final void a(int i2, boolean z2) {
        Vector vector = new Vector();
        for (int i3 = 0; i3 < 3; i3++) {
            vector.addElement(new s(new StringBuffer("Phím số ").append(1 + (i3 << 1)).toString(), new pr(this, i3, i2, z2)));
        }
        acv.u.a(vector, 2);
    }

    public final void a(sc scVar, vh vhVar, int i2, boolean z2) {
        Vector vector = new Vector();
        if (z2) {
            vector.addElement(new s("Cho mình", new pq(this, scVar, i2)));
            vector.addElement(new s("Cho bạn", new pu(this, vhVar, i2)));
        } else {
            go.a().a(scVar.cH, (byte) 0, (byte) i2, (short) 0);
        }
        acv.u.a(vector, 2);
    }

    public final void n() {
        this.bd = null;
        switch (A[z]) {
            case 1:
                this.k = new s("", new ph(this));
                break;
            case 2:
                this.k = new s("", new pg(this));
                break;
            case 3:
                int length = ((acv.s.t.i(this.d).length + 1) * 12) - 72;
                aK = length;
                if (length < 0) {
                    aK = 0;
                }
                this.k = new s("", new pm(this));
                break;
            case 4:
                this.bd = new String[17];
                sc scVar = acv.s.t;
                this.bd[0] = new StringBuffer("Nhân vật: ").append(scVar.an).toString();
                this.bd[1] = new StringBuffer("Level: ").append((int) scVar.N).append("+").append(scVar.R()).toString();
                this.bd[2] = new StringBuffer("HP: ").append(scVar.v).append("/").append(scVar.w).toString();
                this.bd[3] = new StringBuffer("MP: ").append(scVar.bA).append("/").append(scVar.bz).toString();
                this.bd[4] = new StringBuffer("Tấn công: ").append(scVar.H()).toString();
                this.bd[5] = new StringBuffer("Thủ vật lý: ").append(scVar.L).toString();
                this.bd[6] = new StringBuffer("Thủ ma pháp: ").append(scVar.M).toString();
                this.bd[7] = new StringBuffer("Chính xác: ").append((int) scVar.E).toString();
                this.bd[8] = new StringBuffer("Né tránh: ").append((int) scVar.F).toString();
                this.bd[9] = new StringBuffer("Bạo kích: ").append(scVar.bY > 0 ? new StringBuffer(String.valueOf(scVar.bY / 10)).append(".").append(scVar.bY % 10).toString() : "0").append("%").toString();
                this.bd[10] = new StringBuffer("Chí mạng: ").append((int) scVar.G).toString();
                this.bd[11] = new StringBuffer("Cống hiến: ").append(scVar.cB).append(" điểm.").toString();
                this.bd[12] = new StringBuffer("Liên trảm: ").append(scVar.ca).append(" điểm.").toString();
                this.bd[13] = new StringBuffer("Công trạng: ").append(scVar.bZ).append(" điểm.").toString();
                this.bd[14] = new StringBuffer("Điểm hoạt động: ").append(scVar.cb).append(" điểm.").toString();
                this.bd[15] = new StringBuffer("Điểm đấu trường: ").append(scVar.cC).append(" điểm.").toString();
                this.bd[16] = scVar.cD.equals("") ? "Độc thân" : scVar.cD;
                this.f = this.bd.length + 1;
                if (i != null) {
                    this.f += i.length;
                }
                w();
                break;
            case 5:
                this.k = new s("", new pl(this));
                break;
            case 6:
                this.k = new s("", new pk(this));
                break;
            case 7:
                this.aC = new Vector();
                Vector vector = (Vector) abj.A.elementAt(acv.s.t.aP);
                byte b = hw.aT[((bt) vector.elementAt(this.d)).c];
                this.aC.addElement(new StringBuffer("`").append(((bt) vector.elementAt(this.d)).a).toString());
                if (b == -1) {
                    this.aC.addElement(new StringBuffer("`Phí: ").append(((bt) vector.elementAt(this.d)).d).append(" xu").toString());
                }
                for (String str : d.h.a(((bt) vector.elementAt(this.d)).b, 130)) {
                    this.aC.addElement(str);
                }
                a(114, 30, vector.size(), 1, 23, 20);
                int size = (this.aC.size() * 12) - 72;
                aK = size;
                if (size < 0) {
                    aK = 0;
                }
                this.k = new s("", new pj(this, vector));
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
                int i2 = this.d + (A[z] == 0 ? this.Z * 42 : 0);
                this.k = null;
                if (!this.u && i2 < this.q.size()) {
                    this.k = (s) this.q.elementAt(i2);
                    break;
                }
                break;
            case 21:
            case 25:
                this.k = new s("", new pe(this));
                break;
            case 22:
            case 23:
                this.k = new s("", new qc(this));
                break;
            case 26:
                break;
            case 27:
                break;
            case 28:
                B();
                break;
            case 29:
                break;
            case 30:
                break;
            case 31:
                this.k = new s("", new pd(this));
                break;
            case 32:
                break;
        }
    }

    private void B() {
        int i2 = this.d % this.e;
        if (this.d / this.e == 1) {
            int size = this.G.size() / 2;
            int i3 = size;
            if (size < 6) {
                i3 = 6;
            }
            this.e = i3;
            if (this.e < 6) {
                this.e = 6;
            }
            if (i2 >= this.e) {
                i2 = this.e - 1;
            }
            this.d = this.e + i2;
        } else if (this.d / this.e == 2) {
            this.e = this.F.size();
            if (this.e < 6) {
                this.e = 6;
            }
            if (i2 >= this.e) {
                i2 = this.e - 1;
            }
            this.d = (2 * this.e) + i2;
        }
        w();
        if (x > y) {
            int i4 = y;
            w = i4;
            x = i4;
        }
    }

    protected final void o() {
        if (this.s) {
            s();
            return;
        }
        if ((this.d / this.e) + 1 != this.f) {
            Vector vector = new Vector();
            Object objElementAt = null;
            int i2 = this.d % this.e;
            if (i2 <= 2) {
                int i3 = ((this.d / this.e) * 3) + i2;
                Vector vector2 = acv.s.t.j;
                if (i3 < vector2.size()) {
                    Object objElementAt2 = vector2.elementAt(i3);
                    objElementAt = objElementAt2;
                    vector.addElement(new s("Hủy", new op(this, vector2, i3, objElementAt2)));
                }
            } else {
                int i4 = ((this.d / this.e) * 3) + (i2 - 3);
                if (i4 < acv.s.t.k.size()) {
                    objElementAt = acv.s.t.k.elementAt(i4);
                }
            }
            if (objElementAt != null) {
                vector.addElement(new s("Thông tin", new on(this, objElementAt, i2 * 18, (this.d / this.e) * 18)));
            }
            acv.u.a(vector, 3);
            return;
        }
        Vector vector3 = new Vector();
        if (this.d % this.e < hw.bv.size()) {
            boolean z2 = false;
            ql qlVar = (ql) hw.bv.elementAt(this.d % this.e);
            Vector vector4 = acv.s.t.j;
            int size = vector4.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    break;
                }
                if ((vector4.elementAt(i5) instanceof ql) && ((ql) vector4.elementAt(i5)).i == qlVar.i) {
                    z2 = true;
                    break;
                }
                i5++;
            }
            if (!z2) {
                vector3.addElement(new s("Giao dịch", new pc(this, qlVar)));
            }
            vector3.addElement(new s("Thông tin", new oj(this, qlVar)));
        } else {
            int size2 = (this.d % this.e) - hw.bv.size();
            int i6 = 0;
            int length = sc.l.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    break;
                }
                int i8 = i7;
                if (sc.l[i7].a - sc.l[i7].b > 0 && sc.l[i7].f) {
                    int i9 = i6;
                    if (i6 == size2) {
                        vector3.addElement(new s("Giao dịch", new oh(this, i8)));
                        vector3.addElement(new s("Thông tin", new or(this, i8, i9)));
                        break;
                    }
                    i6++;
                }
                i7++;
            }
        }
        acv.u.a(vector3, 3);
    }

    protected final void p() {
    }

    protected final void q() {
        if (hw.bx.size() > 0) {
            sc scVar = acv.s.t;
            Vector vector = new Vector();
            if (scVar.cH == scVar.cK) {
                vector.addElement(new s("Đuổi", new oa(this)));
                vector.addElement(new s("Giải tán", new nz(this)));
            } else {
                vector.addElement(new s("Rời nhóm", new ny(this)));
            }
            acv.u.a(vector, 2);
        }
    }

    private void b(int i2, boolean z2) {
        if (i2 == -1) {
            if (this.f != 1) {
                this.f = 1;
                this.d = 6;
                this.e = 5;
                aH = 0;
                w = 0;
                v = 0;
                x = 0;
                return;
            }
            if (this.d == 2) {
                this.d = 0;
                return;
            }
            if (this.d == 3) {
                this.d = 2;
                return;
            }
            if (this.d == 4) {
                this.d = 1;
                return;
            } else {
                if (this.d < 6 || this.d >= 12) {
                    return;
                }
                this.d = 4;
                return;
            }
        }
        if (this.d != 3 && this.d != 4) {
            if (this.d == 2) {
                this.d = 3;
                return;
            }
            if (this.d == 0) {
                this.d = 2;
                return;
            }
            if (this.d == 1) {
                this.d = 4;
                return;
            } else {
                if (this.d < 6 || this.d >= 12) {
                    return;
                }
                c(-1);
                return;
            }
        }
        if (z2) {
            this.d = 6;
            this.e = 6;
            aH = 0;
            w = 0;
            v = 0;
            x = 0;
            return;
        }
        this.e = this.F.size();
        if (this.e < 6) {
            this.e = 6;
        }
        this.f = 5;
        this.d = (this.f - 1) * this.e;
        int i3 = (this.e * 20) - (this.b - 8);
        y = i3;
        if (i3 < 0) {
            y = 0;
        }
        aH = 0;
        w = 0;
        v = 0;
        x = 0;
    }

    public final boolean b(int i2) {
        int i3 = v;
        int size = A[z] == 22 ? hw.by.size() : this.E.size();
        if (hw.bv.size() + sc.g.size() < size) {
            this.f = (size / 3) + 1;
        } else {
            this.f = ((hw.bv.size() + sc.g.size()) / 3) + 1;
        }
        if (this.f < 5) {
            this.f = 5;
        }
        if ((this.d % this.e != 2 || i2 != 1) && (this.d % this.e != 3 || i2 != -1)) {
            int i4 = (this.f * this.g) - this.c;
            aK = i4;
            if (i4 >= 0) {
                return false;
            }
            aK = 0;
            return false;
        }
        if (i2 == -1) {
            aK = ((((hw.bv.size() + sc.g.size()) / 3) + 1) * this.g) - this.c;
        } else {
            aK = (((size / 3) + 1) * this.g) - this.c;
        }
        if (aK < 0) {
            aK = 0;
        }
        int i5 = (this.d / this.e) - (v / this.g);
        int i6 = this.bh;
        aH = i6;
        v = i6;
        this.d = (((v / this.g) + i5) * this.e) + (this.d % this.e);
        this.bh = i3;
        return true;
    }

    private void f(int i2) {
        int i3 = (this.d % this.e) - (x / 18);
        int i4 = i3;
        if (i3 < 0) {
            i4 = 0;
        }
        int i5 = this.d / this.e;
        if ((this.d / this.e) + 2 == this.f && i2 == 1) {
            int i6 = 0;
            for (int i7 = 0; i7 < sc.l.length; i7++) {
                if (sc.l[i7].a - sc.l[i7].b > 0 && sc.l[i7].f) {
                    i6++;
                }
            }
            this.e = hw.bv.size() + i6;
            if (this.e < 6) {
                this.e = 6;
            }
            y = (this.e * 18) - this.b;
        } else {
            this.e = 6;
            y = 0;
        }
        if (i4 >= this.e) {
            i4 = this.e - 1;
        }
        this.d = (i5 * this.e) + i4;
        aH = 0;
        w = 0;
        v = 0;
        x = 0;
    }

    private void g(int i2) {
        int i3 = (this.d % this.e) - (x / 20);
        int i4 = i3;
        if (i3 < 0) {
            i4 = 0;
        }
        int i5 = this.d / this.e;
        if (i5 + 2 == 5 && i2 == 1) {
            this.e = hw.bv.size() + this.F.size();
            if (this.e < 6) {
                this.e = 6;
            }
            int i6 = ((this.e * 20) - this.b) + 6;
            y = i6;
            if (i6 < 0) {
                y = 0;
            }
        } else {
            this.e = 3;
            y = 0;
        }
        if (i4 >= this.e) {
            i4 = this.e - 1;
        }
        this.d = (i5 * this.e) + i4;
        aH = 0;
        w = 0;
        v = 0;
        x = 0;
    }

    @Override // defpackage.aae
    public final void d() throws NumberFormatException, IOException {
        acv.s.d();
        if (v != aH) {
            aJ = (aH - v) << 2;
            aI += aJ;
            v += aI >> 4;
            aI &= 15;
        }
        if (x != w) {
            aR = (w - x) << 2;
            aQ += aR;
            x += aQ >> 4;
            aQ &= 15;
        }
        if (Math.abs(aH - v) < 15 && v < 0) {
            aH = 0;
        }
        if (Math.abs(aH - v) < 10 && v > aK) {
            aH = aK;
        }
        if (0 != aS) {
            int i2 = aS + ((0 - aS) / 2);
            aS = i2;
            if (yg.d(i2) <= 1) {
                aS = 0;
            }
        }
        if (aM != aL) {
            aO = (aL - aM) << 2;
            aN += aO;
            aM += aN >> 4;
            aN &= 15;
        }
        if (A[z] == 31 && R != null && R.aZ != null) {
            if (acv.l % R.aR == 0) {
                this.o++;
                if (this.o > this.ay[R.bq == 3 ? (char) 0 : (char) 1].length - 1) {
                    this.o = 0;
                }
            }
            this.ax = this.ay[R.bq == 3 ? (char) 0 : (char) 1][this.o];
        }
        if (acv.u.a) {
            s();
        }
        if (A[z] != 0 || this.q == null || this.q.size() <= 0) {
            return;
        }
        this.U = acv.s.t.e - 1;
        if (this.U <= 0) {
            this.U = 0;
        }
        this.ba = this.q.size() % 42;
        this.bb = this.q.size();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) throws NumberFormatException {
        acv.s.a(graphics);
        graphics.translate(this.ap, this.aq);
        yi.a(graphics, -10, -10);
        if (A[z] == 0) {
            d.g.a(graphics, new StringBuffer(String.valueOf(this.Z + 1)).append("/").append((int) acv.s.t.e).toString(), 64, 28, 2);
        }
        if (this.aD) {
            int i2 = acv.n < 196 ? 126 : 139;
            d.i[0].a(graphics, new StringBuffer(String.valueOf(acv.s.t.bs)).append("$").toString(), 122, i2, 1);
            d.i[1].a(graphics, new StringBuffer(String.valueOf(acv.s.t.aW)).append("l").toString(), 5, i2, 0);
            if (acv.s.t.aX > -1) {
                if (acv.n > 190) {
                    d.i[1].a(graphics, new StringBuffer(String.valueOf(acv.s.t.aX)).append("lk").toString(), 63, 130, 2);
                } else {
                    d.i[1].a(graphics, new StringBuffer(String.valueOf(acv.s.t.aX)).append("lk").toString(), 5, 28, 0);
                }
            }
        }
        graphics.drawImage(yi.D, 6 - aY, 18, 3);
        graphics.drawRegion(yi.D, 0, 0, 11, 7, 2, 122 + aX, 19, 3);
        if (aY > 0) {
            aY = (byte) (aY - 1);
        }
        if (aX > 0) {
            aX = (byte) (aX - 1);
        }
        graphics.setColor(7961465);
        graphics.fillRect(21, 11, 88, 16);
        graphics.fillRect(20, 12, 90, 14);
        graphics.setColor(this.u ? 30611 : 2368548);
        graphics.fillRect(21, 12, 88, 14);
        graphics.setClip(21, 11, 88, 16);
        graphics.translate(-aS, 0);
        int iA = d.j[0].a(this.p);
        if (iA > 88) {
            this.aj -= this.ak;
            if (yg.d(this.aj) > ((iA - 88) / 2) + 5) {
                this.ak = -this.ak;
            }
        }
        d.j[0].a(graphics, this.p, 66 + this.aj, 12, 2);
        if (aS != 0) {
            d.j[0].a(graphics, this.aB, 66 + (100 * aT), 12, 2);
        }
        graphics.translate(aS, 0);
        graphics.translate(this.av, this.aw);
        graphics.setClip(-100, -100, 300, 300);
        switch (A[z]) {
            case 1:
                o(graphics);
                break;
            case 2:
                if (!this.u) {
                    graphics.setColor(7278866);
                    graphics.fillRect(5, this.d * 19, 119, 18);
                }
                graphics.drawImage(yi.y[1], 0, -20, 0);
                d.g.a(graphics, new StringBuffer(String.valueOf((int) acv.s.t.aA)).toString(), 107, -11, 2);
                d.g.a(graphics, new StringBuffer(String.valueOf((int) acv.s.t.aC)).toString(), 107, 8, 2);
                d.g.a(graphics, new StringBuffer(String.valueOf((int) acv.s.t.aE)).toString(), 107, 27, 2);
                d.g.a(graphics, new StringBuffer(String.valueOf((int) acv.s.t.aD)).toString(), 107, 46, 2);
                d.g.a(graphics, new StringBuffer(String.valueOf((int) acv.s.t.aF)).toString(), 107, 65, 2);
                d.g.a(graphics, new StringBuffer(String.valueOf((int) acv.s.t.aG)).toString(), 107, 84, 2);
                break;
            case 3:
                n(graphics);
                break;
            case 4:
                m(graphics);
                break;
            case 5:
                l(graphics);
                break;
            case 6:
                k(graphics);
                break;
            case 7:
                h(graphics);
                break;
            case 8:
                g(graphics);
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
            case 29:
            case 30:
            default:
                graphics.setClip(0, 0, (this.e * this.g) + 1, (5 * this.h) + 1);
                graphics.translate(0, -v);
                int i3 = v / this.h;
                int i4 = i3;
                if (i3 < 0) {
                    i4 = 0;
                }
                int i5 = i4 + (this.b / this.h);
                if (A[z] == 0 && i5 > 42) {
                    i5 = 42;
                }
                for (int i6 = i4; i6 < i5; i6++) {
                    for (int i7 = 0; i7 < this.e; i7++) {
                        int i8 = i7 * this.g;
                        int i9 = i6 * this.h;
                        graphics.setColor(6513507);
                        graphics.drawRect(i8, i9, this.g, this.h);
                        graphics.setColor(8684162);
                        graphics.drawRect(i8 + 1, i9 + 1, this.g - 2, this.h - 2);
                    }
                }
                if (!this.u) {
                    graphics.setColor(10595790);
                    graphics.fillRect(((this.d % this.e) * this.g) + 1, ((this.d / this.e) * this.h) + 1, this.g - 2, this.h - 2);
                }
                if (A[z] != 0) {
                    s(graphics);
                    break;
                } else {
                    r(graphics);
                    break;
                }
            case 21:
            case 25:
                f(graphics);
                break;
            case 22:
            case 23:
                d(graphics);
                break;
            case 26:
                e(graphics);
                break;
            case 27:
                j(graphics);
                break;
            case 28:
                c(graphics);
                break;
            case 31:
                p(graphics);
                break;
            case 32:
                b(graphics);
                break;
        }
        if (this.s) {
            acv.a(graphics);
            q(graphics);
        }
        super.a(graphics);
    }

    private int C() {
        int i2 = -1;
        for (int i3 = 0; i3 < this.aV.length; i3++) {
            if (this.aV[i3] == null) {
                i2++;
            }
        }
        return i2;
    }

    public final void c(int i2) {
        this.e = this.I.size() + this.F.size();
        if (this.e < 6) {
            this.e = 6;
        }
        this.f = 5;
        if (i2 == -1) {
            this.d = (this.f - 1) * this.e;
        } else {
            this.d -= this.f;
            if (this.d > (this.f * this.e) - 1) {
                this.d = (this.f * this.e) - 1;
            }
            if (this.d < (this.f - 1) * this.e) {
                this.d = (this.f - 1) * this.e;
            }
            int i3 = ((this.d % this.e) * this.g) - (this.b / 2);
            w = i3;
            if (i3 < 0) {
                w = 0;
            }
            if (w > y) {
                w = y;
            }
            x = w;
        }
        int i4 = (this.e * 20) - (this.b - 8);
        y = i4;
        if (i4 < 0) {
            y = 0;
        }
        if (i2 == -1) {
            aH = 0;
            w = 0;
            v = 0;
            x = 0;
        }
    }

    public final void r() {
        a((ql) this.I.elementAt(this.d % this.e), false, ((this.d % this.e) * 20) + 4, 86);
    }

    private void D() {
        ql qlVar;
        gz gzVar;
        if (this.s) {
            return;
        }
        Vector vector = new Vector();
        if (this.f != 1) {
            if (this.d % this.e >= 0 && this.d % this.e < this.I.size()) {
                ql qlVar2 = (ql) this.I.elementAt(this.d % this.e);
                if (C() > -1) {
                    vector.addElement(new s("Bỏ vào", new nm(this, qlVar2)));
                }
                vector.addElement(new s("Thông tin ", new nk(this)));
            } else if ((this.d - this.I.size()) % this.e >= 0 && (this.d - this.I.size()) % this.e < this.F.size()) {
                gz gzVar2 = (gz) this.F.elementAt((this.d - this.I.size()) % this.e);
                vector.addElement(new s("Bỏ vào", new ni(this, gzVar2)));
                vector.addElement(a(gzVar2, ((this.d % this.e) * 20) + 4, 86));
            }
        } else if (this.d > 5) {
            if (this.d % 6 >= 0 && this.d % 6 < this.G.size() && (gzVar = (gz) this.G.elementAt(this.d % 6)) != null) {
                vector.addElement(new s("Lấy ra", new ng(this, gzVar)));
            }
        } else if (this.d >= 0 && this.d < this.aV.length && (qlVar = this.aV[this.d]) != null) {
            vector.addElement(new s("Lấy ra", new nt(this, qlVar)));
        }
        acv.u.a(vector, 2);
    }

    final int a(boolean z2) {
        int i2 = 0;
        if (z2) {
            for (int i3 = 0; i3 < this.aV.length; i3++) {
                if (this.aV[i3] != null) {
                    i2++;
                }
            }
        } else {
            int size = this.G.size();
            for (int i4 = 0; i4 < size; i4++) {
                i2 += ((gz) this.G.elementAt(i4)).c;
            }
        }
        return i2;
    }

    private void a(Graphics graphics, int i2, int i3) throws NumberFormatException {
        int size = this.F.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (W == 1) {
                graphics.setColor(3276851);
                graphics.fillRect(i2 * 20, i3, 17, 17);
            }
            if (this.f != 1 && this.d % this.e == i2 && W == 1) {
                graphics.setColor(10595790);
                graphics.fillRect((this.d % this.e) * 20, (5 * this.h) + 1, 17, 16);
            }
            graphics.drawImage(yi.t, i2 * 20, i3, 0);
            gz gzVar = (gz) this.F.elementAt(i4);
            yi.a(graphics, yi.a(gzVar.a).l, (i2 * 20) + 10, i3 + 10);
            xv xvVarA = yi.a(gzVar.a);
            try {
                d.i[3].a(graphics, new StringBuffer(String.valueOf(Integer.parseInt(xvVarA.j.substring(xvVarA.j.length() - 1)))).toString(), i2 * 20, i3 - 2, 0);
            } catch (Exception unused) {
            }
            d.i[3].a(graphics, new StringBuffer(String.valueOf(gzVar.c)).toString(), (i2 * 20) + 14, i3 + 15, 1);
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(Graphics graphics) throws NumberFormatException {
        graphics.setClip(0, 0, this.b - 4, this.c + 4);
        for (int i2 = 0; i2 < 5; i2++) {
            graphics.drawImage(yi.t, this.aW[i2][0], this.aW[i2][1], 0);
        }
        graphics.setColor(10595790);
        if (this.f == 1 && this.d < 5) {
            graphics.fillRect(this.aW[this.d][0] + 1, this.aW[this.d][1] + 1, 16, 16);
        }
        for (int i3 = 0; i3 < this.aV.length; i3++) {
            if (this.aV[i3] != null) {
                a(graphics, this.aV[i3], this.aW[i3][0] + 10, this.aW[i3][1] + 10);
            }
        }
        Object[] objArr = 3;
        if (K == 3) {
            objArr = 2;
        } else if (K == 2) {
            objArr = true;
        }
        d.j[objArr == true ? 1 : 0].a(graphics, new StringBuffer().append(this.bi[objArr == true ? 1 : 0]).toString(), this.aW[2][0] + 10, this.aW[1][1], 2);
        d.j[0].a(graphics, new StringBuffer("Số Đá: ").append((int) M).toString(), this.aW[2][0] + 10, 3 * this.h, 2);
        if (this.f == 1 && this.d >= 6 && this.d < 12) {
            graphics.fillRect(((this.d % 6) * 20) + 5, (4 * this.h) - 4, 16, 16);
        }
        for (int i4 = 0; i4 < 6; i4++) {
            graphics.drawImage(yi.t, (i4 * 20) + 4, (4 * this.h) - 5, 0);
        }
        int size = this.G.size();
        for (int i5 = 0; i5 < size; i5++) {
            gz gzVar = (gz) this.G.elementAt(i5);
            xv xvVarA = yi.a(gzVar.a);
            int i6 = Integer.parseInt(xvVarA.j.substring(xvVarA.j.length() - 1));
            yi.a(graphics, yi.a(gzVar.a).l, ((i5 % 6) * 20) + (this.g / 2) + 3, (4 * this.h) + 3);
            d.i[3].a(graphics, new StringBuffer(String.valueOf(i6)).toString(), ((i5 % 6) * 20) + 5, (4 * this.h) - 7, 0);
            d.i[3].a(graphics, new StringBuffer(String.valueOf(gzVar.c)).toString(), ((i5 % 6) * 20) + (this.g / 2) + 10, (4 * this.h) + 8, 1);
        }
        graphics.translate(-x, 0);
        if (this.f != 1) {
            graphics.fillRect((this.d % this.e) * 20, (5 * this.h) + 1, 17, 16);
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.I.size(); i8++) {
            ql qlVar = (ql) this.I.elementAt(i8);
            graphics.drawImage(yi.t, i7 * 20, 5 * this.h, 0);
            qlVar.a(graphics, (i7 * 20) + 8, (this.h * 5) + 8);
            i7++;
        }
        a(graphics, i7, 5 * this.h);
        for (int size2 = i7 + this.F.size(); size2 < 6; size2++) {
            graphics.drawImage(yi.t, size2 * 20, 5 * this.h, 0);
        }
    }

    private void c(Graphics graphics) throws NumberFormatException {
        graphics.setClip(0, 0, this.b, this.c);
        for (int i2 = 0; i2 < this.H.size(); i2++) {
            kq kqVar = (kq) this.H.elementAt(i2);
            d.j[0].a(graphics, new StringBuffer(String.valueOf(kqVar.a)).append(": ").append((int) kqVar.c).append(" Cái.").toString(), 0, (i2 * 13) + 2, 0);
        }
        graphics.setColor(16766498);
        graphics.fillRect(0, 4 + (this.H.size() * 13), this.b, 2);
        graphics.fillRect(0, 4 + (this.h * 3) + (this.H.size() * 13), this.b, 2);
        graphics.setColor(10595790);
        if (this.d / this.e < 2) {
            graphics.translate(-x, 0);
            graphics.fillRect(((this.d % this.e) * this.g) + 4, (this.H.size() * 13) + ((this.d / this.e) * this.g) + 13, 17, 17);
        }
        int i3 = 0;
        int size = this.G.size() / 2;
        int i4 = size;
        if (size < 6) {
            i4 = 6;
        }
        for (int i5 = 0; i5 < this.G.size(); i5++) {
            gz gzVar = (gz) this.G.elementAt(i5);
            graphics.drawImage(yi.t, ((i5 % i4) * this.g) + 4, (this.H.size() * 13) + ((i5 / i4) * this.g) + 13, 0);
            yi.a(graphics, yi.a(gzVar.a).l, ((i5 % i4) * this.g) + (this.g / 2) + 4, (this.H.size() * 13) + 13 + ((i5 / i4) * this.g) + (this.g / 2));
            d.i[3].a(graphics, new StringBuffer(String.valueOf(gzVar.c)).toString(), ((i5 % i4) * this.g) + (this.g / 2) + 4, (this.H.size() * 13) + 13 + ((i5 / i4) * this.g) + (this.g / 2), 1);
            i3++;
        }
        while (i3 < 12) {
            graphics.drawImage(yi.t, ((i3 % 6) * this.g) + 4, (this.H.size() * 13) + ((i3 / 6) * this.g) + 13, 0);
            i3++;
        }
        if (this.d / this.e < 2) {
            graphics.translate(x, 0);
        }
        if (this.d / this.e >= 2) {
            graphics.translate(-x, 0);
            graphics.fillRect(((this.d % this.e) * this.g) + 4, this.h * 5, 17, 17);
        }
        c(graphics, 0, this.h * 5);
        for (int size2 = 0 + this.F.size(); size2 < 6; size2++) {
            graphics.drawImage(yi.t, (size2 * 20) + 4, 5 * this.h, 0);
        }
    }

    private static void b(Graphics graphics, int i2, int i3) {
        graphics.setColor(10595790);
        graphics.fillRect(i2, i3, 16, 16);
    }

    private void d(Graphics graphics) {
        graphics.setClip(0, 0, this.b, this.c);
        if (this.d % this.e < 3) {
            graphics.translate(0, -v);
            if (!this.u) {
                b(graphics, ((this.d % this.e) * 18) + 1, ((this.d / this.e) * 18) + 1);
            }
        } else {
            graphics.translate(0, -this.bh);
        }
        for (int i2 = 0; i2 < this.f; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                graphics.drawImage(yi.t, i3 * 18, i2 * 18, 0);
            }
        }
        for (int i4 = 0; i4 < hw.bv.size(); i4++) {
            int i5 = (i4 % 3) * 18;
            int i6 = (i4 / 3) * 18;
            ql qlVar = (ql) hw.bv.elementAt(i4);
            if (qlVar.z) {
                graphics.setColor(7706352);
                graphics.fillRect(i5 + 2, i6 + 2, 14, 14);
            }
            qlVar.a(graphics, i5 + 9, i6 + 9);
        }
        int size = hw.bv.size();
        for (int i7 = 0; i7 < sc.g.size(); i7++) {
            int i8 = (size % 3) * 18;
            int i9 = (size / 3) * 18;
            gz gzVar = (gz) sc.g.elementAt(i7);
            yi.a(graphics, yi.a(gzVar.a).l, i8 + 9, i9 + 9);
            d.i[3].a(graphics, new StringBuffer(String.valueOf(gzVar.c)).toString(), i8 + 18, (i9 + 18) - d.i[3].b(), 1);
            size++;
        }
        if (this.d % this.e > 2) {
            graphics.translate(0, this.bh);
            graphics.translate(0, -v);
        } else {
            graphics.translate(0, v);
            graphics.translate(0, -this.bh);
        }
        for (int i10 = 0; i10 < this.f; i10++) {
            for (int i11 = 0; i11 < 3; i11++) {
                graphics.setColor(6568449);
                graphics.fillRect((i11 * 18) + 54, i10 * 18, 18, 18);
                graphics.drawImage(yi.t, (i11 * 18) + 54, i10 * 18, 0);
            }
        }
        if (this.d % this.e > 2 && !this.u) {
            b(graphics, ((this.d % this.e) * 18) + 1, ((this.d / this.e) * 18) + 1);
        }
        Vector vector = A[z] == 22 ? hw.by : this.E;
        for (int i12 = 0; i12 < vector.size(); i12++) {
            if (vector.elementAt(i12) instanceof ql) {
                ((ql) vector.elementAt(i12)).a(graphics, ((i12 % 3) * 18) + 54 + 9, ((i12 / 3) * 18) + 9);
            } else {
                yi.a(graphics, yi.a(((dq) vector.elementAt(i12)).b).l, ((i12 % 3) * 18) + 54 + 9, ((i12 / 3) * 18) + 9);
            }
        }
    }

    private void e(Graphics graphics) throws NumberFormatException {
        graphics.setClip(4, 0, this.b - 8, this.c);
        for (int i2 = 0; i2 < 5; i2++) {
            graphics.drawImage(yi.t, this.aW[i2][0], this.aW[i2][1], 0);
        }
        graphics.setColor(10595790);
        if (this.f == 1 && this.d < 5) {
            graphics.fillRect(this.aW[this.d][0] + 1, this.aW[this.d][1] + 1, 16, 16);
        }
        for (int i3 = 0; i3 < this.G.size(); i3++) {
            yi.a(graphics, yi.a(((dq) this.G.elementAt(i3)).b).l, this.aW[i3][0] + 10, this.aW[i3][1] + 10);
        }
        graphics.translate(-x, 0);
        if (this.f != 1) {
            graphics.fillRect(((this.d % this.e) * 20) + 4, (5 * this.h) + 1, 16, 16);
        }
        c(graphics, 0, this.h * 5);
        for (int size = 0 + this.F.size(); size < 6; size++) {
            graphics.drawImage(yi.t, (size * 20) + 4, 5 * this.h, 0);
        }
    }

    private void c(Graphics graphics, int i2, int i3) throws NumberFormatException {
        for (int i4 = 0; i4 < this.F.size(); i4++) {
            if ((V == 1 && A[z] == 28) || ((X == 1 && A[z] == 21) || (Y == 1 && A[z] == 25))) {
                graphics.setColor(3276851);
                graphics.fillRect((i2 * 20) + 4, i3, 17, 17);
            }
            if (V == 1 && this.d / this.e >= 2 && this.d % this.e == i2) {
                graphics.setColor(10595790);
                graphics.fillRect(((this.d % this.e) * this.g) + 4, this.h * 5, 17, 17);
            }
            if (this.d / this.e == 4 && X == 1 && A[z] == 21 && this.d % this.e == i2) {
                graphics.setColor(10595790);
                graphics.fillRect(((this.d % this.e) * this.g) + 4, (4 * this.h) + 1, 17, 17);
            }
            if (this.d / this.e == 4 && Y == 1 && A[z] == 25 && this.d % this.e == i2) {
                graphics.setColor(10595790);
                graphics.fillRect(((this.d % this.e) * this.g) + 4, (4 * this.h) + 1, 17, 17);
            }
            graphics.drawImage(yi.t, (i2 * 20) + 4, i3, 0);
            gz gzVar = (gz) this.F.elementAt(i4);
            yi.a(graphics, yi.a(gzVar.a).l, (i2 * 20) + 10 + 4, i3 + 8);
            if (A[z] != 21) {
                xv xvVarA = yi.a(gzVar.a);
                try {
                    d.i[3].a(graphics, new StringBuffer(String.valueOf(Integer.parseInt(xvVarA.j.substring(xvVarA.j.length() - 1)))).toString(), (i2 * 20) + 4, i3, 0);
                } catch (Exception unused) {
                }
            }
            d.i[3].a(graphics, new StringBuffer(String.valueOf(gzVar.c)).toString(), (i2 * 20) + 16 + 4, i3 + 10, 1);
            i2++;
        }
    }

    private void f(Graphics graphics) throws NumberFormatException {
        if (!this.u && acv.l % 10 > 3 && this.d / this.e < 4) {
            graphics.setColor(10595790);
            if (this.d % this.e != 1 || this.d / this.e == 4) {
                graphics.fillRect(((this.d % this.e) * 50) + 4, ((this.d / this.e) * this.h) + 1, 17, 17);
            } else {
                graphics.fillRect(25, 0, 75, 86);
            }
        }
        for (int i2 = 0; i2 < 8; i2++) {
            graphics.drawImage(yi.t, ((i2 / 4) * 5 * this.g) + 4, (i2 % 4) * this.h, 0);
        }
        graphics.setColor(10595790);
        graphics.drawRect(25, 0, 75, 86);
        graphics.setClip(4, 0, this.b - 8, this.c);
        if (this.am != null) {
            graphics.drawImage(this.am, 63, 43, 3);
        }
        for (int i3 = 0; i3 < sc.f.size(); i3++) {
            yi.a(graphics, yi.a(((dq) sc.f.elementAt(i3)).b).l, ((i3 % 2) * 100) + 10 + 3, ((i3 / 2) * this.h) + (this.h / 2));
        }
        graphics.translate(-x, 0);
        if (this.d / this.e == 4) {
            graphics.fillRect(((this.d % this.e) * this.g) + 4, (4 * this.h) + 1, 17, 17);
        }
        int i4 = 0;
        for (int i5 = 0; i5 < hw.bv.size(); i5++) {
            graphics.drawImage(yi.t, (i4 * this.g) + 4, 4 * this.h, 0);
            ((ql) hw.bv.elementAt(i5)).a(graphics, (i4 * 20) + 10 + 4, (4 * this.h) + 8);
            i4++;
        }
        c(graphics, i4, 4 * this.h);
        for (int size = i4 + this.F.size(); size <= 6; size++) {
            graphics.drawImage(yi.t, (size * 20) + 4, 4 * this.h, 0);
        }
    }

    private void g(Graphics graphics) {
        graphics.setClip(0, 0, this.b, this.c + 18);
        for (int i2 = 0; i2 < 5; i2++) {
            for (int i3 = 0; i3 < 6; i3++) {
                if (i3 > 2) {
                    graphics.setColor(6568449);
                    graphics.fillRect(i3 * 18, i2 * 18, 18, 18);
                }
                graphics.drawImage(yi.t, i3 * 18, i2 * 18, 0);
            }
        }
        graphics.translate(-x, 0);
        if (!this.u) {
            graphics.setColor(10595790);
            graphics.fillRect(((this.d % this.e) * 18) + 1, ((this.d / this.e) * 18) + 1, 16, 16);
        }
        int i4 = 0;
        for (int i5 = 0; i5 < hw.bv.size(); i5++) {
            ql qlVar = (ql) hw.bv.elementAt(i5);
            yc ycVarB = yi.b((int) qlVar.r);
            graphics.drawImage(yi.t, i4, 90, 0);
            if (qlVar.z) {
                graphics.setColor(7706352);
                graphics.fillRect(i4 + 2, 92, 14, 14);
            }
            ko.a(graphics, ycVarB.h, i4 + 9, 99);
            i4 += 18;
        }
        for (int i6 = 0; i6 < sc.l.length; i6++) {
            if (sc.l[i6].a - sc.l[i6].b > 0 && sc.l[i6].f) {
                graphics.drawImage(yi.t, i4, 90, 0);
                ko.a(graphics, (short) (sc.l[i6].e + 5500), i4 + 9, 98);
                d.i[3].a(graphics, new StringBuffer(String.valueOf(sc.l[i6].a - sc.l[i6].b)).toString(), i4 + 9, 99, 1);
                i4 += 18;
            }
        }
        if (i4 / 18 < 6) {
            for (int i7 = 0; i7 < 6 - (i4 / 18); i7++) {
                graphics.drawImage(yi.t, i4 + (i7 * 18), 90, 0);
            }
        }
        graphics.translate(x, 0);
        Vector vector = acv.s.t.j;
        Vector vector2 = acv.s.t.k;
        int size = vector.size();
        for (int i8 = 0; i8 < size; i8++) {
            a(graphics, vector.elementAt(i8), (i8 % 3) * 18, (i8 / 3) * 18);
        }
        int size2 = vector2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            a(graphics, vector2.elementAt(i9), 54 + ((i9 % 3) * 18), (i9 / 3) * 18);
        }
    }

    private static void a(Graphics graphics, Object obj, int i2, int i3) {
        if (obj instanceof ql) {
            ((ql) obj).a(graphics, i2 + 9, i3 + 9);
            return;
        }
        ub ubVar = (ub) obj;
        ko.a(graphics, (short) (ubVar.e + 5500), i2 + 9, i3 + 9);
        d.i[3].a(graphics, new StringBuffer(String.valueOf(ubVar.a)).toString(), i2 + 17, i3 + 9, 1);
    }

    private void h(Graphics graphics) {
        d.j[0].a(graphics, new String[]{"Kiếm sỹ", "Chiến binh", "Pháp sư", "Đấu sỹ", "Cung thủ"}[acv.s.t.aP], 60, -14, 2);
        graphics.setColor(11908533);
        graphics.fillRect(-8, 0, 133, 1);
        graphics.fillRect(-8, 30, 133, 1);
        graphics.setClip(0, 0, this.b, this.c);
        graphics.translate(-x, 0);
        for (int i2 = 0; i2 < this.e; i2++) {
            ko.a.a(((bt) ((Vector) abj.A.elementAt(acv.s.t.aP)).elementAt(i2)).c, (i2 * 23) + (this.g / 2), this.c / 2, 0, 3, graphics);
            graphics.drawImage(yi.N, (i2 * 23) + (this.g / 2), this.c / 2, 3);
        }
        if (!this.u && acv.l % 10 > 3) {
            graphics.setColor(14139920);
            graphics.drawRect(this.d * this.g, 5, this.g - 2, 20);
        }
        if (this.u) {
            return;
        }
        graphics.translate(x, 0);
        graphics.setClip(-10, 28, 133, 72);
        graphics.translate(0, -v);
        if (this.aC != null) {
            for (int i3 = 0; i3 < this.aC.size(); i3++) {
                String str = (String) this.aC.elementAt(i3);
                if (str.substring(0, 1).equals("`")) {
                    d.j[0].a(graphics, str.substring(1, str.length()), -5, 30 + (i3 * 12), 0);
                } else {
                    d.h.a(graphics, str, -5, 30 + (i3 * 12), 0);
                }
            }
        }
    }

    private void i(Graphics graphics) {
        graphics.setColor(11908533);
        graphics.drawRect(0, 0, this.b, this.c + 1);
        graphics.setClip(0, 0, this.b, this.c + 1);
        graphics.translate(0, 1 - v);
    }

    private void j(Graphics graphics) {
        i(graphics);
        for (int i2 = 0; i2 < this.aU.size(); i2++) {
            String str = (String) this.aU.elementAt(i2);
            if (str.length() < 2 || !str.substring(0, 1).equals("`")) {
                d.h.a(graphics, str, 4, i2 * 15, 0);
            } else {
                d.j[0].a(graphics, str.substring(1, str.length()), 4, i2 * 15, 0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    private static String h(int i2) {
        Object Replace;
        String strReplace = "";
        if (i2 == 0 && abj.ba != null) {
            strReplace = abj.ba.a().replace((char) 194, (char) 226).replace((char) 212, (char) 244);
        }
        if (abj.bb != null && i2 == 1) {
            try {
                strReplace = abj.bb.a().replace((char) 194, (char) 226).replace((char) 212, (char) 244);
            } catch (Exception e) {
            }
        }
        if (abj.bc != null && (Replace = i2) == 2) {
            try {
                Replace = abj.bc.a().replace((char) 194, (char) 226).replace((char) 212, (char) 244);
                strReplace = Replace;
            } catch (Exception e2) {
                Replace.printStackTrace();
            }
        }
        return strReplace;
    }

    private void k(Graphics graphics) {
        i(graphics);
        String strH = h(0);
        String strH2 = h(1);
        String strH3 = h(2);
        if (strH.equals("") && strH2.equals("") && strH3.equals("")) {
            d.h.a(graphics, "Chưa nhận nhiệm vụ", 8, 1, 0);
            return;
        }
        String[] strArr = null;
        if (!strH.equals("")) {
            String[] strArrA = yg.a(strH, "|");
            String[] strArr2 = new String[strArrA.length + 1];
            strArr = strArr2;
            strArr2[0] = abj.ba.i;
            for (int i2 = 0; i2 < strArrA.length; i2++) {
                strArr[i2 + 1] = strArrA[i2];
            }
        }
        int length = 0;
        if (strArr != null) {
            d.j[0].a(graphics, strArr[0], 4, 0, 0);
            for (int i3 = 1; i3 < strArr.length; i3++) {
                d.h.a(graphics, strArr[i3], 4, i3 * 15, 0);
            }
            length = strArr.length;
        }
        String[] strArr3 = null;
        if (!strH2.equals("")) {
            String[] strArrA2 = yg.a(strH2, "|");
            String[] strArr4 = new String[strArrA2.length + 1];
            strArr3 = strArr4;
            strArr4[0] = abj.bb.i;
            for (int i4 = 0; i4 < strArrA2.length; i4++) {
                strArr3[i4 + 1] = strArrA2[i4];
            }
        }
        if (strArr3 != null) {
            d.j[0].a(graphics, strArr3[0], 4, length * 15, 0);
            for (int i5 = 1; i5 < strArr3.length; i5++) {
                d.h.a(graphics, strArr3[i5], 4, (i5 + length) * 15, 0);
            }
            length += strArr3.length;
        }
        String[] strArr5 = null;
        if (!strH3.equals("")) {
            String[] strArrA3 = yg.a(strH3, "|");
            String[] strArr6 = new String[strArrA3.length + 1];
            strArr5 = strArr6;
            strArr6[0] = abj.bc.i;
            for (int i6 = 0; i6 < strArrA3.length; i6++) {
                strArr5[i6 + 1] = strArrA3[i6];
            }
        }
        if (strArr5 != null) {
            d.j[0].a(graphics, strArr5[0], 4, length * 15, 0);
            for (int i7 = 1; i7 < strArr5.length; i7++) {
                d.h.a(graphics, strArr5[i7], 4, (i7 + length) * 15, 0);
            }
        }
    }

    private void l(Graphics graphics) {
        i(graphics);
        int size = hw.bx.size();
        if (size <= 0) {
            d.h.a(graphics, "Chưa có nhóm", 8, 5, 0);
            return;
        }
        if (!this.u) {
            graphics.setColor(6448384);
            graphics.fillRect(2, this.d << 5, 131, 32);
        }
        for (int i2 = 0; i2 < size; i2++) {
            xz xzVar = (xz) hw.bx.elementAt(i2);
            d.h.a(graphics, new StringBuffer("NV:").append(xzVar.b).toString(), 8, i2 * 33, 0);
            d.h.a(graphics, new StringBuffer("LV: ").append(xzVar.c).toString(), 8, ((i2 << 1) + 1) << 4, 0);
            graphics.setColor(16777215);
            graphics.fillRect(2, (((i2 << 1) + 1) << 4) + 15, 131, 1);
        }
    }

    private void m(Graphics graphics) {
        i(graphics);
        if (this.bd != null) {
            for (int i2 = 0; i2 < this.bd.length; i2++) {
                d.h.a(graphics, this.bd[i2], 4, 5 + (i2 * 12), 0);
            }
        }
        if (i != null) {
            for (int i3 = 0; i3 < i.length; i3++) {
                d.h.a(graphics, i[i3], 4, 5 + ((i3 + this.bd.length + 1) * 12), 0);
            }
        }
    }

    private void n(Graphics graphics) {
        d.g.a(graphics, new StringBuffer(String.valueOf((int) acv.s.t.aB)).toString(), 105, -8, 2);
        d.j[0].a(graphics, "Điểm kỹ năng: ", 60, -14, 2);
        graphics.setColor(11908533);
        graphics.fillRect(-8, 0, 133, 1);
        graphics.fillRect(-8, 30, 133, 1);
        graphics.setClip(-3, 0, this.b + 6, this.c);
        graphics.translate(-x, 0);
        for (int i2 = 0; i2 < this.e; i2++) {
            ko.a.a(i2, (i2 * 23) + (this.g / 2), this.c / 2, 0, 3, graphics);
            graphics.drawImage(yi.N, (i2 * 23) + (this.g / 2), this.c / 2, 3);
            d.i[1].a(graphics, new StringBuffer(String.valueOf((int) hw.aT[i2])).toString(), ((i2 * 23) + this.g) - 4, (this.c / 2) + 5, 1);
        }
        if (!this.u && acv.l % 10 > 3) {
            graphics.setColor(14139920);
            graphics.drawRect(this.d * this.g, 5, this.g - 2, this.h + 1);
        }
        if (this.u) {
            return;
        }
        if (this.d < 0) {
            this.d = 0;
        } else if (this.d > qz.k[acv.s.t.aP].length - 1) {
            this.d = qz.k[acv.s.t.aP].length - 1;
        }
        graphics.translate(x, 0);
        graphics.setClip(-11, 32, 138, 68);
        String string = qz.k[acv.s.t.aP][this.d];
        byte b = hw.aT[this.d];
        if (b == 9) {
            string = new StringBuffer(String.valueOf(string)).append(" MAX").append((int) b).toString();
        } else if (b >= 1) {
            string = new StringBuffer(String.valueOf(string)).append(" lv ").append((int) b).toString();
        }
        String[] strArrI = acv.s.t.i(this.d);
        graphics.translate(0, -v);
        d.j[0].a(graphics, string, -5, 29 + (this.be ? v : 0), 0);
        int i3 = 40;
        for (String str : strArrI) {
            d.h.a(graphics, str, -5, i3 + (this.be ? v : 0), 0);
            i3 += 12;
        }
    }

    private void o(Graphics graphics) {
        R.a(graphics, (short) 58, (short) 90);
        if (this.ae != null && acv.l % 16 >= 8) {
            graphics.drawImage(this.ae, this.b / 2, 0, 17);
        }
        graphics.drawImage(yi.y[0], 0, 0, 0);
        graphics.drawImage(yi.r, 25, 83, 0);
        if (!this.u && acv.l % 10 > 3) {
            graphics.setColor(10595790);
            if (this.d % 3 != 1 && this.d != 4) {
                graphics.fillRect(3 + (((this.d % this.e) - (this.d % this.e > 0 ? 1 : 0)) * this.g), 3 + ((this.d / this.e) * 21), 16, 16);
            } else if (this.d == 4) {
                graphics.fillRect(26, 84, 16, 16);
            } else {
                graphics.fillRect(this.g - 23, 84, 16, 16);
            }
        }
        if (R.aU != null) {
            int size = R.aU.size();
            for (int i2 = 0; i2 < size; i2++) {
                ql qlVar = (ql) R.aU.elementAt(i2);
                yc ycVarB = yi.b((int) qlVar.r);
                if (ycVarB.c != 8) {
                    a(graphics, qlVar, bj[ycVarB.c], bk[ycVarB.c]);
                } else if (qlVar.L == 1) {
                    a(graphics, qlVar, 107, 52);
                } else {
                    a(graphics, qlVar, 107, 73);
                }
            }
        }
        if (R.al <= -1 || acv.s.t.bL) {
            return;
        }
        ko.a(graphics, (short) (R.am + 7500), 82, 92);
    }

    private void p(Graphics graphics) {
        yc ycVarB;
        if (R != null && R.aZ != null && (R.cl != -1 || R.bc > -1)) {
            graphics.drawRegion(R.aZ, 0, R.aO * this.ax, R.aN, R.aO, 0, yi.y[0].getWidth() / 2, yi.y[0].getHeight() / 2, 3);
        }
        graphics.drawImage(yi.y[0], 0, 0, 0);
        graphics.setColor(2368548);
        for (int i2 = 0; i2 < 10; i2++) {
            graphics.fillRect(3 + ((i2 % 2) * this.g), 3 + ((i2 / 2) * 21), 16, 16);
        }
        if (!this.u && acv.l % 10 > 3) {
            graphics.setColor(10595790);
            graphics.fillRect(3 + ((this.d % this.e) * this.g), 3 + ((this.d / this.e) * 21), 16, 16);
        }
        if (R != null) {
            if (R.aV != null && (R.cl != -1 || R.bc > -1)) {
                int size = R.aV.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ql qlVar = (ql) R.aV.elementAt(i3);
                    if (qlVar != null && (ycVarB = yi.b((int) qlVar.r)) != null) {
                        a(graphics, qlVar, bj[ycVarB.c], bk[ycVarB.c]);
                    }
                }
            }
            if (R.al <= -1 || R == null) {
                return;
            }
            if (R.cl != -1 || R.bc > -1) {
                ko.a(graphics, (short) (R.am + 7500), 82, 92);
            }
        }
    }

    private static void a(Graphics graphics, ql qlVar, int i2, int i3) {
        ko.a(graphics, yi.b((int) qlVar.r).h, i2, i3);
    }

    private void q(Graphics graphics) {
        if (this.as < 0) {
            this.as = 10;
        }
        graphics.setColor(25695);
        graphics.fillRect(this.ar, this.as, this.at, this.au + (this.C * 15));
        graphics.setColor(16774720);
        graphics.drawRect(this.ar, this.as, this.at - 1, (this.au - 1) + (this.C * 15));
        int i2 = 0;
        graphics.setClip(this.ar, this.as, this.at, (this.au + (this.C * 15)) - 2);
        graphics.translate(0, -aM);
        for (int i3 = 0; i3 < this.aA.length + this.C; i3++) {
            if (i3 == 1 && this.aZ != null && this.aZ.length > 0) {
                for (int i4 = 0; i4 < this.aZ.length; i4++) {
                    graphics.drawImage(yi.M, this.ar + 12 + (i4 * 20), this.as + 12 + i2, 3);
                    if (this.aZ[i4] != -1) {
                        yi.a(graphics, this.aZ[i4], this.ar + 12 + (i4 * 20), this.as + 12 + i2);
                    }
                }
                i2 += 18;
            }
            if (!this.aA[i3].equals("")) {
                byte bCharAt = (byte) (this.aA[i3].charAt(0) - '0');
                int i5 = 1;
                if (!a(this.aA[i3].charAt(0))) {
                    bCharAt = 0;
                    i5 = 0;
                }
                d.j[bCharAt >= 6 ? (byte) 0 : bCharAt].a(graphics, this.aA[i3].substring(i5), this.ar + 4, this.as + 4 + i2, 0);
                i2 += 15;
            }
        }
        if (this.C < 0) {
            this.C++;
        }
    }

    public static boolean a(char c) {
        return c >= '0' && c <= '9';
    }

    private void r(Graphics graphics) {
        s sVar;
        try {
            int i2 = (v / this.h) * this.e;
            int i3 = i2;
            if (i2 < 0) {
                i3 = 0;
            }
            int i4 = i3 + (this.e * this.f);
            int i5 = i4;
            if (i4 > 42) {
                i5 = 42;
            }
            if ((this.Z * 42) + 42 > this.bb) {
                i5 = this.ba;
            }
            for (int i6 = i3; i6 < i5; i6++) {
                if (this.T) {
                    return;
                }
                int i7 = i6 + (this.Z * 42);
                if (i7 < this.q.size() && (sVar = (s) this.q.elementAt(i7)) != null) {
                    sVar.a(graphics, ((i6 % this.e) * this.g) + (this.g / 2), ((i6 / this.e) * this.h) + (this.h / 2));
                }
            }
        } catch (Exception unused) {
        }
    }

    private void s(Graphics graphics) {
        try {
            int i2 = (v / this.h) * this.e;
            int i3 = i2;
            if (i2 < 0) {
                i3 = 0;
            }
            int i4 = i3 + (this.e * this.f);
            int size = i4;
            if (i4 > this.q.size()) {
                size = this.q.size();
            }
            for (int i5 = i3; i5 < size; i5++) {
                if (this.T) {
                    return;
                }
                ((s) this.q.elementAt(i5)).a(graphics, ((i5 % this.e) * this.g) + (this.g / 2), ((i5 / this.e) * this.h) + (this.h / 2));
            }
        } catch (Exception unused) {
        }
    }

    private void E() {
        this.q.removeAllElements();
        int size = yi.f.size();
        for (int i2 = 0; i2 < size; i2++) {
            xv xvVar = (xv) yi.f.elementAt(i2);
            int i3 = i2;
            if (xvVar.g == z && xvVar.q) {
                this.q.addElement(new no(this, "", new nq(this, xvVar, i3), xvVar));
            }
        }
    }

    public final void s() {
        this.s = false;
        this.aZ = null;
    }

    private void a(String str, int i2, int i3) {
        if (this.s) {
            this.C = 0;
            s();
            return;
        }
        this.s = true;
        String strReplace = str.replace((char) 194, (char) 226);
        this.at = 125;
        this.ar = (((i2 + this.ap) + this.av) - (this.at / 2)) + 9;
        this.as = i3 + this.aq + this.aw + 18;
        this.aA = d.b.a(strReplace, this.at - 10);
        this.au = (this.aA.length * 15) + 8 + (this.aZ != null ? 16 : 0);
        this.ar -= x;
        if (1 + this.ar + this.at > acv.m) {
            this.ar = (acv.m - this.at) - 1;
        } else if (1 + this.ar < 0) {
            this.ar = -1;
        }
        this.as -= v;
        if (this.C == 0) {
            this.C = -(this.aA.length - 1);
        }
        aL = 0;
        aM = 0;
        aP = 0;
        if (this.au > 100) {
            int i4 = this.au - 100;
            aP = i4;
            if (i4 < 0) {
                aP = 0;
            }
            this.au = 100;
        }
        if (this.as + this.au > acv.n - 20) {
            this.as = (acv.n - 20) - this.au;
        }
        if (this.as < 0) {
            this.as = 10;
        }
    }

    public static int d(int i2) {
        return acv.s.t.br[i2];
    }

    private Vector F() {
        Vector vector = new Vector();
        int i2 = 0;
        int length = sc.l.length;
        for (int i3 = 1; i3 < length; i3++) {
            int i4 = i3;
            if (d(i3) > 0) {
                vector.addElement(new ma(this, "", new nw(this, i4, i2), i4));
                i2++;
            }
        }
        int size = sc.i.size();
        for (int i5 = 0; i5 < size; i5++) {
            gz gzVar = (gz) sc.i.elementAt(i5);
            vector.addElement(new lw(this, "", new ly(this, gzVar, i2), gzVar));
            i2++;
        }
        int size2 = sc.h.size();
        for (int i6 = 0; i6 < size2; i6++) {
            int i7 = i2;
            gz gzVar2 = (gz) sc.h.elementAt(i6);
            vector.addElement(new mi(this, "", new lu(this, gzVar2, i7), gzVar2, i7, yi.a(gzVar2.a)));
            i2++;
        }
        int size3 = sc.g.size();
        for (int i8 = 0; i8 < size3; i8++) {
            gz gzVar3 = (gz) sc.g.elementAt(i8);
            vector.addElement(new me(this, "", new mg(this, gzVar3, i2), gzVar3, yi.a(gzVar3.a)));
            i2++;
        }
        int size4 = hw.bw.size();
        for (int i9 = 0; i9 < size4; i9++) {
            abz abzVar = (abz) hw.bw.elementAt(i9);
            vector.addElement(new lr(this, "", new mc(this, abzVar, i2), abzVar));
            i2++;
        }
        int size5 = hw.bv.size();
        for (int i10 = 0; i10 < size5; i10++) {
            ql qlVar = (ql) hw.bv.elementAt(i10);
            vector.addElement(new mp(this, "", new mq(this, qlVar, i2), qlVar));
            i2++;
        }
        if (sc.m != null) {
            int length2 = sc.m.length;
            for (int i11 = 0; i11 < length2; i11++) {
                int i12 = i11;
                if (sc.m[i11] > 0) {
                    vector.addElement(new lb(this, "", new ld(this, i12, i2), aq.b[i11] + 8000, new StringBuffer(String.valueOf((int) sc.m[i11])).toString()));
                }
            }
        }
        return vector;
    }

    protected final void a(short s, int i2, int i3) {
        xv xvVarA = yi.a(s);
        String string = new StringBuffer(String.valueOf(ql.a(xvVarA.j, "0"))).append(ql.a(xvVarA.k, "0")).toString();
        if (this.t) {
            string = new StringBuffer(String.valueOf(string)).append(ql.a(new StringBuffer("Giá bán lại: ").append(xvVarA.r / 5).toString(), "0")).toString();
        }
        a(string, i2, i3);
    }

    protected final void b(short s, int i2, int i3) {
        xv xvVarA = yi.a(s);
        String string = new StringBuffer(String.valueOf(new StringBuffer(String.valueOf(ql.a(xvVarA.j, "0"))).append(" - Đã khóa").toString())).append(ql.a(xvVarA.k, "0")).toString();
        if (this.t) {
            string = new StringBuffer(String.valueOf(string)).append(ql.a(new StringBuffer("Giá bán lại: ").append(xvVarA.r / 5).toString(), "0")).toString();
        }
        a(string, i2, i3);
    }

    protected final void a(dq dqVar, int i2, int i3) {
        xv xvVarA = yi.a(dqVar.b);
        String string = new StringBuffer(String.valueOf(ql.a(xvVarA.j, "0"))).append(ql.a(xvVarA.k, "0")).toString();
        if (this.t) {
            string = new StringBuffer(String.valueOf(string)).append(ql.a(new StringBuffer("Giá bán : ").append(dqVar.c).toString(), "0")).toString();
        }
        a(string, i2, i3);
    }

    protected final void a(short s, int i2) {
        xv xvVarB = yi.b(s);
        String string = new StringBuffer(String.valueOf(ql.a(xvVarB.j, "0"))).append(ql.a(xvVarB.k, "0")).toString();
        if (this.t) {
            string = new StringBuffer(String.valueOf(string)).append(ql.a(new StringBuffer("Giá bán lại: ").append(acv.a(xvVarB.r / 5)).toString(), "0")).toString();
        }
        a(string, (i2 % this.e) * 18, (i2 / this.e) * 18);
    }

    public static String e(int i2) {
        return new StringBuffer(String.valueOf(new StringBuffer("0").append(aq.a[i2]).toString())).append("\nSố lượng: ").append((int) sc.m[i2]).toString();
    }

    public final void t() {
        if (this.u) {
            return;
        }
        s();
        int i2 = this.d + (A[z] == 0 ? this.Z * 42 : 0);
        int i3 = 0;
        int length = acv.s.t.br.length;
        for (int i4 = 1; i4 < length; i4++) {
            if (acv.s.t.br[i4] > 0) {
                if (i2 == i3) {
                    int i5 = i4;
                    Vector vector = new Vector();
                    if (i5 < 14 || i5 > 18 || acv.s.t.cS <= 0) {
                        vector.addElement(new s("Sử dụng", new vr(this, i5)));
                    } else {
                        vector.addElement(new s("Tháo khăn", new vm(this)));
                    }
                    if (i5 < 14 || i5 >= 21) {
                        vector.addElement(new s("Cho vào phím tắt", new vq(this, i5)));
                    }
                    vector.addElement(new s("Bỏ ra đất", new vu(this, i5)));
                    acv.u.a(vector, 2);
                    return;
                }
                i3++;
            }
        }
        int i6 = i2 - i3;
        if (i6 < sc.i.size()) {
            gz gzVar = (gz) sc.i.elementAt(i6);
            Vector vector2 = new Vector();
            vector2.addElement(new s("Sử dụng", new kz(this, gzVar)));
            vector2.addElement(a(gzVar, 1, (byte) 0));
            acv.u.a(vector2, 2);
            return;
        }
        int size = i6 - sc.i.size();
        if (size < sc.h.size()) {
            gz gzVar2 = (gz) sc.h.elementAt(size);
            if (this.t) {
                acv.b(new StringBuffer("Bạn có muốn bán vật phẩm này với giá ").append(yi.a(gzVar2.a).r / 5).append("$ không?").toString(), new kx(this, gzVar2, i2));
                return;
            }
            Vector vector3 = new Vector();
            xv xvVarA = yi.a(gzVar2.a);
            if (xvVarA != null && xvVarA.h == 4) {
                vector3.addElement(new s("Sử dụng", new ll(this, gzVar2)));
            }
            vector3.addElement(a(gzVar2, 0, (byte) 1));
            acv.u.a(vector3, 2);
            return;
        }
        int size2 = size - sc.h.size();
        if (size2 < sc.g.size()) {
            gz gzVar3 = (gz) sc.g.elementAt(size2);
            if (this.t) {
                acv.b(new StringBuffer("Bạn có muốn bán vật phẩm này với giá ").append(yi.a(gzVar3.a).r / 5).append("$ không?").toString(), new lj(this, gzVar3, i2));
                return;
            }
            Vector vector4 = new Vector();
            xv xvVarA2 = yi.a(gzVar3.a);
            if (xvVarA2 != null && xvVarA2.h == 4) {
                vector4.addElement(new s("Sử dụng", new lh(this, gzVar3)));
            }
            vector4.addElement(a(gzVar3, 0, (byte) 0));
            acv.u.a(vector4, 2);
            return;
        }
        int size3 = size2 - sc.g.size();
        if (size3 < hw.bw.size()) {
            abz abzVar = (abz) hw.bw.elementAt(size3);
            Vector vector5 = new Vector();
            vector5.addElement(new s("Sử dụng", new lf(this, abzVar)));
            acv.u.a(vector5, 2);
            return;
        }
        int size4 = size3 - hw.bw.size();
        if (size4 < hw.bv.size()) {
            ql qlVar = (ql) hw.bv.elementAt(size4);
            if (this.t) {
                acv.b(new StringBuffer("Bạn có muốn bán vật phẩm này với giá ").append(yi.b((int) qlVar.r).j / 5).append("$ không?").toString(), new vl(this, qlVar, i2));
                return;
            }
            Vector vector6 = new Vector();
            vector6.addElement(new s("Sử dụng", new ul(this, qlVar)));
            if (qlVar.K == 1 && qlVar.y >= 50 && !ql.b(qlVar.b().c)) {
                vector6.addElement(new s("Tách trang bị", new uk(this, qlVar)));
            }
            vector6.addElement(new s("Bỏ ra đất", new um(this, qlVar)));
            if (qlVar.K != 0 && qlVar.K != 4) {
                if (qlVar.K == 1) {
                    vector6.addElement(new s("Thăng cấp thường", new uo(this, qlVar)));
                    vector6.addElement(new s("Thăng cấp giữ thuộc tính", new uz(this, qlVar)));
                }
                if (qlVar.d.equals("")) {
                    vector6.addElement(new s("Đóng dấu", new ux(this, qlVar)));
                }
                if (qlVar.d.toLowerCase().equals(acv.s.t.an.toLowerCase())) {
                    yc ycVarB = yi.b((int) qlVar.r);
                    if ((ycVarB.c >= 3 && ycVarB.c <= 7) || ycVarB.c == 8 || ycVarB.c == 9) {
                        vector6.addElement(new s("Sửa thuộc tính kỹ năng", new vb(this, qlVar)));
                    }
                } else {
                    vector6.addElement(new s("Đóng dấu lại", new vd(this, qlVar)));
                }
                if (qlVar.C == 0) {
                    vector6.addElement(new s("Khoá", new vg(this, qlVar)));
                }
                if (qlVar.C == 1) {
                    vector6.addElement(new s("Khoá lại", new vj(this, qlVar)));
                }
                vector6.addElement(new s("Sửa thuộc tính khác", new vi(this, qlVar)));
            }
            acv.u.a(vector6, 2);
        }
    }

    private s a(gz gzVar, int i2, byte b) {
        return new s("Bỏ ra đất", new vk(this, gzVar, i2, b));
    }

    protected final void a(ql qlVar) throws IOException {
        yc ycVarB = yi.b((int) qlVar.r);
        if (ycVarB.e != 0 && ycVarB.e != acv.s.t.aq) {
            acv.a(new StringBuffer("Vật phẩm này chỉ dành cho ").append(yi.h[ycVarB.e]).append(".").toString());
            return;
        }
        if (ycVarB.l != -1 && ycVarB.l != acv.s.t.aP) {
            short s = ycVarB.c;
            if (s >= 3 && s <= 7) {
                acv.a(new StringBuffer("Vật phẩm này chỉ dành cho ").append(g.b[ycVarB.l][g.c].a).append(".").toString());
                return;
            }
        }
        if (ycVarB.f > acv.s.t.N) {
            acv.a(new StringBuffer("Bạn phải đạt cấp ").append((int) ycVarB.f).append(" để có thể dùng.").toString());
        } else {
            go.a().g(qlVar.i);
        }
    }

    private void a(ql qlVar, boolean z2, int i2, int i3) throws IOException {
        this.aZ = null;
        if (qlVar.J > 0) {
            this.aZ = new byte[qlVar.J];
            for (int i4 = 0; i4 < qlVar.J; i4++) {
                this.aZ[i4] = -1;
            }
            byte b = 0;
            int i5 = 0;
            while (true) {
                if (i5 >= qlVar.H.size()) {
                    break;
                }
                zu zuVar = (zu) qlVar.H.elementAt(i5);
                if (zuVar.a(false) == 3) {
                    for (int i6 = 0; i6 < qlVar.I; i6++) {
                        byte b2 = b;
                        b = (byte) (b2 + 1);
                        this.aZ[b2] = yi.ad[zuVar.c() - 10];
                    }
                } else {
                    i5++;
                }
            }
        }
        a(qlVar.a(z2), i2, i3);
        if (qlVar.F) {
            return;
        }
        qlVar.F = true;
        go.a().a(qlVar.i, R == null ? acv.s.t.cH : R.cH);
    }

    private void a(Vector vector, int i2) {
        this.q.removeAllElements();
        int i3 = 0;
        int size = vector.size();
        for (int i4 = 0; i4 < size; i4++) {
            ql qlVar = (ql) acv.s.z.elementAt(i4);
            if (yi.b((int) qlVar.r).c == i2 || i2 == -1) {
                int i5 = i3;
                i3++;
                this.q.addElement(new wv(this, "", new wk(this, qlVar, i5), qlVar));
            }
        }
    }

    private void i(int i2) {
        this.j = new s("Mua", new wp(this, i2));
    }

    private void b(Vector vector) {
        this.q.removeAllElements();
        int size = vector.size();
        for (int i2 = 0; i2 < size; i2++) {
            xv xvVar = (xv) vector.elementAt(i2);
            int i3 = i2;
            if (xvVar.q) {
                this.q.addElement(new xd(this, "", new wt(this, xvVar, i3), xvVar));
            }
        }
    }

    private void G() {
        this.q.removeAllElements();
        int size = acv.s.z.size();
        for (int i2 = 0; i2 < size; i2++) {
            ql qlVar = (ql) acv.s.z.elementAt(i2);
            this.q.addElement(new se(this, "", new sf(this, qlVar), qlVar));
        }
    }

    public final void u() throws IOException {
        if (this.r.size() > 0) {
            if (A[z] == 10) {
                go.a().a(this.r);
            } else if (A[z] == 19) {
                go.a().c(this.r);
            } else {
                go.a().b(this.r);
            }
            this.r.removeAllElements();
        }
        if (A[z] != 21 && A[z] != 25) {
            if (A[z] == 22) {
                acv.s.G.i();
                return;
            } else {
                if (A[z] == 8) {
                    acv.s.G.j((int) acv.s.t.cH);
                    acv.s.t.bJ = false;
                    return;
                }
                return;
            }
        }
        if (A[z] == 21) {
            go.a().f(-1);
        } else {
            go.a().s(-1);
        }
        int size = sc.f.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            gz gzVarA = gz.a(((dq) sc.f.elementAt(i2)).b);
            if (gzVarA != null) {
                gzVarA.c++;
                break;
            }
            i2++;
        }
        sc.f.removeAllElements();
        acv.s.t.bM = null;
        this.am = null;
        this.bc = -1;
    }

    public static void v() {
        sc.f.removeAllElements();
    }

    private void H() {
        this.aU = new Vector();
        String strH = h(0);
        String strH2 = h(1);
        String strH3 = h(2);
        if (!strH.equals("")) {
            String[] strArrA = yg.a(strH, "|");
            this.aU.addElement(abj.ba.i);
            for (String str : strArrA) {
                this.aU.addElement(str);
            }
        }
        if (!strH2.equals("")) {
            String[] strArrA2 = yg.a(strH2, "|");
            this.aU.addElement(abj.bb.i);
            for (String str2 : strArrA2) {
                this.aU.addElement(str2);
            }
        }
        if (strH3.equals("")) {
            return;
        }
        String[] strArrA3 = yg.a(strH3, "|");
        this.aU.addElement(abj.bc.i);
        for (String str3 : strArrA3) {
            this.aU.addElement(str3);
        }
    }

    public final void a(String str) {
        this.aU = new Vector();
        for (String str2 : d.j[0].a(str, 100)) {
            this.aU.addElement(str2);
        }
        acv.g();
    }

    static void a(nu nuVar, String[] strArr) {
        nuVar.bd = null;
    }

    static void a(nu nuVar, Vector vector) {
        nuVar.aU = null;
    }

    static void a(nu nuVar) {
        Vector vector = new Vector();
        int i2 = nuVar.d / nuVar.e;
        int i3 = nuVar.d % nuVar.e;
        int i4 = (i2 << 1) + (i3 / 2);
        if ((i2 == 4 && (nuVar.bc == -1 || i3 >= hw.bv.size())) || (i2 != 4 && ((i3 == 1 && nuVar.bc != -1) || (i3 != 1 && i4 < sc.f.size())))) {
            vector.addElement(new s(i2 != 4 ? "Lấy ra" : "Bỏ vào", new qa(nuVar, i2, i3)));
        }
        if (i2 == 4 || ((i3 != 1 && i4 < sc.f.size()) || (nuVar.bc != -1 && i3 == 1))) {
            vector.addElement(new s("Thông tin", new pz(nuVar)));
        }
        acv.u.a(vector, 3);
    }

    static void b(nu nuVar) {
        Vector vector = new Vector();
        if (nuVar.f != 1) {
            if (nuVar.d % nuVar.e < nuVar.F.size()) {
                gz gzVar = (gz) nuVar.F.elementAt(nuVar.d % nuVar.e);
                vector.addElement(new s("Bỏ vào", new ra(nuVar, gzVar)));
                vector.addElement(nuVar.a(gzVar, ((nuVar.d % nuVar.e) * 20) + 4, 86));
            }
        } else if (nuVar.d < nuVar.G.size()) {
            dq dqVar = (dq) nuVar.G.elementAt(nuVar.d);
            vector.addElement(new s("Lấy ra", new rg(nuVar, dqVar)));
            gz gzVar2 = new gz();
            gzVar2.a = dqVar.b;
            vector.addElement(nuVar.a(gzVar2, nuVar.aW[nuVar.d][0], nuVar.aW[nuVar.d][1]));
        }
        acv.u.a(vector, 2);
    }

    static void c(nu nuVar) {
        nuVar.D();
    }

    static void a(nu nuVar, gz gzVar) {
        gzVar.c--;
        if (gzVar.c <= 0) {
            nuVar.G.removeElement(gzVar);
        }
        boolean z2 = false;
        int size = nuVar.F.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            gz gzVar2 = (gz) nuVar.F.elementAt(i2);
            if (gzVar2.a == gzVar.a) {
                gzVar2.c++;
                z2 = true;
                break;
            }
            i2++;
        }
        if (z2) {
            return;
        }
        gz gzVar3 = new gz(gzVar.a);
        gz.a(gzVar, gzVar3);
        gzVar3.c = 1;
        nuVar.F.addElement(gzVar);
    }

    static void d(nu nuVar) {
        nuVar.B();
    }

    static void a(nu nuVar, String str, int i2, int i3) {
        nuVar.a(str, i2, i3);
    }

    static void a(nu nuVar, ql qlVar, boolean z2, int i2, int i3) throws IOException {
        nuVar.a(qlVar, z2, i2, i3);
    }

    static void a(nu nuVar, int i2) {
        nuVar.bc = i2;
    }

    static int e(nu nuVar) {
        return nuVar.bc;
    }

    static void f(nu nuVar) throws IOException {
        int i2 = 0;
        if (nuVar.d % 3 != 1) {
            int i3 = ((nuVar.d / 3) << 1) + ((nuVar.d % 3) - (nuVar.d % 3 > 0 ? 1 : 0));
            int size = R.aU.size();
            for (int i4 = 0; i4 < size; i4++) {
                ql qlVar = (ql) R.aU.elementAt(i4);
                yc ycVarB = yi.b((int) qlVar.r);
                if (ycVarB.c == bl[i3] || (bl[i3] == -1 && ycVarB.c > 2 && ycVarB.c < 8)) {
                    i2++;
                    if (i3 != 7 || i2 != 1) {
                        nuVar.a(qlVar, false, bn[i3][0] + 5, bn[i3][1] - 2);
                        return;
                    }
                }
            }
            return;
        }
        if (R.bL && nuVar.d != 4) {
            int i5 = ((nuVar.d / 3) << 1) + ((nuVar.d % 3) - (nuVar.d % 3 > 0 ? 1 : 0));
            int size2 = R.aU.size();
            for (int i6 = 0; i6 < size2; i6++) {
                ql qlVar2 = (ql) R.aU.elementAt(i6);
                if (yi.b((int) qlVar2.r).c == 13) {
                    nuVar.a(qlVar2, false, bn[i5][0] + 5, bn[i5][1] - 2);
                }
            }
            return;
        }
        if (A.length == 1) {
            if (nuVar.d != 4) {
                Vector vector = new Vector();
                vector.addElement(new s("Thông tin", new vw(nuVar)));
                vector.addElement(new s("Trang bị linh thú", new vv(nuVar)));
                acv.u.a(vector, 3);
                return;
            }
            int size3 = R.aU.size();
            for (int i7 = 0; i7 < size3; i7++) {
                ql qlVar3 = (ql) R.aU.elementAt(i7);
                if (yi.b((int) qlVar3.r).c == 19) {
                    nuVar.a(qlVar3, false, bn[9][0] + 5, bn[9][1] - 2);
                    return;
                }
            }
            return;
        }
        if (nuVar.d != 4) {
            Vector vector2 = new Vector();
            vector2.addElement(new s("Linh thú", new vy(nuVar)));
            vector2.addElement(new s("Thú cưng", new vx(nuVar)));
            acv.u.a(vector2, 3);
            return;
        }
        int size4 = R.aU.size();
        for (int i8 = 0; i8 < size4; i8++) {
            ql qlVar4 = (ql) R.aU.elementAt(i8);
            if (yi.b((int) qlVar4.r).c == 19) {
                nuVar.a(qlVar4, false, bn[9][0] + 5, bn[9][1] - 2);
                return;
            }
        }
    }

    static void g(nu nuVar) {
        if (acv.s.t.aA == 0) {
            acv.a("Đã hết điểm tiềm năng để cộng. Xin đánh lên level để có điểm tiềm năng.");
        } else {
            acv.y.a("Nhập số", new wa(nuVar), 1, 10, true);
            acv.w = acv.y;
        }
    }

    static void h(nu nuVar) {
        if (hw.aT[nuVar.d] == -1) {
            acv.a("Xin gặp Lâm tướng quân để học kỹ năng này");
            return;
        }
        Vector vector = new Vector();
        boolean z2 = false;
        boolean zM = nuVar.m();
        if (zM) {
            z2 = qz.d[acv.s.t.aP][nuVar.d - 4] == -1;
        }
        if (zM && !z2) {
            vector.addElement(new s("Sử dụng", new py(nuVar, zM)));
        }
        if (!z2) {
            vector.addElement(new s("Cho vào phím tắt", new pt(nuVar, zM)));
        }
        vector.addElement(new s("Cộng", new ps(nuVar)));
        acv.u.a(vector, 2);
    }

    static void i(nu nuVar) throws IOException {
        if (R.aV == null || R.aV.size() <= 0) {
            return;
        }
        int size = R.aV.size();
        for (int i2 = 0; i2 < size; i2++) {
            ql qlVar = (ql) R.aV.elementAt(i2);
            if (yi.b((int) qlVar.r).c == bm[nuVar.d]) {
                nuVar.a(qlVar, false, bn[0][0] + 5, bn[0][1] - 2);
                return;
            }
        }
    }

    static String b(nu nuVar, int i2) {
        String string;
        if (i2 < 7 || i2 >= 14) {
            string = new StringBuffer(String.valueOf(new StringBuffer("0").append(sc.l[i2].g).toString())).append("\nSố lượng: ").append(acv.s.t.br[i2]).toString();
            if (nuVar.t) {
                string = new StringBuffer(String.valueOf(string)).append("\nKhông thể bán lại").toString();
            }
            if (nuVar.al.contains(new StringBuffer(String.valueOf(i2)).toString())) {
                xv xvVar = null;
                int size = yi.f.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    if (((xv) yi.f.elementAt(i3)).o == i2 - 19) {
                        xvVar = (xv) yi.f.elementAt(i3);
                        break;
                    }
                    i3++;
                }
                if (xvVar != null && (i2 < 69 || i2 > 77)) {
                    string = new StringBuffer(String.valueOf(string)).append(ql.a(xvVar.k, "0")).toString();
                }
            } else {
                string = new StringBuffer(String.valueOf(string)).append(ql.a(new StringBuffer("\nHồi phục: ").append((int) (i2 - 19 < 0 ? yi.V[i2].b : yi.V[i2 - 19].b)).append(" ").append(sc.l[i2].h).toString(), "0")).toString();
            }
        } else {
            string = (i2 < 7 || i2 >= 14) ? new StringBuffer(String.valueOf(yi.b)).append("\nSố lượng: ").append(acv.s.t.br[i2]).toString() : new StringBuffer(String.valueOf(new StringBuffer("0").append(sc.l[i2].g).toString())).append("\nSố lượng: ").append(acv.s.t.br[i2]).toString();
        }
        return string;
    }

    static ql[] j(nu nuVar) {
        return nuVar.aV;
    }

    static boolean k(nu nuVar) {
        if (nuVar.r.size() < 100) {
            return false;
        }
        acv.a("Bạn chỉ được mua 100 vật phẩm một lần.");
        return true;
    }
}
