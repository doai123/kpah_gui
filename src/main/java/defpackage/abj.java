package defpackage;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:abj.class */
public final class abj extends aae {
    public int b;
    public int c;
    private int bf;
    private int bg;
    public int d;
    public int e;
    public static int f;
    public static int g;
    private static int bk;
    private static int bl;
    private static int bm;
    private static int bn;
    public static int h;
    public static int i;
    private static int bo;
    private static int bp;
    private static boolean bq;
    private static boolean br;
    public vh u;
    public boolean w;
    public static boolean y;
    public kt B;
    public int C;
    public static int D;
    public static int E;
    private static int bs;
    private static int bt;
    public go G;
    private String[] bu;
    private int[] bv;
    private int[] bw;
    private int[] bx;
    private int[] by;
    private int[] bz;
    private int[] bA;
    public short H;
    public boolean I;
    private boolean bB;
    public bz J;
    private Vector bC;
    public short L;
    public short M;
    private int bD;
    public short N;
    public static kt P;
    public boolean Q;
    private String[] bE;
    public static Image R;
    public static Image S;
    public static Image[] T;
    public static Image U;
    public static Image V;
    public kt W;
    private int bF;
    private int bG;
    public int X;
    private static vh bK;
    public static vh ab;
    public static byte ac;
    public static byte ad;
    public static byte ae;
    public static byte af;
    public static int[] ag;
    public static int[] ah;
    public static short[] ai;
    public static Image[] aj;
    public static String[] ak;
    public static String[] al;
    public static Vector ap;
    private int bP;
    private int bQ;
    private kt bR;
    public static int av;
    public static int aw;
    private kt[] bS;
    private long bT;
    private int bU;
    private int[] bV;
    private int[] bW;
    private static long bX;
    private int[] bY;
    private int bZ;
    private int ca;
    private Vector cc;
    private byte cd;
    private short ce;
    private short cf;
    private int[] cg;
    public static boolean aA;
    private static boolean ch;
    private static boolean ci;
    private static boolean cj;
    public static boolean aB;
    private boolean ck;
    public static long aC;
    private int cl;
    private long cm;
    private byte[] cn;
    private byte[] co;
    private int[] cp;
    private boolean cq;
    public static int aG;
    private int cr;
    private int[] cs;
    public oc aH;
    public static byte aI;
    public short aL;
    public boolean aM;
    public static short[] aN;
    public static short[][] aO;
    public short aP;
    public short aQ;
    public short aR;
    public short aS;
    private Vector cy;
    private Vector cz;
    private Vector cA;
    private static int cB;
    private static int cC;
    private static int cD;
    private static int cE;
    private static int cF;
    private static int cG;
    private static int cH;
    private static int cI;
    private kt cJ;
    private aap cK;
    public static byte[][] aV;
    public static byte aW;
    public static byte aX;
    private static boolean cL;
    private int cM;
    private Vector cN;
    private Vector cO;
    public f[] aY;
    public f[] aZ;
    private static p cP;
    private Vector cQ;
    private Vector cR;
    public static ddo ba;
    public static ddo bb;
    public static ddo bc;
    public static String a = "";
    public static Vector q = new Vector();
    public static Vector A = new Vector();
    public static Vector F = new Vector();
    public static int K = -1;
    public static byte O = -1;
    private static Vector bH = new Vector();
    private static long bI = -1;
    public static int Y = 0;
    private static int bJ = 0;
    public static int Z = -1;
    public static int aa = 0;
    private static boolean bL = false;
    private static boolean bM = false;
    private static boolean bN = false;
    public static Vector am = new Vector();
    public static Vector aq = new Vector();
    public static Vector ar = new Vector();
    private static uv[] bO = new uv[1];
    static String[] as = {"Thanh Long", "Hắc Hổ"};
    public static byte at = 0;
    static Random au = new Random(System.currentTimeMillis());
    public static short ax = 250;
    private static int[][] cb = {new int[]{-90, 90, -90, 90}, new int[]{-90, 90, -90, 90}, new int[]{-90, 90, -90, 90}, new int[]{-90, 90, -90, 90}};
    public static long ay = System.currentTimeMillis();
    public static boolean az = false;
    public static ddo aD = null;
    public static int aE = 50;
    public static boolean aF = false;
    private static int[] ct = {6898216, 11897430, 14469298};
    public static byte aJ = 0;
    public static byte aK = 1;
    private static int[] cu = {3158321, 88080384, 2122, 2037000, 256};
    private static short[] cv = {90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 102, 103, 104, 108, 109, 260, 261, 262, 263, 264, 265, 266, 267, 268, 269, 270, 271, 29, 30, 31, 30, 31, 72, 73, 74, 78, 79, 82, 83, 84, 88, 89};
    private static int cw = -1;
    private static int cx = 0;
    public static int aT = 1;
    public static int aU = 1000;
    private static Vector cS = new Vector();
    private static Vector cT = new Vector();
    public static byte[][] bd = new byte[2];
    public static int[][] be = new int[2];
    private int[] bh = {-1, 2, 1, -2};
    private int[] bi = {-3, 2, -1, 1};
    private int bj = -1;
    public Vector o = new Vector();
    public Vector p = new Vector();
    public Vector r = new Vector();
    public int s = 0;
    public sc t = new sc();
    public boolean v = true;
    public boolean x = false;
    public Vector z = new Vector();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [int[], int[][]] */
    /* JADX WARN: Type inference failed for: r0v51, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v53, types: [int[], int[][]] */
    static {
        byte[] bArr = {new byte[]{0, 0, -48, 48}, new byte[]{0, 0, -32, 32}, new byte[]{0, 0, -16, 16}, new byte[4]};
        byte[] bArr2 = {new byte[]{48, -48, 0, 0}, new byte[]{32, -32, 0, 0}, new byte[]{16, -16, 0, 0}, new byte[4]};
    }

    @Override // defpackage.aae
    public final void a() {
        acv.e[2] = false;
        super.a();
        b();
    }

    public final void a(kk kkVar) {
        if (this.bC.size() > 50) {
            this.bC.removeElementAt(0);
            this.bF -= 18;
            this.bG -= 18;
        }
        this.bC.addElement(kkVar);
        this.bG += 18;
    }

    private void v() {
        this.bv = new int[15];
        this.bw = new int[15];
        this.bx = new int[15];
        this.by = new int[15];
        this.bz = new int[15];
        this.bA = new int[15];
        this.bu = new String[15];
        for (int i2 = 0; i2 < 15; i2++) {
            this.bz[i2] = -1;
        }
    }

    public final void a(String str, int i2, int i3, int i4, int i5, int i6) {
        try {
            if (Integer.parseInt(str.substring(1)) == 2000000) {
                return;
            }
        } catch (Exception e) {
        }
        int i7 = -1;
        int i8 = 0;
        while (true) {
            if (i8 >= 15) {
                break;
            }
            if (this.bz[i8] == -1) {
                i7 = i8;
                break;
            }
            i8++;
        }
        if (i7 == -1) {
            return;
        }
        this.bu[i7] = str.toLowerCase();
        this.bv[i7] = i3;
        this.bw[i7] = i4;
        this.bx[i7] = i5 * (au.nextInt(2) == 1 ? -1 : 1);
        this.by[i7] = i6;
        this.bz[i7] = 0;
        this.bA[i7] = i2;
    }

    private void w() {
        for (int i2 = 0; i2 < 15; i2++) {
            if (this.bz[i2] != -1) {
                int[] iArr = this.bz;
                int i3 = i2;
                iArr[i3] = iArr[i3] + yg.d(this.by[i2]);
                if (this.bz[i2] > 30) {
                    this.bz[i2] = -1;
                }
                int[] iArr2 = this.bv;
                int i4 = i2;
                iArr2[i4] = iArr2[i4] + this.bx[i2];
                int[] iArr3 = this.bw;
                int i5 = i2;
                iArr3[i5] = iArr3[i5] + this.by[i2];
            }
        }
    }

    @Override // defpackage.aae
    public final void b() {
        this.J.f = 2;
        this.J.g = acv.n - 40;
        this.J.h = acv.m - 4;
        if (this.bS == null) {
            this.bS = new kt[5];
            for (int i2 = 0; i2 < 5; i2++) {
                this.bS[i2] = new kt();
            }
        }
        this.bS[0].a = acv.o - 47;
        this.bS[0].b = acv.n - 19;
        this.bS[1].a = acv.o - 28;
        this.bS[1].b = acv.n - 19;
        this.bS[2].a = acv.o - 8;
        this.bS[2].b = acv.n - 20;
        this.bS[3].a = acv.o + 12;
        this.bS[3].b = acv.n - 19;
        this.bS[4].a = acv.o + 31;
        this.bS[4].b = acv.n - 19;
        e();
        f();
    }

    public abj() {
        new Vector();
        this.G = go.a();
        this.H = (short) -1;
        this.I = false;
        this.J = new bz();
        this.bC = new Vector();
        this.L = (short) 1;
        this.M = (short) -1;
        this.bD = -1;
        this.N = (short) 5;
        this.Q = false;
        this.bE = null;
        this.bF = 0;
        this.bG = -18;
        this.X = -1;
        this.bU = 10;
        this.bV = new int[]{0, 0, -20, 20};
        this.bW = new int[]{20, -20, 0, 0};
        this.bY = new int[]{4, 0, -4};
        this.ca = 0;
        this.cc = new Vector();
        this.cd = (byte) 0;
        this.ce = (short) 0;
        this.cf = (short) 0;
        this.cg = new int[]{1, 3, 5, 7, 9};
        this.cl = 1;
        System.currentTimeMillis();
        this.cm = 0L;
        this.cn = new byte[]{0, 0, -17, 17};
        this.co = new byte[]{17, -17, 0, 0};
        int[] iArr = new int[10];
        iArr[3] = 1;
        iArr[5] = 2;
        iArr[7] = 3;
        iArr[9] = 4;
        this.cp = iArr;
        this.cq = false;
        this.cs = new int[]{16520709, 16499718, 396543, 1101907};
        this.aH = null;
        this.aL = (short) -1;
        this.aP = (short) 0;
        this.aQ = (short) 0;
        this.aR = (short) 0;
        this.aS = (short) 0;
        this.cy = new Vector();
        this.cz = new Vector();
        this.cA = new Vector();
        this.cK = new aap();
        this.cN = new Vector();
        this.cQ = new Vector();
        this.cR = new Vector();
        this.J = new bz();
        this.J.i = aae.ao + 2;
        this.J.a = true;
        this.J.b(80);
        b();
        this.bB = false;
        v();
        e();
        this.bP = 45;
        this.bQ = 50;
        if (this.bQ < 30) {
            this.bQ = 30;
        }
        this.j = new s("", new cc(this));
        this.l = new s("", new cb(this));
        this.ca = acv.m - 20;
    }

    public final void e() {
        if (ls.i == null) {
            return;
        }
        int i2 = acv.n / 5;
        aw = i2;
        if (i2 > 100) {
            aw = 100;
        }
        this.bR = new kt(acv.o + 50, (acv.n - aae.an) - aw);
        int i3 = (acv.m - this.bR.a) - 1;
        av = i3;
        if (i3 > 100) {
            av = 100;
        }
        if (ls.i != null) {
            if (av > ls.i.getWidth()) {
                av = ls.i.getWidth();
            }
            if (aw > ls.i.getHeight()) {
                aw = ls.i.getHeight();
            }
        }
        this.bR.a = (acv.m - av) - 1;
        this.bR.b = (acv.n - aae.an) - aw;
    }

    public final void f() {
        D = acv.m;
        E = acv.n;
        bs = D >> 1;
        bt = E >> 1;
        this.bf = (D >> 4) + 2;
        this.bg = (E >> 4) + 2;
        if (D % 24 != 0) {
            this.bf++;
        }
        bo = (ls.a << 4) - D;
        bp = (ls.b << 4) - E;
        if (this.t != null) {
            int i2 = this.t.cL - bs;
            f = i2;
            h = i2;
            int i3 = this.t.cM - bt;
            g = i3;
            i = i3;
        }
        if (h < 0) {
            h = 0;
        }
        if (h > bo) {
            h = bo;
        }
        if (i < 0) {
            i = 0;
        }
        if (i > bp) {
            i = bp;
        }
        this.b = (h >> 4) - 1;
        if (this.b < 0) {
            this.b = 0;
        }
        this.c = i >> 4;
        this.d = this.b + this.bf;
        this.e = this.c + this.bg;
        if (this.c < 0) {
            this.c = 0;
        }
        if (this.e > ls.b - 1) {
            this.e = ls.b - 1;
        }
        br = false;
        bq = false;
        if (ls.c < D + 32) {
            bq = true;
            h = (-(D - ls.c)) >> 1;
        }
        if (ls.d < E) {
            br = true;
            i = (-(E - ls.d)) >> 1;
        }
    }

    public final void g() {
        if (h != f && !bq) {
            bk = (f - h) << 2;
            bm += bk;
            h += bm >> 4;
            bm &= 15;
            if (h < 0) {
                h = 0;
            }
            if (h > bo) {
                h = bo;
            }
        }
        if (i != g && !br) {
            bl = (g - i) << 2;
            bn += bl;
            i += bn >> 4;
            bn &= 15;
            if (i < 0) {
                i = 0;
            }
            if (i > bp) {
                i = bp;
            }
        }
        if (this.bj >= 0) {
            h += this.bh[this.bj];
            i += this.bi[this.bj];
            this.bj++;
            if (this.bj == 4) {
                this.bj = -1;
            }
            if (h < 0) {
                h = 0;
            }
            if (h > bo) {
                h = bo;
            }
            if (i < 0) {
                i = 0;
            }
            if (i > bp) {
                i = bp;
            }
        }
        this.b = (h >> 4) - 1;
        if (this.b < 0) {
            this.b = 0;
        }
        this.c = i >> 4;
        this.d = this.b + this.bf;
        if (this.d > ls.a) {
            this.d = ls.a;
        }
        if (this.e > ls.b) {
            this.e = ls.b;
        }
        this.e = this.c + this.bg;
        if (this.c < 0) {
            this.c = 0;
        }
        if (this.e > ls.b - 1) {
            this.e = ls.b - 1;
        }
    }

    @Override // defpackage.aae
    public final void d() throws NumberFormatException, IOException {
        for (int i2 = 0; i2 < this.cR.size(); i2++) {
            gw gwVar = (gw) this.cR.elementAt(i2);
            if (gwVar != null) {
                gwVar.a();
                if (gwVar.b) {
                    this.cR.removeElementAt(i2);
                }
            }
        }
        for (int i3 = 0; i3 < this.cQ.size(); i3++) {
            ht htVar = (ht) this.cQ.elementAt(i3);
            if (htVar != null) {
                htVar.a();
                if (htVar.b) {
                    this.cQ.removeElement(htVar);
                }
            }
        }
        int i4 = aG - 1;
        aG = i4;
        if (i4 < 0) {
            aG = 0;
        }
        int size = bH.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((di) bH.elementAt(i5)).a();
            if (((di) bH.elementAt(i5)).i) {
                bH.removeElementAt(i5);
            }
        }
        if (this.aH != null) {
            oc ocVar = this.aH;
            if (ocVar.a + d.j[0].a(ocVar.e) + 10 < 0) {
                ocVar.c -= 2;
            }
            if (ocVar.c < -18) {
                ocVar.d = true;
            }
            ocVar.a -= 2;
            if (this.aH.d) {
                this.aH = null;
            }
        }
        if (cP != null) {
            cP.a();
            if (cP.a) {
                cP = null;
                bK = null;
            }
        }
        if (this.cK != null) {
            aap aapVar = this.cK;
            if (acv.l % 2 == 0) {
                aapVar.c = (byte) (aapVar.c - 1);
                if (aapVar.c < 0) {
                    aapVar.c = (byte) 8;
                }
            }
        }
        g();
        f = (this.t.cL - bs) + this.bV[this.t.D];
        g = ((this.t.cM - bt) + this.bW[this.t.D]) - 20;
        if (ls.a >= av || ls.b >= aw) {
            if (cC != cB) {
                cE = (cB - cC) << 2;
                cD += cE;
                cC += cD >> 4;
                cD &= 15;
            }
            if (cG != cF) {
                cI = (cF - cG) << 2;
                cH += cI;
                cG += cH >> 4;
                cH &= 15;
            }
        }
        for (int size2 = q.size() - 1; size2 >= 0; size2--) {
            acd acdVar = (acd) q.elementAt(size2);
            acdVar.a();
            if (acdVar.e) {
                q.removeElementAt(size2);
            }
        }
        for (int size3 = this.r.size() - 1; size3 >= 0; size3--) {
            ((acd) this.r.elementAt(size3)).a();
        }
        for (int size4 = this.p.size() - 1; size4 >= 0; size4--) {
            vh vhVar = (vh) this.p.elementAt(size4);
            if (vhVar != null && vhVar.cV == 1) {
                vhVar.b();
            }
        }
        cT.removeAllElements();
        Vector vector = new Vector();
        for (int size5 = this.o.size() - 1; size5 >= 0; size5--) {
            vh vhVar2 = (vh) this.o.elementAt(size5);
            if (vhVar2.g_()) {
                b(vhVar2);
            }
            if (vhVar2.r() && vhVar2.cF) {
                vector.addElement(vhVar2);
            }
            if (vhVar2.cG == 2 || vhVar2.cG == 10 || vhVar2.cG == 11 || vhVar2.cG == 12) {
                vhVar2.b();
            } else {
                vhVar2.b();
                if (!yg.a(vhVar2, this.t) && vhVar2 != ab && vhVar2.cG != 127 && vhVar2.cG != 0 && vhVar2.de == -1) {
                    vhVar2.cF = true;
                }
                if (vhVar2.cF && vhVar2.de == -1) {
                    if (this.u == vhVar2) {
                        this.u = null;
                    }
                    if (!bL && !bM && !bN && vhVar2.cG != 100) {
                        if (vhVar2.cG == 0) {
                            vhVar2.dd = true;
                        }
                        vector.addElement(vhVar2);
                    }
                }
            }
        }
        if (ab != null) {
            ab.b();
        }
        yg.a(this.o);
        if (acv.l % 10 == 0) {
            this.u = z();
        }
        if (this.u != null && this.u.cG == 100) {
            this.u = null;
        }
        abm.a.a();
        abm.b.a();
        w();
        if (this.bU > 0) {
            this.bU--;
            if (this.bU == 0) {
                this.bT = System.currentTimeMillis();
                this.G.d();
            }
        }
        if (this.I) {
            this.J.d();
        }
        if (this.X != -1 && bI != -1 && System.currentTimeMillis() > bI) {
            this.X = -1;
            bI = -1L;
        }
        if (bJ > 0) {
            int i6 = bJ - (yi.P / 10);
            bJ = i6;
            if (i6 < 0) {
                bJ = 0;
            }
        }
        if ((ls.a >= av || ls.b >= aw) && System.currentTimeMillis() / 100 > 20) {
            cF = this.t.cL / 16;
            cB = this.t.cM / 16;
            if (cF > ls.a - (av / 2)) {
                cF = ls.a - av;
            } else if (cF < av / 2) {
                cF = 0;
            } else {
                cF -= av / 2;
            }
            if (cB < aw / 2) {
                cB = 0;
            } else {
                cB -= aw / 2;
            }
            if (cB > ls.b - aw) {
                cB = ls.b - aw;
            }
        }
        try {
            if (this.W != null && aa == 2) {
                D();
                acv.g();
            }
        } catch (Exception e) {
            this.t.s = null;
            this.t.r = 0;
        }
        if (am.size() > 0) {
            kl.b();
            for (int i7 = 0; i7 < am.size(); i7++) {
                ((kl) am.elementAt(i7)).a();
            }
        }
        if (ap != null) {
            for (int i8 = 0; i8 < ap.size(); i8++) {
                ((abk) ap.elementAt(i8)).a();
            }
        }
        for (int i9 = 0; i9 < vector.size(); i9++) {
            this.o.removeElement(vector.elementAt(i9));
        }
        if (this.cO != null && this.cO.size() > 0) {
            this.ca -= 4;
            if (this.ca + d.h.a((String) this.cO.elementAt(0)) < 0) {
                this.cO.removeElementAt(0);
                this.ca = acv.m - 20;
            }
        }
        x();
        y();
        if (this.aY != null) {
            for (int i10 = 0; i10 < 1; i10++) {
                if (this.aY[0].a > 0) {
                    f fVar = this.aY[0];
                    if ((System.currentTimeMillis() / 1000) - fVar.b >= fVar.a) {
                        fVar.a = (short) 0;
                    }
                }
            }
        }
        if (this.C > 0) {
            this.C--;
        } else {
            this.C = 0;
        }
        if (ls.m && this.aL == 29) {
            if (this.t.cL < this.aP - 16 || this.t.cL > this.aR + 40 || this.t.cM < this.aQ - 16 || this.t.cM > this.aS + 40) {
                int size6 = this.o.size();
                for (int i11 = 0; i11 < size6; i11++) {
                    vh vhVar3 = (vh) this.o.elementAt(i11);
                    if (vhVar3.cG == 10) {
                        vhVar3.cY = false;
                    }
                }
            } else {
                this.u = a((ap) this.t);
            }
        }
        if (aq.size() > 0) {
            ((ck) aq.elementAt(0)).a();
        }
        if (ar.size() > 30) {
            ar.removeElementAt(0);
        }
        if (this.t.cW != 3 && az && (acv.q instanceof abj) && acv.w != null && !this.t.dd && ls.j != 0 && ls.j != 201 && ls.j != 70 && ls.j != 80) {
            acv.w = null;
        }
        if (!az) {
            this.ck = false;
        } else if (bX - (System.currentTimeMillis() / 1000) <= 0) {
            b(this.t.cL, this.t.cM);
            bX = (System.currentTimeMillis() / 1000) + 10;
        }
        if (ls.j == 0 || ls.j == 70 || ls.j == 80) {
            az = false;
        }
        if (acv.l % 200 == 0) {
            hw.F();
        }
        if (cL) {
            cL = false;
            this.t.aw = this.t.cL;
            this.t.ax = this.t.cM;
            this.t.p = this.t.cL;
            this.t.q = this.t.cM;
            this.bZ++;
            if (this.bZ > this.bY.length - 1) {
                this.bZ = 0;
            }
            this.t.s = b(this.t.cL / 16, this.t.cM / 16, (ls.a / 2) + this.bY[this.bZ], (ls.b / 2) + this.bY[this.bZ]);
            this.t.r = 0;
            aa = this.cM;
        }
    }

    private vh a(ap apVar) {
        vh vhVar = null;
        if (ls.m) {
            for (int i2 = 0; i2 < this.o.size(); i2++) {
                vh vhVar2 = (vh) this.o.elementAt(i2);
                if (vhVar2.cG == 10) {
                    if (apVar.cL < vhVar2.cL + 2 || apVar.cL > vhVar2.cL + 30 || apVar.cM < vhVar2.cM || apVar.cM + 2 > vhVar2.cM + 30) {
                        vhVar2.cY = false;
                    } else {
                        vhVar2.cY = true;
                        vhVar = vhVar2;
                    }
                }
            }
        }
        return vhVar;
    }

    private static void x() {
        Enumeration enumerationKeys = ko.c.keys();
        while (enumerationKeys.hasMoreElements()) {
            String str = (String) enumerationKeys.nextElement();
            if (!((dh) ko.c.get(str)).c && (System.currentTimeMillis() / 1000) - r0.b > 120) {
                ko.c.remove(str);
            }
        }
    }

    public static void a(byte[] bArr, byte b, byte b2) {
        br brVar = (br) ((Hashtable) yi.U.elementAt(b)).get(new StringBuffer(String.valueOf((int) b2)).toString());
        if (brVar != null) {
            brVar.a(bArr, b);
        }
    }

    private static void y() {
        for (int size = yi.U.size() - 1; size >= 0; size--) {
            Hashtable hashtable = (Hashtable) yi.U.elementAt(size);
            Enumeration enumerationKeys = hashtable.keys();
            while (enumerationKeys.hasMoreElements()) {
                String str = (String) enumerationKeys.nextElement();
                if ((System.currentTimeMillis() / 1000) - ((br) hashtable.get(str)).a > 60) {
                    hashtable.remove(str);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private defpackage.vh z() {
        /*
            Method dump skipped, instructions count: 867
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.abj.z():vh");
    }

    private vh f(int i2) {
        for (int i3 = 0; i3 < this.o.size(); i3++) {
            vh vhVar = (vh) this.o.elementAt(i3);
            if (vhVar != null && vhVar.cG == 0 && vhVar.cH == i2) {
                return vhVar;
            }
        }
        return null;
    }

    public final void a(boolean z) {
        if (this.u == null) {
            this.u = z();
            if (this.u == null || this.u.cG != 100) {
                return;
            }
            this.u = null;
            return;
        }
        if (z && !this.u.cZ && az && at == 1) {
            this.u = z();
            if (this.u != null && this.u.cZ) {
                return;
            }
        }
        int iIndexOf = this.cc.indexOf(this.u) + 1;
        int i2 = iIndexOf;
        if (iIndexOf >= this.cc.size() || i2 < 0) {
            i2 = 0;
        }
        if (this.cc.size() > 0) {
            this.u = (vh) this.cc.elementAt(i2);
        }
        if (this.u == null || this.u.cG != 100) {
            return;
        }
        this.u = null;
    }

    public static void a(vh vhVar, String str, int i2) {
        vhVar.db = new rx(i2, str, 1);
        vhVar.db.a(vhVar.cL, vhVar.cM - vhVar.cN);
    }

    public final void a(short s) {
        if (this.N != -1) {
            s = this.N;
        } else {
            this.M = s;
        }
        int size = this.o.size();
        for (int i2 = 0; i2 < size; i2++) {
            vh vhVar = (vh) this.o.elementAt(i2);
            if ((vhVar instanceof gn) && ((gn) vhVar).a == s) {
                this.W = new kt(vhVar.cL, vhVar.cM);
                return;
            }
        }
    }

    private void d(Graphics graphics) {
        for (int i2 = 0; i2 < cT.size(); i2++) {
            kt ktVar = (kt) cT.elementAt(i2);
            a(graphics, ktVar, ktVar.g);
        }
    }

    private void A() throws IOException {
        acv.b(2);
        acv.b(4);
        acv.b(6);
        acv.b(8);
        boolean z = false;
        boolean z2 = false;
        short s = this.t.cL;
        short s2 = this.t.cM;
        short s3 = this.t.D;
        short s4 = 0;
        short s5 = 0;
        short s6 = this.t.I;
        if (acv.e[2]) {
            this.t.cE = false;
            B();
            az = false;
            s5 = -16;
            if (ab == null || this.t.cM > ab.cM + 40) {
                z = true;
                z2 = true;
            }
            this.t.D = (short) 1;
            this.ce = this.t.cL;
            this.cf = (short) (this.t.cM - s6);
            try {
                if (ls.a(this.ce, this.cf, 2) || a((int) this.ce, (int) this.cf)) {
                    this.cf = this.t.cM;
                    if (this.t.c(0, -8)) {
                        this.t.cf = false;
                        return;
                    }
                    z = false;
                }
            } catch (Exception e) {
                this.cf = this.t.cM;
                e.printStackTrace();
            }
        } else if (acv.e[8]) {
            this.t.cE = false;
            B();
            az = false;
            s5 = 16;
            z = true;
            z2 = true;
            this.t.D = (short) 0;
            this.ce = this.t.cL;
            this.cf = (short) (this.t.cM + s6);
            try {
                if (ls.a(this.ce, this.cf, 2) || a((int) this.ce, (int) this.cf)) {
                    this.cf = this.t.cM;
                    if (this.t.c(0, 8)) {
                        this.t.cf = false;
                        return;
                    }
                    z = false;
                }
            } catch (Exception e2) {
                this.cf = this.t.cM;
                e2.printStackTrace();
            }
        } else if (acv.e[4]) {
            this.t.cE = false;
            B();
            az = false;
            s4 = -16;
            z = true;
            z2 = true;
            this.t.D = (short) 2;
            this.ce = (short) (this.t.cL - s6);
            this.cf = this.t.cM;
            try {
                if (ls.a(this.ce, this.cf, 2) || a((int) this.ce, (int) this.cf)) {
                    this.ce = this.t.cL;
                    if (this.t.c(-8, 0)) {
                        this.t.cf = false;
                        return;
                    }
                    z = false;
                }
            } catch (Exception e3) {
                this.ce = this.t.cL;
                e3.printStackTrace();
            }
        } else if (acv.e[6]) {
            this.t.cE = false;
            B();
            az = false;
            s4 = 16;
            z = true;
            z2 = true;
            this.t.D = (short) 3;
            this.cf = this.t.cM;
            this.ce = (short) (this.t.cL + s6);
            try {
                if (ls.a(this.ce, this.cf, 2) || a((int) this.ce, (int) this.cf)) {
                    this.ce = this.t.cL;
                    if (this.t.c(8, 0)) {
                        this.t.cf = false;
                        return;
                    }
                    z = false;
                }
            } catch (Exception e4) {
                this.ce = this.t.cL;
                e4.printStackTrace();
            }
        }
        if (this.t.h()) {
            if (z2 && b(s + s4, s2 + s5, s3)) {
                return;
            }
            if (z) {
                if (this.ce < 0) {
                    this.ce = this.t.cL;
                }
                if (this.cf < 0) {
                    this.cf = this.t.cM;
                }
                if (this.ce > (ls.a << 4)) {
                    this.ce = this.t.cL;
                }
                if (this.cf > (ls.b << 4)) {
                    this.ce = this.t.cM;
                }
                this.t.b(this.ce, this.cf);
                if (aA && at == 1) {
                    acv.s.t.ah = this.ce;
                    acv.s.t.ai = this.cf;
                }
                this.t.cf = false;
                this.cd = (byte) (this.cd + 1);
            }
            if (System.currentTimeMillis() - ay < 0 || this.t.cE) {
                return;
            }
            ay = System.currentTimeMillis() + ax;
            this.G.h(this.ce, this.cf);
        }
    }

    public final boolean a(int i2, int i3) {
        if (this.p.size() == 0) {
            return false;
        }
        int size = this.p.size();
        for (int i4 = 0; i4 < size; i4++) {
            vh vhVar = (vh) this.p.elementAt(i4);
            if (vhVar != null) {
                xn xnVar = (xn) vhVar;
                if (i2 >= (xnVar.cL - (xnVar.cO / 2)) + 10 && i2 <= (xnVar.cL + (xnVar.cO / 2)) - 10 && i3 >= (xnVar.cM - ((xnVar.cN * 3) / 4)) - 30 && i3 <= xnVar.cM - 40) {
                    return true;
                }
            }
        }
        return false;
    }

    private void B() {
        if (this.aL == 17 && this.t.bL) {
            this.u = null;
            this.cr = 0;
        }
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() throws IOException {
        boolean z;
        if (this.I && acv.g) {
            switch (acv.i()) {
                case 0:
                    acv.e();
                    acv.f();
                    this.I = false;
                    acv.g = false;
                    break;
                case 1:
                    String strE = this.J.e();
                    this.J.a("");
                    h(strE);
                    acv.g = false;
                    break;
                case 2:
                    this.J.a();
                    acv.g = false;
                    break;
            }
            return;
        }
        if (acv.c[11]) {
            aF = !aF;
        }
        if (ls.j == 105) {
            String[] strArr = {"1Cháu của ta", "1Nay con đã lớn", "1đã đến lúc con phải được học hỏi nhiều hơn", "1phải trải nghiệm nhiều hơn từ quê hương đất nước", "1và có nhiều điều để con phải học hỏi nơi biết bao đấng anh hào, ẩn sỹ.", "1Năm xưa ta có người anh em kết nghĩa là Hai Minh", "1ông ấy giờ đang là trưởng làng của làng này.", "1con hãy đi xuống phương Nam và tìm gặp người này", "1ông ấy sẽ giúp con gia nhập làng nghĩa sĩ này", "1Con hãy cố gắng để trưởng thành, để có thể giúp được quê hương", "1để có được sự nghiệp riêng và để tìm được nguồn gốc và cha mẹ của con…", "1Hãy lên đường đi", "1..nơi đây ta luôn dõi theo bước chân của con", "0Vâng! thưa nội con đi", "1Uhm, chúc con lên đường bình an."};
            if ((this.u != null && (this.u instanceof gn)) || acv.w != null) {
                acv.e[2] = false;
                if (yg.d(this.t.cM - this.u.cM) <= 32) {
                    if (this.bD == -1) {
                        acv.c[5] = true;
                    }
                    if (acv.g) {
                        acv.g = false;
                        int i2 = h + acv.j;
                        int i3 = i + acv.k;
                        if (yg.d(this.u.cL - i2) < 20 && yg.d((this.u.cM - 20) - i3) < 40) {
                            acv.c[5] = true;
                        }
                    }
                    if (acv.b(5) && this.bD < strArr.length) {
                        this.bD++;
                        if (this.bD >= strArr.length) {
                            this.t.cW = (byte) 0;
                            Random random = new Random(System.currentTimeMillis());
                            go.a().b(0, 13 + (random.nextInt() % 5), 11 + (random.nextInt() % 5));
                            acv.e[2] = false;
                            acv.b("Chuyển màn..", true);
                        } else {
                            this.t.db = null;
                            this.u.db = null;
                            if (strArr[this.bD].startsWith("1")) {
                                a(this.u, strArr[this.bD].substring(1), 500);
                            } else {
                                a(this.t, strArr[this.bD].substring(1), 700);
                            }
                        }
                    }
                    z = true;
                }
            }
            acv.e[2] = true;
            this.bD = -1;
            A();
            z = false;
        } else {
            z = false;
        }
        if (z || this.I) {
            return;
        }
        if (aD != null && aD.r) {
            aD.a(this.t, this.u);
            return;
        }
        boolean z2 = false;
        if (ai != null) {
            for (int i4 = 0; i4 < ai.length; i4++) {
                if (ai[i4] == this.t.cH && ag[i4] - ((System.currentTimeMillis() / 1000) - ah[i4]) >= 0) {
                    z2 = true;
                }
            }
        }
        if (acv.a.hasPointerEvents() && !z2) {
            H();
        }
        super.c();
        if (this.t.aj) {
            this.t.aj = false;
            this.t.cE = false;
            b(this.t.cL, this.t.cM);
        }
        if (acv.b(10)) {
            E();
            acv.e();
            return;
        }
        if (acv.b(11)) {
            Vector vector = new Vector();
            vector.addElement(new s("Chat", new ci(this)));
            vector.addElement(new s("Thay đồ", new ch(this)));
            vector.addElement(new s("Tìm bạn", new cf(this)));
            acv.u.a(vector, 3);
            return;
        }
        if (az) {
            if (this.X == -1 || bI - (System.currentTimeMillis() / 1000) <= 0) {
                ch = false;
            } else {
                ch = true;
            }
        }
        if (this.t.cW != 3 && ((az || aB) && !this.t.dd && ls.j != 0 && ls.j != 201 && ls.j != 70 && ls.j != 80 && !ls.m)) {
            if (aB && ((acv.I.g || acv.I.h) && aC - (System.currentTimeMillis() / 1000) <= 0)) {
                int i5 = (this.t.v * 100) / this.t.w;
                int i6 = (this.t.bA * 100) / this.t.bz;
                if (i5 < ju.a && this.t.v < this.t.w) {
                    ci = true;
                }
                if (i6 < ju.b && this.t.bA < this.t.bz) {
                    cj = true;
                }
                if (i5 >= ju.a) {
                    ci = false;
                }
                if (i6 >= ju.b) {
                    cj = false;
                }
                if (ci && !this.t.cX) {
                    e(7, Y);
                }
                if (cj && !this.t.cX) {
                    e(9, Y);
                }
                aC = (System.currentTimeMillis() / 1000) + 1;
            }
            if (az && ((acv.I.f || acv.I.h) && ju.c - (System.currentTimeMillis() / 100) <= 0)) {
                if (!this.t.bL) {
                    if (this.u == null || this.u.cG == 2 || this.u.cG == 126) {
                        a(false);
                    } else {
                        boolean z3 = false;
                        if (this.u.cG == 0 && !this.u.cZ) {
                            a(false);
                            z3 = true;
                        }
                        if (!z3) {
                            acv.c[this.cl] = true;
                            this.cl += 2;
                            if (this.cl > 5) {
                                this.cl = 1;
                            }
                        }
                    }
                    if (!ch && (this.t.aP != 2 || !C())) {
                        e(1, 1);
                        e(3, 1);
                        e(5, 1);
                    }
                } else if (this.u == null || this.u.cG == 2 || this.u.cG == 0 || this.u.cG == 126) {
                    a(false);
                } else {
                    acv.c[5] = true;
                }
                ju.c = (int) ((System.currentTimeMillis() / 100) + 10);
            }
            if (acv.c[7]) {
                acv.c[7] = false;
                e(7, Y);
            }
            if (acv.c[9]) {
                acv.c[9] = false;
                e(9, Y);
            }
        }
        int i7 = 0;
        while (true) {
            if (i7 < this.cg.length) {
                if (!acv.b(this.cg[i7])) {
                    i7++;
                } else if (!this.t.cX) {
                    e(this.cg[i7], Y);
                }
            }
        }
        if (acv.u.a) {
            acv.c[5] = false;
            return;
        }
        if ((acv.b(2) || acv.b(4) || acv.b(6) || acv.b(8)) && this.t.cW == 3) {
            this.t.cE = false;
        } else if ((this.t.cW == 1 || this.t.cW == 0 || this.t.cW == 4) && !z2) {
            A();
        }
    }

    private boolean C() {
        for (byte b : new byte[]{1, 3, 5}) {
            gd gdVar = sc.a[1][this.cp[b]];
            if (this.t.aP == 2 && gdVar.b() == 6) {
                return true;
            }
        }
        return false;
    }

    private void D() {
        if (this.t.s == null) {
            if (hw.aT[0] != 0) {
                aa = 0;
                return;
            }
            if (this.W != null && this.W.a / 16 == 6 && this.W.b / 16 == 7) {
                this.W.a = 160;
            }
            if (yg.a(this.t.cL, this.t.cM, this.W.a, this.W.b) > 32) {
                this.t.s = b(this.t.cL / 16, this.t.cM / 16, this.W.a / 16, (this.W.b / 16) + 2);
                this.t.r = 0;
                return;
            }
            this.t.D = (short) 1;
            if ((System.currentTimeMillis() / 100) - this.cm > aE) {
                aE = 3;
                int i2 = 0;
                while (true) {
                    if (i2 < this.o.size()) {
                        vh vhVar = (vh) this.o.elementAt(i2);
                        if ((vhVar instanceof gn) && ((gn) vhVar).a == this.N) {
                            this.u = vhVar;
                            break;
                        }
                        i2++;
                    } else {
                        break;
                    }
                }
                this.cm = System.currentTimeMillis() / 100;
                if (!acv.u.a) {
                    acv.c[5] = true;
                } else {
                    acv.u.k.b.a();
                    acv.u.a = false;
                }
            }
        }
    }

    public final boolean b(int i2, int i3, int i4) throws IOException {
        boolean z;
        short s;
        zo zoVarA = ls.a(i2 + this.cn[i4], i3 + this.co[i4]);
        if (zoVarA == null) {
            return false;
        }
        gm.e().a(this.aL, zoVarA.b, zoVarA.c);
        this.t.cW = (byte) 0;
        if (ls.m) {
            go.a().b(cw, zoVarA.b, zoVarA.c);
            gm.e().a();
            yi.g();
            return true;
        }
        int i5 = zoVarA.a;
        int length = cv.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                z = false;
                break;
            }
            if (i5 == cv[i6]) {
                z = true;
                break;
            }
            i6++;
        }
        if (z) {
            cw = this.aL;
            go.a().b(zoVarA.a, zoVarA.b, zoVarA.c);
            gm.e().a();
            yi.g();
            return true;
        }
        int length2 = aO.length;
        int i7 = 0;
        loop1: while (true) {
            if (i7 >= length2) {
                s = -1;
                break;
            }
            for (int i8 = 0; i8 < aO[i7].length; i8++) {
                if (this.aL == aO[i7][i8]) {
                    s = aN[i7];
                    break loop1;
                }
            }
            i7++;
        }
        short s2 = s;
        String[] strArrE = yi.e(s, zoVarA.a);
        short[] sArrF = yi.f(s2, zoVarA.a);
        Vector vector = new Vector();
        for (int i9 = 0; i9 < strArrE.length; i9++) {
            int i10 = i9;
            if (!strArrE[i9].equals("")) {
                vector.addElement(new s(strArrE[i9], new ce(this, sArrF, i10, strArrE)));
            }
        }
        acv.u.a(vector, 3);
        acv.u.a();
        return true;
    }

    private void e(int i2, int i3) throws IOException {
        if (this.t.cW == 3) {
            acv.x.a = false;
            this.X = -1;
            bI = 0L;
            this.t.G();
            if (aA) {
                az = aA;
            }
            if (!ju.i || !az) {
                acv.x.a("Quay về làng.", new s("Về làng", new cg(this)), new s("Hồi sinh", new rh(this)), new s("Đóng", new ri(this)));
                acv.w = acv.x;
                return;
            }
            go.a().j();
            gm.e().a();
            gm.e().a(this.aL, 0, 0);
            aA = false;
            az = false;
            return;
        }
        this.t.cd = System.currentTimeMillis();
        if (this.t.cW == 3) {
            acv.x.a = false;
            this.X = -1;
            bI = 0L;
            this.t.G();
            if (aA) {
                az = aA;
            }
            if (!ju.i || !az) {
                acv.x.a("Quay về làng.", new s("Về làng", new rj(this)), new s("Hồi sinh", new rl(this)), new s("Đóng", new rn(this)));
                acv.w = acv.x;
                return;
            }
            go.a().j();
            gm.e().a();
            gm.e().a(this.aL, 0, 0);
            aA = false;
            az = false;
            return;
        }
        if (this.u != null && this.u.N()) {
            Vector vectorG = g(this.u.g());
            if (vectorG.size() <= 0 || !this.u.N()) {
                go.a().l(((hw) this.u).Q);
                return;
            } else {
                vectorG.addElement(new s("Nói chuyện", new rp(this)));
                acv.u.a(vectorG, 3);
                return;
            }
        }
        gd gdVar = sc.a[i3][this.cp[i2]];
        if (gdVar.a == 2) {
            if (gdVar.a == 2) {
                b(gdVar.c());
                return;
            }
            return;
        }
        if (!gdVar.b || (this.u instanceof gn)) {
            if (this.u != null && this.u.cG == 2 && hw.aT[gdVar.b()] >= 0) {
                a(gdVar.b());
            }
            if (this.u == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.t.ar[gdVar.b()];
            if (this.u.cG == 2 || jCurrentTimeMillis <= acv.s.t.au[gdVar.b()]) {
                return;
            }
            if (hw.aT[gdVar.b()] > 0 || this.u.cG == 10) {
                a(gdVar.b());
                return;
            }
            return;
        }
        if (hw.aT[gdVar.b()] <= 0) {
            return;
        }
        byte b = qz.c[acv.s.t.aP][gdVar.b() - 4];
        int iB = qz.b(gdVar.b(), hw.aT[gdVar.b() - 4]);
        if (iB > acv.s.t.bA) {
            if (this.cq) {
                return;
            }
            a(new kk("", "Không đủ MP"));
            this.cq = true;
            return;
        }
        this.cq = false;
        if (this.u != null && this.u.cG == 0) {
            if (gdVar.b() == 6) {
                go.a().a(this.u.cH, (byte) 0, b, (short) 0);
                this.t.bA -= iB;
                return;
            } else {
                this.t.bA -= iB;
                this.X = gdVar.b();
                nu.e().a(this.t, this.u, b, qz.d[this.t.aP][gdVar.b() - 4] == 1);
                return;
            }
        }
        if (gdVar.b() == 6) {
            acv.a("Chỉ có thể hồi sinh cho người đã hết HP.");
            return;
        }
        this.t.bA -= iB;
        if (gdVar.b && (acv.s.X == -1 || acv.s.X == gdVar.b())) {
            acv.s.X = gdVar.b();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.t.ar[gdVar.b()];
        if (az && jCurrentTimeMillis2 <= acv.s.t.au[gdVar.b()] && bI - (System.currentTimeMillis() / 1000) < 0 && this.bB) {
            jCurrentTimeMillis2 = acv.s.t.au[gdVar.b()] + 1;
            this.bB = false;
        }
        if (jCurrentTimeMillis2 > acv.s.t.au[gdVar.b()]) {
            go.a().a(acv.s.t.cH, (byte) 0, b, (short) 0);
            this.t.au[gdVar.b()] = qz.a(gdVar.b(), (int) hw.aT[gdVar.b()]);
            this.t.ar[gdVar.b()] = System.currentTimeMillis();
        }
    }

    public final void b(int i2) throws IOException {
        if (acv.s.t.br[i2] > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.t.bt[i2] < sc.l[i2].c) {
                return;
            }
            if (this.t.v < this.t.w || !(i2 == 1 || i2 == 2 || i2 == 3 || i2 == 21 || i2 == 22 || i2 == 93 || i2 == 94)) {
                if (this.t.bA < this.t.bz || !(i2 == 4 || i2 == 5 || i2 == 6 || i2 == 23 || i2 == 24 || i2 == 95 || i2 == 96)) {
                    if (i2 == 19) {
                        if (this.aL == 0) {
                            acv.a("Không thể sử dụng trong làng.");
                            return;
                        } else {
                            acv.s.t.as = System.currentTimeMillis();
                            acv.s.t.cf = true;
                            acv.s.t.cW = (byte) 4;
                        }
                    }
                    if (i2 < 10 || i2 > 20) {
                        int[] iArr = this.t.br;
                        iArr[i2] = iArr[i2] - 1;
                        this.t.bt[i2] = jCurrentTimeMillis;
                    }
                    if (this.t.cW != 3 && az && !this.t.dd && ls.j != 0 && ls.j != 201 && ls.j != 70 && ls.j != 80 && !ls.m) {
                        this.t.v += f(0, i2);
                        this.t.bA += f(1, i2);
                        if (this.t.v >= this.t.w) {
                            this.t.v = this.t.w;
                        }
                        if (this.t.bA >= this.t.bz) {
                            this.t.bA = this.t.bz;
                        }
                    }
                    go.a().k(i2);
                    return;
                }
                return;
            }
            return;
        }
        int length = sc.a[Y].length;
        int[] iArr2 = {94, 93, 22, 21, 3, 2, 1};
        int[] iArr3 = {96, 95, 24, 23, 6, 5, 4};
        for (int i3 = 0; i3 < length; i3++) {
            if (sc.a[Y][i3].a == 2 && sc.a[Y][i3].c() == i2) {
                sc.a[Y][i3].d();
                if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 21 || i2 == 22 || i2 == 93 || i2 == 94) {
                    boolean z = false;
                    int i4 = 1;
                    while (true) {
                        if (i4 > 3) {
                            break;
                        }
                        if (i4 != i2 && acv.s.t.br[i4] > 0) {
                            sc.a[Y][i3].a(i4);
                            z = true;
                            break;
                        }
                        i4++;
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= iArr2.length) {
                                break;
                            }
                            if (acv.s.t.br[iArr2[i5]] > 0) {
                                sc.a[Y][i3].a(iArr2[i5]);
                                break;
                            }
                            i5++;
                        }
                    }
                }
                if (i2 == 4 || i2 == 5 || i2 == 6 || i2 == 23 || i2 == 24 || i2 == 95 || i2 == 96) {
                    int i6 = 4;
                    while (true) {
                        if (i6 > 6) {
                            break;
                        }
                        if (i6 != i2 && acv.s.t.br[i6] > 0) {
                            sc.a[Y][i3].a(i6);
                            break;
                        }
                        i6++;
                    }
                    int i7 = 0;
                    while (true) {
                        if (i7 < iArr3.length) {
                            if (acv.s.t.br[iArr3[i7]] > 0) {
                                sc.a[Y][i3].a(iArr3[i7]);
                                break;
                            }
                            i7++;
                        }
                    }
                }
            }
        }
        aai.b();
    }

    private static int f(int i2, int i3) {
        for (int i4 = 0; i4 < bd[i2].length; i4++) {
            if (bd[i2][i4] == i3) {
                return be[i2][i4];
            }
        }
        return 0;
    }

    private void E() {
        if (this.u == null) {
            h();
            return;
        }
        if (this.u.cG != 0) {
            acv.c[5] = false;
            return;
        }
        Vector vector = new Vector();
        vector.addElement(new s("Mời party", new qu(this)));
        vector.addElement(new s("Trao đổi", new qv(this)));
        vector.addElement(new s("Mời đám cưới", new qx(this)));
        if (this.u instanceof hw) {
            vector.addElement(new s("Nhắn tin", new qy(this)));
        }
        vector.addElement(new s("Kết bạn", new qi(this)));
        if ((acv.s.t.af == 0 || acv.s.t.af == 1 || acv.s.t.af == 2) && ((hw) this.u).cI == -1) {
            vector.addElement(new s("Mời vào bang hội", new qj(this)));
        }
        if (((hw) this.u).cI != -1) {
            vector.addElement(new s("Xem thông tin bang hội", new qk(this)));
        }
        vector.addElement(new s("Xem thông tin", new qm(this)));
        vector.addElement(new s("Xuống ngựa", new qo(this)));
        acv.u.a(vector, 2);
    }

    public final void h() {
        if (this.t.cl != -1 || this.t.bc > -1) {
            acv.b("Ngựa sẽ bị mất nếu rương đồ không còn chỗ. Bạn có muốn xuống ngựa không ?", new qq(this));
        }
    }

    private Vector a(vh vhVar, int i2) {
        Vector vector = new Vector();
        vector.addElement(vhVar);
        int size = this.o.size();
        for (int i3 = 0; i3 < size; i3++) {
            vh vhVar2 = (vh) this.o.elementAt(i3);
            if (vhVar2.cG == 1 && vhVar2.cW != 8 && vhVar2.cH != vhVar.cH && c(vhVar2.cL - vhVar.cL) <= i2 && c(vhVar2.cM - vhVar.cM) <= i2) {
                vector.addElement(vhVar2);
                if (vector.size() > 10) {
                    break;
                }
            }
        }
        return vector;
    }

    public static void a(String str, vh vhVar) {
        vhVar.db = null;
        vhVar.db = new rx(50, str, 0);
        vhVar.db.a(vhVar.cL, vhVar.cM);
    }

    public static void a(String str) {
        ck ckVar = new ck(str);
        aq.addElement(ckVar);
        ar.addElement(ckVar);
    }

    public final void b(int i2, int i3) throws IOException {
        if (System.currentTimeMillis() - ay >= 0) {
            ay = System.currentTimeMillis() + ax;
            this.G.h(i2, i3);
            this.t.cE = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0216 A[Catch: Exception -> 0x0724, TRY_ENTER, TryCatch #0 {Exception -> 0x0724, blocks: (B:2:0x0000, B:4:0x0007, B:6:0x000d, B:8:0x0017, B:11:0x0022, B:13:0x0029, B:15:0x002f, B:16:0x0047, B:18:0x0051, B:20:0x0062, B:22:0x006c, B:24:0x0076, B:26:0x007f, B:28:0x0093, B:30:0x009d, B:32:0x00a7, B:34:0x00b8, B:36:0x00c2, B:38:0x00cc, B:40:0x00d6, B:42:0x00e7, B:44:0x00f6, B:46:0x0105, B:50:0x011a, B:52:0x0125, B:57:0x0136, B:59:0x013e, B:61:0x0147, B:63:0x0150, B:65:0x0159, B:70:0x016a, B:48:0x0114, B:75:0x0181, B:77:0x018b, B:79:0x0198, B:81:0x01a2, B:83:0x01ac, B:147:0x03e6, B:149:0x03ed, B:151:0x03f7, B:153:0x0400, B:155:0x041d, B:156:0x0427, B:158:0x0435, B:160:0x043c, B:170:0x0473, B:172:0x0488, B:163:0x0454, B:165:0x045c, B:174:0x04b9, B:176:0x04c3, B:178:0x04ce, B:180:0x04dc, B:182:0x04e2, B:184:0x04f4, B:186:0x04fe, B:188:0x0506, B:190:0x0519, B:191:0x052f, B:193:0x054e, B:195:0x0560, B:197:0x056c, B:199:0x0578, B:201:0x0584, B:203:0x0590, B:205:0x059c, B:207:0x05a8, B:208:0x05bf, B:210:0x05c9, B:211:0x05de, B:213:0x05e9, B:215:0x05f5, B:217:0x0601, B:219:0x060d, B:221:0x0619, B:223:0x0625, B:225:0x0630, B:227:0x063c, B:230:0x065d, B:229:0x0648, B:231:0x066a, B:233:0x0676, B:235:0x0685, B:237:0x0694, B:238:0x0705, B:239:0x071b, B:85:0x01b6, B:87:0x01c2, B:90:0x01d0, B:92:0x01da, B:94:0x01e4, B:96:0x01f9, B:98:0x0200, B:100:0x0216, B:102:0x022b, B:107:0x023c, B:110:0x024b, B:112:0x026b, B:113:0x0285, B:115:0x0299, B:117:0x02a3, B:119:0x02b2, B:122:0x02c4, B:124:0x02cf, B:127:0x02de, B:129:0x02fb, B:131:0x034f, B:133:0x0358, B:134:0x0378, B:136:0x0380, B:137:0x0391, B:138:0x0396, B:139:0x03ac, B:143:0x03c5, B:145:0x03de, B:144:0x03d5, B:104:0x0233), top: B:243:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0181 A[Catch: Exception -> 0x0724, TryCatch #0 {Exception -> 0x0724, blocks: (B:2:0x0000, B:4:0x0007, B:6:0x000d, B:8:0x0017, B:11:0x0022, B:13:0x0029, B:15:0x002f, B:16:0x0047, B:18:0x0051, B:20:0x0062, B:22:0x006c, B:24:0x0076, B:26:0x007f, B:28:0x0093, B:30:0x009d, B:32:0x00a7, B:34:0x00b8, B:36:0x00c2, B:38:0x00cc, B:40:0x00d6, B:42:0x00e7, B:44:0x00f6, B:46:0x0105, B:50:0x011a, B:52:0x0125, B:57:0x0136, B:59:0x013e, B:61:0x0147, B:63:0x0150, B:65:0x0159, B:70:0x016a, B:48:0x0114, B:75:0x0181, B:77:0x018b, B:79:0x0198, B:81:0x01a2, B:83:0x01ac, B:147:0x03e6, B:149:0x03ed, B:151:0x03f7, B:153:0x0400, B:155:0x041d, B:156:0x0427, B:158:0x0435, B:160:0x043c, B:170:0x0473, B:172:0x0488, B:163:0x0454, B:165:0x045c, B:174:0x04b9, B:176:0x04c3, B:178:0x04ce, B:180:0x04dc, B:182:0x04e2, B:184:0x04f4, B:186:0x04fe, B:188:0x0506, B:190:0x0519, B:191:0x052f, B:193:0x054e, B:195:0x0560, B:197:0x056c, B:199:0x0578, B:201:0x0584, B:203:0x0590, B:205:0x059c, B:207:0x05a8, B:208:0x05bf, B:210:0x05c9, B:211:0x05de, B:213:0x05e9, B:215:0x05f5, B:217:0x0601, B:219:0x060d, B:221:0x0619, B:223:0x0625, B:225:0x0630, B:227:0x063c, B:230:0x065d, B:229:0x0648, B:231:0x066a, B:233:0x0676, B:235:0x0685, B:237:0x0694, B:238:0x0705, B:239:0x071b, B:85:0x01b6, B:87:0x01c2, B:90:0x01d0, B:92:0x01da, B:94:0x01e4, B:96:0x01f9, B:98:0x0200, B:100:0x0216, B:102:0x022b, B:107:0x023c, B:110:0x024b, B:112:0x026b, B:113:0x0285, B:115:0x0299, B:117:0x02a3, B:119:0x02b2, B:122:0x02c4, B:124:0x02cf, B:127:0x02de, B:129:0x02fb, B:131:0x034f, B:133:0x0358, B:134:0x0378, B:136:0x0380, B:137:0x0391, B:138:0x0396, B:139:0x03ac, B:143:0x03c5, B:145:0x03de, B:144:0x03d5, B:104:0x0233), top: B:243:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b6 A[Catch: Exception -> 0x0724, TryCatch #0 {Exception -> 0x0724, blocks: (B:2:0x0000, B:4:0x0007, B:6:0x000d, B:8:0x0017, B:11:0x0022, B:13:0x0029, B:15:0x002f, B:16:0x0047, B:18:0x0051, B:20:0x0062, B:22:0x006c, B:24:0x0076, B:26:0x007f, B:28:0x0093, B:30:0x009d, B:32:0x00a7, B:34:0x00b8, B:36:0x00c2, B:38:0x00cc, B:40:0x00d6, B:42:0x00e7, B:44:0x00f6, B:46:0x0105, B:50:0x011a, B:52:0x0125, B:57:0x0136, B:59:0x013e, B:61:0x0147, B:63:0x0150, B:65:0x0159, B:70:0x016a, B:48:0x0114, B:75:0x0181, B:77:0x018b, B:79:0x0198, B:81:0x01a2, B:83:0x01ac, B:147:0x03e6, B:149:0x03ed, B:151:0x03f7, B:153:0x0400, B:155:0x041d, B:156:0x0427, B:158:0x0435, B:160:0x043c, B:170:0x0473, B:172:0x0488, B:163:0x0454, B:165:0x045c, B:174:0x04b9, B:176:0x04c3, B:178:0x04ce, B:180:0x04dc, B:182:0x04e2, B:184:0x04f4, B:186:0x04fe, B:188:0x0506, B:190:0x0519, B:191:0x052f, B:193:0x054e, B:195:0x0560, B:197:0x056c, B:199:0x0578, B:201:0x0584, B:203:0x0590, B:205:0x059c, B:207:0x05a8, B:208:0x05bf, B:210:0x05c9, B:211:0x05de, B:213:0x05e9, B:215:0x05f5, B:217:0x0601, B:219:0x060d, B:221:0x0619, B:223:0x0625, B:225:0x0630, B:227:0x063c, B:230:0x065d, B:229:0x0648, B:231:0x066a, B:233:0x0676, B:235:0x0685, B:237:0x0694, B:238:0x0705, B:239:0x071b, B:85:0x01b6, B:87:0x01c2, B:90:0x01d0, B:92:0x01da, B:94:0x01e4, B:96:0x01f9, B:98:0x0200, B:100:0x0216, B:102:0x022b, B:107:0x023c, B:110:0x024b, B:112:0x026b, B:113:0x0285, B:115:0x0299, B:117:0x02a3, B:119:0x02b2, B:122:0x02c4, B:124:0x02cf, B:127:0x02de, B:129:0x02fb, B:131:0x034f, B:133:0x0358, B:134:0x0378, B:136:0x0380, B:137:0x0391, B:138:0x0396, B:139:0x03ac, B:143:0x03c5, B:145:0x03de, B:144:0x03d5, B:104:0x0233), top: B:243:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e4 A[Catch: Exception -> 0x0724, TryCatch #0 {Exception -> 0x0724, blocks: (B:2:0x0000, B:4:0x0007, B:6:0x000d, B:8:0x0017, B:11:0x0022, B:13:0x0029, B:15:0x002f, B:16:0x0047, B:18:0x0051, B:20:0x0062, B:22:0x006c, B:24:0x0076, B:26:0x007f, B:28:0x0093, B:30:0x009d, B:32:0x00a7, B:34:0x00b8, B:36:0x00c2, B:38:0x00cc, B:40:0x00d6, B:42:0x00e7, B:44:0x00f6, B:46:0x0105, B:50:0x011a, B:52:0x0125, B:57:0x0136, B:59:0x013e, B:61:0x0147, B:63:0x0150, B:65:0x0159, B:70:0x016a, B:48:0x0114, B:75:0x0181, B:77:0x018b, B:79:0x0198, B:81:0x01a2, B:83:0x01ac, B:147:0x03e6, B:149:0x03ed, B:151:0x03f7, B:153:0x0400, B:155:0x041d, B:156:0x0427, B:158:0x0435, B:160:0x043c, B:170:0x0473, B:172:0x0488, B:163:0x0454, B:165:0x045c, B:174:0x04b9, B:176:0x04c3, B:178:0x04ce, B:180:0x04dc, B:182:0x04e2, B:184:0x04f4, B:186:0x04fe, B:188:0x0506, B:190:0x0519, B:191:0x052f, B:193:0x054e, B:195:0x0560, B:197:0x056c, B:199:0x0578, B:201:0x0584, B:203:0x0590, B:205:0x059c, B:207:0x05a8, B:208:0x05bf, B:210:0x05c9, B:211:0x05de, B:213:0x05e9, B:215:0x05f5, B:217:0x0601, B:219:0x060d, B:221:0x0619, B:223:0x0625, B:225:0x0630, B:227:0x063c, B:230:0x065d, B:229:0x0648, B:231:0x066a, B:233:0x0676, B:235:0x0685, B:237:0x0694, B:238:0x0705, B:239:0x071b, B:85:0x01b6, B:87:0x01c2, B:90:0x01d0, B:92:0x01da, B:94:0x01e4, B:96:0x01f9, B:98:0x0200, B:100:0x0216, B:102:0x022b, B:107:0x023c, B:110:0x024b, B:112:0x026b, B:113:0x0285, B:115:0x0299, B:117:0x02a3, B:119:0x02b2, B:122:0x02c4, B:124:0x02cf, B:127:0x02de, B:129:0x02fb, B:131:0x034f, B:133:0x0358, B:134:0x0378, B:136:0x0380, B:137:0x0391, B:138:0x0396, B:139:0x03ac, B:143:0x03c5, B:145:0x03de, B:144:0x03d5, B:104:0x0233), top: B:243:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f9 A[Catch: Exception -> 0x0724, TryCatch #0 {Exception -> 0x0724, blocks: (B:2:0x0000, B:4:0x0007, B:6:0x000d, B:8:0x0017, B:11:0x0022, B:13:0x0029, B:15:0x002f, B:16:0x0047, B:18:0x0051, B:20:0x0062, B:22:0x006c, B:24:0x0076, B:26:0x007f, B:28:0x0093, B:30:0x009d, B:32:0x00a7, B:34:0x00b8, B:36:0x00c2, B:38:0x00cc, B:40:0x00d6, B:42:0x00e7, B:44:0x00f6, B:46:0x0105, B:50:0x011a, B:52:0x0125, B:57:0x0136, B:59:0x013e, B:61:0x0147, B:63:0x0150, B:65:0x0159, B:70:0x016a, B:48:0x0114, B:75:0x0181, B:77:0x018b, B:79:0x0198, B:81:0x01a2, B:83:0x01ac, B:147:0x03e6, B:149:0x03ed, B:151:0x03f7, B:153:0x0400, B:155:0x041d, B:156:0x0427, B:158:0x0435, B:160:0x043c, B:170:0x0473, B:172:0x0488, B:163:0x0454, B:165:0x045c, B:174:0x04b9, B:176:0x04c3, B:178:0x04ce, B:180:0x04dc, B:182:0x04e2, B:184:0x04f4, B:186:0x04fe, B:188:0x0506, B:190:0x0519, B:191:0x052f, B:193:0x054e, B:195:0x0560, B:197:0x056c, B:199:0x0578, B:201:0x0584, B:203:0x0590, B:205:0x059c, B:207:0x05a8, B:208:0x05bf, B:210:0x05c9, B:211:0x05de, B:213:0x05e9, B:215:0x05f5, B:217:0x0601, B:219:0x060d, B:221:0x0619, B:223:0x0625, B:225:0x0630, B:227:0x063c, B:230:0x065d, B:229:0x0648, B:231:0x066a, B:233:0x0676, B:235:0x0685, B:237:0x0694, B:238:0x0705, B:239:0x071b, B:85:0x01b6, B:87:0x01c2, B:90:0x01d0, B:92:0x01da, B:94:0x01e4, B:96:0x01f9, B:98:0x0200, B:100:0x0216, B:102:0x022b, B:107:0x023c, B:110:0x024b, B:112:0x026b, B:113:0x0285, B:115:0x0299, B:117:0x02a3, B:119:0x02b2, B:122:0x02c4, B:124:0x02cf, B:127:0x02de, B:129:0x02fb, B:131:0x034f, B:133:0x0358, B:134:0x0378, B:136:0x0380, B:137:0x0391, B:138:0x0396, B:139:0x03ac, B:143:0x03c5, B:145:0x03de, B:144:0x03d5, B:104:0x0233), top: B:243:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(byte r9) {
        /*
            Method dump skipped, instructions count: 1830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.abj.a(byte):void");
    }

    private void b(vh vhVar, int i2) throws IOException {
        if (!(az && at == 1 && this.t.s != null) && this.t.s == null) {
            if (y && this.aL == 201) {
                return;
            }
            int iA = yg.a(vhVar.cL - this.t.cL, -(vhVar.cM - this.t.cM));
            int iA2 = yg.a(this.t.cL, this.t.cM, vhVar.cL, vhVar.cM);
            int iB = ((iA2 - i2) * yg.b(iA)) >> 10;
            int i3 = (-((iA2 - i2) * yg.a(iA))) >> 10;
            boolean z = false;
            if (iB > 0) {
                if (iB > 50) {
                    iB = 50;
                }
            } else if (iB < 0 && iB < -50) {
                iB = -50;
            }
            if (i3 > 0) {
                if (i3 > 50) {
                    i3 = 50;
                }
            } else if (i3 < 0 && i3 < -50) {
                i3 = -50;
            }
            if (az && at == 1 && this.u != null && this.u.cZ) {
                z = true;
            }
            if (this.aL == 17) {
                if (az && this.t.bL && this.cr > 10) {
                    a(false);
                    this.cr = 0;
                }
            } else if (az && !z) {
                i3 = 0;
                iB = 0;
                a(false);
            }
            if (z && aG <= 0 && (Math.abs(this.t.cL - this.t.ah) > 120 || Math.abs(this.t.cM - this.t.ai) > 120)) {
                i3 = 0;
                iB = 0;
                a(true);
                this.t.ci = System.currentTimeMillis() - 1;
                d(this.t.ah, this.t.ai);
            }
            this.t.b((short) (this.t.cL + iB), (short) (this.t.cM + i3));
            if (!az || z) {
                b((short) (this.t.cL + iB), (short) (this.t.cM + i3));
            }
        }
    }

    private void a(int i2, Vector vector) {
        if (i2 == 3 || i2 == 27) {
            for (int i3 = 0; i3 < yi.af.length; i3++) {
                vector.addElement(new s(yi.af[i3], new md(this, i2, i3)));
            }
            acv.u.a(vector, 3);
        } else if (i2 == 2 || i2 == 28) {
            vector.addElement(new s("Mua bán", new mf(this, i2)));
            vector.addElement(new s("Nghiền bột", new mh(this)));
            vector.addElement(new s("Thêm dòng", new lm(this)));
            vector.addElement(new s("Luyện đồ", new ln(this)));
            vector.addElement(new s("Luyện đồ tự động", new ku(this)));
            vector.addElement(new s("Cộng thuộc tính", new kw(this)));
            vector.addElement(new s("Khóa đồ thú", new ky(this)));
            vector.addElement(new s("Khóa trang bị", new la(this)));
            vector.addElement(new s("Sửa đồ", new lc(this)));
            vector.addElement(new s("Đục lỗ", new oi(this)));
            vector.addElement(new s("Khảm", new ok(this)));
            vector.addElement(new s("Hợp thành", new ol(this)));
        } else if (i2 == 7) {
            vector.addElement(new s("Đi đến", new om(this)));
            vector.addElement(new s("Giao tiếp", new oq(this, i2)));
        } else if (i2 == 10) {
            vector.addElement(new s("Lên tàu", new nc(this)));
            vector.addElement(new s(new StringBuffer("Mua vé (").append(aU).append(" ").append("xu").append(")").toString(), new nd(this)));
            vector.addElement(new s("Nói chuyện", new ne(this, i2)));
        } else if (i2 == 22 || i2 == 31) {
            vector.addElement(new s("Nạp xu", new nf(this)));
            vector.addElement(new s("Nói chuyện", new nh(this, i2)));
        } else if (i2 == 25) {
            vector.addElement(new s("Giao tiếp", new nj(this, i2)));
            vector.addElement(new s("Chuyển thẻ", new nl(this)));
        } else if (i2 == 21) {
            vector.addElement(new s("Học kỹ năng", new nn(this)));
            vector.addElement(new s("Nói chuyện", new np(this, i2)));
        } else if (i2 > 10 && i2 != 30) {
            vector.addElement(new s("Bán", new nr(this, i2)));
            vector.addElement(new s("Mua", new abn(this, i2)));
        }
        acv.u.a(vector, 3);
    }

    public final void c(int i2, int i3) {
        short s;
        int length = aO.length;
        int i4 = 0;
        loop0: while (true) {
            if (i4 >= length) {
                s = -1;
                break;
            }
            for (int i5 = 0; i5 < aO[i4].length; i5++) {
                if (i2 == aO[i4][i5]) {
                    s = aN[i4];
                    break loop0;
                }
            }
            i4++;
        }
        short s2 = s;
        String[] strArr = yi.Z[s2];
        short[] sArr = yi.Y[s2];
        Vector vector = new Vector();
        for (int i6 = 0; i6 < strArr.length; i6++) {
            vector.addElement(new s(strArr[i6], new abo(this, i3, sArr, i6, strArr)));
        }
        acv.u.a(vector, 3);
        acv.u.a();
    }

    public final void i() {
        if (this.cy.size() == 0) {
            acv.a("Chức năng này hiện đang tạm khóa");
            return;
        }
        Vector vector = new Vector();
        int size = this.cy.size();
        for (int i2 = 0; i2 < size; i2++) {
            String str = (String) this.cz.elementAt(i2);
            String str2 = (String) this.cA.elementAt(i2);
            String str3 = (String) this.cy.elementAt(i2);
            if (str2.length() >= 4) {
                vector.addElement(new s((String) this.cy.elementAt(i2), new abp(this, str, str2)));
            } else {
                vector.addElement(new s((String) this.cy.elementAt(i2), new abu(this, str, str3)));
            }
        }
        acv.u.a(vector, 3);
    }

    public final void b(String str) {
        Vector vector = new Vector();
        vector.addElement(new s("Nạp lượng", new aat(this, str)));
        vector.addElement(new s("Nạp xu", new aau(this, str)));
        acv.u.a(vector, 3);
    }

    private void a(Graphics graphics, kt ktVar, int i2) {
        if (ktVar != null) {
            int i3 = ktVar.a / 16;
            int i4 = ktVar.b / 16;
            if (i3 - 4 <= cG) {
                i3 = cG + 4;
            } else if (i3 + 6 > cG + av) {
                i3 = (cG + av) - 6;
            }
            if (i4 - 4 <= cC) {
                i4 = cC + 4;
            } else if (i4 + 6 > cC + aw) {
                i4 = (cC + aw) - 6;
            }
            graphics.setColor(this.cs[i2]);
            graphics.fillRect(i3, i4, 3, 3);
            graphics.setColor(16777215);
            graphics.drawRect(i3 - 1, i4 - 1, 4, 4);
        }
    }

    private void e(Graphics graphics) {
        if (ls.a >= acv.m / 16 || ls.b >= acv.n / 16) {
            acv.a(graphics);
            if (this.X != -1 && bI - (System.currentTimeMillis() / 1000) > 0) {
                ko.a.a(this.X, acv.m, (acv.n - aw) - aae.an, 0, 40, graphics);
                d.i[0].a(graphics, new StringBuffer(String.valueOf((bI - System.currentTimeMillis()) / 1000)).toString(), acv.m - 10, ((acv.n - aw) - aae.an) - 28, 2);
            }
            graphics.translate(this.bR.a, this.bR.b);
            int i2 = this.t.cL / 16;
            int i3 = this.t.cM / 16;
            for (int i4 = 0; i4 < 3; i4++) {
                graphics.setColor(ct[i4]);
                graphics.drawRect(i4, i4, av - (i4 << 1), aw - (i4 << 1));
            }
            graphics.setClip(3, 3, av - 5, aw - 5);
            graphics.translate(-cG, -cC);
            if (ls.i != null) {
                graphics.drawImage(ls.i, 0, 0, 0);
            }
            graphics.setColor(16777215);
            graphics.fillRect(i2, i3 - 2, 5, 5);
            graphics.setColor(255);
            graphics.fillRect(i2 + 1, i3 - 1, 3, 3);
            d(graphics);
            a(graphics, P, 1);
            a(graphics, this.B, 2);
            graphics.setColor(16516117);
            for (int i5 = 0; i5 < hw.bx.size(); i5++) {
                vh vhVarB = b((short) ((xz) hw.bx.elementAt(i5)).a);
                if (vhVarB != null) {
                    graphics.fillRect(vhVarB.cL / 16, vhVarB.cM / 16, 2, 2);
                }
            }
            if (this.t.s != null) {
                if (this.cJ != null) {
                    graphics.setColor(15198737);
                    graphics.fillRect(this.cJ.a, this.cJ.b, 3, 3);
                    this.cK.a = (short) this.cJ.a;
                    this.cK.b = (short) this.cJ.b;
                }
                int length = this.t.s.length;
                for (int i6 = 0; i6 < length; i6++) {
                    graphics.setColor(15198737);
                    byte b = (byte) (aW + (this.t.s[i6] >> 8));
                    byte b2 = (byte) (aX + (this.t.s[i6] & 255));
                    if (b != -1) {
                        graphics.fillRect(b + 1, b2 + 1, 1, 1);
                    }
                }
            }
            graphics.setColor(16317005);
            int size = ls.f.size();
            for (int i7 = 0; i7 < size; i7++) {
                pw pwVar = (pw) ls.f.elementAt(i7);
                int i8 = pwVar.cL / 16 >= av - 3 ? -3 : 0;
                if (pwVar.cL / 16 <= 3) {
                    i8 = 3;
                }
                int i9 = pwVar.cM / 16 <= 3 ? 3 : 0;
                if (pwVar.cM >= aw - 3) {
                    i9 = -3;
                }
                graphics.fillRect((pwVar.cL / 16) + i8, (pwVar.cM / 16) + i9, 3, 3);
            }
            acv.a(graphics);
            d.a.a(graphics, a, 2, acv.n - 30, 0);
            d.g.a(graphics, new StringBuffer(String.valueOf(this.t.cL / 16)).append(".").append(this.t.cM / 16).toString(), acv.m - 2, (acv.n - aae.an) - 7, 1);
            if (this.t.cT > -1) {
                d.a.a(graphics, as[this.t.cU], 2, acv.n - 42, 0);
            }
            int i10 = 0;
            if (this.aY != null) {
                for (int i11 = 0; i11 < this.aY.length; i11++) {
                    if (this.aY[i11].a > 0) {
                        ko.a(graphics, (short) (this.aY[i11].d + 2600), acv.m - 9, (this.bR.b - 85) + (i10 * 16));
                        d.i[0].a(graphics, new StringBuffer(String.valueOf((int) this.aY[i11].e)).toString(), (acv.m - 9) + 4, ((this.bR.b - 85) + (i10 * 16)) - 2, 2);
                        i10++;
                    }
                }
            }
            int i12 = 0;
            if (this.aZ != null) {
                for (int i13 = 0; i13 < this.aZ.length; i13++) {
                    if (this.aZ[i13].a > 0) {
                        ko.a(graphics, (short) (this.aZ[i13].d + 2600), ((acv.m - 9) - 6) - 12, (this.bR.b - 85) + (i12 * 16));
                        d.i[0].a(graphics, new StringBuffer(String.valueOf((int) this.aZ[i13].e)).toString(), (((acv.m - 9) - 6) - 12) + 4, ((this.bR.b - 85) + (i12 * 16)) - 2, 2);
                        i12++;
                    }
                }
            }
        }
    }

    private void f(Graphics graphics) {
        for (int i2 = 0; i2 < this.cQ.size(); i2++) {
            ht htVar = (ht) this.cQ.elementAt(i2);
            if (htVar != null) {
                htVar.a(graphics, acv.m, aw + (i2 * 18) + 16);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v107, types: [short] */
    /* JADX WARN: Type inference failed for: r0v108, types: [int[]] */
    /* JADX WARN: Type inference failed for: r0v109, types: [javax.microedition.lcdui.Graphics] */
    /* JADX WARN: Type inference failed for: r0v113, types: [abj] */
    /* JADX WARN: Type inference failed for: r0v117, types: [int] */
    /* JADX WARN: Type inference failed for: r0v149, types: [int] */
    /* JADX WARN: Type inference failed for: r0v155, types: [short] */
    /* JADX WARN: Type inference failed for: r0v397 */
    /* JADX WARN: Type inference failed for: r0v398 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v54, types: [aae] */
    /* JADX WARN: Type inference failed for: r0v55, types: [java.lang.Throwable] */
    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        Object r0;
        Graphics graphics2;
        if (this.v) {
            acv.a(graphics);
            if (this.x) {
                graphics.setColor(16777215);
                graphics.fillRect(0, 0, acv.m, acv.n);
                return;
            }
            if (bq || br) {
                graphics.setColor(0);
                graphics.fillRect(0, 0, acv.m, acv.n);
            }
            int iNextInt = this.C > 0 ? au.nextInt(2) : 0;
            graphics.translate((-h) + iNextInt, (-i) - iNextInt);
            graphics.setColor(0);
            graphics.fillRect(h - 5, i - 5, acv.m + 10, acv.n + 10);
            try {
                ls.a(graphics);
            } catch (Exception e) {
            }
            if (this.t.s != null && this.cJ != null) {
                aap aapVar = this.cK;
                if (aapVar.a != -1 && acv.s.t.cW == 1 && aapVar.b != -1) {
                    graphics.setColor(16777215);
                    graphics.drawArc(((aapVar.a << 4) - 3) + 16, (aapVar.b << 4) - 3, 6, 6, 0, 360);
                    graphics.drawArc(((aapVar.a << 4) - aapVar.c) + 16, (aapVar.b << 4) - aapVar.c, aapVar.c + aapVar.c, aapVar.c + aapVar.c, 0, 360);
                    graphics.drawArc(((aapVar.a << 4) - (aapVar.c + 2)) + 16, (aapVar.b << 4) - (aapVar.c + 2), aapVar.c + 2 + aapVar.c + 2, aapVar.c + 2 + aapVar.c + 2, 0, 360);
                }
            }
            abm.a.a(graphics);
            for (int i2 = 0; i2 < this.cR.size(); i2++) {
                gw gwVar = (gw) this.cR.elementAt(i2);
                if (gwVar != null) {
                    gwVar.b(graphics);
                }
            }
            for (int i3 = 0; i3 < bH.size(); i3++) {
                di diVar = (di) bH.elementAt(i3);
                if (diVar != null) {
                    diVar.a(graphics);
                }
            }
            for (int i4 = 0; i4 < this.r.size(); i4++) {
                acd acdVar = (acd) this.r.elementAt(i4);
                if (acdVar != null) {
                    acdVar.a(graphics);
                }
            }
            int i5 = 0;
            int i6 = 0;
            Graphics graphics3 = null;
            int i7 = 0;
            try {
                if (ls.e != null) {
                    for (int i8 = this.c; i8 < this.e + 5; i8++) {
                        if (cx == 1) {
                            int size = ls.e.size();
                            while (i5 < size && ((gr) ls.e.elementAt(i5)) != null) {
                                gr grVar = (gr) ls.e.elementAt(i5);
                                if (grVar.cM != i8) {
                                    if (grVar.cM > i8) {
                                        break;
                                    }
                                } else if (grVar.cL - (yi.j(grVar.a) / 32) <= this.d && grVar.cL + (yi.j(grVar.a) / 32) >= this.b) {
                                    grVar.a(graphics);
                                }
                                i5++;
                            }
                        }
                        int size2 = this.p.size();
                        while (i7 < size2) {
                            vh vhVar = (vh) this.p.elementAt(i7);
                            if (vhVar != null && vhVar.cV == 1 && a(vhVar)) {
                                vhVar.a(graphics);
                            }
                            i7++;
                        }
                        int size3 = this.o.size();
                        while (i6 < size3) {
                            vh vhVar2 = (vh) this.o.elementAt(i6);
                            if (vhVar2.cG != 2) {
                                if ((vhVar2.cM >> 4) <= i8) {
                                    if (((((vhVar2.cG == 0 && aT == 1) || vhVar2.cH == this.t.cH || vhVar2.cG != 0) && (vhVar2.cM >> 4) == i8 && vhVar2.cM <= (this.e << 4) && vhVar2.cM >= (this.c << 4)) || vhVar2.S()) && !(vhVar2 instanceof ty)) {
                                        vhVar2.a(graphics);
                                    }
                                }
                            } else if (vhVar2.cG == 2 && vhVar2.cV != 1 && a(vhVar2)) {
                                vhVar2.a(graphics);
                            }
                            i6++;
                            if (vhVar2 == this.u && this.u.cG != 10 && this.u.cG != 11 && this.u.cG != 12) {
                                boolean z = this.u.cG == 2 && this.W != null && vhVar2.cL / 16 == this.W.a / 16 && vhVar2.cM / 16 == this.W.b / 16;
                                if (!z && !this.ck) {
                                    graphics.drawImage(yi.l, vhVar2.cL, vhVar2.cM - vhVar2.cN, 33);
                                }
                            }
                        }
                    }
                    graphics3 = graphics;
                    ls.b(graphics3);
                }
            } catch (Exception e2) {
                graphics3.printStackTrace();
            }
            if (ab != null) {
                ab.a(graphics);
            }
            for (int i9 = 0; i9 < q.size(); i9++) {
                acd acdVar2 = (acd) q.elementAt(i9);
                if (acdVar2 != null) {
                    acdVar2.a(graphics);
                }
            }
            int size4 = this.o.size();
            for (int i10 = 0; i10 < size4; i10++) {
                vh vhVar3 = (vh) this.o.elementAt(i10);
                if (vhVar3 != null) {
                    vhVar3.a_(graphics);
                }
            }
            abm.b.a(graphics);
            for (int i11 = 0; i11 < this.cR.size(); i11++) {
                gw gwVar2 = (gw) this.cR.elementAt(i11);
                if (gwVar2 != null) {
                    gwVar2.a(graphics);
                }
            }
            for (int i12 = 0; i12 < 15; i12++) {
                try {
                    if (this.bz[i12] != -1) {
                        if (this.bA[i12] != 0) {
                            d.i[this.bA[i12]].a(graphics, this.bu[i12], this.bv[i12], this.bw[i12], 0);
                        } else {
                            d.f.a(graphics, this.bu[i12], this.bv[i12], this.bw[i12], 0);
                        }
                    }
                } catch (Exception e3) {
                }
            }
            int size5 = ls.f.size();
            for (int i13 = 0; i13 < size5; i13++) {
                pw pwVar = (pw) ls.f.elementAt(i13);
                if (pwVar != null) {
                    if (ls.m) {
                        pwVar.b = "thoát";
                    } else {
                        pwVar.b = "vào";
                    }
                    pwVar.a(graphics);
                }
            }
            if (am.size() > 0 && !ls.m && am.size() > 0) {
                for (int i14 = 0; i14 < am.size(); i14++) {
                    kl klVar = (kl) am.elementAt(i14);
                    if (klVar != null) {
                        klVar.a(graphics);
                    }
                }
            }
            Graphics graphics4 = cP;
            Graphics graphics5 = graphics4;
            if (graphics4 != null) {
                Graphics graphics6 = cP;
                graphics6.a(graphics, bK.cL - 30, (bK.cM - 40) - bK.P());
                graphics5 = graphics6;
            }
            try {
                if (this.s != 2) {
                    acv.a(graphics);
                    if (!this.ck && this.u != null) {
                        if (this.u.cG != 10 && this.u.cG != 11 && this.u.cG != 12) {
                            d.a.a(graphics, this.u.a(), acv.m - 30, 0, 1);
                            this.u.a(graphics, acv.m - 15, 20);
                        }
                        if (this.u.cG == 0 || this.u.cG == 1) {
                            ap apVar = (ap) this.u;
                            if (apVar.w != 0 && apVar.Q == -1) {
                                acv.a(graphics);
                                graphics.drawImage(S, acv.m - 80, 14, 20);
                                int i15 = (int) ((apVar.v * this.bQ) / apVar.w);
                                if (apVar.v <= 0) {
                                    i15 = 0;
                                }
                                graphics.setColor(2368805);
                                graphics.fillRect(acv.m - 79, 15, this.bQ - i15, 3);
                                d.g.a(graphics, new StringBuffer(String.valueOf(apVar.v > 0 ? apVar.v : 1)).append("/").append(apVar.w).toString(), (acv.m - 10) - (this.bQ >> 1), 22, 1);
                                d.i[0].a(graphics, new StringBuffer("lv").append((int) apVar.N).toString(), acv.m - 2, 22, 1);
                            }
                        }
                    }
                }
                Object r02 = this.s;
                Graphics graphics7 = r02;
                if (r02 != 2) {
                    acv.a(graphics);
                    graphics.drawImage(R, 0, 0, 20);
                    yi.c(2, this.t.aK).a(graphics, (short) 20, (short) 18, 0, (int) this.t.O);
                    d.b.a(graphics, new StringBuffer("Lv ").append((int) this.t.N).append("+").append(this.t.R()).toString(), 37, R.getHeight() - 9, 0);
                    if (this.t.cR > 0) {
                        d.g.a(graphics, new StringBuffer(String.valueOf((int) this.t.cR)).toString(), 5, R.getHeight() + 2, 0);
                    }
                    if (this.t.bQ >= 0) {
                        int[] iArrD = this.t.D();
                        d.j[0].a(graphics, new StringBuffer(String.valueOf(iArrD[0])).append(" : ").append(iArrD[1]).toString(), 5, R.getHeight() + 10, 0);
                    }
                    String strW = this.t.w();
                    if (!strW.equals("")) {
                        d.j[0].a(graphics, strW, 5, R.getHeight() + 20, 0);
                        d.i[0].a(graphics, hw.bR, 5, R.getHeight() + 34, 0);
                    }
                    int i16 = (this.t.v * this.bP) / this.t.w;
                    int i17 = (this.t.bA * this.bP) / this.t.bz;
                    graphics.setColor(0);
                    graphics.fillRect(i16 + 46, 8, (this.bP - i16) - 1, 3);
                    graphics.setColor(0);
                    graphics.fillRect(i17 + 46, 18, (this.bP - i17) - 1, 3);
                    Object r03 = acv.l % 10;
                    graphics7 = r03;
                    if (r03 > 3) {
                        if (this.t.aA > 0) {
                            graphics.drawImage(T[0], acv.m - 2, R.getHeight() + 5, 24);
                        }
                        Object r04 = this.t.aB;
                        graphics7 = r04;
                        if (r04 > 0) {
                            graphics5 = graphics;
                            graphics5.drawImage(T[1], acv.m - 2, R.getHeight() + 16, 24);
                            graphics7 = graphics5;
                        }
                    }
                }
                r0 = graphics7;
            } catch (Exception e4) {
                graphics5.printStackTrace();
                r0 = graphics5;
            }
            try {
                if (this == acv.q) {
                    e(graphics);
                    i(graphics);
                    r0 = this;
                    r0.b(graphics);
                }
            } catch (Exception e5) {
                r0.printStackTrace();
            }
            Object r05 = this;
            super.a(graphics);
            try {
                Object r06 = ls.j;
                graphics2 = r06;
                if (r06 == 201) {
                    Object r07 = ag;
                    graphics2 = r07;
                    if (r07 != 0) {
                        r05 = graphics;
                        g((Graphics) r05);
                        graphics2 = r05;
                    }
                }
            } catch (Exception e6) {
                r05.printStackTrace();
                graphics2 = r05;
            }
            try {
                if (this == acv.q) {
                    h(graphics);
                    if (acv.w == null && !acv.u.a && !this.I) {
                        graphics.drawImage(yi.i[0], 2, acv.n - 13, 0);
                        graphics2 = graphics;
                        graphics2.drawImage(yi.i[1], acv.m - 15, acv.n - 13, 0);
                    }
                }
            } catch (Exception e7) {
                graphics2.printStackTrace();
            }
            if (this.cO != null && this.cO.size() > 0) {
                acv.a(graphics);
                graphics.drawImage(yi.E, 0, acv.n + 3, 36);
                graphics.setClip(15, acv.n - 20, acv.m - 30, 20);
                d.h.a(graphics, (String) this.cO.elementAt(0), this.ca, (acv.n - 10) - (d.h.b() / 2), 0);
                graphics.setClip(0, 0, acv.n, acv.m);
            }
            f(graphics);
            if (aq.size() > 0) {
                ck ckVar = (ck) aq.elementAt(0);
                int width = 0;
                while (true) {
                    int i18 = width;
                    if (i18 >= acv.m) {
                        break;
                    }
                    if (ckVar.b.length == 1) {
                        graphics.drawImage(yi.q, i18, (-1) + (this.aH == null ? 0 : 17), 0);
                    } else if (ckVar.b.length == 2) {
                        graphics.drawImage(yi.q, i18, (-1) + (this.aH == null ? 0 : 17), 0);
                        graphics.drawImage(yi.q, i18, (-1) + (this.aH == null ? 17 : 34), 0);
                    }
                    width = i18 + yi.q.getWidth();
                }
                if (this.aH != null) {
                    graphics.setColor(16777215);
                    graphics.fillRect(0, 18, acv.m, 1);
                }
                ckVar.a(graphics);
            }
        }
    }

    private static boolean a(vh vhVar) {
        return vhVar.cL + (vhVar.cO / 2) >= h && vhVar.cL - (vhVar.cO / 2) <= h + acv.m && vhVar.cM - vhVar.cN <= i + acv.n && vhVar.cM >= i;
    }

    private static void g(Graphics graphics) {
        int i2 = 38;
        for (int i3 = 0; i3 < ag.length; i3++) {
            if (ag[i3] - ((System.currentTimeMillis() / 1000) - ah[i3]) > 0) {
                d.h.a(graphics, new StringBuffer(String.valueOf(i3 + 1)).append(": ").append(ak[i3]).append(" (").append(ag[i3] - ((System.currentTimeMillis() / 1000) - ah[i3])).append(")").toString(), acv.o + 2, i2 + 1, 3);
                d.e.a(graphics, new StringBuffer(String.valueOf(i3 + 1)).append(": ").append(ak[i3]).append(" (").append(ag[i3] - ((System.currentTimeMillis() / 1000) - ah[i3])).append(")").toString(), acv.o, i2, 3);
                i2 += 10;
            } else if (!al[i3].equals("")) {
                d.h.a(graphics, new StringBuffer(String.valueOf(i3 + 1)).append(": ").append(al[i3]).toString(), acv.o + 2, i2 + 1, 3);
                d.e.a(graphics, new StringBuffer(String.valueOf(i3 + 1)).append(": ").append(al[i3]).toString(), acv.o, i2, 3);
                i2 += 10;
            }
        }
    }

    public final void b(Graphics graphics) {
        if (F.size() > 0 && this.aH == null) {
            this.aH = new oc(this, (String) F.elementAt(0), acv.m + 10, 2);
            F.removeElementAt(0);
        }
        if (this.aH == null) {
            return;
        }
        oc ocVar = this.aH;
        int width = 0;
        while (true) {
            int i2 = width;
            if (i2 >= acv.m) {
                d.j[0].a(graphics, ocVar.e, ocVar.a, ocVar.b, 0);
                return;
            } else {
                graphics.drawImage(yi.q, i2, ocVar.c, 0);
                width = i2 + yi.q.getWidth();
            }
        }
    }

    @Override // defpackage.aae
    public final boolean a(int i2) throws IOException {
        if (this.I) {
            this.J.a(i2);
            if (i2 == -7) {
                this.J.a();
            }
            if (i2 == -6) {
                acv.e();
                acv.f();
                this.I = false;
            }
            if (i2 != -5) {
                return true;
            }
            String strE = this.J.e();
            this.J.a("");
            h(strE);
            return true;
        }
        if (px.a == acv.q) {
            return false;
        }
        switch (i2) {
            case 48:
                if (Y == 0) {
                    Y = 1;
                } else {
                    Y = 0;
                }
                bJ = yi.P;
                return false;
            case 98:
                acv.c[8] = true;
                return false;
            case 102:
                acv.c[4] = true;
                return false;
            case 103:
                acv.c[5] = true;
                return false;
            case 104:
                acv.c[6] = true;
                return false;
            case 106:
                acv.c[11] = true;
                return false;
            case 109:
                acv.c[0] = true;
                return false;
            case 110:
                acv.c[9] = true;
                return false;
            case 114:
                acv.c[1] = true;
                return false;
            case 116:
                acv.c[2] = true;
                return false;
            case 117:
                acv.c[10] = true;
                return false;
            case 118:
                acv.c[7] = true;
                return false;
            case 121:
                acv.c[3] = true;
                return false;
            default:
                return false;
        }
    }

    private void h(String str) throws IOException {
        if (aI == 0) {
            this.t.db = null;
            a(this.t, str, 200);
            act.e().a(new StringBuffer(String.valueOf(this.t.an)).append(": ").append(str).toString(), (String) null);
            go.a().a(str);
        }
    }

    private void h(Graphics graphics) {
        String str;
        if ((this.s != 2 || this.I) && !acv.u.a) {
            if (this.s == 0) {
                graphics.translate(-graphics.getTranslateX(), -graphics.getTranslateY());
                if (acv.w != null || this != acv.q) {
                    return;
                }
                if ((this.u != null && this.u.cG != 2) || this.u == null) {
                    int iA = d.b.a("Đóng") + 10;
                    graphics.setClip(iA, acv.n - 16, (acv.m - iA) - 13, 20);
                    if (this.bF < this.bG) {
                        this.bF++;
                    }
                    if (this.cO != null && this.cO.size() > 0) {
                        int size = this.bC.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            kk kkVar = (kk) this.bC.elementAt(i2);
                            str = "";
                            String string = new StringBuffer(String.valueOf(kkVar.a.equals("") ? "" : new StringBuffer(String.valueOf(str)).append(kkVar.a).append(": ").toString())).append(kkVar.c).toString();
                            int i3 = ((acv.n - 16) - this.bF) + (i2 * 18);
                            if (i3 + 13 >= acv.n - 20 && i3 <= acv.n) {
                                d.h.a(graphics, string, iA, i3, 0);
                            }
                        }
                    }
                    graphics.setClip(0, 0, acv.m, acv.n);
                }
            }
            if (this.I) {
                graphics.setClip(0, 0, acv.m, acv.n);
                this.J.a(graphics);
                graphics.setClip(0, 0, acv.m, acv.n);
                d.b.a(graphics, "Đóng", 5, acv.n - aae.an, 0);
                d.b.a(graphics, "Xóa", acv.m - 5, acv.n - aae.an, 1);
            }
        }
    }

    private void i(Graphics graphics) {
        if (this.s == 2 || acv.w != null || this.I) {
            return;
        }
        if (this.u != null && this.u.cG == 2) {
            d.b.a(graphics, "Giao tiếp", acv.o, acv.n - aae.an, 2);
            return;
        }
        acv.a(graphics);
        int width = yi.o.getWidth();
        int height = yi.o.getHeight();
        graphics.setColor(cu[this.t.aP]);
        graphics.fillRect((acv.o - (width / 2)) + 3, ((acv.n - 12) - height) + bJ, width - 3, height - 5);
        int i2 = 0;
        while (i2 < 5) {
            if (sc.a[Y][i2] != null) {
                sc.a[Y][i2].a(graphics, (((acv.o - (width / 2)) + (i2 * yi.P)) + (yi.P / 2)) - 8, (((((acv.n - 16) - 6) + (yi.P / 2)) - height) + bJ) - (i2 == 2 ? 1 : 0));
            }
            d.b.a(graphics, new StringBuffer(String.valueOf(1 + (i2 << 1))).toString(), ((((acv.o - (width / 2)) + (i2 * yi.P)) + (yi.P / 2)) + (yi.P / 2)) - 14, ((((acv.n - 16) - 10) - height) + bJ) - (i2 == 2 ? 2 : 0), 2);
            i2++;
        }
        graphics.drawImage(yi.o, acv.o - (width / 2), ((acv.n - 16) - height) + bJ, 0);
        if (acv.q == this && !this.I) {
            graphics.drawImage(yi.i[0], 2, acv.n - 13, 0);
            graphics.drawImage(yi.i[1], acv.m - 15, acv.n - 13, 0);
        }
        graphics.setColor(9043835);
        graphics.fillRect(acv.o - 50, acv.n - aae.an, this.t.aS / 10, 1);
        graphics.setColor(1422592);
        graphics.fillRect(acv.o - 50, acv.n - aae.an, this.t.aS / 10, 1);
    }

    public static void a(int i2, int i3, Vector vector) {
        for (int i4 = 0; i4 < vector.size(); i4++) {
            ap apVar = (ap) vector.elementAt(i4);
            abm.b(new nx(i2, i3, apVar.cL, apVar.cM, apVar));
        }
    }

    public static void b(int i2, int i3, Vector vector) {
        for (int i4 = 0; i4 < vector.size(); i4++) {
            abm.b(new ca(i2, i3, (ap) vector.elementAt(i4)));
        }
    }

    public static void a(ap apVar, ap apVar2, int i2) {
        if (apVar == null || apVar2 == null) {
            return;
        }
        q.addElement(new mu(apVar, apVar2, 30));
    }

    public final void a(int i2, int i3, ap apVar, ap apVar2, int i4, boolean z, int i5, int i6, int i7, int i8, boolean z2) {
        if (!z) {
            this.r.addElement(new acb(i2, 10, apVar, apVar2, i4, i5, i6, i7, i8, z2));
        } else {
            if (apVar == null || apVar2 == null) {
                return;
            }
            q.addElement(new acb(i2, 10, apVar, apVar2, i4, i5, i6, i7, i8, z2));
        }
    }

    public final void a(ap apVar, ap apVar2, int i2, int i3) {
        int i4 = 0;
        while (i4 < 12) {
            a(i4 * 30, 10, apVar, apVar2, 0, true, 4, 52, 0, 0, i4 == 11);
            i4++;
        }
        this.C = 20;
    }

    public final void a(ap apVar, ap apVar2, int i2, int i3, int i4, int i5, int i6) {
        if (apVar == null || apVar2 == null) {
            return;
        }
        gc gcVar = new gc(apVar, apVar2, i2, i3, i5, i6);
        if (i4 == 1) {
            this.r.addElement(gcVar);
        } else {
            q.addElement(gcVar);
        }
    }

    public static void a(int i2, ap apVar, ap apVar2, int i3, int i4, int i5, byte b) {
        de deVar = new de();
        deVar.a(i2, i3, i4, i5, b, apVar, apVar2);
        q.addElement(deVar);
    }

    public static void a(int i2, ap apVar, ap apVar2, int i3, int i4, int i5, byte b, int i6) {
        de deVar = new de();
        deVar.a(i2, i3, i4, i5, b, apVar, apVar2);
        deVar.a(i6);
        q.addElement(deVar);
    }

    public static void b(int i2, ap apVar, ap apVar2, int i3, int i4, int i5, byte b, int i6) {
        vipp vippVar = new vipp(i6);
        vippVar.a(i2, i3, i4, i5, b, apVar, apVar2);
        q.addElement(vippVar);
    }

    public final void a(byte b, short s, short s2, short s3, short s4, byte b2, int i2, byte b3, byte b4, boolean z) throws IOException {
        if (this.v) {
            bM = true;
            for (int size = this.o.size() - 1; size >= 0; size--) {
                vh vhVar = (vh) this.o.elementAt(size);
                if (b == vhVar.cG && vhVar.cH == s2) {
                    vhVar.dk = z;
                    vhVar.a(s3, s4);
                    if (vhVar.cG == 0) {
                        vhVar.cS = b2;
                        if (vhVar.L() <= 0 || vhVar.M() <= 0) {
                            vhVar.h(3);
                        }
                    }
                    bM = false;
                    return;
                }
            }
            bM = false;
            vh vhVarA = a(b, s, s2, s3, s4, b3, b4);
            if (yg.a(this.t, vhVarA)) {
                this.o.addElement(vhVarA);
                vhVarA.dk = z;
                if (this.o.size() < 200) {
                    switch (b) {
                        case 0:
                            if (b4 == -1) {
                                ((hw) vhVarA).cd = System.currentTimeMillis();
                                ((hw) vhVarA).cS = b2;
                            }
                            this.G.b(s2);
                            break;
                        case 1:
                            ((bb) vhVarA).f = i2;
                            this.G.c(s2);
                            break;
                    }
                }
            }
        }
    }

    public static void a(hw hwVar) {
        if (hwVar.Q != -1) {
            hwVar.D = (short) 0;
        }
        if (ai != null) {
            int length = ai.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (ai[i2] == hwVar.cH) {
                    if (hwVar != null) {
                        hwVar.cn = null;
                    }
                    if (hwVar != null && ag[i2] > 0) {
                        hwVar.cn = new dm(hwVar.cL, hwVar.cM - 5, (short) 1, (byte) 1, false);
                    }
                }
            }
        }
        if (hwVar.L > 0 || hwVar.M > 0) {
            hwVar.bS = new di(hwVar.cL, hwVar.cM, hwVar.L > hwVar.M ? 21 : 36);
        }
    }

    public final void a(short s, short s2, byte b, int i2, int i3, byte b2, byte b3, byte b4, byte b5) {
        if (this.v) {
            if (s == this.t.cH) {
                hw hwVar = (hw) b(s2);
                if (hwVar != null) {
                    if (this.t.aM == 0) {
                        this.t.aM = i2;
                    }
                    if (hwVar != null) {
                        hwVar.a(i3);
                        if (hwVar.v <= 0 || hwVar.t <= 0) {
                            hwVar.cW = (byte) 3;
                        }
                        zp.a(b2, hwVar.cL, hwVar.cM - 25);
                        if (b4 == 0) {
                            zp.a(b2, hwVar.cL, hwVar.cM + 35);
                        }
                    }
                    if (i2 > 0) {
                        for (int i4 = 0; i4 < b3; i4++) {
                            acv.s.a(new StringBuffer("-").append(i2 / b3).toString(), 0, hwVar.cL + (i4 % 2 == 0 ? (short) 0 : (short) -20), hwVar.cM - (i4 % 2 == 0 ? (short) 20 : (short) 30), 1, -2);
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (s2 != this.t.cH) {
                hw hwVar2 = (hw) b(s2);
                if (hwVar2 != null) {
                    hwVar2.a(i3);
                    if (i3 == 0) {
                        hwVar2.cW = (byte) 3;
                    }
                    if (b4 == 0) {
                        acv.s.a(zp.d[3], 0, hwVar2.cL, hwVar2.cM - 35, 1, -2);
                    }
                }
                hw hwVar3 = (hw) b(s);
                if (hwVar3 != null) {
                    hwVar3.D = yg.b(hwVar3, hwVar2);
                    hwVar3.a(hwVar2, new zp(i2, b2), b, b5);
                    return;
                }
                return;
            }
            hw hwVar4 = (hw) b(s);
            if (hwVar4 != null) {
                hwVar4.D = yg.b(hwVar4, this.t);
                hwVar4.a(this.t, new zp(i2, b2), b, hw.aT[b]);
                if (qz.d(this.t.aP, b / 10)) {
                    Vector vector = new Vector();
                    vector.addElement(this.t);
                    hwVar4.ag.b(vector);
                }
                if (b4 == 0) {
                    acv.s.a(zp.d[3], 0, hwVar4.cL, hwVar4.cM - 35, 1, -2);
                }
            }
            this.t.K();
            this.t.a(i3);
            for (int size = this.o.size() - 1; size >= 0 && ((vh) this.o.elementAt(size)).cH != s; size--) {
            }
        }
    }

    public final void a(abs absVar) throws IOException {
        try {
            short s = absVar.b().readShort();
            byte b = absVar.b().readByte();
            int i2 = absVar.b().readInt();
            byte b2 = absVar.b().readByte();
            byte b3 = absVar.b().readByte();
            byte b4 = absVar.b().readByte();
            hw hwVar = (hw) b(s);
            int i3 = absVar.b().readByte();
            Vector vector = new Vector();
            for (int i4 = 0; i4 < i3; i4++) {
                try {
                    bb bbVarN = n(absVar.b().readShort());
                    int i5 = absVar.b().readInt();
                    if (bbVarN != null) {
                        vector.addElement(bbVarN);
                        bbVarN.a(i5);
                        if (i5 <= 0) {
                            int i6 = 0;
                            int i7 = 0;
                            if (hwVar != null) {
                                i6 = (bbVarN.cL - hwVar.cL) << 1;
                                i7 = (bbVarN.cM - hwVar.cM) << 1;
                                while (true) {
                                    if (i6 <= 10 && i7 <= 10 && i6 >= -10 && i7 >= -10) {
                                        break;
                                    }
                                    i6 >>= 1;
                                    i7 >>= 1;
                                }
                            }
                            bbVarN.a(i6, i7);
                        }
                        zp.a(b2, bbVarN.cL, bbVarN.cM - 25);
                        if (i2 > 0) {
                            acv.s.a(new StringBuffer("-").append(i2).toString(), 0, bbVarN.cL, bbVarN.cM - 15, 1, -2);
                        }
                        if (b4 == 0) {
                            acv.s.a(zp.d[3], 0, bbVarN.cL, bbVarN.cM - 35, 1, -2);
                        }
                    }
                } catch (Exception e) {
                    new StringBuffer("LOI TRONG HAM onAttackMultiTarget()").append(e.toString()).toString();
                }
            }
            if (this.t.cH == s) {
                if (this.t.aM == 0) {
                    this.t.aM = i2;
                }
                if (i2 > 0) {
                    acv.s.a(new StringBuffer("-").append(i2).toString(), 0, ((bb) vector.elementAt(0)).cL, ((bb) vector.elementAt(0)).cM - 15, 1, -2);
                    return;
                }
                return;
            }
            if (hwVar == null || hwVar.ag == null) {
                return;
            }
            hwVar.a((bb) vector.elementAt(0), new zp(i2, b2), b, b3);
            hwVar.ag.a(vector);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v6, types: [short] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v5, types: [int] */
    public final void b(short s, short s2, byte b, int i2, int i3, byte b2, byte b3, byte b4, byte b5) {
        if (this.v) {
            bb bbVarN = n(s2);
            if (bbVarN != null) {
                bbVarN.a(i3);
            }
            Object r0 = this.t.cH;
            if (r0 == s) {
                if (this.t.aM == 0) {
                    this.t.aM = i2;
                }
                zp.a(b2, bbVarN.cL, bbVarN.cM - 25);
                if (b4 == 0) {
                    zp.a((byte) 3, bbVarN.cL, bbVarN.cM + 35);
                }
                if (i2 > 0) {
                    for (byte b6 = 0; b6 < b3; b6++) {
                        acv.s.a(new StringBuffer("-").append(i2).toString(), 0, bbVarN.cL + (b6 % 2 == 0 ? (short) 0 : (short) -20), bbVarN.cM - (b6 % 2 == 0 ? (short) 20 : (short) 30), 1, -2);
                    }
                    return;
                }
                return;
            }
            try {
                hw hwVar = (hw) b(s);
                if (hwVar == null || bbVarN == null) {
                    return;
                }
                hwVar.D = yg.b(hwVar, bbVarN);
                hwVar.a(bbVarN, new zp(i2, b2), b, b5);
                if (b4 == 0) {
                    r0 = 3;
                    zp.a((byte) 3, bbVarN.cL, bbVarN.cM + 35);
                }
            } catch (Exception e) {
                r0.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v42 */
    public final void a(a aVar) {
        bb bbVarN;
        if (!this.v || (bbVarN = n(aVar.b)) == null) {
            return;
        }
        hw hwVar = (hw) b(aVar.a);
        if (bbVarN != null) {
            int i2 = 0;
            int i3 = 0;
            if (hwVar != null) {
                i2 = (bbVarN.cL - hwVar.cL) << 1;
                int i4 = (bbVarN.cM - hwVar.cM) << 1;
                while (true) {
                    i3 = i4;
                    if (i2 <= 10 && i3 <= 10 && i2 >= -10 && i3 >= -10) {
                        break;
                    }
                    i2 >>= 1;
                    i4 = i3 >> 1;
                }
            }
            bbVarN.a(i2, i3);
        }
        if (this.u == bbVarN) {
            this.u = null;
        }
        if (aVar.d != null) {
            for (int i5 = 0; i5 < aVar.d.length; i5++) {
                ba baVar = (ba) a(aVar.d[i5].a, aVar.d[i5].b, aVar.d[i5].c, aVar.d[i5].d, aVar.d[i5].e, (byte) 0, (byte) -1);
                baVar.a(bbVarN.cL, bbVarN.cM, baVar.cL, baVar.cM);
                this.o.addElement(baVar);
            }
        }
        if (this.t.cH != aVar.a) {
            aVar.e = (short) (aVar.e / aVar.g);
            hw hwVar2 = (hw) b(aVar.a);
            if (hwVar2 == null || bbVarN == null) {
                return;
            }
            hwVar2.D = yg.b(hwVar2, bbVarN);
            if (qz.d(hwVar2.aP, aVar.c / 10)) {
                return;
            }
            hwVar2.a(bbVarN, new zp(aVar.e, aVar.f), aVar.c, aVar.h);
            return;
        }
        Object r0 = aVar.f;
        zp.a(r0, bbVarN.cL, bbVarN.cM - 25);
        try {
            if (aVar.e <= 0) {
                return;
            }
            if (ba != null && ba.d()) {
                if (ba.b()) {
                    ba.a(bbVarN.l, bbVarN.a());
                } else if (ba.c()) {
                    ba.b(c(this.t.N - bbVarN.N));
                }
            }
            if (bb != null && bb.d()) {
                if (bb.b()) {
                    bb.a(bbVarN.l, bbVarN.a());
                } else if (bb.c()) {
                    bb.b(c(this.t.N - bbVarN.N));
                }
            }
            if (bc != null && bc.d()) {
                if (bc.b()) {
                    bc.a(bbVarN.l, bbVarN.a());
                } else if (bc.c()) {
                    bc.b(c(this.t.N - bbVarN.N));
                }
            }
            if (this.t.aM == 0) {
                this.t.aM = aVar.e;
            }
            if (this.t.e(bbVarN.l)) {
                a(new kk("", new StringBuffer("Giết ").append(this.t.cz).append(" ").append(bbVarN.a()).toString()));
                if (nu.J != -1) {
                    if (nu.O + 1 >= nu.P) {
                        nu.J = (byte) -1;
                        a(new kk("", "Hoàn thành nhiệm vụ."));
                    } else {
                        StringBuffer stringBuffer = new StringBuffer("Giết được ");
                        short s = (short) (nu.O + 1);
                        nu.O = s;
                        a(new kk("", stringBuffer.append((int) s).append("/").append((int) nu.P).toString()));
                    }
                }
            }
            if (aVar.e <= 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                r0 = i6;
                if (r0 >= aVar.g) {
                    return;
                }
                acv.s.a(new StringBuffer("-").append(aVar.e).toString(), 0, bbVarN.cL + (i6 % 2 == 0 ? (short) 0 : (short) -20), bbVarN.cM - (i6 % 2 == 0 ? (short) 20 : (short) 30), 1, -2);
                i6++;
            }
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }

    public final void a(short s, short s2) {
        this.o.addElement(new zq(s, s2));
    }

    public final vh b(short s) {
        bL = true;
        for (int size = this.o.size() - 1; size >= 0; size--) {
            vh vhVar = (vh) this.o.elementAt(size);
            if (vhVar.cG == 0 && vhVar.cH == s) {
                bL = false;
                return vhVar;
            }
        }
        bL = false;
        return null;
    }

    private bb n(short s) {
        bN = true;
        for (int size = this.o.size() - 1; size >= 0; size--) {
            vh vhVar = (vh) this.o.elementAt(size);
            if (vhVar.cG == 1 && vhVar.cH == s) {
                bN = false;
                return (bb) vhVar;
            }
        }
        bN = false;
        return null;
    }

    public final vh c(short s) {
        for (int size = this.o.size() - 1; size >= 0; size--) {
            vh vhVar = (vh) this.o.elementAt(size);
            if (vhVar.cH == s) {
                return vhVar;
            }
        }
        return null;
    }

    private vh d(short s, byte b) {
        for (int size = this.o.size() - 1; size >= 0; size--) {
            vh vhVar = (vh) this.o.elementAt(size);
            if (vhVar.cH == s && vhVar.cG == b) {
                return vhVar;
            }
        }
        return null;
    }

    private ba a(short s, int i2) {
        for (int size = this.o.size() - 1; size >= 0; size--) {
            vh vhVar = (vh) this.o.elementAt(size);
            if (vhVar.cG == i2 && vhVar.cH == s) {
                return (ba) vhVar;
            }
        }
        return null;
    }

    public final void j() throws IOException {
        ko.a().b();
        this.t.ch = System.currentTimeMillis();
        if (this.t.aq <= 0) {
            this.t.aq = hw.ce[this.t.aP];
        }
        if (this.t.N == 1 && this.t.aS == 0) {
            this.cq = true;
            sc scVar = this.t;
            sc scVar2 = this.t;
            this.t.d = true;
            scVar2.c = true;
            scVar.b = true;
        }
        if (this.t.L > 0 || this.t.M > 0) {
            this.t.bS = new di(this.t.cL, this.t.cM, this.t.L > this.t.M ? 21 : 36);
        }
        this.t.Q();
        wc.e().f();
    }

    public final void a(by byVar) {
        bb bbVarN;
        if (this.v && (bbVarN = n(byVar.a)) != null) {
            bbVarN.a(byVar);
        }
    }

    public final void d(short s) {
        if (this.v) {
            for (int i2 = 0; i2 < this.o.size(); i2++) {
                vh vhVar = (vh) this.o.elementAt(i2);
                if (vhVar.cG == 0 && vhVar.cH == s) {
                    vhVar.cF = true;
                    return;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [ap, bb, java.lang.Object, java.lang.Throwable, vh] */
    public final void b(abs absVar) throws IOException {
        Object N;
        try {
            short s = absVar.b().readShort();
            byte b = absVar.b().readByte();
            N = n(s);
            if (N != 0) {
                int i2 = absVar.b().readByte();
                Vector vector = new Vector();
                for (int i3 = 0; i3 < i2; i3++) {
                    short s2 = absVar.b().readShort();
                    ap apVar = (ap) c(s2);
                    if (apVar != null) {
                        apVar.J = absVar.b().readInt();
                        int i4 = absVar.b().readInt();
                        if (this.t.cH == s2) {
                            if (this.t.cf) {
                                this.t.cW = (byte) 0;
                                this.t.cf = false;
                            }
                            sc scVar = this.t;
                            this.t.v = i4;
                            scVar.t = i4;
                            N.D = yg.b(N, this.t);
                            if (this.u == null) {
                                this.u = N;
                            }
                            vector.addElement(this.t);
                        } else {
                            if (N.l != 90) {
                                N.getClass();
                            }
                            if (apVar != null) {
                                apVar.v = i4;
                                apVar.t = i4;
                                if (apVar.v <= 0) {
                                    ((hw) apVar).cW = (byte) 3;
                                }
                                N.D = yg.b(N, apVar);
                            }
                            vector.addElement(apVar);
                        }
                    } else {
                        absVar.b().readInt();
                        absVar.b().readInt();
                    }
                }
                N.a(vector, b);
                try {
                    N.j(absVar.b().readUnsignedByte());
                    N.k(absVar.b().readUnsignedByte());
                } catch (Exception unused) {
                }
            }
        } catch (Exception e) {
            N.printStackTrace();
        }
    }

    public final void a(short s, short s2, int i2, int i3) {
        bb bbVarN;
        if (this.v && (bbVarN = n(s)) != null) {
            if (s2 == 32001) {
                bbVarN.s();
                return;
            }
            if (bbVarN.l != 84) {
                bbVarN.w();
            }
            if (this.t.cH != s2) {
                hw hwVar = (hw) b(s2);
                if (hwVar != null) {
                    bbVarN.a((ap) hwVar);
                    hwVar.v = i3;
                    hwVar.t = i3;
                    if (hwVar.v <= 0) {
                        hwVar.cW = (byte) 3;
                    }
                    bbVarN.D = yg.b(bbVarN, hwVar);
                    hwVar.m();
                    a(i2 != 0 ? new StringBuffer("-").append(i2).toString() : "MISS", i2 == 0 ? 0 : 4, hwVar.cL, hwVar.cM - 40, 0, -1);
                    if (bbVarN.l == 90) {
                        bbVarN.a(hwVar, i2, (byte) 8, (byte) 4);
                        return;
                    }
                    abm.b.addElement(new di(hwVar.cL, hwVar.cM - 10, 9));
                    if (bbVarN.l == 84) {
                        Vector vector = new Vector();
                        vector.addElement(hwVar);
                        bbVarN.a(vector, (byte) 0);
                        return;
                    }
                    return;
                }
                return;
            }
            bbVarN.a((ap) this.t);
            if (this.t.cf) {
                this.t.cW = (byte) 0;
                this.t.cf = false;
            }
            sc scVar = this.t;
            this.t.v = i3;
            scVar.t = i3;
            if (bbVarN.l == 90) {
                a(i2 != 0 ? new StringBuffer("-").append(i2).toString() : "MISS", i2 == 0 ? 0 : 4, this.t.cL, this.t.cM - 40, 0, -1);
                bbVarN.a(this.t, i2, (byte) 8, (byte) 4);
                if (this.t.v <= 0) {
                    this.t.cW = (byte) 3;
                    return;
                }
                return;
            }
            bbVarN.D = yg.b(bbVarN, this.t);
            if (this.u == null) {
                this.u = bbVarN;
            }
            if (yg.d(this.t.cL - bbVarN.cL) + yg.d(this.t.cM - bbVarN.cM) < 48) {
                this.t.m();
                a(i2 != 0 ? new StringBuffer("-").append(i2).toString() : "MISS", i2 == 0 ? 0 : 4, this.t.cL, this.t.cM - 40, 0, -1);
                if (bbVarN.l != 90) {
                    abm.a(this.t.cL, this.t.cM - 10, 9);
                }
                if (this.t.v <= 0) {
                    this.t.cW = (byte) 3;
                }
            } else if (bbVarN.l != 90) {
                a(20, bbVarN, this.t, bbVarN.cL, bbVarN.cM, i2, (byte) 0);
            }
            this.t.K();
            if (bbVarN.l == 84) {
                Vector vector2 = new Vector();
                vector2.addElement(this.t);
                bbVarN.a(vector2, (byte) 0);
            }
        }
    }

    public final void k() {
        System.currentTimeMillis();
        this.bU = 30;
    }

    public static void l() {
        acv.b("Xin chờ..", true);
    }

    public final void m() {
        acv.a("Không thể kết nối. Vui lòng chọn server khác", new aav(this));
    }

    public final void n() {
        if (acv.q != acv.v) {
            if (az) {
                az = false;
                acv.L.b.a();
            } else {
                az = false;
                acv.x.a("Bị ngắt kết nối.", (s) null, new s("OK", new aaw(this)), (s) null);
                acv.w = acv.x;
            }
        }
    }

    public final void a(short s, short s2, short s3, short s4, String str, byte[] bArr) {
        new StringBuffer("onMap: ").append((int) s).toString();
        acv.g();
        this.t.s = null;
        this.t.cn = null;
        this.u = null;
        this.cQ.removeAllElements();
        cP = null;
        bK = null;
        this.cc.removeAllElements();
        if (ap != null) {
            ap.removeAllElements();
        }
        ab = null;
        short s5 = s4;
        if (s4 == -1) {
            s5 = s;
        }
        if (s2 != -1 && s3 != -1) {
            sc scVar = this.t;
            short s6 = (short) ((s2 << 4) + 8);
            this.t.aw = s6;
            scVar.cL = s6;
            sc scVar2 = this.t;
            short s7 = (short) ((s3 << 4) + 8);
            this.t.ax = s7;
            scVar2.cM = s7;
            if (this.t.cL / 16 <= 1) {
                sc scVar3 = this.t;
                scVar3.cL = (short) (scVar3.cL + 32);
            }
            if (this.t.cM / 16 <= 1) {
                sc scVar4 = this.t;
                scVar4.cM = (short) (scVar4.cM + 32);
            }
            this.t.aw = this.t.cL;
            this.t.ax = this.t.cM;
            if (this.t.bW != null) {
                b(this.t.bW, this.t);
            }
        }
        boolean z = false;
        this.o.removeAllElements();
        if (this.t != null) {
            this.o.addElement(this.t);
        }
        if (this.aL != s) {
            z = true;
            this.aL = s;
            yi.S.a(s5, new aay(this), bArr);
        }
        if (s5 == 107) {
            this.t.bQ = 1;
            this.t.cg = 1;
            this.t.bN = System.currentTimeMillis();
        } else if (s5 == 10) {
            this.t.bQ = -1;
            this.t.cg = -1;
            if (this.t.br[20] > 0) {
                int[] iArr = this.t.br;
                iArr[20] = iArr[20] - 1;
            }
        }
        if (s5 != 201) {
            ag = null;
        }
        this.t.cW = (byte) 0;
        this.t.cf = false;
        try {
            if (acv.v != null) {
                acv.v = null;
                bq.a = null;
                acv.C = null;
                yv.g();
            }
            acv.w = null;
            acv.e();
            acv.f();
            ls.a(s5);
            a = str;
            if (!z) {
                acv.s.a();
                F();
                o();
            }
        } catch (Exception unused) {
        }
        bO[0] = new uv();
    }

    public final void o() {
        int size = this.cN.size();
        for (int i2 = 0; i2 < size; i2++) {
            hn hnVar = (hn) this.cN.elementAt(i2);
            if (!this.o.contains(hnVar)) {
                this.o.addElement(hnVar);
                for (int i3 = 0; i3 < hnVar.b / 2; i3++) {
                    int i4 = ((hnVar.cM / 16) * ls.a) + ((hnVar.cL / 16) - i3);
                    if (i4 < ls.g.length) {
                        ls.g[i4] = 2;
                    }
                    int i5 = ((hnVar.cM / 16) * ls.a) + (hnVar.cL / 16) + i3;
                    if (i5 < ls.g.length) {
                        ls.g[i5] = 2;
                    }
                    for (int i6 = 0; i6 < hnVar.c / 2; i6++) {
                        int i7 = (((hnVar.cM / 16) - i6) * ls.a) + ((hnVar.cL / 16) - i3);
                        if (i7 < ls.g.length) {
                            ls.g[i7] = 2;
                        }
                        int i8 = (((hnVar.cM / 16) - i6) * ls.a) + (hnVar.cL / 16) + i3;
                        if (i8 < ls.g.length) {
                            ls.g[i8] = 2;
                        }
                    }
                }
            }
        }
        this.cN.removeAllElements();
    }

    private void F() {
        if (hw.aT[0] == 0) {
            if ((ls.j == 0 && ls.j == 101) || ls.j == 105 || aa != 0) {
                return;
            }
            aa = 1;
            acv.a("Bạn có muốn hệ thống tự động làm nhiệm vụ cho bạn hay không ?", new aba(this), new abd(this));
        }
    }

    public final void c(String str) {
        if (str.startsWith("1")) {
            acv.a(str.substring(1), new abf(this));
        } else {
            acv.a(str);
        }
    }

    public final void a(String str, String[] strArr, short[] sArr, String[] strArr2) {
        acv.g();
        acv.a(str, new abg(this, strArr, sArr, strArr2));
    }

    public final void a(short s, Vector vector, byte b, byte b2, String str, af afVar, short[] sArr, byte b3) {
        if (s == this.t.cH) {
            this.t.aQ = b;
            this.t.a(vector);
            this.t.al = b2;
            this.t.ao = str;
            this.t.bX = sArr;
            this.t.am = b3;
            if (afVar != null) {
                afVar.i = this.t.cH;
                a(afVar, this.t);
                return;
            } else {
                if (this.t.bW != null) {
                    this.t.bW.a = (short) 3;
                    this.t.bW.q = 20;
                    return;
                }
                return;
            }
        }
        hw hwVar = (hw) b(s);
        if (hwVar != null) {
            hwVar.aQ = b;
            hwVar.a(vector);
            hwVar.al = b2;
            hwVar.ao = str;
            hwVar.bX = sArr;
            hwVar.am = b3;
            if (afVar != null) {
                afVar.i = hwVar.cH;
                a(afVar, hwVar);
            } else if (hwVar.bW != null) {
                hwVar.bW.a = (short) 3;
                hwVar.bW.q = 20;
            }
        }
    }

    private void a(af afVar, hw hwVar) {
        if (afVar.l == 5) {
            o(hwVar.cH);
            az azVar = new az(hwVar, afVar.m);
            b(afVar, hwVar);
            this.o.addElement(azVar);
            return;
        }
        o(hwVar.cH);
        int size = this.o.size();
        for (int i2 = 0; i2 < size; i2++) {
            vh vhVar = (vh) this.o.elementAt(i2);
            if (vhVar != null && vhVar.cG == afVar.cG && !vhVar.r()) {
                af afVar2 = (af) vhVar;
                if (afVar2.i == afVar.i) {
                    afVar2.l = afVar.l;
                    afVar2.m = afVar.m;
                    afVar2.g = afVar.g;
                    afVar2.s = afVar.s;
                    afVar2.p = afVar.p;
                    afVar2.r = afVar.r;
                    b(afVar2, hwVar);
                    return;
                }
            }
        }
        afVar.f_();
        b(afVar, hwVar);
        this.o.addElement(afVar);
    }

    private void o(short s) {
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            vh vhVar = (vh) this.o.elementAt(i2);
            if (vhVar != null && vhVar.cG == 12 && vhVar.cH == s && vhVar.r()) {
                this.o.removeElement(vhVar);
            }
        }
    }

    private static void b(af afVar, hw hwVar) {
        afVar.f = (short) 1;
        afVar.e = (short) 1;
        afVar.j = hwVar;
        hwVar.bW = afVar;
        short s = (hwVar.D == 2 || hwVar.D == 1) ? (short) (hwVar.cL + 20) : (short) (hwVar.cL - 20);
        afVar.c = s;
        afVar.cL = s;
        short s2 = hwVar.cM;
        afVar.d = s2;
        afVar.cM = s2;
        if (afVar.l != 1) {
            afVar.h = (short) ((-hwVar.cN) + 15);
        } else {
            afVar.h = (short) 0;
        }
        afVar.k = (byte) hwVar.I;
        afVar.a = (short) 0;
        afVar.o = (short) 0;
        afVar.n = (short) 0;
        afVar.f_();
    }

    public final void a(short s, Vector vector, Image image, byte b, int i2, int i3, byte b2) {
        if (s == this.t.cH) {
            this.t.aZ = image;
            this.t.bq = b;
            this.t.aN = i2;
            this.t.aO = i3;
            this.t.aR = b2;
            this.t.b(vector);
            return;
        }
        hw hwVar = (hw) b(s);
        if (hwVar != null) {
            hwVar.aZ = image;
            hwVar.bq = b;
            hwVar.aN = i2;
            hwVar.aO = i3;
            hwVar.aR = b2;
            hwVar.b(vector);
            nu.e().a(0, false, new byte[]{31});
            nu.R = hwVar;
            nu.e().a();
            nu.e().p = "Trang bị thú";
            acv.g();
        }
    }

    public final void a(long j, int[] iArr, Vector vector, Vector vector2, int i2) {
        this.t.a(j, iArr, vector, vector2, i2);
        G();
        if (acv.q == nu.e() && nu.A[nu.z] == 0) {
            nu.e().T = true;
            wc.e();
            wc.b(0);
            nu.e().T = false;
        }
    }

    public static int c(int i2) {
        return i2 > 0 ? i2 : -i2;
    }

    public final void a(short s, ql qlVar) {
        gs gsVar;
        short s2 = qlVar.k;
        int size = this.o.size() - 1;
        while (true) {
            if (size >= 0) {
                vh vhVar = (vh) this.o.elementAt(size);
                if (vhVar.cG == 3 && vhVar.cH == s2) {
                    gsVar = (gs) vhVar;
                    break;
                }
                size--;
            } else {
                gsVar = null;
                break;
            }
        }
        gs gsVar2 = gsVar;
        if (gsVar != null) {
            hw hwVar = (hw) b(s);
            if (hwVar != null) {
                if (hwVar == this.t) {
                    a(new kk("", new StringBuffer("Nhặt được ").append(gsVar2.a()).toString()));
                }
                gsVar2.b(hwVar.cL, hwVar.cM);
            }
            gsVar2.cF = true;
        }
        if (s == this.t.cH) {
            hw.bv.addElement(qlVar);
            if (this.t.b) {
                acv.a("Bạn vừa nhặt được một món đồ.", false, 10);
                this.t.b = false;
            }
        }
    }

    public final void a(short s, short s2, short s3, short s4) {
        gb gbVar = (gb) a(s2, 4);
        if (gbVar != null) {
            hw hwVar = (hw) b(s);
            if (hwVar != null) {
                if (hwVar == this.t) {
                    a(new StringBuffer("+").append((int) s4).append(gbVar.e().toLowerCase()).toString(), 2, this.t.cL - 10, this.t.cM - 30, 1, -1);
                    if (this.t.f(gbVar.c)) {
                        a(new kk("", new StringBuffer("Nhặt ").append(this.t.cz).append(" ").append(gbVar.e()).toString()));
                    }
                }
                gbVar.b(hwVar.cL, hwVar.cM);
            } else {
                gbVar.cF = true;
            }
        }
        if (s == this.t.cH) {
            if (s3 == 0) {
                this.t.bs += s4;
            } else {
                int[] iArr = this.t.br;
                iArr[s3] = iArr[s3] + s4;
            }
            if (s3 == 0) {
                if (this.t.c) {
                    acv.a("Bạn vừa nhặt được xu Bạn có thể dùng xu để mua HP, MP và đồ dùng khác.", false, 1);
                    this.t.c = false;
                    return;
                }
                return;
            }
            if (O != -1 && O == s3) {
                short s5 = (short) (nu.O + 1);
                nu.O = s5;
                if (s5 >= nu.P) {
                    O = (byte) -1;
                    a(new kk("", "Hoàn thành nhiệm vụ."));
                } else {
                    a(new kk("", new StringBuffer("Nhặt được: ").append((int) nu.O).append("/").append((int) nu.P).toString()));
                }
            }
            if (this.t.d) {
                acv.a("Bạn vừa nhặt được một vật phẩm dùng được. Xin vào mục hành trang để xem.", false, 1);
                this.t.d = false;
            }
        }
    }

    public final void a(short s, short s2, byte b) {
        v vVar = (v) a(s2, (int) b);
        if (vVar != null) {
            hw hwVar = (hw) b(s);
            if (hwVar != null) {
                vVar.b(hwVar.cL, hwVar.cM);
            } else {
                vVar.cF = true;
            }
        }
    }

    public final void b(short s, short s2, byte b) {
        aq aqVar = (aq) a(s2, 14);
        if (aqVar != null) {
            hw hwVar = (hw) b(s);
            if (hwVar != null) {
                aqVar.b(hwVar.cL, hwVar.cM);
            } else {
                aqVar.cF = true;
            }
            if (this.t.cH == s) {
                if (ba != null && ba.d()) {
                    ba.a(b);
                }
                if (bb != null && bb.d()) {
                    bb.a(b);
                }
                if (bc == null || !bc.d()) {
                    return;
                }
                bc.a(b);
            }
        }
    }

    private void a(Vector vector, ql qlVar) {
        ql qlVarA = a(vector, qlVar.i);
        if (qlVarA != null) {
            qlVarA.F = true;
            qlVarA.D = qlVar.D;
            qlVarA.w = qlVar.w;
            qlVarA.G = qlVar.G;
            qlVarA.H = qlVar.H;
            qlVarA.t = qlVar.t;
            qlVarA.u = qlVar.u;
            qlVarA.x = System.currentTimeMillis();
            qlVarA.C = qlVar.C;
            if (qlVar.s > -1) {
                qlVarA.s = qlVar.s;
            }
        }
    }

    public final void a(ql qlVar) {
        a(hw.bv, qlVar);
        if (nu.R != null) {
            a(nu.R.aU, qlVar);
            if ((nu.R.cl != -1 || nu.R.bc > -1) && nu.R.aV != null && nu.R.aV.size() > 0) {
                a(nu.R.aV, qlVar);
            }
        }
        a(this.t.j, qlVar);
        a(this.t.k, qlVar);
        a(hw.by, qlVar);
        a(nu.e().E, qlVar);
        if (nu.e().I != null && nu.e().I.size() > 0) {
            a(nu.e().I, qlVar);
        }
        if (acv.q != nu.e()) {
            if (acv.q == hr.e()) {
                hr.e().g(qlVar.i);
                return;
            } else {
                if (acv.q == acv.J) {
                    acv.J.m();
                    return;
                }
                return;
            }
        }
        nu.e().s();
        if (nu.A[nu.z] == 21 || nu.A[nu.z] == 25) {
            nu.e().l();
        } else if (nu.A[nu.z] == 32) {
            nu.e().r();
        } else {
            nu.e().k.b.a();
        }
    }

    public final void a(short s, int i2, int i3) {
        hw hwVar = (hw) b(s);
        if (hwVar == null) {
            return;
        }
        if (i2 == 1) {
            hwVar.cS = (byte) i3;
        } else {
            hwVar.cS = (byte) 0;
        }
    }

    public final void a(short s, byte b, short s2, int i2, int i3) {
        hw hwVar = (hw) b(s);
        if (hwVar == null) {
            return;
        }
        if (i2 <= 0) {
            hwVar.v = 0;
            hwVar.t = 0;
            hwVar.cW = (byte) 3;
            return;
        }
        switch (b) {
            case 1:
            case 2:
            case 3:
            case 21:
            case 22:
                if (hwVar.v < i2) {
                    hwVar.t = i2;
                    hwVar.v = i2;
                }
                a(s2 > 0 ? "hp+" : new StringBuffer("hp").append((int) s2).toString(), 4, hwVar.cL - 10, hwVar.cM - 30, 0, -1);
                return;
            case 4:
            case 5:
            case 6:
            case 23:
            case 24:
                if (hwVar.bA < i2) {
                    hwVar.bA = i2;
                }
                a(s2 > 0 ? "mp+" : new StringBuffer("mp").append((int) s2).toString(), 3, hwVar.cL - 10, hwVar.cM - 40, 0, -1);
                break;
            case 34:
            case 82:
            case 85:
                break;
            default:
                return;
        }
        if (i3 != 1) {
            if (hwVar.bA < i2) {
                hwVar.bA = i2;
            }
            a(s2 > 0 ? "mp+" : new StringBuffer("mp").append((int) s2).toString(), 3, hwVar.cL - 10, hwVar.cM - 40, 0, -1);
        } else {
            if (hwVar.v < i2) {
                hwVar.t = i2;
                hwVar.v = i2;
            }
            a(s2 > 0 ? "hp+" : new StringBuffer("hp").append((int) s2).toString(), 4, hwVar.cL - 10, hwVar.cM - 30, 0, -1);
        }
    }

    private static ql a(Vector vector, short s) {
        int size = vector.size();
        for (int i2 = 0; i2 < size; i2++) {
            ql qlVar = (ql) vector.elementAt(i2);
            if (qlVar.i == s) {
                return qlVar;
            }
        }
        return null;
    }

    public final void e(short s) {
        ql qlVarA = a(hw.bv, s);
        if (qlVarA != null) {
            hw.bv.removeElement(qlVarA);
            if (hw.a(hw.by, qlVarA) == -1) {
                hw.by.addElement(qlVarA);
                return;
            }
            return;
        }
        if (nu.e() == acv.q && nu.A[nu.z] == 22) {
            nu.e().b(0);
        }
    }

    public final void f(short s) {
        ql qlVarA = a(hw.by, s);
        if (qlVarA != null) {
            hw.by.removeElement(qlVarA);
            if (hw.a(hw.bv, qlVarA) == -1) {
                hw.bv.addElement(qlVarA);
            }
        }
    }

    public final void a(Vector vector) {
        hw.by = vector;
        a(0, true, new byte[]{22});
    }

    public final void a(byte[] bArr) {
        this.z.removeAllElements();
        for (byte b : bArr) {
            ql qlVar = new ql();
            qlVar.g = (byte) 4;
            qlVar.l = b;
            qlVar.F = true;
            qlVar.A = true;
            this.z.addElement(qlVar);
        }
        a(1, true, new byte[]{0, 19});
    }

    public final void p() {
        this.z.removeAllElements();
        int size = yi.e.size();
        for (int i2 = 0; i2 < size; i2++) {
            xv xvVar = (xv) yi.e.elementAt(i2);
            if (xvVar.q) {
                this.z.addElement(xvVar);
            }
        }
        a(1, true, new byte[]{0, 10});
    }

    public final void b(Vector vector) {
        this.z = vector;
        yc ycVarB = yi.b((int) ((ql) vector.elementAt(0)).r);
        if ((ycVarB.c <= 2 || ycVarB.c >= 8) && (ycVarB.c < 14 || ycVarB.c > 18)) {
            nu.e().a(0, true, new byte[]{11, 12, 13, 14, 15, 16, 17, 18, 0});
        } else {
            nu.e().a(1, true, new byte[]{0, 9});
        }
        nu.e().a();
    }

    public final void a(short s, String str) {
        vh vhVarC = c(s);
        if (vhVarC != null) {
            vhVarC.db = null;
            if (!(vhVarC instanceof hw)) {
                a(vhVarC, str, 50);
            } else if (((hw) vhVarC).Q != -1) {
                a(vhVarC, str, 500);
            } else {
                a(vhVarC, str, 50);
                act.e().a(new StringBuffer(String.valueOf(((hw) vhVarC).an)).append(": ").append(str).toString(), (String) null);
            }
        }
    }

    public final void g(short s) {
        ql qlVarA = a(hw.bv, s);
        if (qlVarA != null) {
            hw.bv.removeElement(qlVarA);
            yc ycVarB = yi.b((int) qlVarA.r);
            this.t.bs += ycVarB.j / 5;
            acv.a("Đã bán thành công.", false);
        }
    }

    public final void h(short s) {
        gz gzVarB = gz.b(s);
        if (gzVarB != null) {
            gzVarB.c--;
            if (gzVarB.c <= 0) {
                sc.g.removeElement(gzVarB);
                xv xvVarA = yi.a(gzVarB.a);
                this.t.bs += xvVarA.r / 5;
                acv.a("Đã bán thành công.");
            }
        }
    }

    public final void a(short s, short s2, du duVar) {
        ql qlVarA = a(hw.bv, s2);
        if (qlVarA == null) {
            ba baVar = (ba) a(duVar.a, duVar.b, duVar.c, duVar.d, duVar.e, (byte) 0, (byte) -1);
            baVar.a(this.t.cL, this.t.cM, baVar.cL, baVar.cM);
            this.o.addElement(baVar);
            return;
        }
        hw.bv.removeElement(qlVarA);
        ba baVar2 = (ba) a(duVar.a, duVar.b, duVar.c, duVar.d, duVar.e, (byte) 0, (byte) -1);
        baVar2.a(this.t.cL, this.t.cM, baVar2.cL, baVar2.cM);
        this.o.addElement(baVar2);
        if (this.t.cH == s) {
            acv.a("Đã bỏ vật phẩm ra đất.");
        }
    }

    public final void a(short s, short s2, int i2) {
        hw hwVar = (hw) b(s);
        if (hwVar != null) {
            hwVar.aS = s2;
            a(new StringBuffer("+").append(i2).append("xp").toString(), 2, hwVar.cL, hwVar.cM - 30, -1, -1);
        }
    }

    public final void a(short s, zs[] zsVarArr) {
        hw hwVar = (hw) b(s);
        if (hwVar != null) {
            for (zs zsVar : zsVarArr) {
                hwVar.a(zsVar);
            }
        }
    }

    public final void a(short s, byte b, int i2, int i3) {
        hw hwVar = (hw) b(s);
        if (hwVar == null) {
            return;
        }
        hwVar.N = b;
        hwVar.bC = 30;
        hwVar.D = (short) 0;
        hwVar.w = i2;
        hwVar.bz = i3;
        hwVar.v = i2;
        hwVar.bA = i3;
        hwVar.t = hwVar.v;
        a("level-up", 3, hwVar.cL, hwVar.cM - 30, -1, 1);
        a("level-up", 3, hwVar.cL, hwVar.cM - 30, 1, -1);
        a("level-up", 3, hwVar.cL, hwVar.cM - 30, -1, -1);
        a("level-up", 3, hwVar.cL, hwVar.cM - 30, 1, 1);
        if (hwVar != null) {
            abm.a(hwVar.cL, hwVar.cM - 30, 18);
        }
        if (hwVar == this.t) {
            a(new kk("", new StringBuffer("Đạt được level ").append((int) b).toString()));
            if (b == 2) {
                acv.a("Xin chúc mừng! Bạn vừa lên cấp. Chọn menu, nhân vật để tăng điểm tiềm năng và kỹ năng", false, 20);
            }
        }
    }

    public final void a(short s, byte b) {
        int size = this.o.size();
        for (int i2 = 0; i2 < size; i2++) {
            vh vhVar = (vh) this.o.elementAt(i2);
            if (vhVar.cG == b && vhVar.cH == s) {
                this.o.removeElement(vhVar);
                return;
            }
        }
    }

    public final void i(short s) throws IOException {
        this.t.cJ = s;
        this.t.cK = this.t.cH;
        if (K != -1) {
            this.G.e(K, 0);
            K = -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v55, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v56, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v74, types: [abj] */
    public final void c(abs absVar) throws IOException {
        Object r0;
        try {
            byte b = absVar.b().readByte();
            if (b != 0) {
                if (b == 1) {
                    short s = absVar.b().readShort();
                    String utf = absVar.b().readUTF();
                    byte b2 = absVar.b().readByte();
                    if (hw.bx.size() <= 0) {
                        this.t.cK = this.t.cH;
                    }
                    sc.a(new xz(s, utf, b2, absVar.b().readByte()));
                    a(new kk("", new StringBuffer(String.valueOf(utf)).append(" đã tham gia nhóm.").toString()));
                    return;
                }
                if (b == 2) {
                    acv.a(new StringBuffer(String.valueOf(absVar.b().readUTF())).append(" từ chối vào nhóm.").toString());
                    return;
                }
                if (b == 3) {
                    int iAvailable = absVar.b().available();
                    while (iAvailable > 0) {
                        xz xzVar = new xz(absVar.b().readShort(), absVar.b().readUTF(), absVar.b().readByte(), absVar.b().readByte());
                        a(new kk("", new StringBuffer(String.valueOf(xzVar.b)).append(" đã vào nhóm.").toString()));
                        sc.a(xzVar);
                    }
                    return;
                }
                return;
            }
            short s2 = absVar.b().readShort();
            short s3 = absVar.b().readShort();
            String utf2 = absVar.b().readUTF();
            byte b3 = absVar.b().readByte();
            absVar.b().readShort();
            abs absVar2 = new abs((byte) 49);
            if (!az || !acv.I.d || (r0 = this.w) != 0) {
                acv.a(new StringBuffer(String.valueOf(utf2)).append(" mời bạn tham gia nhóm.").toString(), new ach(this, absVar2, s3, utf2, b3, absVar, s2), new aci(this, absVar2, s3));
                return;
            }
            try {
                absVar2.c().writeByte(1);
                absVar2.c().writeShort(s3);
                this.G.a.a(absVar2);
                absVar2.d();
                sc.a(new xz(s3, utf2, b3, absVar.b().readByte()));
                this.t.cK = s3;
                this.t.cJ = s2;
                while (absVar.b().available() > 0) {
                    sc.a(new xz(absVar.b().readShort(), absVar.b().readUTF(), absVar.b().readByte(), absVar.b().readByte()));
                }
                r0 = this;
                r0.a(new kk("", "Đã tham gia nhóm"));
            } catch (Exception e) {
                r0.printStackTrace();
            }
            acv.w = null;
        } catch (Exception e2) {
            r0.printStackTrace();
        }
    }

    public final void d(abs absVar) throws IOException {
        try {
            byte b = absVar.b().readByte();
            if (b != 0 && b != 2) {
                if (b == 1) {
                    this.t.cJ = (short) -1;
                    this.t.cK = (short) -1;
                    hw.bx.removeAllElements();
                    a(new kk("", "Nhóm đã bị giải tán"));
                    return;
                }
                return;
            }
            short s = absVar.b().readShort();
            if (s == this.t.cH) {
                this.t.cJ = (short) -1;
                this.t.cK = (short) -1;
                hw.bx.removeAllElements();
                if (b == 0) {
                    a(new kk("", "Bị đuổi khỏi nhóm"));
                    return;
                } else {
                    a(new kk("", "Rời khỏi nhóm"));
                    return;
                }
            }
            String strB = sc.b(s);
            if (!strB.equals("")) {
                if (b == 0) {
                    a(new kk("", new StringBuffer(String.valueOf(strB)).append(" bị đuổi khỏi nhóm").toString()));
                } else {
                    a(new kk("", new StringBuffer(String.valueOf(strB)).append(" rời khỏi nhóm").toString()));
                }
            }
            if (hw.bx.size() <= 0) {
                hw.bx.removeAllElements();
                this.t.cJ = (short) -1;
                this.t.cK = (short) -1;
                a(new kk("", "Nhóm đã bị giải tán"));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0231: INVOKE (r0 I:java.lang.Throwable) VIRTUAL call: java.lang.Throwable.printStackTrace():void A[MD:():void (c)], block:B:60:0x0230 */
    public final void e(abs absVar) throws IOException {
        Throwable thPrintStackTrace;
        try {
            byte b = absVar.b().readByte();
            short s = absVar.b().readShort();
            if (b == 2) {
                for (int i2 = 0; i2 < this.o.size(); i2++) {
                    vh vhVar = (vh) this.o.elementAt(i2);
                    if (vhVar.cG == 0 && vhVar.cH == s) {
                        absVar.b().read(((hw) vhVar).bD, 0, ((hw) vhVar).bD.length);
                        for (int i3 = 0; i3 < ((hw) vhVar).bD.length; i3++) {
                            ((hw) vhVar).bF[i3] = absVar.b().readShort();
                        }
                        ((hw) vhVar).a(((hw) vhVar).bD, ((hw) vhVar).bF);
                        absVar.b().read(((hw) vhVar).bE, 0, ((hw) vhVar).bE.length);
                        return;
                    }
                }
                return;
            }
            byte b2 = absVar.b().readByte();
            short s2 = absVar.b().readShort();
            if (b != 1) {
                if (b == 0) {
                    int size = this.o.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        vh vhVar2 = (vh) this.o.elementAt(i4);
                        if (vhVar2.cG == 0 && vhVar2.cH == s) {
                            ((hw) vhVar2).c(b2);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            byte b3 = absVar.b().readByte();
            int i5 = 0;
            int length = hw.cA.length;
            while (i5 < length && hw.cA[i5] != b2) {
                i5++;
            }
            if (s == this.t.cH) {
                if (this.t.d(b2)) {
                    return;
                }
                zx zxVar = new zx(this.t.cL, this.t.cM, b2);
                zxVar.a(s2);
                bI = zxVar.n;
                this.bB = true;
                this.t.bE[i5] = b3;
                this.t.bD[i5] = b2;
                this.t.df.addElement(zxVar);
                return;
            }
            int size2 = this.o.size();
            for (int i6 = 0; i6 < size2; i6++) {
                vh vhVar3 = (vh) this.o.elementAt(i6);
                if (vhVar3.cG == 0 && vhVar3.cH == s) {
                    if (((hw) vhVar3).d(b2)) {
                        return;
                    }
                    zx zxVar2 = new zx(vhVar3.cL, vhVar3.cM, b2);
                    zxVar2.a(s2);
                    ((hw) vhVar3).bE[i5] = b3;
                    ((hw) vhVar3).bD[i5] = b2;
                    ((hw) vhVar3).df.addElement(zxVar2);
                    return;
                }
            }
        } catch (Exception e) {
            thPrintStackTrace.printStackTrace();
        }
    }

    public final void d(String str) {
        a(new kk("", str));
    }

    public static void q() {
        acv.g();
    }

    public final void f(abs absVar) throws IOException {
        try {
            short s = absVar.b().readShort();
            int i2 = absVar.b().readInt();
            int i3 = absVar.b().readInt();
            short s2 = absVar.b().readShort();
            int i4 = absVar.b().readInt();
            if (s == this.t.cH) {
                this.t.w = i2;
                this.t.bz = i3;
                this.t.L = s2;
                this.t.v = i4;
                this.t.t = i4;
                if (this.t.cW != 3 || this.t.v <= 0) {
                    return;
                }
                this.t.cW = (byte) 0;
                a(new kk("", "Đã được hồi sinh."));
                return;
            }
            int size = this.o.size();
            for (int i5 = 0; i5 < size; i5++) {
                vh vhVar = (vh) this.o.elementAt(i5);
                if (vhVar.cG == 0 && vhVar.cH == s) {
                    ((hw) vhVar).v = i4;
                    ((hw) vhVar).t = i4;
                    ((hw) vhVar).w = i2;
                    ((hw) vhVar).bz = i3;
                    ((hw) vhVar).L = s2;
                    if (((hw) vhVar).cW != 3 || this.t.v <= 0) {
                        return;
                    }
                    ((hw) vhVar).cW = (byte) 0;
                    a(new kk("", new StringBuffer(String.valueOf(((hw) vhVar).an)).append(" đã được hồi sinh.").toString()));
                    return;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void a(int i2, int i3, short s) {
        if (this.t.cH == i2) {
            this.t.cZ = i3 == 1;
            this.t.cR = s;
            return;
        }
        int size = this.o.size();
        for (int i4 = 0; i4 < size; i4++) {
            vh vhVar = (vh) this.o.elementAt(i4);
            if (vhVar.cG == 0 && vhVar.cH == i2) {
                ((hw) vhVar).cZ = i3 == 1;
                vhVar.cR = s;
                return;
            }
        }
    }

    public final void j(short s) {
        hw hwVar = (hw) b(s);
        if (hwVar != null) {
            acv.a(new StringBuffer(String.valueOf(hwVar.an)).append(" đề nghị giao dịch với bạn.").toString(), new acj(this, s), new ack(this, s));
        }
    }

    public final void k(short s) {
        hw hwVar = (hw) b(s);
        String string = "Bắt đầu giao dịch";
        if (s != this.t.cH && hwVar != null) {
            string = new StringBuffer(String.valueOf(hwVar.an)).append(" đồng ý giao dịch").toString();
        }
        a(new kk("", string));
        G();
        nu.e().a(0, true, new byte[]{8});
        nu.e().a(108, 90, 6, 6, 18, 18);
        nu.e().a();
    }

    public final void l(short s) {
        hw hwVar = (hw) b(s);
        a(new kk("", new StringBuffer(String.valueOf(hwVar != null ? hwVar.an : "")).append(" không đồng ý giao dịch").toString()));
        G();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(short s, abs absVar, byte b) throws IOException {
        try {
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        int unsignedByte = absVar.b().readUnsignedByte();
                        if (s != this.t.cH) {
                            a(this.t.k, unsignedByte);
                            return;
                        } else {
                            sc.l[unsignedByte].b = 0;
                            a(this.t.j, unsignedByte);
                            return;
                        }
                    }
                    return;
                }
                ub ubVar = new ub();
                ubVar.d = (short) absVar.b().readUnsignedByte();
                ubVar.e = sc.l[ubVar.d].e;
                ubVar.a = absVar.b().readShort();
                if (s != this.t.cH) {
                    a(this.t.k, ubVar);
                    return;
                }
                sc.l[ubVar.d].b += ubVar.a;
                a(this.t.j, ubVar);
                return;
            }
            ql qlVar = new ql();
            byte b2 = absVar.b().readByte();
            qlVar.D = b2;
            qlVar.m = b2;
            qlVar.i = absVar.b().readShort();
            qlVar.k = qlVar.i;
            qlVar.r = absVar.b().readShort();
            qlVar.s = absVar.b().readByte();
            qlVar.y = absVar.b().readByte();
            qlVar.u = absVar.b().readShort();
            qlVar.v = absVar.b().readShort();
            byte b3 = absVar.b().readByte();
            for (byte b4 = 0; b4 < b3; b4 = (byte) (b4 + 1)) {
                qlVar.H.addElement(new zu((short) absVar.b().readUnsignedByte(), absVar.b().readShort()));
            }
            qlVar.K = absVar.b().readByte();
            qlVar.n = absVar.b().readByte();
            qlVar.p = absVar.b().readByte();
            qlVar.q = absVar.b().readByte();
            qlVar.F = true;
            if (s == this.t.cH) {
                int iA = hw.a(this.t.j, qlVar);
                if (iA == -1) {
                    this.t.j.addElement(qlVar);
                    return;
                } else {
                    this.t.j.removeElementAt(iA);
                    return;
                }
            }
            if (((hw) b(s)) != null) {
                int iA2 = hw.a(this.t.k, qlVar);
                if (iA2 == -1) {
                    this.t.k.addElement(qlVar);
                } else {
                    this.t.k.removeElementAt(iA2);
                }
            }
        } catch (Exception e) {
            b.printStackTrace();
        }
    }

    private static void a(Vector vector, ub ubVar) {
        int size = vector.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (vector.elementAt(i2) instanceof ub) {
                ub ubVar2 = (ub) vector.elementAt(i2);
                if (ubVar2.e == sc.l[ubVar.d].e) {
                    ubVar2.a += ubVar.a;
                    return;
                }
            }
        }
        vector.addElement(ubVar);
    }

    private static void a(Vector vector, int i2) {
        int size = vector.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (vector.elementAt(i3) instanceof ub) {
                ub ubVar = (ub) vector.elementAt(i3);
                if (ubVar.e == sc.l[i2].e) {
                    vector.removeElement(ubVar);
                    return;
                }
            }
        }
    }

    public final void r() {
        if (nu.A[nu.z] == 8) {
            nu.e().j = new s("Chuyển", new acl(this));
        }
    }

    public final void s() {
        G();
        acv.a("Giao dịch hoàn thành", false);
    }

    public final void t() {
        G();
        acv.a("Giao dịch bị hủy.");
    }

    public final void b(ap apVar, ap apVar2, int i2) {
        kp kpVar = new kp(apVar, apVar2, i2);
        if (apVar.D != 1) {
            q.addElement(kpVar);
        } else {
            this.r.addElement(kpVar);
        }
    }

    private void G() {
        this.t.bJ = false;
        this.t.j.removeAllElements();
        this.t.k.removeAllElements();
        if (sc.l != null) {
            for (int i2 = 0; i2 < sc.l.length; i2++) {
                sc.l[i2].b = 0;
            }
        }
        if (acv.q == nu.e() && nu.A[nu.z] == 8) {
            a();
        }
    }

    private static Vector c(Vector vector) {
        Vector vector2 = new Vector();
        for (int i2 = 0; i2 < vector.size(); i2++) {
            gz gzVar = (gz) vector.elementAt(i2);
            if (yi.a(gzVar.a).h == 0) {
                gz gzVar2 = new gz(gzVar.a);
                gz.a(gzVar, gzVar2);
                vector2.addElement(gzVar2);
            }
        }
        return vector2;
    }

    public final void b(short s, byte b) {
        nu.e().ah = s;
        Vector vector = new Vector();
        nu.X = b;
        if (b == 0) {
            vector = c(sc.g);
        } else if (b == 1) {
            vector = c(sc.h);
        } else {
            int size = sc.g.size();
            int size2 = sc.h.size();
            for (int i2 = 0; i2 < size; i2++) {
                gz gzVar = (gz) sc.g.elementAt(i2);
                if (yi.a(gzVar.a).h == 0) {
                    gz gzVar2 = new gz(gzVar.a);
                    gz.a(gzVar, gzVar2);
                    vector.addElement(gzVar2);
                }
            }
            for (int i3 = 0; i3 < size2; i3++) {
                gz gzVar3 = (gz) sc.h.elementAt(i3);
                boolean z = false;
                for (int i4 = 0; i4 < vector.size(); i4++) {
                    gz gzVar4 = (gz) vector.elementAt(i4);
                    if (gzVar4.a == gzVar3.a) {
                        gzVar4.c += gzVar3.c;
                        z = true;
                    }
                }
                if (!z && yi.a(gzVar3.a).h == 0) {
                    gz gzVar5 = new gz(gzVar3.a);
                    gz.a(gzVar3, gzVar5);
                    vector.addElement(gzVar5);
                }
            }
        }
        for (int i5 = 0; i5 < vector.size(); i5++) {
            nu.e().F.addElement((gz) vector.elementAt(i5));
        }
        a(0, false, new byte[]{21});
        nu.e().p = "Luyện đồ";
    }

    public final void c(short s, byte b) {
        nu.e().ah = s;
        Vector vector = new Vector();
        nu.Y = b;
        if (b == 0) {
            vector = sc.g;
        } else if (b == 1) {
            vector = sc.h;
        } else {
            int size = sc.g.size();
            int size2 = sc.h.size();
            for (int i2 = 0; i2 < size; i2++) {
                gz gzVar = (gz) sc.g.elementAt(i2);
                gz gzVar2 = new gz(gzVar.a);
                gz.a(gzVar, gzVar2);
                vector.addElement(gzVar2);
            }
            for (int i3 = 0; i3 < size2; i3++) {
                gz gzVar3 = (gz) sc.h.elementAt(i3);
                boolean z = false;
                for (int i4 = 0; i4 < vector.size(); i4++) {
                    gz gzVar4 = (gz) vector.elementAt(i4);
                    if (gzVar4.a == gzVar3.a) {
                        gzVar4.c += gzVar3.c;
                        z = true;
                    }
                }
                if (!z) {
                    gz gzVar5 = new gz(gzVar3.a);
                    gz.a(gzVar3, gzVar5);
                    vector.addElement(gzVar5);
                }
            }
        }
        int size3 = vector.size();
        for (int i5 = 0; i5 < size3; i5++) {
            nu.e().F.addElement((gz) vector.elementAt(i5));
        }
        a(0, false, new byte[]{25});
    }

    public final void a(short s, byte b, byte b2, short s2, byte b3, byte b4, byte b5) {
        nu.e().F.removeAllElements();
        nu.e().ah = 1000;
        nu.K = b;
        nu.L = b2;
        nu.e();
        nu.M = b3;
        nu.N = b4;
        Vector vector = new Vector();
        nu.W = b5;
        if (b5 == 0) {
            vector = sc.g;
        } else if (b5 == 1) {
            vector = sc.h;
        } else {
            int size = sc.g.size();
            int size2 = sc.h.size();
            for (int i2 = 0; i2 < size; i2++) {
                gz gzVar = (gz) sc.g.elementAt(i2);
                gz gzVar2 = new gz(gzVar.a);
                gz.a(gzVar, gzVar2);
                vector.addElement(gzVar2);
            }
            for (int i3 = 0; i3 < size2; i3++) {
                gz gzVar3 = (gz) sc.h.elementAt(i3);
                boolean z = false;
                for (int i4 = 0; i4 < vector.size(); i4++) {
                    gz gzVar4 = (gz) vector.elementAt(i4);
                    if (gzVar4.a == gzVar3.a) {
                        gzVar4.c += gzVar3.c;
                        z = true;
                    }
                }
                if (!z) {
                    gz gzVar5 = new gz(gzVar3.a);
                    gz.a(gzVar3, gzVar5);
                    vector.addElement(gzVar5);
                }
            }
        }
        int size3 = vector.size();
        for (int i5 = 0; i5 < size3; i5++) {
            gz gzVar6 = (gz) vector.elementAt(i5);
            if (gzVar6.a >= s2 && gzVar6.a <= s2 + 5) {
                nu.e().F.addElement(gzVar6);
            }
        }
        if (nu.e().F.size() == 0) {
            acv.a("Không có nguyên liệu.");
            return;
        }
        a(0, false, new byte[]{32});
        nu.e().p = new StringBuffer("Đồ ").append(b4 == 0 ? "ma" : "vật").append(" ").append((int) b2).toString();
        acv.g();
    }

    public final void m(short s) {
        nu.e().ah = s;
        a(0, false, new byte[]{26});
        nu.e().p = "Hợp thành";
        acv.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    public static void g(abs absVar) throws IOException {
        sc.i.removeAllElements();
        try {
            byte b = absVar.b().readByte();
            for (byte b2 = 0; b2 < b; b2++) {
                gz gzVar = new gz();
                gzVar.b = absVar.b().readShort();
                gzVar.a = absVar.b().readByte();
                gzVar.c = absVar.b().readShort();
                sc.i.addElement(gzVar);
            }
        } catch (Exception unused) {
        }
        nu.e().g();
    }

    public static void h(abs absVar) throws IOException {
        Vector vector = new Vector();
        vector.removeAllElements();
        int i2 = absVar.b().readShort();
        for (int i3 = 0; i3 < i2; i3++) {
            gz gzVar = new gz();
            gzVar.b = absVar.b().readShort();
            gzVar.a = absVar.b().readShort();
            gzVar.c = absVar.b().readShort();
            vector.addElement(gzVar);
        }
        byte b = 0;
        try {
            b = absVar.b().readByte();
        } catch (Exception unused) {
        }
        if (b == 0) {
            sc.g = vector;
        } else {
            sc.h = vector;
        }
        if (acv.q == nu.e()) {
            if (nu.A[nu.z] == 26) {
                nu.e().a(true, 1, (int) b);
            }
            if (nu.A[nu.z] == 0) {
                wc.e();
                wc.b(0);
            }
        }
    }

    public static void e(String str) {
        acv.a(str, false);
        nu.e();
        nu.v();
    }

    public final void i(abs absVar) throws IOException {
        try {
            short s = absVar.b().readShort();
            byte b = absVar.b().readByte();
            int size = this.o.size();
            for (int i2 = 0; i2 < size; i2++) {
                vh vhVar = (vh) this.o.elementAt(i2);
                if (vhVar.cH == s) {
                    if (b != 1) {
                        if (b == 0) {
                            vhVar.E();
                            if (vhVar.cH == this.t.cH && ju.i && az) {
                                acv.w = null;
                                e(0, 0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int i3 = (vhVar.cL - 5) << 1;
                    int i4 = (vhVar.cM - 5) << 1;
                    while (true) {
                        if (i3 <= 10 && i4 <= 10 && i3 >= -10 && i4 >= -10) {
                            ((bb) vhVar).a(i3, i4);
                            vhVar.dj = true;
                            return;
                        } else {
                            i3 >>= 1;
                            i4 >>= 1;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void j(abs absVar) throws IOException {
        try {
            short s = absVar.b().readShort();
            byte b = absVar.b().readByte();
            byte b2 = absVar.b().readByte();
            short s2 = absVar.b().readShort();
            byte b3 = absVar.b().readByte();
            byte b4 = absVar.b().readByte();
            byte b5 = -1;
            try {
                b5 = absVar.b().readByte();
            } catch (Exception e) {
            }
            int size = this.o.size();
            for (int i2 = 0; i2 < size; i2++) {
                vh vhVar = (vh) this.o.elementAt(i2);
                if (vhVar.cH == s) {
                    switch (b4) {
                        case -1:
                            a(new StringBuffer("-").append((int) s2).toString(), 1, vhVar.cL, vhVar.cM - 40, 0, -1);
                            if (b == 1) {
                                ((bb) vhVar).c(s2);
                                if (((bb) vhVar).v <= 0) {
                                    ((bb) vhVar).cF = true;
                                    break;
                                }
                            } else {
                                ((hw) vhVar).v -= s2;
                                if (((hw) vhVar).v <= 0) {
                                    ((hw) vhVar).cW = (byte) 3;
                                    break;
                                }
                            }
                            break;
                        case 2:
                            if (b3 == 7 && s2 > 0) {
                                a(new StringBuffer("-").append((int) s2).toString(), 3, vhVar.cL, vhVar.cM - 40, 0, -1);
                                ((hw) vhVar).bA -= s2;
                                if (((hw) vhVar).bA <= 0) {
                                    ((hw) vhVar).bA = 0;
                                    break;
                                }
                            }
                            break;
                        case 3:
                            if (b3 == 4) {
                                vhVar.cX = true;
                                vhVar.da = System.currentTimeMillis() + (b5 > 0 ? b5 * 1000 : 3000);
                                zx zxVar = new zx(vhVar.cL, vhVar.cM, 19);
                                zxVar.a(b5 > 0 ? b5 : (byte) 3);
                                vhVar.a(zxVar);
                                break;
                            }
                            break;
                        case 4:
                            if (b3 == 4) {
                                zx zxVar2 = new zx(vhVar.cL, vhVar.cM, 22);
                                zxVar2.a(b5 > 0 ? b5 : (byte) 36);
                                vhVar.a(zxVar2);
                                vhVar.dh = System.currentTimeMillis();
                                vhVar.dg = s2;
                                vhVar.di = b2;
                                break;
                            }
                            break;
                    }
                    return;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void b(byte[] bArr) {
        acv.w = null;
        Vector vector = new Vector();
        for (int i2 = 0; i2 < 3; i2++) {
            vector.addElement(new s(new StringBuffer("Gian hàng ").append(i2 + 1).toString(), new acs(this, i2, bArr)));
        }
        acv.u.a(vector, 3);
    }

    public final void c(int i2, int i3, int i4) throws IOException {
        if (i3 == 0) {
            nu.e().af = i4;
            nu.e().ag = i2;
            acv.h();
            this.G.a(i4, i2, (int) this.t.cH);
            return;
        }
        if (i3 == 1) {
            this.G.c(i4, i2);
            acv.h();
        }
    }

    public static void a(abs absVar, int i2, String str) throws IOException {
        try {
            Vector vector = new Vector();
            int i3 = absVar.b().readShort();
            for (int i4 = 0; i4 < i3; i4++) {
                hw hwVar = new hw();
                hwVar.an = absVar.b().readUTF();
                hwVar.aK = absVar.b().readByte();
                hwVar.D = (short) 0;
                hwVar.N = absVar.b().readByte();
                hwVar.ay = (short) 0;
                int i5 = absVar.b().readByte();
                Vector vector2 = new Vector();
                for (int i6 = 0; i6 < i5; i6++) {
                    ql qlVar = new ql();
                    byte b = absVar.b().readByte();
                    qlVar.m = b;
                    hwVar.aP = b;
                    qlVar.r = absVar.b().readShort();
                    qlVar.y = absVar.b().readByte();
                    qlVar.s = absVar.b().readByte();
                    vector2.addElement(qlVar);
                }
                hwVar.cI = absVar.b().readShort();
                hwVar.af = absVar.b().readByte();
                if (i2 == 3 || i2 == 4 || i2 == 7 || i2 == 8) {
                    hwVar.bs = absVar.b().readLong();
                    hwVar.aW = absVar.b().readInt();
                    hwVar.cT = absVar.b().readByte();
                    if (i2 == 7) {
                        hwVar.bZ = absVar.b().readInt();
                        hwVar.ca = absVar.b().readInt();
                    }
                }
                hwVar.a(vector2);
                vector.addElement(hwVar);
            }
            if (vector.size() > 0) {
                if (i2 == 0) {
                    na.e().b = vector;
                    return;
                }
                if (i2 == 1 || i2 == 3 || i2 == 4 || i2 == 6 || i2 == 7 || i2 == 8) {
                    na.e().a(vector, i2, str);
                    na.e().a();
                    acv.g();
                }
            }
        } catch (Exception e) {
            new StringBuffer("loi onFriendList >> ").append(e.toString()).toString();
        }
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x02c1: INVOKE (r0 I:java.lang.Throwable) VIRTUAL call: java.lang.Throwable.printStackTrace():void A[MD:():void (c)], block:B:47:0x02c0 */
    public final void k(abs absVar) throws IOException {
        Throwable thPrintStackTrace;
        try {
            Vector vector = new Vector();
            byte b = absVar.b().readByte();
            byte b2 = absVar.b().readByte();
            byte b3 = absVar.b().readByte();
            switch (b) {
                case 0:
                    int i2 = absVar.b().readByte();
                    for (int i3 = 0; i3 < i2; i3++) {
                        String utf = absVar.b().readUTF();
                        short s = absVar.b().readShort();
                        if (s != this.t.cH) {
                            vector.addElement(new s(utf, new em(this, b2, b3, s)));
                        }
                    }
                    acv.w = null;
                    if (vector.size() > 0) {
                        acv.u.a(vector, 3);
                        break;
                    }
                    break;
                case 1:
                    acv.w = null;
                    nu.e().E.removeAllElements();
                    int i4 = absVar.b().readByte();
                    short s2 = absVar.b().readShort();
                    for (int i5 = 0; i5 < i4; i5++) {
                        ql qlVar = new ql();
                        byte b4 = absVar.b().readByte();
                        qlVar.m = b4;
                        qlVar.D = b4;
                        qlVar.i = absVar.b().readShort();
                        qlVar.r = absVar.b().readShort();
                        qlVar.s = absVar.b().readByte();
                        qlVar.B = absVar.b().readInt();
                        qlVar.y = absVar.b().readByte();
                        qlVar.u = absVar.b().readShort();
                        qlVar.I = absVar.b().readByte();
                        qlVar.J = absVar.b().readByte();
                        qlVar.H.removeAllElements();
                        byte b5 = absVar.b().readByte();
                        for (byte b6 = 0; b6 < b5; b6 = (byte) (b6 + 1)) {
                            qlVar.H.addElement(new zu((short) absVar.b().readUnsignedByte(), absVar.b().readShort()));
                        }
                        qlVar.K = absVar.b().readByte();
                        qlVar.n = absVar.b().readByte();
                        qlVar.o = absVar.b().readByte();
                        qlVar.p = absVar.b().readByte();
                        qlVar.q = absVar.b().readByte();
                        qlVar.C = absVar.b().readByte();
                        qlVar.d = absVar.b().readUTF();
                        if (this.t.cH == s2) {
                            int size = hw.bv.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                ql qlVar2 = (ql) hw.bv.elementAt(i6);
                                if (qlVar2.i == qlVar.i) {
                                    qlVar2.B = qlVar.B;
                                    qlVar2.z = true;
                                    nu.e().E.addElement(qlVar2);
                                }
                            }
                        } else {
                            nu.e().E.addElement(qlVar);
                        }
                    }
                    int i7 = absVar.b().readByte();
                    for (int i8 = 0; i8 < i7; i8++) {
                        dq dqVar = new dq();
                        dqVar.a = absVar.b().readShort();
                        dqVar.b = absVar.b().readShort();
                        dqVar.c = absVar.b().readInt();
                        nu.e().E.addElement(dqVar);
                    }
                    nu.e().af = b2;
                    nu.e().ag = b3;
                    if (this.t.cH == s2) {
                        a(0, true, new byte[]{23});
                        break;
                    } else if (nu.e().E.size() > 0) {
                        nu.e().D = s2;
                        a(0, true, new byte[]{24});
                        break;
                    }
                    break;
            }
        } catch (Exception e) {
            thPrintStackTrace.printStackTrace();
        }
    }

    public static void a(int i2, boolean z, byte[] bArr) {
        nu.e().a(i2, z, bArr);
        nu.e().a();
    }

    public final void l(abs absVar) throws IOException {
        try {
            boolean z = absVar.b().readBoolean();
            short s = absVar.b().readShort();
            int i2 = 0;
            if (z) {
                i2 = absVar.b().readInt();
            }
            if (absVar.b().readByte() == 0) {
                ql qlVarA = a(hw.bv, s);
                if (qlVarA != null) {
                    qlVarA.z = z;
                    if (z) {
                        qlVarA.B = i2;
                        nu.e().E.addElement(qlVarA);
                        acv.a("Đã bỏ vào gian hàng.");
                        return;
                    } else {
                        qlVarA.B = 0;
                        nu.e().E.removeElement(qlVarA);
                        acv.a("Đã lấy vật phẩm khỏi gian hàng.");
                        return;
                    }
                }
                return;
            }
            short s2 = absVar.b().readShort();
            if (z) {
                gz gzVarB = gz.b(s);
                if (gzVarB != null) {
                    gzVarB.c--;
                    if (gzVarB.c <= 0) {
                        sc.g.removeElement(gzVarB);
                    }
                    dq dqVar = new dq(gzVarB.b);
                    dqVar.b = s2;
                    dqVar.c = i2;
                    nu.e().E.addElement(dqVar);
                }
            } else {
                int size = nu.e().E.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    dq dqVar2 = (dq) nu.e().E.elementAt(i3);
                    if (dqVar2.a == s) {
                        nu.e().E.removeElement(dqVar2);
                        gz gzVarA = gz.a(dqVar2.b);
                        if (gzVarA != null) {
                            gzVarA.c++;
                        } else {
                            gz gzVar = new gz();
                            gzVar.b = dqVar2.a;
                            gzVar.a = dqVar2.b;
                            gzVar.c = 1;
                            sc.g.addElement(gzVar);
                        }
                    } else {
                        i3++;
                    }
                }
            }
            acv.g();
        } catch (Exception e) {
            new StringBuffer("LOI HAM ON_USER_SELL_ITEM").append(e.toString()).toString();
        }
    }

    public final void c(short s, short s2, byte b) {
        if (this.t.cH == s2) {
            acv.a("Món đồ đã ở trong hành trang.");
        }
        int size = nu.e().E.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (b == 0 && (nu.e().E.elementAt(i2) instanceof ql)) {
                if (((ql) nu.e().E.elementAt(i2)).i == s) {
                    nu.e().E.removeElementAt(i2);
                    if (nu.e() == acv.q && nu.A[nu.z] == 24) {
                        nu.e().a(nu.e().k());
                        return;
                    }
                    return;
                }
            } else if ((nu.e().E.elementAt(i2) instanceof dq) && ((dq) nu.e().E.elementAt(i2)).a == s) {
                nu.e().E.removeElementAt(i2);
                if (nu.e() == acv.q && nu.A[nu.z] == 24) {
                    nu.e().a(nu.e().k());
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.String, java.lang.Throwable] */
    public final void m(abs absVar) throws IOException {
        Object string;
        try {
            byte b = absVar.b().readByte();
            String utf = absVar.b().readUTF();
            short s = absVar.b().readShort();
            switch (b) {
                case -1:
                default:
                    return;
                case 0:
                    string = new StringBuffer(String.valueOf(utf)).append(" muốn kết bạn với bạn").toString();
                    acv.a((String) string, new ek(this, s), new er(this, s));
                    return;
                case 1:
                    return;
            }
        } catch (Exception e) {
            string.printStackTrace();
        }
        string.printStackTrace();
    }

    public final void n(abs absVar) throws IOException {
        int i2 = absVar.b().readByte();
        for (int i3 = 0; i3 < i2; i3++) {
            this.cy.addElement(absVar.b().readUTF());
            this.cz.addElement(absVar.b().readUTF());
            this.cA.addElement(absVar.b().readUTF());
        }
    }

    public static void d(int i2) {
        switch (i2) {
            case 0:
                cx = 0;
                aT = 1;
                if (ls.e != null) {
                    int size = ls.e.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ls.e.elementAt(i3);
                    }
                    break;
                }
                break;
            case 1:
            case 2:
                cx = 1;
                aT = 1;
                break;
            case 3:
                cx = 0;
                aT = 0;
                if (ls.e != null) {
                    int size2 = ls.e.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        ls.e.elementAt(i4);
                    }
                    break;
                }
                break;
        }
    }

    public final void u() {
        Vector vector = new Vector();
        String[] strArr = {"Thấp", "Vừa", "Cao", "Rất thấp"};
        for (int i2 = 0; i2 < 4; i2++) {
            vector.addElement(new s(strArr[i2], new eo(this, i2)));
        }
        acv.u.a(vector, 3);
    }

    public final void a(short[] sArr) {
        Vector vector = new Vector();
        int length = sArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2;
            vector.addElement(new fe(this, "", new ey(this, sArr, i3), sArr, i3));
        }
        xy.e().a(20, 20, acv.m - 40, (acv.n - 40) - aae.an, (acv.m - 40) / 20);
        xy.e().a(vector, "ICON");
        xy.e().a();
    }

    public static void a(zy zyVar) {
        zt.e().a(zyVar);
        zt.e().a();
        acv.g();
    }

    public static void b(hw hwVar) {
        nu.e().a(0, false, new byte[]{1});
        nu.R = hwVar;
        nu.e().a();
        nu.e().p = "Trang bị";
        acv.g();
    }

    public final void a(String str, short s, short s2, short s3, short s4, short s5, short s6, byte b, byte b2) {
        if (b2 == 1) {
            int size = this.p.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    xn xnVar = new xn();
                    xnVar.c = str;
                    xnVar.cH = s;
                    xnVar.a = s;
                    xnVar.e = s2;
                    xnVar.cL = s3;
                    xnVar.cM = s4;
                    xnVar.cO = s5;
                    xnVar.cN = s6;
                    xnVar.f = b;
                    xnVar.cV = b2;
                    this.p.addElement(xnVar);
                    break;
                }
                vh vhVar = (vh) this.p.elementAt(i2);
                if (vhVar != null && vhVar.cG == 2) {
                    gn gnVar = (gn) vhVar;
                    if (gnVar.d == 1) {
                        xn xnVar2 = (xn) gnVar;
                        if (xnVar2.cH == s) {
                            xnVar2.c = str;
                            xnVar2.cH = s;
                            xnVar2.a = s;
                            xnVar2.e = s2;
                            xnVar2.cL = s3;
                            xnVar2.cM = s4;
                            xnVar2.cO = s5;
                            xnVar2.cN = s6;
                            xnVar2.f = b;
                            gnVar.cV = b2;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                i2++;
            }
        }
        int size2 = this.o.size();
        for (int i3 = 0; i3 < size2; i3++) {
            vh vhVar2 = (vh) this.o.elementAt(i3);
            if (vhVar2 != null && vhVar2.cG == 2) {
                gn gnVar2 = (gn) vhVar2;
                if (gnVar2.d == 1) {
                    xn xnVar3 = (xn) gnVar2;
                    if (xnVar3.cH == s) {
                        xnVar3.c = str;
                        xnVar3.cH = s;
                        xnVar3.a = s;
                        xnVar3.e = s2;
                        xnVar3.cL = s3;
                        xnVar3.cM = s4;
                        xnVar3.cO = s5;
                        xnVar3.cN = s6;
                        xnVar3.f = b;
                        gnVar2.cV = b2;
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
        xn xnVar4 = new xn();
        xnVar4.c = str;
        xnVar4.cH = s;
        xnVar4.a = s;
        xnVar4.e = s2;
        xnVar4.cL = s3;
        xnVar4.cM = s4;
        xnVar4.cO = s5;
        xnVar4.cN = s6;
        xnVar4.f = b;
        xnVar4.cV = b2;
        this.o.addElement(xnVar4);
    }

    public final void a(int i2, int i3, int i4, int i5, String str, String str2, int i6, int i7, boolean z, byte b, byte b2) {
        int size = this.o.size();
        for (int i8 = 0; i8 < size; i8++) {
            vh vhVar = (vh) this.o.elementAt(i8);
            if (vhVar.cG == 10) {
                vo voVar = (vo) vhVar;
                if (voVar.cH == i2) {
                    voVar.a(i2, i3, i4, i5, str, i6, i7, z, b, b2);
                    return;
                }
            }
        }
        this.o.addElement(new vo(i2, i3, i4, i5, str, i6, i7, z, b, b2));
    }

    private static vh a(byte b, short s, short s2, short s3, short s4, byte b2, byte b3) {
        vh aqVar = null;
        switch (b) {
            case 0:
                if (b3 <= -1) {
                    aqVar = new hw();
                    break;
                } else {
                    acq acqVar = new acq();
                    aqVar = acqVar;
                    acqVar.m(b3);
                    break;
                }
            case 1:
                if (s != 91 && s != 92) {
                    if (s != 93) {
                        if (s != 94) {
                            if (s != 46) {
                                if (s != 43) {
                                    if (s != 36) {
                                        if (s != 37) {
                                            if (s != 38) {
                                                if (s != 39) {
                                                    if (s != 82) {
                                                        if (s != 83) {
                                                            if (s != 84) {
                                                                if (s != 113) {
                                                                    if (s != 115) {
                                                                        if (s != 116) {
                                                                            if (s != 117) {
                                                                                if ((s >= 95 && s <= 112) || b2 == 1) {
                                                                                    aqVar = new zv(s);
                                                                                    break;
                                                                                } else {
                                                                                    aqVar = new bb();
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                aqVar = new zv(117);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            aqVar = new zv(116);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        aqVar = new zv(115);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    aqVar = new zv(113);
                                                                    break;
                                                                }
                                                            } else {
                                                                aqVar = new abi();
                                                                break;
                                                            }
                                                        } else {
                                                            ty tyVar = new ty();
                                                            aqVar = tyVar;
                                                            ab = tyVar;
                                                            break;
                                                        }
                                                    } else {
                                                        aqVar = new hy();
                                                        break;
                                                    }
                                                } else {
                                                    aqVar = new dj();
                                                    break;
                                                }
                                            } else {
                                                aqVar = new e();
                                                break;
                                            }
                                        } else {
                                            aqVar = new xm(2);
                                            break;
                                        }
                                    } else {
                                        aqVar = new xm(1);
                                        break;
                                    }
                                } else {
                                    aqVar = new xm(0);
                                    break;
                                }
                            } else {
                                aqVar = new jw();
                                break;
                            }
                        } else {
                            aqVar = new dv();
                            break;
                        }
                    } else {
                        aqVar = new dk();
                        break;
                    }
                } else {
                    aqVar = new yt();
                    break;
                }
                break;
            case 3:
                aqVar = new gs();
                break;
            case 4:
                aqVar = new gb();
                break;
            case 6:
            case 7:
                aqVar = new v();
                break;
            case 14:
                aqVar = new aq();
                break;
        }
        aqVar.l(b2);
        if (s >= 85 && s <= 89 && b == 1) {
            ((bb) aqVar).a = true;
        }
        aqVar.cL = s3;
        aqVar.cM = s4;
        aqVar.cG = b;
        aqVar.cH = s2;
        aqVar.cP = s3;
        aqVar.cQ = s4;
        aqVar.a(s);
        return aqVar;
    }

    public final void c(byte[] bArr) {
        Image imageCreateImage = Image.createImage(bArr, 0, bArr.length);
        int width = imageCreateImage.getWidth() + 35;
        int height = imageCreateImage.getHeight() + 60;
        bz bzVar = new bz(5, height - 26, width - 10, 20);
        bzVar.a = true;
        px.e().a(acv.o - (width / 2), (acv.p - (height / 2)) - aae.an, width, height, "NHẬP CHỮ", null);
        px.e().j = new s("Ok", new fc(this, bzVar));
        px.e().l = bzVar.e;
        px.e().b = new fh(this, bzVar, imageCreateImage, width);
        px.e().a();
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0397  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void H() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1188
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.abj.H():void");
    }

    private void g(int i2, int i3) {
        int i4 = i2 / 16;
        int i5 = i3 / 16;
        if (ls.a(h + acv.j, i + acv.k, 2) || a(h + acv.j, i + acv.k)) {
            return;
        }
        if (this.cJ == null) {
            this.cJ = new kt(0, 0);
        }
        this.cJ.a = (short) i4;
        this.cJ.b = (short) i5;
        acv.g = false;
        this.t.aw = this.t.cL;
        this.t.ax = this.t.cM;
        this.t.p = this.t.cL;
        this.t.q = this.t.cM;
        this.cK.c = (byte) 8;
        this.t.s = b(this.t.cL / 16, this.t.cM / 16, i4, i5);
        this.t.r = 0;
    }

    public final void d(int i2, int i3) {
        int i4 = i2 / 16;
        int i5 = i3 / 16;
        if (this.cJ == null) {
            this.cJ = new kt(0, 0);
        }
        this.cJ.a = (short) i4;
        this.cJ.b = (short) i5;
        this.t.aw = this.t.cL;
        this.t.ax = this.t.cM;
        this.t.p = this.t.cL;
        this.t.q = this.t.cM;
        this.cK.c = (byte) 8;
        this.t.s = b(this.t.cL / 16, this.t.cM / 16, i4, i5);
        this.t.r = 0;
        aG = 100;
    }

    private static int a(int i2, int i3, int i4, int i5) {
        return yg.d(i2 - i4) + yg.d(i3 - i5);
    }

    private short[] b(int i2, int i3, int i4, int i5) {
        if (yg.a(i2 << 4, i3 << 4, i4 << 4, i5 << 4) <= 16 || a(i4, i5)) {
            return null;
        }
        aW = (byte) cG;
        aX = (byte) cC;
        int i6 = i2 - aW;
        int i7 = i3 - aX;
        int i8 = i4 - aW;
        int i9 = i5 - aX;
        int length = aV.length;
        for (int i10 = 0; i10 < length; i10++) {
            for (int i11 = 0; i11 < aV[i10].length; i11++) {
                int i12 = ((aX + i11) * ls.a) + aW + i10;
                if (i12 < ls.g.length - 1) {
                    if (ls.g[i12] == 2) {
                        aV[i10][i11] = -1;
                    } else {
                        aV[i10][i11] = 0;
                    }
                }
            }
        }
        int i13 = i6;
        int i14 = i7;
        short s = (short) i13;
        short s2 = (short) i14;
        if (i13 < 0 || i13 >= aV.length) {
            return null;
        }
        if (i13 < aV.length && i14 < aV[i13].length) {
            aV[i13][i14] = 1;
        }
        short s3 = 2;
        int length2 = aV.length;
        int length3 = aV[0].length;
        int i15 = 0;
        while (true) {
            i15++;
            if (i15 > 500) {
                if (aa == 2) {
                    this.cM = aa;
                    cL = true;
                    i15 = 0;
                }
                aa = 1;
                new StringBuffer("Cout DAY ROI------: ").append(i15).toString();
                return null;
            }
            int i16 = -1;
            int i17 = -1;
            if (i13 + 1 < length2 && aV[i13 + 1][i14] == 0) {
                aV[i13 + 1][i14] = (byte) s3;
                i16 = i13 + 1;
                i17 = i14;
            }
            if (i13 - 1 >= 0 && aV[i13 - 1][i14] == 0) {
                aV[i13 - 1][i14] = (byte) s3;
                if (i16 == -1 || a(i16, i17, i8, i9) > a(i13 - 1, i14, i8, i9)) {
                    i16 = i13 - 1;
                    i17 = i14;
                }
            }
            if (i14 + 1 < length3 && aV[i13][i14 + 1] == 0) {
                aV[i13][i14 + 1] = (byte) s3;
                if (i16 == -1 || a(i16, i17, i8, i9) > a(i13, i14 + 1, i8, i9)) {
                    i16 = i13;
                    i17 = i14 + 1;
                }
            }
            if (i14 - 1 >= 0 && aV[i13][i14 - 1] == 0) {
                aV[i13][i14 - 1] = (byte) s3;
                if (i16 == -1 || a(i16, i17, i8, i9) > a(i13, i14 - 1, i8, i9)) {
                    i16 = i13;
                    i17 = i14 - 1;
                }
            }
            boolean z = -1;
            if (i16 != -1) {
                z = false;
                i13 = i16;
                i14 = i17;
            } else {
                i14 = 1000;
                i13 = 1000;
            }
            short s4 = 0;
            while (true) {
                short s5 = s4;
                if (s5 >= length2) {
                    break;
                }
                short s6 = 0;
                while (true) {
                    short s7 = s6;
                    if (s7 >= length3) {
                        break;
                    }
                    if (aV[s5][s7] > 1) {
                        byte[][] bArr = aV;
                        if (((s5 + 1 >= bArr.length || bArr[s5 + 1][s7] != 0) ? (s5 - 1 < 0 || bArr[s5 - 1][s7] != 0) ? (s7 + 1 >= bArr[s5].length || bArr[s5][s7 + 1] != 0) ? s7 - 1 >= 0 && bArr[s5][s7 - 1] == 0 : true : true : true) && aV[s5][s7] + a((int) s5, (int) s7, i8, i9) < s3 + a(i13, i14, i8, i9)) {
                            i13 = s5;
                            i14 = s7;
                            s3 = aV[s5][s7];
                            z = false;
                        }
                    }
                    s6 = (short) (s7 + 1);
                }
                s4 = (short) (s5 + 1);
            }
            if (i13 == i8 && i14 == i9) {
                if (s3 >= 127) {
                    return null;
                }
                int i18 = 0;
                short[] sArr = new short[s3];
                while (true) {
                    sArr[i18] = (short) ((i13 << 8) + i14);
                    if (i13 + 1 < length2 && aV[i13 + 1][i14] == aV[i13][i14] - 1) {
                        i13 = (short) (i13 + 1);
                    } else if (i13 - 1 >= 0 && aV[i13 - 1][i14] == aV[i13][i14] - 1) {
                        i13 = (short) (i13 - 1);
                    } else if (i14 + 1 < length3 && aV[i13][i14 + 1] == aV[i13][i14] - 1) {
                        i14 = (short) (i14 + 1);
                    } else if (i14 - 1 >= 0 && aV[i13][i14 - 1] == aV[i13][i14] - 1) {
                        i14 = (short) (i14 - 1);
                    }
                    if (i13 == s && i14 == s2) {
                        return sArr;
                    }
                    i18++;
                }
            } else {
                if (z) {
                    new StringBuffer("TOI DAY ROI------: ").append(i16).toString();
                    return null;
                }
                s3 = (short) (s3 + 1);
            }
        }
    }

    public final void a(int i2, byte b, String[] strArr) {
        if (acv.u.a) {
            acv.u.a = false;
        }
        Vector vector = new Vector();
        int length = strArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            vector.addElement(new s(strArr[i3], new ff(this, i2, b, i3)));
        }
        acv.u.a(vector, 3);
        acv.w = null;
    }

    public final void a(int i2, byte b, String str, int i3) {
        acv.y.a(str, new fu(this, i2, b), i3, 40, true);
        acv.w = acv.y;
    }

    public final void f(String str) {
        acv.b(str, new fw(this));
    }

    public static void a(byte b, int i2, int i3) {
        if (b != -1) {
            am.addElement(new kl(b, true, i2, i3));
            return;
        }
        for (int i4 = 0; i4 < am.size(); i4++) {
            ((kl) am.elementAt(i4)).n = true;
        }
    }

    public final void a(short s, byte[] bArr, byte[] bArr2) {
        ap apVar = (ap) c(s);
        if (apVar != null) {
            int length = bArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                boolean z = false;
                int size = apVar.R.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    acg acgVar = (acg) apVar.R.elementAt(i3);
                    if (acgVar.g == bArr[i2]) {
                        acgVar.n = bArr2[i2];
                        z = true;
                        break;
                    }
                    i3++;
                }
                if (!z) {
                    apVar.R.addElement(new acg(bArr[i2], bArr2[i2], apVar));
                }
            }
        }
    }

    public final void a(hn hnVar) {
        this.cN.addElement(hnVar);
        this.o.addElement(hnVar);
    }

    public static void a(abk abkVar) {
        if (ap == null) {
            ap = new Vector();
        }
        ap.addElement(abkVar);
    }

    public final void a(String str, short s, Vector vector, int i2, int i3) {
        nu.e().F.removeAllElements();
        nu.e().H = vector;
        nu.e().G = new Vector();
        nu.Q = s;
        nu.ad = (byte) i2;
        if (vector.size() == 0) {
            acv.a("Vật phẩm không thể thăng cấp");
            return;
        }
        nu.V = (byte) i3;
        Vector vector2 = new Vector();
        if (i3 == 0) {
            vector2 = sc.g;
        } else if (i3 == 1) {
            vector2 = sc.h;
        } else {
            int size = sc.g.size();
            int size2 = sc.h.size();
            for (int i4 = 0; i4 < size; i4++) {
                gz gzVar = (gz) sc.g.elementAt(i4);
                gz gzVar2 = new gz(gzVar.a);
                gz.a(gzVar, gzVar2);
                vector2.addElement(gzVar2);
            }
            for (int i5 = 0; i5 < size2; i5++) {
                gz gzVar3 = (gz) sc.h.elementAt(i5);
                boolean z = false;
                for (int i6 = 0; i6 < vector2.size(); i6++) {
                    gz gzVar4 = (gz) vector2.elementAt(i6);
                    if (gzVar4.a == gzVar3.a) {
                        gzVar4.c += gzVar3.c;
                        z = true;
                    }
                }
                if (!z) {
                    gz gzVar5 = new gz(gzVar3.a);
                    gz.a(gzVar3, gzVar5);
                    vector2.addElement(gzVar5);
                }
            }
        }
        int size3 = vector.size();
        for (int i7 = 0; i7 < size3; i7++) {
            kq kqVar = (kq) vector.elementAt(i7);
            for (int i8 = 0; i8 < vector2.size(); i8++) {
                gz gzVar6 = (gz) vector2.elementAt(i8);
                if ((i2 <= 2 && (i2 != 2 || (i2 == 2 && i7 == 0))) || i2 > 2) {
                    if (gzVar6.a >= kqVar.b + (i2 == 0 ? (short) 0 : (short) 3) && gzVar6.a <= kqVar.b + 5) {
                        nu.e().F.addElement(gzVar6);
                    }
                } else if (gzVar6.a == kqVar.b + 5) {
                    nu.e().F.addElement(gzVar6);
                }
            }
        }
        if (nu.e().F.size() == 0) {
            acv.a("Không có nguyên liệu.");
        } else {
            a(0, false, new byte[]{28});
            nu.e().p = str;
        }
    }

    public final void g(String str) {
        if (this.cO == null) {
            this.cO = new Vector();
        }
        this.cO.addElement(str);
        act.e().a(str, (String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    public final void o(abs absVar) throws IOException {
        try {
            byte b = absVar.b().readByte();
            for (byte b2 = 0; b2 < b; b2++) {
                ba baVar = (ba) a(absVar.b().readByte(), absVar.b().readShort(), absVar.b().readShort(), absVar.b().readShort(), absVar.b().readShort(), (byte) 0, (byte) -1);
                baVar.a(baVar.cL, baVar.cM, baVar.cL, baVar.cM);
                this.o.addElement(baVar);
            }
        } catch (Exception unused) {
        }
    }

    public final void a(f[] fVarArr, f[] fVarArr2) {
        this.aY = fVarArr;
        this.aZ = fVarArr2;
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x0110: INVOKE (r0 I:java.lang.Throwable) VIRTUAL call: java.lang.Throwable.printStackTrace():void A[MD:():void (c)], block:B:26:0x010f */
    public final void p(abs absVar) throws IOException {
        Throwable thPrintStackTrace;
        try {
            byte b = absVar.b().readByte();
            if (b != 0) {
                if (b == 1) {
                    sh.e().b = this;
                    sh.e().a();
                    int i2 = absVar.b().readByte();
                    sh.d = new byte[i2];
                    for (byte b2 = 0; b2 < i2; b2 = (byte) (b2 + 1)) {
                        sh.d[b2] = absVar.b().readByte();
                    }
                    sh.e().g();
                    return;
                }
                return;
            }
            km.e().f();
            km.b.removeAllElements();
            absVar.b().readByte();
            byte b3 = absVar.b().readByte();
            for (byte b4 = 0; b4 < b3; b4 = (byte) (b4 + 1)) {
                aag aagVar = new aag();
                aagVar.a = absVar.b().readByte();
                aagVar.c = absVar.b().readShort();
                aagVar.d = absVar.b().readUTF();
                aagVar.e = new String[absVar.b().readByte()];
                for (int i3 = 0; i3 < aagVar.e.length; i3++) {
                    aagVar.e[i3] = absVar.b().readUTF();
                }
                aagVar.b = absVar.b().readByte();
                km.b.addElement(aagVar);
            }
            short size = (short) km.b.size();
            km.d = size;
            if (size < 32) {
                km.d = (short) 32;
            }
            km.e().a = this;
            km.e().a();
        } catch (Exception e) {
            thPrintStackTrace.printStackTrace();
        }
    }

    public static void q(abs absVar) throws IOException {
        try {
            im.e().L = absVar.b().readShort();
            int i2 = absVar.b().readShort();
            Vector vector = new Vector();
            for (int i3 = 0; i3 < i2; i3++) {
                ql qlVar = new ql();
                qlVar.m = absVar.b().readByte();
                qlVar.i = absVar.b().readShort();
                qlVar.r = absVar.b().readShort();
                qlVar.s = absVar.b().readByte();
                qlVar.y = absVar.b().readByte();
                qlVar.v = absVar.b().readShort();
                qlVar.u = absVar.b().readShort();
                qlVar.D = absVar.b().readByte();
                qlVar.I = absVar.b().readByte();
                qlVar.J = absVar.b().readByte();
                qlVar.K = absVar.b().readByte();
                qlVar.n = absVar.b().readByte();
                qlVar.o = absVar.b().readByte();
                qlVar.p = absVar.b().readByte();
                qlVar.q = absVar.b().readByte();
                qlVar.C = absVar.b().readByte();
                qlVar.d = absVar.b().readUTF();
                qlVar.H.removeAllElements();
                qlVar.x = System.currentTimeMillis();
                qlVar.w = absVar.b().readUnsignedShort();
                byte b = absVar.b().readByte();
                for (byte b2 = 0; b2 < b; b2 = (byte) (b2 + 1)) {
                    qlVar.H.addElement(new zu((short) absVar.b().readUnsignedByte(), absVar.b().readShort()));
                }
                qlVar.h = absVar.b().readByte();
                qlVar.F = true;
                vector.addElement(qlVar);
            }
            im.E = absVar.b().readUTF();
            im.K = absVar.b().readUTF();
            im.e().B = vector;
            wc.e();
            im.e().a();
            im.e().a(0, im.e().o, im.e().o ? im.e().C : new byte[]{0, 1, 2, 3, 4, 5, 6, 31});
            im.A = acv.s.t;
            im.e().h();
        } catch (Exception unused) {
        }
    }

    public final void r(abs absVar) throws IOException {
        short s;
        byte b;
        ht htVar;
        try {
            byte b2 = absVar.b().readByte();
            short s2 = absVar.b().readShort();
            String utf = absVar.b().readUTF();
            int i2 = absVar.b().readInt();
            try {
                s = absVar.b().readShort();
                b = absVar.b().readByte();
            } catch (Exception e) {
                s = -1;
                b = -1;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() + (i2 * 1000);
            if (b2 != -1) {
                if (i2 > 0) {
                    vh vhVarD = d(s2, b2);
                    if (vhVarD != null) {
                        bK = vhVarD;
                    }
                    cP = new p(jCurrentTimeMillis, utf);
                }
                if (i2 == 0) {
                    cP = null;
                    bK = null;
                }
            }
            if (b2 != -1 || i2 < 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 < this.cQ.size()) {
                    ht htVar2 = (ht) this.cQ.elementAt(i3);
                    if (htVar2 != null && htVar2.c == s2) {
                        htVar = htVar2;
                        break;
                    }
                    i3++;
                } else {
                    htVar = null;
                    break;
                }
            }
            ht htVar3 = htVar;
            if (htVar3 == null) {
                htVar3 = new ht(s2, s, i2, utf, b);
                this.cQ.addElement(htVar3);
            }
            if (htVar3 != null) {
                htVar3.a = utf;
                htVar3.d = s;
                htVar3.a(i2);
                if (b == -2) {
                    htVar3.b = true;
                }
            }
        } catch (Exception unused) {
        }
    }

    private void b(vh vhVar) {
        if (ba != null && ((ba.m == 1 || ba.m == 2) && ba.d == vhVar.g())) {
            c(vhVar.g(), ba.m == 1 ? 3 : 0, vhVar.cL, vhVar.cM);
            return;
        }
        if (bb != null && ((bb.m == 1 || bb.m == 2) && bb.d == vhVar.g())) {
            c(vhVar.g(), bb.m == 1 ? 3 : 0, vhVar.cL, vhVar.cM);
            return;
        }
        if (bc != null && ((bc.m == 1 || bc.m == 2) && bc.d == vhVar.g())) {
            c(vhVar.g(), bc.m == 1 ? 3 : 0, vhVar.cL, vhVar.cM);
            return;
        }
        for (int i2 = 0; i2 < cS.size(); i2++) {
            ddo ddoVar = (ddo) cS.elementAt(i2);
            if (ddoVar.m == 0 && ddoVar.c == vhVar.g()) {
                c(vhVar.g(), 0, vhVar.cL, vhVar.cM);
            }
        }
    }

    private static Vector g(int i2) {
        Vector vector = new Vector();
        if (ba != null && ((ba.m == 1 || ba.m == 2) && ba.d == i2)) {
            vector.addElement(new s(new StringBuffer("Trả ").append(ba.i).toString(), new fv()));
        }
        if (bb != null && ((bb.m == 1 || bb.m == 2) && bb.d == i2)) {
            vector.addElement(new s(new StringBuffer("Trả ").append(bb.i).toString(), new fy()));
        }
        if (bc != null && ((bc.m == 1 || bc.m == 2) && bc.d == i2)) {
            vector.addElement(new s(new StringBuffer("Trả ").append(bc.i).toString(), new fx()));
        }
        for (int i3 = 0; i3 < cS.size(); i3++) {
            ddo ddoVar = (ddo) cS.elementAt(i3);
            if (ddoVar.m == 0 && ddoVar.c == i2) {
                vector.addElement(new s(ddoVar.i, new fz(ddoVar)));
            }
        }
        return vector;
    }

    public static Image e(int i2) {
        if (ba != null && ((ba.m == 1 || ba.m == 2) && ba.d == i2)) {
            return yi.n;
        }
        if (bb != null && ((bb.m == 1 || bb.m == 2) && bb.d == i2)) {
            return yi.n;
        }
        if (bc != null && ((bc.m == 1 || bc.m == 2) && bc.d == i2)) {
            return yi.n;
        }
        for (int i3 = 0; i3 < cS.size(); i3++) {
            ddo ddoVar = (ddo) cS.elementAt(i3);
            if (ddoVar.m == 0 && ddoVar.c == i2) {
                return ddoVar.a == 3 ? yi.n : yi.m;
            }
        }
        return yi.l;
    }

    private static void c(int i2, int i3, int i4, int i5) {
        for (int i6 = 0; i6 < cT.size(); i6++) {
            kt ktVar = (kt) cT.elementAt(i6);
            if (ktVar != null && ktVar.h == i2) {
                return;
            }
        }
        kt ktVar2 = new kt();
        ktVar2.h = i2;
        ktVar2.g = (short) i3;
        ktVar2.a = i4;
        ktVar2.b = i5;
        cT.addElement(ktVar2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:37:0x027a A[Catch: Exception -> 0x02df, TryCatch #0 {Exception -> 0x02df, blocks: (B:2:0x0000, B:4:0x0014, B:6:0x0020, B:7:0x0052, B:8:0x006c, B:10:0x009d, B:9:0x008d, B:12:0x00a5, B:13:0x00c0, B:15:0x00f1, B:14:0x00e1, B:17:0x00f9, B:18:0x0114, B:20:0x0159, B:21:0x0183, B:25:0x01c9, B:27:0x01d1, B:28:0x01fb, B:32:0x0241, B:34:0x024a, B:37:0x027a, B:39:0x028a, B:41:0x0292, B:51:0x02d5, B:42:0x02a6, B:44:0x02ae, B:45:0x02b6, B:47:0x02bf, B:48:0x02c7, B:50:0x02d0), top: B:58:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02a6 A[Catch: Exception -> 0x02df, TryCatch #0 {Exception -> 0x02df, blocks: (B:2:0x0000, B:4:0x0014, B:6:0x0020, B:7:0x0052, B:8:0x006c, B:10:0x009d, B:9:0x008d, B:12:0x00a5, B:13:0x00c0, B:15:0x00f1, B:14:0x00e1, B:17:0x00f9, B:18:0x0114, B:20:0x0159, B:21:0x0183, B:25:0x01c9, B:27:0x01d1, B:28:0x01fb, B:32:0x0241, B:34:0x024a, B:37:0x027a, B:39:0x028a, B:41:0x0292, B:51:0x02d5, B:42:0x02a6, B:44:0x02ae, B:45:0x02b6, B:47:0x02bf, B:48:0x02c7, B:50:0x02d0), top: B:58:0x0000 }] */
    /* JADX WARN: Type inference failed for: r0v114, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(defpackage.abs r5) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 741
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.abj.s(abs):void");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [gv, java.lang.Throwable] */
    public static void t(abs absVar) throws IOException {
        try {
            Object E2 = gv.e();
            try {
                byte b = absVar.b().readByte();
                if (b != 0) {
                    if (b == 1) {
                        xl xlVar = (xl) E2.f.elementAt(absVar.b().readByte());
                        xlVar.f = absVar.b().readUTF();
                        E2.a(xlVar.f);
                        return;
                    }
                    return;
                }
                E2.i();
                E2.f = new Vector();
                E2.b = absVar.b().readUTF();
                int i2 = absVar.b().readByte();
                for (int i3 = 0; i3 < i2; i3++) {
                    String utf = absVar.b().readUTF();
                    byte b2 = absVar.b().readByte();
                    byte b3 = absVar.b().readByte();
                    xl xlVar2 = new xl(E2);
                    xlVar2.c = b2;
                    xlVar2.e = utf;
                    xlVar2.d = b3;
                    xlVar2.a = E2.c[i3];
                    xlVar2.b = E2.d[i3];
                    E2.f.addElement(xlVar2);
                }
            } catch (Exception e) {
                E2.printStackTrace();
            }
        } catch (Exception unused) {
        }
    }

    public static void u(abs absVar) {
        hx.e().a(absVar);
    }

    public static void a(ap apVar, ap apVar2, int i2, byte b, int i3) {
        vipp vippVar = new vipp(i3);
        vippVar.a(0, apVar.cL, apVar.cM, i2, b, apVar, apVar2);
        if (i3 == 10) {
            vippVar.a = (byte) 46;
        } else if (i3 == 11) {
            vippVar.a = (byte) 45;
        } else if (i3 == 12) {
            vippVar.a = (byte) 30;
        } else if (i3 == 15) {
            vippVar.a = (byte) 58;
        }
        q.addElement(vippVar);
    }

    public static di a(ap apVar, int i2, int i3, int i4) {
        di diVar = new di(i2, i3, i4);
        if (apVar != null) {
            diVar.j = apVar;
            if (apVar.n() != -1) {
                diVar.l = (byte) -5;
            }
        }
        switch (i4) {
            case 41:
                diVar.k = (byte) 2;
                diVar.l = (byte) (diVar.l - 6);
                break;
            case 42:
            case 56:
                diVar.k = (byte) 2;
                diVar.l = (byte) (diVar.l - 6);
                break;
            case 43:
                diVar.k = (byte) 3;
                diVar.l = (byte) (diVar.l - 6);
                break;
            case 44:
            case 47:
            case 57:
                diVar.k = (byte) 1;
                diVar.e -= 6;
                diVar.l = (byte) (diVar.l - 6);
                break;
        }
        return diVar;
    }

    public final void v(abs absVar) throws IOException {
        bb bbVarN;
        int[] iArr = {41, 42, 43, 56};
        int[] iArr2 = {12, 10, 11, 15};
        int[] iArr3 = {44, 44, 47, 57};
        try {
            ap apVar = (ap) f((int) absVar.b().readShort());
            if (apVar != null) {
                byte b = absVar.b().readByte();
                byte b2 = absVar.b().readByte();
                int i2 = absVar.b().readByte();
                Vector vector = new Vector();
                Vector vector2 = new Vector();
                Vector vector3 = new Vector();
                for (int i3 = 0; i3 < i2; i3++) {
                    short s = absVar.b().readShort();
                    int i4 = absVar.b().readInt();
                    int i5 = absVar.b().readInt();
                    if (b == 0) {
                        hw hwVar = (hw) f((int) s);
                        if (hwVar != null) {
                            vector2.addElement(new StringBuffer(String.valueOf(i4)).toString());
                            vector.addElement(hwVar);
                            vector3.addElement(new StringBuffer(String.valueOf(i5)).toString());
                            for (int i6 = 0; i6 < 3; i6++) {
                                hw hwVar2 = new hw();
                                hwVar2.cL = (short) (hwVar.cL + ((au.nextInt() % 10) << 4));
                                hwVar2.cM = (short) (hwVar.cM + ((au.nextInt() % 10) << 4));
                                vector.addElement(hwVar2);
                                vector2.addElement(new StringBuffer(String.valueOf(i4)).toString());
                                vector3.addElement(new StringBuffer(String.valueOf(i5)).toString());
                            }
                        }
                    } else if (b == 1 && (bbVarN = n(s)) != null) {
                        vector2.addElement(new StringBuffer(String.valueOf(i4)).toString());
                        vector.addElement(bbVarN);
                        vector3.addElement(new StringBuffer(String.valueOf(i5)).toString());
                        for (int i7 = 0; i7 < 3; i7++) {
                            bb bbVar = new bb();
                            bbVar.cL = (short) (bbVarN.cL + ((au.nextInt() % 10) << 4));
                            bbVar.cM = (short) (bbVarN.cM + ((au.nextInt() % 10) << 4));
                            vector.addElement(bbVar);
                            vector2.addElement(new StringBuffer(String.valueOf(i4)).toString());
                            vector3.addElement(new StringBuffer(String.valueOf(i5)).toString());
                        }
                    }
                }
                di diVarA = a(apVar, apVar.cL, apVar.cM, iArr[b2]);
                diVarA.m = new zr();
                diVarA.m.a = apVar;
                diVarA.m.b = vector;
                diVarA.m.e = iArr3[b2];
                diVarA.m.c = vector2;
                diVarA.m.d = vector3;
                diVarA.m.f = 0;
                diVarA.m.g = iArr2[b2];
                abm.b.addElement(diVarA);
            }
        } catch (Exception unused) {
        }
    }

    public final void w(abs absVar) throws IOException {
        try {
            if (absVar.b().readByte() == 0) {
                hr.e().a(this);
                hr.e().a((byte) 1, false);
                return;
            }
            String utf = absVar.b().readUTF();
            byte b = absVar.b().readByte();
            if (acv.q == hr.e()) {
                hr.e().x = utf;
                hr.e().i();
                acv.g();
            }
            if (b == 1) {
                hr.e().j();
                hr.E = true;
            }
        } catch (Exception unused) {
        }
    }

    public final void x(abs absVar) throws IOException {
        try {
            byte b = absVar.b().readByte();
            if (b == 0) {
                hr.e().a(this);
                hr.e().a((byte) 0, false);
            } else if (b == 4) {
                acv.q.a_(absVar.b().readShort(), absVar.b().readByte(), absVar.b().readByte());
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x01e6: INVOKE (r0 I:java.lang.Throwable) VIRTUAL call: java.lang.Throwable.printStackTrace():void A[MD:():void (c)], block:B:31:0x01e5 */
    public static void y(abs absVar) throws IOException {
        Throwable thPrintStackTrace;
        try {
            byte b = absVar.b().readByte();
            if (b == -1) {
                acv.J.a(acv.q);
                return;
            }
            byte b2 = b;
            if (b == 3) {
                b2 = 4;
            } else if (b == 4) {
                b2 = 5;
            }
            ((Vector) kj.a.elementAt(b2)).removeAllElements();
            int i2 = absVar.b().readByte();
            for (int i3 = 0; i3 < i2; i3++) {
                ql qlVar = new ql();
                qlVar.F = true;
                qlVar.D = absVar.b().readByte();
                qlVar.r = absVar.b().readShort();
                qlVar.s = absVar.b().readByte();
                qlVar.y = absVar.b().readByte();
                qlVar.v = absVar.b().readShort();
                qlVar.u = absVar.b().readShort();
                qlVar.I = absVar.b().readByte();
                qlVar.J = absVar.b().readByte();
                qlVar.K = absVar.b().readByte();
                qlVar.n = absVar.b().readByte();
                qlVar.o = absVar.b().readByte();
                qlVar.p = absVar.b().readByte();
                qlVar.q = absVar.b().readByte();
                qlVar.C = absVar.b().readByte();
                qlVar.d = absVar.b().readUTF();
                qlVar.e = absVar.b().readUTF();
                qlVar.f = absVar.b().readUTF();
                qlVar.B = absVar.b().readInt();
                qlVar.N = absVar.b().readInt();
                qlVar.O = absVar.b().readLong();
                qlVar.P = absVar.b().readUTF();
                qlVar.H.removeAllElements();
                byte b3 = absVar.b().readByte();
                for (byte b4 = 0; b4 < b3; b4 = (byte) (b4 + 1)) {
                    qlVar.H.addElement(new zu((short) absVar.b().readUnsignedByte(), absVar.b().readShort()));
                }
                ((Vector) kj.a.elementAt(b2)).addElement(qlVar);
            }
            if (b == 0) {
                kj.j();
            }
            if (b == 3) {
                kj.h = absVar.b().readLong();
            }
            kj.b[b2] = absVar.b().readShort();
            if (kj.c[b2] >= kj.b[b2]) {
                kj.c[b2] = 0;
            }
        } catch (Exception e) {
            thPrintStackTrace.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43, types: [ace, java.lang.Throwable] */
    public static void z(abs absVar) throws IOException {
        Object r0;
        try {
            short unsignedByte = (short) absVar.b().readUnsignedByte();
            short s = absVar.b().readShort();
            if (unsignedByte == 0) {
                byte[] bArr = new byte[absVar.b().readByte()];
                absVar.b().read(bArr, 0, bArr.length);
                yi.a(s, bArr);
                yi.T[s].l = absVar.b().readUTF();
                absVar.b().readByte();
                absVar.b().readInt();
                yi.T[s].m = absVar.b().readByte();
                yi.T[s].n = absVar.b().readByte();
                byte b = absVar.b().readByte();
                yi.T[s].k = b;
                if (b == 1) {
                    byte[] bArr2 = new byte[absVar.b().readShort()];
                    absVar.b().read(bArr2, 0, bArr2.length);
                    r0 = yi.T[s];
                    r0.b(bArr2);
                }
            }
        } catch (Exception e) {
            r0.printStackTrace();
        }
    }

    public static void A(abs absVar) throws IOException {
        try {
            short s = absVar.b().readShort();
            byte b = absVar.b().readByte();
            if (b == 0) {
                short s2 = absVar.b().readShort();
                int i2 = absVar.b().readByte();
                int[] iArr = new int[i2];
                int[] iArr2 = new int[i2];
                Vector vector = new Vector();
                vh vhVarD = acv.s.d(s, (byte) 12);
                if (vhVarD != null) {
                    for (int i3 = 0; i3 < i2; i3++) {
                        vh vhVarD2 = acv.s.d(absVar.b().readShort(), absVar.b().readByte());
                        if (vhVarD2 != null) {
                            vector.addElement(vhVarD2);
                        }
                        iArr[i3] = absVar.b().readInt();
                        iArr2[i3] = absVar.b().readInt();
                    }
                    vhVarD.a(vector, b, s2, iArr, iArr2);
                }
            }
            if (b == 1) {
                vh vhVarC = acv.s.c(s);
                short s3 = absVar.b().readShort();
                long j = absVar.b().readLong();
                if (vhVarC != null) {
                    vhVarC.a(s3, vhVarC.cL, vhVarC.cM, j);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x00ff: INVOKE (r0 I:java.lang.Throwable) VIRTUAL call: java.lang.Throwable.printStackTrace():void A[MD:():void (c)], block:B:29:0x00fe */
    public final void B(abs absVar) throws IOException {
        Throwable thPrintStackTrace;
        try {
            byte b = absVar.b().readByte();
            short s = absVar.b().readShort();
            short s2 = absVar.b().readShort();
            long j = absVar.b().readLong();
            int i2 = absVar.b().readByte() << 4;
            int i3 = absVar.b().readByte() << 4;
            byte b2 = absVar.b().readByte();
            byte b3 = absVar.b().readByte();
            ap apVar = (ap) (b2 == 0 ? b(s2) : n(s2));
            acc accVar = new acc(s);
            accVar.b = j;
            accVar.cL = (short) i2;
            accVar.cM = (short) i3;
            accVar.cG = b2;
            accVar.d = absVar.b().readByte();
            byte b4 = absVar.b().readByte();
            try {
                accVar.c = absVar.b().readInt();
            } catch (Exception unused) {
            }
            if (apVar != null && b == 1) {
                if (b3 == 0) {
                    apVar.b(accVar, b4);
                    return;
                } else {
                    apVar.a(accVar, b4);
                    return;
                }
            }
            if (s2 > 32000 || b == 0) {
                if (apVar != null) {
                    accVar.cL = apVar.cL;
                    accVar.cM = apVar.cM;
                }
                this.o.addElement(accVar);
            }
        } catch (Exception e) {
            thPrintStackTrace.printStackTrace();
        }
    }

    public final void C(abs absVar) throws IOException {
        try {
            switch (absVar.b().readByte()) {
                case 0:
                    byte b = absVar.b().readByte();
                    short s = absVar.b().readShort();
                    short s2 = absVar.b().readShort();
                    int i2 = absVar.b().readInt();
                    boolean z = absVar.b().readBoolean();
                    boolean z2 = absVar.b().readBoolean();
                    long jCurrentTimeMillis = 0;
                    if (i2 > 0) {
                        jCurrentTimeMillis = i2 + System.currentTimeMillis();
                    }
                    vh vhVarD = d(s, b);
                    byte b2 = 0;
                    try {
                        b2 = absVar.b().readByte();
                    } catch (Exception unused) {
                    }
                    if (vhVarD != null) {
                        vhVarD.a(s2, vhVarD.cL, vhVarD.cM, jCurrentTimeMillis, z, z2, true, 0, (byte) yi.a(1, 8), b2);
                        return;
                    }
                    return;
                default:
                    return;
            }
        } catch (Exception unused2) {
        }
    }

    public static void a(ap apVar, int i2, long j, int i3, int i4, int i5) {
        acc accVar = new acc(i2);
        accVar.b = j;
        accVar.cL = apVar.cL;
        accVar.cM = apVar.cM;
        accVar.cG = apVar.cG;
        accVar.d = (byte) 0;
        accVar.e = i4;
        if (i5 == 0) {
            apVar.a(accVar, 0);
        } else {
            acv.s.o.addElement(accVar);
        }
    }

    public static void c(Graphics graphics) {
        acv.a(graphics);
        if (U != null) {
            int i2 = 15;
            if (acv.q == acv.s) {
                i2 = 40;
            }
            graphics.drawImage(U, 0, i2, 0);
        }
    }

    static void a(abj abjVar, int i2, Vector vector) {
        abjVar.a(i2, vector);
    }

    static void a(abj abjVar, int i2, String str, String str2) {
        bz bzVar = new bz(10, 40, 120, aae.an);
        bzVar.a = true;
        px.e().l = bzVar.e;
        bz bzVar2 = new bz(10, 75, 120, aae.an);
        bzVar2.c(3);
        px.e().a(acv.o - 70, (acv.n - aae.an) - 120, 140, 100, str2, new s("Nạp", new abx(abjVar, i2, str, bzVar, bzVar2)));
        px.e().j = new s("Đóng", new aby(abjVar));
        px.e().b = new aar(abjVar, bzVar, bzVar2);
        px.e().a();
    }

    static void a(abj abjVar) {
        abjVar.F();
    }
}
