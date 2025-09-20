package defpackage;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:hw.class */
public class hw extends ap {
    public static Image ab;
    public int ad;
    public mo ag;
    private byte a;
    public int ah;
    public int ai;
    public String an;
    public ap ap;
    private byte b;
    public byte aq;
    public long as;
    public long at;
    public short av;
    public short aw;
    public short ax;
    public short az;
    public short aA;
    public short aB;
    public short aC;
    public short aD;
    public short aE;
    public short aF;
    public short aG;
    public int aM;
    public int aN;
    public int aO;
    public byte aP;
    public short aS;
    public static byte[] aT;
    public Vector aU;
    public Vector aV;
    public Image aY;
    public Image aZ;
    public short ba;
    public short bb;
    private short[] g;
    private byte[] h;
    public byte bq;
    public long bs;
    public int bz;
    public int bA;
    public byte bB;
    public int bC;
    public boolean bJ;
    public boolean bK;
    public boolean bL;
    public ql bM;
    public long bN;
    public long bO;
    public di bS;
    public di bT;
    public boolean bU;
    public af bW;
    public short bY;
    public int bZ;
    public int ca;
    public int cb;
    public long cd;
    private static byte[] j;
    private static byte[] k;
    private static byte[] l;
    public static final byte[] ce;
    public long ch;
    public long ci;
    private static Hashtable m;
    private static short[][][] o;
    private static byte[][] p;
    private static byte[][] q;
    private static byte[][] r;
    private static byte[][][] s;
    private static byte[][][] Y;
    private static byte[][] cB;
    private static byte[][][] cC;
    private static byte[] cD;
    private static byte[][][] dl;
    private int dm;

    /* renamed from: do, reason: not valid java name */
    private int f1do;
    private static byte[] dp;
    public di cn;
    private static int dq;
    private int dt;
    private static byte[] du;
    private static byte[][] dv;
    public static iz[][][] cp;
    private static byte[][] dw;
    private static byte[][] dx;
    private static byte[][] dy;
    private static byte[][] dz;
    private static byte[][] dA;
    private static byte[] dB;
    private static byte[] dC;
    public static byte[][] cq;
    public static byte[][] cr;
    public static byte[][] cs;
    public static byte[][] ct;
    public static byte[][] cu;
    private static byte[][] dI;
    private static byte[][] dJ;
    private byte dK;
    private byte dL;
    private byte dM;
    public static int[][] cv;
    public static int[][] cw;
    public static int[][] cx;
    public static int[][] cy;
    private byte dN;
    public static final byte[] cA;
    public static short Z = 25;
    public static Image aa = null;
    public static boolean ae = false;
    public static byte[] bu = new byte[5];
    public static Vector bv = new Vector();
    public static Vector bw = new Vector();
    public static Vector bx = new Vector();
    public static Vector by = new Vector();
    public static int bP = 0;
    public static String bR = "";
    public static byte cc = 3;
    public int ac = 1;
    public byte af = 3;
    public boolean aj = false;
    public boolean ak = true;
    public byte al = -1;
    public byte am = 0;
    public String ao = "";
    public long[] ar = new long[11];
    public long[] au = new long[11];
    public short ay = -1;
    public short aH = -1;
    public short aI = -1;
    public short aJ = -1;
    public short aK = -1;
    public short aL = -1;
    public byte aQ = -1;
    public byte aR = 1;
    public int aW = 0;
    public int aX = -1;
    public short bc = -1;
    private short c = -1;
    private short d = -1;
    private short e = -1;
    private short f = -1;
    public short bd = -1;
    private short i = -1;
    public short be = -1;
    public short bf = -1;
    public byte bg = -1;
    public byte bh = 0;
    public byte bi = 0;
    public byte bj = 0;
    public byte bk = -1;
    public short bl = -1;
    public short bm = -1;
    public int bn = -1;
    public int bo = -1;
    public byte bp = 0;
    public int[] br = new int[Z];
    public long[] bt = new long[Z];
    public byte[] bD = {-1, -1, -1, -1, -1, -1, -1};
    public byte[] bE = new byte[7];
    public short[] bF = new short[7];
    public boolean bG = false;
    public byte bH = 0;
    public byte bI = 3;
    public int bQ = -1;
    public xe bV = null;
    public short[] bX = {-1, -1, -1, -1, -1};
    public boolean cf = false;
    public int cg = 0;
    public long cj = 0;
    private int n = 0;
    public byte ck = 0;
    public byte cl = -1;
    public byte cm = 0;
    private short[] cE = {-1, -1, -1, -1, -1, -1};
    private int dn = 0;
    private byte dr = 0;
    public byte co = 0;
    private int ds = 0;
    private byte dD = 0;
    private byte dE = 0;
    private byte dF = 0;
    private byte dG = 0;
    private byte dH = 0;
    public String cz = "";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [short[][], short[][][]] */
    /* JADX WARN: Type inference failed for: r0v28, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v30, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v32, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v34, types: [byte[][], byte[][][]] */
    /* JADX WARN: Type inference failed for: r0v36, types: [byte[][], byte[][][]] */
    /* JADX WARN: Type inference failed for: r0v38, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v40, types: [byte[][], byte[][][]] */
    /* JADX WARN: Type inference failed for: r0v44, types: [byte[][], byte[][][]] */
    /* JADX WARN: Type inference failed for: r0v51, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v55, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v57, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v59, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v61, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v63, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v69, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v71, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v73, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v75, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v77, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v79, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v81, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v83, types: [int[], int[][]] */
    /* JADX WARN: Type inference failed for: r0v85, types: [int[], int[][]] */
    /* JADX WARN: Type inference failed for: r0v87, types: [int[], int[][]] */
    /* JADX WARN: Type inference failed for: r0v89, types: [int[], int[][]] */
    static {
        byte[] bArr = {0, 0, -1, 1};
        byte[] bArr2 = {1, -1, 0, 0};
        byte[] bArr3 = new byte[12];
        bArr3[8] = 1;
        bArr3[9] = 1;
        bArr3[10] = 1;
        bArr3[11] = 1;
        j = bArr3;
        k = new byte[]{2, 2, 2, 0, 0, 0, 3, 3, 3, 0, 0, 0};
        l = new byte[]{2, 2, 2, 0, 0, 3, 3, 3, 0, 0};
        ce = new byte[]{1, 1, 2, 1, 2};
        m = new Hashtable();
        o = new short[][]{new short[]{new short[]{95, 112, 130}, new short[]{246, 263, 280}, new short[]{216, 182, 149}, new short[]{298, 329, 363}}, new short[]{new short[]{119, 138, 158}, new short[]{308, 325, 341}, new short[]{267, 223, 178}, new short[]{359, 400, 444}}, new short[]{new short[]{107, 124, 140}, new short[]{276, 292, 309}, new short[]{239, 197, 158}, new short[]{324, 362, 404}}, new short[]{new short[]{115, 133, 150}, new short[]{296, 313, 330}, new short[]{254, 210, 167}, new short[]{347, 387, 433}}, new short[]{new short[]{129, 152, 179, 152}, new short[]{210, 233, 260, 233}, new short[]{0, 43, 86, 43}, new short[]{291, 334, 377, 334}}, new short[]{new short[]{180, 210, 255, 210}, new short[]{303, 333, 379, 333}, new short[]{0, 60, 120, 60}, new short[]{427, 487, 547, 487}}, new short[]{new short[]{0, 24, 48}, new short[]{171, 192, 213}, new short[]{72, 106, 140}, new short[]{234, 265, 299}}, new short[]{new short[]{180, 210, 255, 210}, new short[]{303, 333, 379, 333}, new short[]{0, 60, 120, 60}, new short[]{427, 487, 547, 487}}};
        p = new byte[]{new byte[]{0, 0, -3, 3}, new byte[]{0, 0, -3, 3}, new byte[]{0, 0, -3, 3}, new byte[]{0, 0, -3, 3}, new byte[]{0, 0, -3, 3}, new byte[]{0, 0, 3, -4}, new byte[]{0, 0, -3, 3}, new byte[]{0, 0, 3, -4}};
        q = new byte[]{new byte[4], new byte[4], new byte[4], new byte[4], new byte[4], new byte[]{-2, 0, 7, 7}, new byte[4], new byte[]{-2, 0, 7, 7}};
        r = new byte[]{new byte[]{-12, -7, -10, -10}, new byte[]{-12, -7, -10, -10}, new byte[]{-12, -7, -10, -10}, new byte[]{-12, -7, -10, -10}, new byte[]{-12, -7, -10, -10}, new byte[]{-12, -7, -10, -10}, new byte[]{-12, -7, -10, -10}, new byte[]{-12, -7, -10, -10}};
        s = new byte[][]{new byte[]{new byte[]{0, -2, 0}, new byte[]{0, -2, 0}, new byte[]{0, -2, 2}, new byte[]{0, -2, 2}}, new byte[]{new byte[]{0, -2, 0}, new byte[]{0, -2, 0}, new byte[]{0, -2, 2}, new byte[]{0, -2, 2}}, new byte[]{new byte[]{0, -2, 0}, new byte[]{0, -2, 0}, new byte[]{0, -2, 2}, new byte[]{0, -2, 2}}, new byte[]{new byte[]{0, -2, 0}, new byte[]{0, -2, 0}, new byte[]{0, -2, 2}, new byte[]{0, -2, 2}}, new byte[]{new byte[]{0, -2, 0, -2}, new byte[]{0, -2, 0, -2}, new byte[]{0, -2, 0, -2}, new byte[]{0, -2, 0, -2}}, new byte[]{new byte[]{-3, -2, 1, -2}, new byte[]{0, -2, 1, -2}, new byte[]{0, -2, 1, -2}, new byte[]{0, -2, 1, -2}}, new byte[]{new byte[]{0, -2, 0}, new byte[]{0, -2, 0}, new byte[]{0, -2, 2}, new byte[]{0, -2, 2}}, new byte[]{new byte[]{-3, -2, 1, -2}, new byte[]{0, -2, 1, -2}, new byte[]{0, -2, 1, -2}, new byte[]{0, -2, 1, -2}}};
        Y = new byte[][]{new byte[]{new byte[3], new byte[3], new byte[]{0, -2, 0}, new byte[]{0, 2, 0}}, new byte[]{new byte[3], new byte[3], new byte[]{0, -2, 0}, new byte[]{0, 2, 0}}, new byte[]{new byte[3], new byte[3], new byte[]{-2, -2, -2}, new byte[]{2, 2, 2}}, new byte[]{new byte[3], new byte[3], new byte[]{-2, -2, -2}, new byte[]{2, 2, 2}}, new byte[]{new byte[4], new byte[4], new byte[]{-4, -4, -4, -4}, new byte[]{2, 2, 2, 2}}, new byte[]{new byte[4], new byte[4], new byte[]{-4, -4, -2, -4}, new byte[]{2, 2, 1, 2}}, new byte[]{new byte[3], new byte[3], new byte[]{0, -2, 0}, new byte[]{0, 2, 0}}, new byte[]{new byte[4], new byte[4], new byte[]{-4, -4, -2, -4}, new byte[]{2, 2, 1, 2}}};
        cB = new byte[]{new byte[]{0, 0, -2, 2}, new byte[]{0, 0, -2, 2}, new byte[]{0, 0, -2, 2}, new byte[]{0, 0, -2, 2}, new byte[]{0, 0, -2, 2}, new byte[]{0, 0, -2, 2}, new byte[]{0, 0, -2, 2}, new byte[]{0, 0, -2, 2}};
        cC = new byte[][]{new byte[]{new byte[]{18, 18, 18}, new byte[]{17, 17, 17}, new byte[]{31, 34, 33}, new byte[]{31, 34, 33}}, new byte[]{new byte[]{20, 20, 20}, new byte[]{17, 17, 17}, new byte[]{41, 44, 44}, new byte[]{41, 44, 44}}, new byte[]{new byte[]{17, 17, 17}, new byte[]{16, 16, 16}, new byte[]{37, 42, 40}, new byte[]{37, 42, 40}}, new byte[]{new byte[]{17, 17, 17}, new byte[]{17, 17, 17}, new byte[]{41, 45, 43}, new byte[]{41, 45, 43}}, new byte[]{new byte[]{23, 27, 31, 27}, new byte[]{23, 27, 31, 27}, new byte[]{43, 43, 43, 43}, new byte[]{43, 43, 43, 43}}, new byte[]{new byte[]{30, 45, 48, 45}, new byte[]{30, 45, 48, 45}, new byte[]{60, 60, 60, 60}, new byte[]{60, 60, 60, 60}}, new byte[]{new byte[]{24, 24, 24}, new byte[]{21, 21, 21}, new byte[]{34, 34, 31}, new byte[]{31, 34, 34}}, new byte[]{new byte[]{30, 45, 48, 45}, new byte[]{30, 45, 48, 45}, new byte[]{60, 60, 60, 60}, new byte[]{60, 60, 60, 60}}};
        cD = new byte[]{28, 26, 23, 27, 35, 45, 37, 45};
        dl = new byte[][]{new byte[]{new byte[]{5, 4, 0, 1, 2, 3}, new byte[]{1, 4, 2, 3, 5}, new byte[]{4, 5, 0, 1, 2, 3}, new byte[]{4, 5, 0, 1, 2, 3}}, new byte[]{new byte[]{4, 0, 1, 2, 3, 5}, new byte[]{0, 1, 4, 2, 3, 5}, new byte[]{4, 0, 1, 2, 3, 5}, new byte[]{4, 0, 1, 2, 3, 5}}};
        dp = new byte[]{2, 2, 2, 3, 3, 4, 4, 4};
        dq = 0;
        du = new byte[]{0, 1, 2, 3, 2, 1};
        dv = new byte[]{new byte[]{0, 1, 2, 0, 0, 2, 2, 2, 2}, new byte[]{0, 1, 2, 0, 0, 2, 2, 2, 2}, new byte[]{0, 1, 2, 0, 0, 0, 2, 2, 2, 2, 2}, new byte[]{0, 1, 2, 0, 0, 2, 2, 2, 2}, new byte[]{0, 1, 2, 0, 0, 2, 2, 2, 2}};
        cp = new iz[5][15][7];
        byte[] bArr4 = new byte[4];
        bArr4[0] = 2;
        byte[] bArr5 = new byte[4];
        bArr5[1] = 2;
        dw = new byte[]{bArr4, new byte[]{0, 2, 2, 0}, new byte[]{2, 0, 0, 2}, bArr5, new byte[]{0, 2, 2, 0}};
        dx = new byte[]{new byte[]{0, 0, 21, 21, 0, 0, 21, 21, 0, 0, 21, 21, 0, 0, 21, 21, 0, 0, 21, 21, 0, 0, 21, 21, 0, 0, 29, 14}, new byte[]{12, 12, 0, 0, 12, 12, 0, 0, 12, 12, 0, 0, 12, 12, 0, 0, 12, 12, 0, 0, 12, 12, 0, 0, 11, 11, 0, 0}, new byte[28], new byte[]{15, 15, 38, 0, 15, 15, 38, 0, 15, 15, 38, 0, 15, 15, 38, 0, 15, 15, 38, 0, 15, 15, 38, 0, 16, 16, 43, 0}, new byte[]{14, 14, 0, 0, 15, 15, 0, 0, 15, 15, 0, 0, 15, 15, 0, 0, 16, 16, 0, 0, 19, 19, 0, 0, 21, 21, 0, 0}};
        dy = new byte[]{new byte[]{21, 21, 11, 11, 21, 21, 11, 11, 21, 21, 11, 11, 21, 21, 11, 11, 21, 21, 11, 11, 21, 21, 11, 11, 14, 14, 5, 15}, new byte[]{19, 19, 9, 11, 19, 19, 9, 11, 19, 19, 9, 11, 19, 19, 9, 11, 20, 20, 12, 12, 19, 19, 9, 11, 20, 20, 12, 12}, new byte[]{14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 15, 15, 15, 15, 14, 14, 14, 14, 15, 15, 15, 15}, new byte[]{24, 24, 8, 15, 24, 24, 8, 15, 24, 24, 8, 15, 24, 24, 8, 15, 24, 24, 8, 15, 24, 24, 8, 15, 24, 24, 8, 15}, new byte[]{21, 21, 14, 14, 21, 21, 15, 15, 21, 21, 15, 15, 21, 21, 15, 15, 22, 22, 16, 16, 21, 21, 15, 15, 26, 26, 20, 20}};
        byte[] bArr6 = new byte[28];
        bArr6[2] = -6;
        bArr6[6] = -6;
        bArr6[10] = -6;
        bArr6[14] = -6;
        bArr6[18] = -6;
        bArr6[22] = -6;
        bArr6[24] = 6;
        bArr6[25] = 2;
        bArr6[27] = 1;
        byte[] bArr7 = new byte[28];
        bArr7[2] = -5;
        bArr7[6] = -5;
        bArr7[10] = -5;
        bArr7[14] = -5;
        bArr7[18] = -7;
        bArr7[22] = -5;
        bArr7[26] = -7;
        byte[] bArr8 = new byte[28];
        bArr8[6] = -1;
        bArr8[10] = -1;
        bArr8[14] = -1;
        bArr8[18] = -1;
        bArr8[20] = 3;
        bArr8[21] = -2;
        bArr8[22] = 1;
        bArr8[23] = 1;
        bArr8[25] = -2;
        bArr8[26] = -2;
        bArr8[27] = -2;
        dz = new byte[]{bArr6, bArr7, new byte[28], new byte[28], bArr8};
        byte[] bArr9 = new byte[28];
        bArr9[2] = 1;
        bArr9[6] = 1;
        bArr9[10] = 1;
        bArr9[14] = 1;
        bArr9[18] = 1;
        bArr9[22] = 1;
        bArr9[26] = 1;
        byte[] bArr10 = new byte[28];
        bArr10[2] = -3;
        bArr10[6] = -3;
        bArr10[10] = -3;
        bArr10[14] = -3;
        bArr10[18] = -3;
        bArr10[22] = -3;
        bArr10[26] = -3;
        dA = new byte[]{bArr9, bArr10, new byte[28], new byte[28], new byte[28]};
        dB = new byte[]{21, 40, 14, 28, 20};
        byte[] bArr11 = new byte[5];
        bArr11[1] = -1;
        dC = bArr11;
        cq = new byte[]{new byte[]{0, 0, 7, -7}};
        cr = new byte[]{new byte[]{-20, -15, -15, -15}};
        cs = new byte[]{new byte[1], new byte[1]};
        ct = new byte[]{new byte[1], new byte[1]};
        cu = new byte[]{new byte[1], new byte[1]};
        dI = new byte[]{new byte[]{7, -15, 7, -12}, new byte[]{6, -14, -4, -1}, new byte[]{-12, 3, 8, -12}, new byte[]{9, -15, 7, -10}, new byte[]{-14, -13, 7, -11}};
        dJ = new byte[]{new byte[]{-12, -8, -10, -1}, new byte[]{-12, -8, -15, -11}, new byte[]{-6, -6, -6, -6}, new byte[]{-12, -5, -19, 0}, new byte[]{-18, 3, 0, -4}};
        int[] iArr = new int[5];
        iArr[1] = 4;
        cv = new int[]{new int[5], new int[]{2, 0, 0, 3, 0}, new int[5], new int[5], iArr};
        int[] iArr2 = new int[5];
        iArr2[0] = 1;
        cw = new int[]{new int[5], new int[5], new int[5], new int[5], iArr2};
        cx = new int[]{new int[]{0, -25, 0, 25, 15}, new int[]{10, 0, -15, 10, -10}, new int[]{5, 0, 0, -35, -5}, new int[]{-20, 5, 35, 0, -10}, new int[]{80, -5, 5, 30, 0}};
        cy = new int[]{new int[]{0, -5, -15, 20, 0}, new int[]{-90, 0, -15, 40, -35}, new int[]{0, 0, 0, -5, -15}, new int[]{-20, 10, 5, 0, -10}, new int[]{-25, 0, 0, 20, 0}};
        cA = new byte[]{19, 20, 22, 23, 24, 25, 27};
    }

    public final boolean s() {
        return u() > 42 * acv.s.t.e;
    }

    public final int u() {
        int size = bv.size() + sc.g.size();
        int i = 0;
        for (int i2 = 1; i2 < this.br.length; i2++) {
            if (this.br[i2] > 0) {
                i++;
            }
        }
        return size + i + sc.i.size();
    }

    public final byte v() {
        return bu[this.aP];
    }

    public final String w() {
        String string = "";
        long jCurrentTimeMillis = (bP * 60000) - (System.currentTimeMillis() - this.bO);
        if (jCurrentTimeMillis > 0) {
            long j2 = jCurrentTimeMillis / 3600000;
            long j3 = ((jCurrentTimeMillis % 3600000) / 1000) / 60;
            string = new StringBuffer(String.valueOf(j2)).append(" : ").append(j3).toString();
            if (j2 == 0 && j3 == 0) {
                string = "";
            }
        }
        return string;
    }

    public static int z() {
        int i = 0;
        for (int i2 = 0; i2 < sc.f.size(); i2++) {
            dq dqVar = (dq) sc.f.elementAt(i2);
            if ((dqVar.b > 7 && dqVar.b < 12) || dqVar.b == 158 || dqVar.b == 157) {
                i++;
            }
        }
        return i;
    }

    public static int A() {
        int i = 0;
        for (int i2 = 0; i2 < sc.f.size(); i2++) {
            if (((dq) sc.f.elementAt(i2)).b < 5) {
                i++;
            }
        }
        return i;
    }

    public static boolean B() {
        for (int i = 0; i < sc.g.size(); i++) {
            gz gzVar = (gz) sc.g.elementAt(i);
            if ((gzVar.a > 7 && gzVar.a < 12) || gzVar.a == 66 || gzVar.a == 245 || gzVar.a == 158 || gzVar.a == 157) {
                return true;
            }
        }
        return false;
    }

    public static boolean C() {
        for (int i = 0; i < sc.f.size(); i++) {
            dq dqVar = (dq) sc.f.elementAt(i);
            if ((dqVar.b > 7 && dqVar.b < 12) || dqVar.b == 158 || dqVar.b == 66 || dqVar.b == 245 || dqVar.b == 157) {
                return true;
            }
            if (dqVar.b >= 12 && dqVar.b <= 66) {
                return true;
            }
        }
        return false;
    }

    public static int a(Vector vector, ql qlVar) {
        for (int i = 0; i < vector.size(); i++) {
            if ((vector.elementAt(i) instanceof ql) && ((ql) vector.elementAt(i)).i == qlVar.i) {
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.vh
    public final void t() {
        this.cW = (byte) 3;
    }

    public hw() {
        this.ch = 0L;
        this.cG = (byte) 0;
        this.I = cc;
        this.b = (byte) 0;
        this.cN = (short) 32;
        this.cO = (short) 40;
        this.v = 1;
        this.t = 1;
        this.D = (short) ap.W.nextInt(4);
        this.ch = System.currentTimeMillis();
        this.dd = false;
    }

    @Override // defpackage.vh
    public final String a() {
        return this.an == null ? "" : this.an;
    }

    @Override // defpackage.vh
    public void a(Graphics graphics, int i, int i2) {
        graphics.translate((-this.cL) + i + 2, ((-this.cM) + 20) - 10);
        if (this.aK != -1) {
            yi.c(2, this.aK).a(graphics, this.cL, (short) (this.cM + (this.aJ != -1 ? (short) 5 : (short) 0)), (int) this.D, (int) this.O);
        }
        if (this.aJ != -1) {
            yi.c(3, this.aJ).a(graphics, this.cL, this.cM, (int) this.D, (int) this.O);
        }
    }

    public void b(short s2, short s3) {
        if (i()) {
            this.aw = s2;
            this.ax = s3;
            if (this.cL != s2 || this.cM != s3) {
                this.cW = (byte) 1;
                return;
            }
            this.cd = System.currentTimeMillis();
            if (this.cW == 2 || this.cW == 3) {
                return;
            }
            this.cW = (byte) 0;
        }
    }

    private void Q() {
        for (int i = 0; i < this.df.size(); i++) {
            zx zxVar = (zx) this.df.elementAt(i);
            zxVar.a();
            if (zxVar.i) {
                this.bD[i] = -1;
                this.bE[i] = -1;
                this.df.removeElementAt(i);
            } else {
                zxVar.a(this.cL, zxVar.b() ? this.cM - 12 : this.cM);
            }
        }
    }

    public final void c(int i) {
        for (int i2 = 0; i2 < this.df.size(); i2++) {
            if (((zx) this.df.elementAt(i2)).g == i) {
                this.df.removeElementAt(i2);
                return;
            }
        }
    }

    public final boolean d(int i) {
        for (int i2 = 0; i2 < this.df.size(); i2++) {
            if (((zx) this.df.elementAt(i2)).g == i) {
                return true;
            }
        }
        return false;
    }

    public final int[] D() {
        return new int[]{this.bQ, 59 - ((((int) (System.currentTimeMillis() - this.bN)) / 1000) % 60)};
    }

    @Override // defpackage.vh
    public final void E() {
        this.v = 0;
        this.dh = 0L;
        this.di = (short) 0;
        this.X = (short) 36;
        this.cW = (byte) 3;
        this.dg = (short) 0;
        this.V.removeAllElements();
        this.R.removeAllElements();
    }

    @Override // defpackage.ap
    public final void c_() {
        if (System.currentTimeMillis() - this.dh < this.di * 1000 || this.di <= 0) {
            return;
        }
        this.v -= this.dg;
        this.X = (short) (this.X - this.di);
        this.dh = System.currentTimeMillis();
        if (this.X == 0) {
            this.di = (short) 0;
            this.X = (short) 36;
        }
        if (this.v > 0 || this.cW == 3) {
            return;
        }
        this.v = 1;
        this.dg = (short) 0;
        this.di = (short) 0;
        this.X = (short) 36;
    }

    @Override // defpackage.ap
    public final byte n() {
        if (ls.m) {
            return (byte) -1;
        }
        return this.cl;
    }

    private static gw b(short s2) {
        if (s2 == -1) {
            return null;
        }
        gw gwVar = (gw) m.get(new StringBuffer(String.valueOf((int) s2)).toString());
        gw gwVar2 = gwVar;
        if (gwVar == null) {
            gwVar2 = new gw(s2);
            m.put(new StringBuffer(String.valueOf((int) s2)).toString(), gwVar2);
            gwVar2.d = (int) (System.currentTimeMillis() / 1000);
        } else {
            gwVar2.d = System.currentTimeMillis();
        }
        return gwVar2;
    }

    public static void F() {
        Enumeration enumerationKeys = m.keys();
        while (enumerationKeys.hasMoreElements()) {
            String str = (String) enumerationKeys.nextElement();
            if ((System.currentTimeMillis() - ((gw) m.get(str)).d) / 1000 > 200) {
                m.remove(str);
            }
        }
    }

    @Override // defpackage.ap, defpackage.vh
    public void b() throws NumberFormatException, IOException {
        short s2;
        gw gwVarB;
        if (this.cH == 32001) {
            return;
        }
        if (this.T != null) {
            for (int i = 0; i < this.T.size(); i++) {
                acc accVar = (acc) this.T.elementAt(i);
                accVar.b();
                if (accVar.i()) {
                    this.T.removeElementAt(i);
                    if (accVar.e < 2000000000) {
                        abj abjVar = acv.s;
                        String string = new StringBuffer("-").append(accVar.e).toString();
                        s2 = this.cL;
                        abjVar.a(string, 0, s2, (this.cM + this.H) - 15, 1, -2);
                    }
                }
            }
        }
        if (this.U != null) {
            for (int i2 = 0; i2 < this.U.size(); i2++) {
                acc accVar2 = (acc) this.U.elementAt(i2);
                accVar2.b();
                if (accVar2.i()) {
                    this.U.removeElementAt(i2);
                    if (accVar2.e < 2000000000) {
                        abj abjVar2 = acv.s;
                        String string2 = new StringBuffer("-").append(accVar2.e).toString();
                        s2 = this.cL;
                        abjVar2.a(string2, 0, s2, (this.cM + this.H) - 15, 1, -2);
                    }
                }
            }
        }
        if (!this.S) {
            if (this.cn != null) {
                this.cn.a();
            }
            if (this.bS != null) {
                this.bS.a();
            }
            if (this.cX && System.currentTimeMillis() > this.da) {
                this.cX = false;
            }
            if (System.currentTimeMillis() - this.ch > 10000) {
                int i3 = (this.aI == -1 || this.aH == -1) ? 0 : this.aK == -1 ? 2 : 1;
                int i4 = i3;
                if (i3 != 1) {
                    if (this.cH == acv.s.t.cH) {
                        go.a().f();
                    } else if (abj.aT == 1) {
                        go.a().b(this.cH);
                        new StringBuffer(String.valueOf(i4)).append(" GUI THONG TIN REQUEST CHAR ").append(a()).append(" >> ").append((int) this.cH).toString();
                    }
                    this.ch = System.currentTimeMillis();
                }
            }
            c_();
            if (this.bQ >= 0) {
                this.bQ = this.cg - (((int) (System.currentTimeMillis() - this.bN)) / 60000);
            }
            if (this.bC > 0) {
                this.bC--;
                return;
            }
            boolean z = false;
            if (this.cH == acv.s.t.cH) {
                if (abj.az && abj.at == 1 && System.currentTimeMillis() - this.ci < 0) {
                    this.ci = System.currentTimeMillis() + 30000;
                    z = true;
                }
                if (z && acv.s.t.s == null && abj.aG <= 0 && (Math.abs(this.cL - this.ah) > 120 || Math.abs(this.cM - this.ai) > 120)) {
                    acv.s.d(this.ah, this.ai);
                }
            }
        }
        super.b();
        if (this.u > 0) {
            this.u--;
            if (this.u == 0) {
                if (this.t < 0) {
                    this.t = 0;
                }
                this.v = this.t;
            }
        }
        if (this.cW != 3 && this.t <= 0 && this.K != 0) {
            this.cW = (byte) 3;
            this.av = (short) 0;
            acv.s.a(this.cL, this.cM);
        }
        if (this.bU) {
            if (this.bT != null) {
                this.bT.a();
            }
            if ((System.currentTimeMillis() / 1000) - this.cj > 0) {
                this.bT = null;
            }
            if (this.bV != null) {
                this.bV.a();
                this.bV.k = this.D;
                this.bV.j = this.cW;
            }
        }
        switch (this.cW) {
            case 0:
                if (this.cG == 0 && System.currentTimeMillis() - this.cd > 300000 && acv.s.t != null && this.cH != acv.s.t.cH) {
                    this.cF = true;
                }
                if (this.cH == acv.s.t.cH && abj.aA) {
                    abj.az = abj.aA;
                }
                this.av = (short) (this.av + 1);
                if (n() == -1 || this.cm == 0) {
                    if (this.av >= j.length) {
                        this.av = (short) 0;
                    }
                    this.O = j[this.av];
                    this.ay = this.O;
                    this.n = 0;
                } else {
                    if (this.av >= (H() > -1 ? k.length : l.length)) {
                        this.av = (short) 0;
                    }
                    if (n() == -1 || ko.b == null) {
                        this.O = l[this.av];
                    } else if (this.av % 3 == 0) {
                        this.n = (this.n + 1) % (this.cm == 1 ? 4 : 3);
                    }
                }
                if (this.O > 3) {
                    this.O = (byte) 0;
                }
                this.dn = this.O;
                break;
            case 1:
                this.av = (short) (this.av + 1);
                if (this.av >= (n() > -1 ? k.length : l.length)) {
                    this.av = (short) 0;
                }
                if (n() == -1 || ko.b == null) {
                    this.O = l[this.av];
                } else if (this.av % 3 == 0) {
                    this.n = (this.n + 1) % (this.cm == 1 ? 4 : 3);
                }
                boolean z2 = false;
                boolean z3 = false;
                int iA = acv.a(this.cL - this.aw);
                int iA2 = acv.a(this.cM - this.ax);
                int i5 = this.I;
                if (iA > 100 || iA2 > 100) {
                    i5 = this.I + 4;
                } else if (iA > 70 || iA2 > 70) {
                    i5 = this.I + 3;
                } else if (iA > 50 || iA2 > 50) {
                    i5 = this.I + 2;
                } else if (iA > 30 || iA2 > 30) {
                    i5 = this.I + 1;
                }
                if (iA < i5) {
                    this.cL = this.aw;
                    z2 = true;
                }
                if (iA2 < i5) {
                    this.cM = this.ax;
                    z3 = true;
                }
                if (!z2 || !z3) {
                    if (this.cL < this.aw) {
                        this.cL = (short) (this.cL + i5);
                        this.D = (short) 3;
                    } else if (this.cL > this.aw) {
                        this.cL = (short) (this.cL - i5);
                        this.D = (short) 2;
                    } else if (this.cM > this.ax) {
                        this.cM = (short) (this.cM - i5);
                        this.D = (short) 1;
                    } else if (this.cM < this.ax) {
                        this.cM = (short) (this.cM + i5);
                        this.D = (short) 0;
                    }
                    if (this.O > 3) {
                        this.O = (byte) 0;
                    }
                    this.ay = this.O;
                    if (this.cH == acv.s.t.cH) {
                        abj.az = false;
                    }
                    if (this.bc != -1) {
                        this.f1do++;
                        if (this.f1do > dp.length - 1) {
                            this.f1do = 0;
                        }
                        this.dn = dp[this.f1do];
                        break;
                    }
                } else {
                    this.av = (short) 0;
                    this.cW = (byte) 0;
                    this.aj = true;
                    this.cd = System.currentTimeMillis();
                    break;
                }
                break;
            case 2:
                if (this.ag != null) {
                    this.ag.a(this);
                    break;
                }
                break;
            case 3:
                if (this.v > 0 && this.t > 0) {
                    this.cW = (byte) 0;
                }
                this.av = (short) (this.av + 1);
                if (this.av == 40 && this.cH == acv.s.t.cH) {
                    acv.x.a = false;
                    this.bQ = -1;
                    this.cn = null;
                }
                this.bU = false;
                this.bV = null;
                break;
            case 4:
                if (this.cf) {
                    short s3 = s2;
                    if (System.currentTimeMillis() - this.as > 10000) {
                        G();
                        go.a().j();
                        this.cf = false;
                    }
                    this.ds = (int) (s3 / 1000);
                    this.ds = (this.ds << 5) / 10;
                    if (this.ds > 32) {
                        this.ds = 32;
                        break;
                    }
                }
                break;
        }
        if (acv.l % 5 == 0 && this.bc != -1 && (gwVarB = b(this.bc)) != null) {
            int size = gwVarB.a.size() / 21;
            int i6 = size;
            if (size == 0) {
                i6 = 1;
            }
            this.dm = (byte) ((this.dm + 1) % i6);
        }
        Q();
        super.b();
    }

    private boolean R() {
        return (this.bV == null || xe.d[this.bV.i] == null) ? false : true;
    }

    public final void G() {
        this.df.removeAllElements();
        for (int i = 0; i < this.bD.length; i++) {
            this.bD[i] = -1;
            this.bE[i] = 0;
            this.bF[i] = 0;
        }
    }

    private void d(Graphics graphics) {
        for (int i = 0; i < this.df.size(); i++) {
            ((zx) this.df.elementAt(i)).a(graphics);
        }
    }

    private int i(int i) {
        short s2 = -1;
        if (!R()) {
            if (i == 1) {
                if (this.aH != -1) {
                    s2 = this.aH;
                    if (this.bX[2] != -1) {
                        s2 = this.bX[2];
                    }
                }
            } else if (i == 0) {
                byte bN = n();
                if (this.aI != -1 && bN == -1) {
                    s2 = this.aI;
                    if (this.bX[3] != -1) {
                        s2 = this.bX[3];
                    }
                }
            } else if (i == 2) {
                if (this.aK != -1) {
                    s2 = this.aK;
                    if (this.bX[0] != -1) {
                        s2 = this.bX[0];
                    }
                }
            } else if (i == 3) {
                if (this.bX[1] != -1) {
                    this.aJ = this.bX[1];
                }
                if (this.aJ != -1) {
                    s2 = this.aJ;
                    if (this.bX[1] != -1) {
                        s2 = this.bX[1];
                    }
                }
            } else if (i == 4 && this.aL > -1) {
                s2 = this.aL;
            }
        }
        return s2;
    }

    private int T() {
        int i = 0;
        if (this.bc != -1) {
            return W();
        }
        byte bN = n();
        if (bN != -1) {
            i = this.x + r[bN][0];
        }
        return i;
    }

    private int b(int i, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7 = 0;
        if (this.bc != -1) {
            return W();
        }
        byte bN = n();
        switch (i) {
            case 0:
                i7 = this.x + this.H;
                break;
            case 1:
                if (bN <= -1) {
                    i7 = this.x + this.H;
                    break;
                } else {
                    if (i3 != 0 && i2 < 2) {
                        i4 = this.x;
                        i5 = (r[bN][i2] - (i2 == 1 ? (byte) 5 : (byte) 0)) + s[bN][i2][this.n];
                    } else {
                        i4 = this.x;
                        i5 = r[bN][i2] + s[bN][i2][this.n];
                    }
                    i7 = i4 + i5 + this.H;
                    break;
                }
                break;
            case 2:
                int i8 = this.x;
                if (bN != -1) {
                    i6 = (r[bN][i2] - ((i2 == 1 && this.cm == 1) ? (byte) 5 : (byte) 0)) + s[bN][i2][this.n];
                } else {
                    i6 = 0;
                }
                i7 = i8 + i6 + this.H;
                break;
            case 3:
                i7 = ((this.x + (bN != -1 ? r[bN][i2] + s[bN][i2][this.n] : 0)) - ((i2 == 1 && this.cm == 1) ? 5 : 0)) + this.H;
                break;
            case 4:
                i4 = this.x;
                i5 = bN != -1 ? r[bN][i2] + s[bN][i2][this.n] : 0;
                i7 = i4 + i5 + this.H;
                break;
        }
        return i7;
    }

    private int U() {
        if (this.c != -1) {
            return cq[this.c][this.D];
        }
        return 0;
    }

    private int c(int i, int i2) {
        byte b;
        byte b2 = 0;
        if (this.bc != -1) {
            return U();
        }
        byte bN = n();
        switch (i) {
            case 1:
                if (bN > -1 && i2 > 1) {
                    b = Y[bN][i2][this.n];
                    b2 = b;
                    break;
                }
                break;
            case 2:
                b2 = bN != -1 ? Y[bN][i2][this.n] : (byte) 0;
                break;
            case 3:
                b2 = bN != -1 ? Y[bN][i2][this.n] : (byte) 0;
                break;
            case 4:
                b = bN != -1 ? Y[bN][i2][this.n] : (byte) 0;
                b2 = b;
                break;
        }
        return b2;
    }

    private int V() {
        return this.D == 0 ? this.dn + (this.dm * 21) : this.D == 1 ? this.dn + 7 + (this.dm * 21) : this.dn + 14 + (this.dm * 21);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v302 */
    /* JADX WARN: Type inference failed for: r12v0, types: [ap, hw, vh] */
    @Override // defpackage.ap, defpackage.vh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(javax.microedition.lcdui.Graphics r13) {
        /*
            Method dump skipped, instructions count: 2961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw.a(javax.microedition.lcdui.Graphics):void");
    }

    public final void c(Graphics graphics) throws IOException {
        int i;
        if (!this.S) {
            byte bN = n();
            if (ko.b == null) {
                bN = -1;
            }
            if (this.bS != null) {
                this.bS.d = this.cL;
                this.bS.e = this.cM;
                if (!R() && bN != -1) {
                    this.bS.d += cB[bN][this.D];
                    this.bS.e -= this.cm == 0 ? 3 : -6;
                }
                this.bS.a(graphics);
            }
            if (this.cW == 3) {
                graphics.drawImage(yi.u, this.cL - 10, (this.cM - 27) + this.H, 0);
                if (acv.l % 20 == 17 || acv.l % 20 == 13) {
                    return;
                }
                graphics.drawImage(yi.v, this.cL - 4, (this.cM - 19) + this.H, 0);
                return;
            }
            boolean z = (this.D == 0 || this.D == 2 || this.D == 3) && this.O < 4;
            byte b = 0;
            byte b2 = 0;
            if (!R() && bN != -1) {
                this.x = 0;
                if (this.cm == 1) {
                    b = new byte[]{-1, -1, -5, -1}[this.n];
                    b2 = new byte[]{-1, -2, -3, -2}[this.n];
                }
            }
            if (!R() && z) {
                b(graphics, b2);
            }
            if (!R() && this.aI != -1 && bN == -1) {
                short s2 = this.aI;
                if (this.bX[3] != -1) {
                    s2 = this.bX[3];
                }
                yi.c(0, s2).a(graphics, this.cL, this.cM + this.x + this.H, this.D, this.O);
            }
            if (!R() && this.aH != -1) {
                short s3 = this.aH;
                if (this.bX[2] != -1) {
                    s3 = this.bX[2];
                }
                if (bN != -1) {
                    if (this.D < 2 && this.cm == 0) {
                        yi.c(1, s3).a(graphics, this.cL, b + this.cM + this.x + r[bN][this.D] + s[bN][this.D][this.n] + this.H, this.D, this.O);
                    }
                    graphics.drawImage(yi.j, this.cL + cB[bN][this.D], this.cM - (this.cm == 0 ? (short) 3 : (short) -6), 3);
                    if (ko.b.size() > 0) {
                        graphics.drawRegion((Image) ko.b.elementAt(this.ck), o[bN][this.D][this.n], 0, cC[bN][this.D][this.n], cD[bN], 0, this.cL + p[bN][this.D], this.cM + q[bN][this.D] + this.H, 33);
                    }
                    if (this.D > 1 && this.cm == 0) {
                        graphics.drawImage(yi.B[this.D - 2], (this.cL - (this.D == 2 ? (short) -2 : (short) 1)) + Y[bN][this.D][this.n], (this.cM - 10) + s[bN][this.D][this.n] + this.H, 3);
                    }
                    if (this.D > 1 && this.cm == 0) {
                        yi.c(1, s3).a(graphics, this.cL + Y[bN][this.D][this.n], b + this.cM + this.x + r[bN][this.D] + s[bN][this.D][this.n] + this.H, this.D, this.O);
                    } else if (this.cm == 1) {
                        if (this.D < 2) {
                            yi.c(1, s3).a(graphics, this.cL, b + this.cM + this.x + (r[bN][this.D] - ((this.D == 1 && this.cm == 1) ? (byte) 5 : (byte) 0)) + s[bN][this.D][this.n] + this.H, this.D, this.O);
                        } else {
                            yi.c(1, s3).a(graphics, this.cL + Y[bN][this.D][this.n], b + this.cM + this.x + r[bN][this.D] + s[bN][this.D][this.n] + this.H, this.D, this.O);
                        }
                    }
                } else if (!R()) {
                    yi.c(1, s3).a(graphics, this.cL, b + this.cM + this.x + this.H, this.D, this.O);
                }
            }
            if (!R() && this.aK != -1) {
                short s4 = this.aK;
                if (this.bX[0] != -1) {
                    s4 = this.bX[0];
                }
                br brVarC = yi.c(2, s4);
                int i2 = this.cL + (bN != -1 ? Y[bN][this.D][this.n] : (byte) 0);
                int i3 = b + this.cM + this.x;
                if (bN != -1) {
                    i = (r[bN][this.D] - ((this.D == 1 && this.cm == 1) ? (byte) 5 : (byte) 0)) + s[bN][this.D][this.n];
                } else {
                    i = 0;
                }
                brVarC.a(graphics, i2, i3 + i + this.H, this.D, this.O);
            }
            if (!R()) {
                if (this.bX[1] != -1) {
                    this.aJ = this.bX[1];
                }
                if (this.aJ != -1) {
                    short s5 = this.aJ;
                    if (this.bX[1] != -1) {
                        s5 = this.bX[1];
                    }
                    if ((this.bX[0] == 26 && this.bX[1] == 50) || this.bX[0] != 26) {
                        yi.c(3, s5).a(graphics, this.cL + (bN != -1 ? Y[bN][this.D][this.n] : (byte) 0), b + this.cM + this.x + (bN != -1 ? r[bN][this.D] + s[bN][this.D][this.n] : 0) + this.H, this.D, this.O);
                    }
                }
            }
            if (!R() && !z) {
                b(graphics, b2);
            }
            if (R() && this.bV != null) {
                this.bV.a(graphics, this.cL, this.cM + this.x + this.H);
                graphics.drawImage(yi.j, this.cL, this.cM - 2, 3);
            }
            if (this.bU && this.bT != null) {
                this.bT.d = this.cL;
                this.bT.e = this.cM;
                this.bT.a(graphics);
            }
            if (this.cf) {
                graphics.setColor(0);
                graphics.fillRect(this.cL - 16, this.cM - 46, 32, 4);
                graphics.setColor(1165236);
                graphics.fillRect(this.cL - 16, this.cM - 46, this.ds, 4);
                graphics.setColor(3363085);
                graphics.drawRect(this.cL - 16, this.cM - 46, 32, 4);
            }
            d(graphics);
        }
        super.a(graphics);
        if (this.cn == null || this.S) {
            return;
        }
        this.cn.a(graphics);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vh
    public final void a_(Graphics graphics) {
        if (ls.m) {
            return;
        }
        if (this.an != null && acv.s.s != 2) {
            int i = -((n() == -1 || ko.b == null) ? 2 : 10);
            short s2 = 0;
            if (this.bc != -1) {
                i = cr[0][this.D];
            }
            if (this.cI != -1) {
                s2 = 8;
                dh dhVarA = ko.a((short) (this.cI + 1000));
                int width = 0;
                if (dhVarA != null) {
                    if (!dhVarA.c) {
                        graphics.drawImage(dhVarA.a, (this.cL - (this.az / 2)) - 6, ((this.cM - this.cN) - 6) + i, 3);
                        width = dhVarA.a.getWidth();
                    }
                    if (this.af >= 0 && this.af < 3) {
                        int[] iArr = {new int[]{16450576, 14548228}, new int[]{14548228, 16450576}, new int[]{1049853, 16450576}};
                        yi.a(graphics, ((this.cL - (this.az / 2)) - (width / 2)) - 8, ((((this.cM - this.cN) - 6) + i) - (width / 2)) - 1, width + 2, width + 2, dq, iArr[this.af][0], iArr[this.af][1]);
                        int i2 = dq + 3;
                        dq = i2;
                        if (i2 > 46) {
                            dq = 0;
                        }
                    }
                } else if (this.af >= 0 && this.af < 3) {
                    int[] iArr2 = {new int[]{16450576, 14548228}, new int[]{14548228, 16450576}, new int[]{1049853, 16450576}};
                    yi.a(graphics, (this.cL - (this.az / 2)) - 8, (((this.cM - this.cN) - 6) + i) - 1, 10, 10, dq, iArr2[this.af][0], iArr2[this.af][1]);
                    int i3 = dq + 3;
                    dq = i3;
                    if (i3 > 46) {
                        dq = 0;
                    }
                }
            }
            if (this.cT > -1 && this.Q == -1 && ((this.cT != this.cU || this.cH == acv.s.t.cH) && (this.cT != this.cU || this.cH == acv.s.t.cH))) {
                graphics.drawRegion(yi.O, 0, this.cT * 11, 11, 11, 0, this.cL + (this.az / 2) + 9, ((this.cM - this.cN) - 12) + i, 20);
            }
            if (this.cH == acv.s.t.cH || this.cT == acv.s.t.cT || this.Q != -1) {
                d.g.a(graphics, this.an, this.cL + s2, ((this.cM - 40) + i) - this.co, 2);
            } else {
                d.i[4].a(graphics, this.an, this.cL + s2, ((this.cM - 43) + i) - this.co, 2);
            }
            short s3 = 0;
            short s4 = 0;
            if (this.bK) {
                s4 = 5;
            }
            if (this.cS > 0) {
                s3 = -5;
                graphics.drawRegion(aa, 0, (this.cS - 14) * 10, 11, 10, 0, this.cL + s4, (this.cM - 41) + i, 33);
            } else if (this.cR > 0 || this.cZ) {
                s3 = -5;
                graphics.drawRegion(aa, 0, 50, 11, 10, 0, this.cL + s4, (this.cM - 41) + i, 33);
            }
            if (this.bK) {
                yi.K.a(this.dr / 5, this.cL + s3, ((this.cM - 41) + i) - 2, 0, 33, graphics);
            }
            this.dr = (byte) (this.dr + 1);
            if (this.dr >= 10) {
                this.dr = (byte) 0;
            }
        }
        super.a_(graphics);
    }

    private int W() {
        if (this.c != -1) {
            return cr[this.c][this.D];
        }
        return 0;
    }

    private int X() {
        return this.D == 0 ? this.O + (this.dE * 18) : this.D == 1 ? (this.D * 6) + this.O + (this.dE * 18) : this.O + 12 + (this.dE * 18);
    }

    private int Y() {
        return this.D == 0 ? this.O + (this.dF * 18) : this.D == 1 ? (this.D * 6) + this.O + (this.dF * 18) : this.O + 12 + (this.dF * 18);
    }

    private int Z() {
        return this.D == 0 ? this.O + (this.dG * 18) : this.D == 1 ? (this.D * 6) + this.O + (this.dG * 18) : this.O + 12 + (this.dG * 18);
    }

    private int aa() {
        return this.D == 0 ? this.O + (this.dD * 18) : this.D == 1 ? (this.D * 6) + this.O + (this.dD * 18) : this.O + 12 + (this.dD * 18);
    }

    private int ab() {
        return this.D == 0 ? this.O + (this.dH * 18) : this.D == 1 ? (this.D * 6) + this.O + (this.dH * 18) : this.O + 12 + (this.dH * 18);
    }

    private void a(Graphics graphics, int i) {
        gw gwVarB = b(this.e);
        if (gwVarB != null && acv.l % 6 == 0) {
            int size = gwVarB.a.size() / 18;
            int i2 = size;
            if (size == 0) {
                i2 = 1;
            }
            this.dE = (byte) ((this.dE + 1) % i2);
        }
        if (gwVarB != null) {
            gwVarB.b(graphics, this.cL + (this.bc != -1 ? 0 : c(1, this.D)) + U(), this.cM + (this.bc != -1 ? 0 : b(1, this.D, this.cm)) + W() + i, X(), this.D == 3 ? 2 : 0);
            gwVarB.a(graphics, this.cL + (this.bc != -1 ? 0 : c(1, this.D)) + U(), this.cM + (this.bc != -1 ? 0 : b(1, this.D, this.cm)) + W() + i, X(), this.D == 3 ? 2 : 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [int] */
    private void b(Graphics graphics, int i) {
        short s2;
        if (this.i != -1) {
            byte bN = n();
            if (ko.b == null) {
                bN = -1;
            }
            gw gwVarB = b(this.i);
            if (gwVarB != null && acv.l % 5 == 0) {
                int size = gwVarB.a.size() / 18;
                int i2 = size;
                if (size == 0) {
                    i2 = 1;
                }
                this.dH = (byte) ((this.dH + 1) % i2);
            }
            if (gwVarB != null) {
                gwVarB.b(graphics, this.cL + (bN != -1 ? Y[bN][this.D][this.n] : (byte) 0) + U(), this.cM + (bN != -1 ? r[bN][this.D] : (byte) 0) + W() + i, ab(), this.D == 3 ? 2 : 0);
                gwVarB.a(graphics, this.cL + (bN != -1 ? Y[bN][this.D][this.n] : (byte) 0) + U(), this.cM + (bN != -1 ? r[bN][this.D] : (byte) 0) + W() + i, ab(), this.D == 3 ? 2 : 0);
                return;
            }
            return;
        }
        int i3 = this.bo - 3;
        int i4 = i3;
        if (i3 < 0 || i4 >= 5) {
            return;
        }
        byte bN2 = n();
        if (ko.b == null) {
            bN2 = -1;
        }
        byte b = this.aP;
        byte b2 = this.bp;
        if (this.bX[4] > -1) {
            i4 = 1;
            b2 = 0;
            b = 1;
        }
        if (this.bL) {
            b = 3;
            b2 = 0;
            i4 = 3;
        }
        byte b3 = dv[b][this.a];
        if (this.cW != 2) {
            b3 = 0;
        }
        if (this.ay < 0 || i4 < 0) {
            return;
        }
        ga gaVar = yi.Q[i4][b3];
        ga gaVar2 = gaVar;
        if (gaVar == null) {
            yi.b(i4, b3);
            return;
        }
        short s3 = this.bn;
        if (this.bX[4] > -1 && !this.bL) {
            s3 = this.bX[4];
        }
        if (this.bL) {
            s3 = 0;
        }
        if (this.cW != 2) {
            if (this.ay > 1) {
                this.ay = (short) 0;
            }
            if (this.ay < 0) {
                this.ay = (short) 0;
            }
            if (s3 != -1 && yi.b(b, s3, b2) != null) {
                iz izVarB = yi.b(b, s3, b2);
                if (this.bX[4] > -1 && !this.bL) {
                    s3 = 4;
                }
                graphics.drawRegion(izVarB.a, dx[b][this.D + (s3 << 2)], 0, dy[b][this.D + (s3 << 2)], dB[b], dw[b][this.D], this.cL + dz[b][this.D + (s3 << 2)] + gaVar2.c[this.D][this.ay] + (bN2 != -1 ? Y[bN2][this.D][this.n] : (byte) 0) + U(), (((((((i + this.cM) + dA[b][this.D + (s3 << 2)]) + gaVar2.d[this.D][this.ay]) + ((this.D == 2 && this.ay == 1) ? dC[b] : (byte) 0)) + this.x) + (bN2 != -1 ? r[bN2][this.D] : (byte) 0)) - ((this.D == 1 && this.cm == 1) ? 5 : 0)) + this.H + W(), 0);
            }
        } else {
            if (!this.bL) {
                int i5 = this.bo - 3;
                byte b4 = dv[b][this.a];
                b = this.aP;
                ga gaVar3 = yi.Q[i5][b4];
                gaVar2 = gaVar3;
                if (gaVar3 == null) {
                    yi.b(i5, b4);
                    return;
                }
            }
            if (this.ay < gaVar2.a[this.D].length && gaVar2.g != null) {
                graphics.drawRegion(gaVar2.g, gaVar2.a[this.D][this.ay], gaVar2.b[this.D][this.ay], gaVar2.e[this.D][this.ay], gaVar2.f[this.D][this.ay], 0, this.cL + gaVar2.c[this.D][this.ay] + (bN2 != -1 ? Y[bN2][this.D][this.n] : (byte) 0), i + this.cM + gaVar2.d[this.D][this.ay] + this.x + (bN2 != -1 ? r[bN2][this.D] : (byte) 0) + this.H, 0);
            }
        }
        if (this.cW == 0 || this.cW == 1 || this.cW == 4) {
            for (int i6 = 0; i6 < this.aU.size(); i6++) {
                yc ycVarB = yi.b((int) ((ql) this.aU.elementAt(i6)).r);
                if (ycVarB.c == 3 || ycVarB.c == 4 || ycVarB.c == 5 || ycVarB.c == 6 || ycVarB.c == 7) {
                    s2 = ycVarB.d;
                    break;
                }
            }
            s2 = -1;
            short s4 = s2;
            if (acv.l % 2 == 0) {
                this.dt = (this.dt + 1) % du.length;
            }
            if (s4 > 1) {
                int i7 = s4 - 1;
                int i8 = i7;
                if (i7 > 3) {
                    i8 = 3;
                }
                ga gaVar4 = gaVar2;
                byte b5 = b;
                graphics.drawRegion(ab, 0, (i8 * 28) + (du[this.dt] * 7), 7, 7, 0, this.cL + dI[b5][this.D], 5 + this.cM + ((n() == -1 || ko.b == null) ? 9 : 0) + gaVar4.d[this.D][this.ay] + dJ[b5][this.D] + this.H, 0);
            }
        }
    }

    public final void a(Graphics graphics, short s2, short s3) {
        dh dhVarA;
        dh dhVarA2;
        short s4 = this.aI;
        short s5 = this.aH;
        short s6 = this.aK;
        short s7 = this.aJ;
        short s8 = this.aL;
        if (this.bX[0] != -1) {
            s6 = this.bX[0];
        }
        if (this.bX[1] != -1) {
            s7 = this.bX[1];
        }
        if (this.bX[2] != -1) {
            s5 = this.bX[2];
        }
        if (this.bX[3] != -1) {
            s4 = this.bX[3];
        }
        if (s8 != -1) {
            if (this.bl == -1) {
                yi.c(4, s8).a(graphics, s2, s3);
            } else {
                dh dhVarA3 = ko.a(this.bl);
                if (dhVarA3 != null && dhVarA3.a != null) {
                    if (acv.l % 5 == 0) {
                        this.dK = (byte) ((this.dK + 1) % this.bi);
                    }
                    graphics.drawRegion(dhVarA3.a, 0, (dhVarA3.a.getHeight() / this.bi) * this.dK, dhVarA3.a.getWidth(), dhVarA3.a.getHeight() / this.bi, 0, s2 + ct[0][this.bg], s3 + ct[1][this.bg], 0);
                }
            }
        }
        if (s4 != -1 && this.bm == -1) {
            yi.c(0, s4).a(graphics, s2, s3);
        }
        if (s5 != -1 && this.bm == -1) {
            yi.c(1, s5).a(graphics, s2, s3);
        }
        if (s6 != -1 && this.bm == -1) {
            yi.c(2, s6).a(graphics, s2, s3);
        }
        if (s7 != -1 && this.bm == -1) {
            yi.c(3, s7).a(graphics, s2, s3);
        }
        if (this.bm != -1 && (dhVarA2 = ko.a(this.bm)) != null && dhVarA2.a != null) {
            if (acv.l % 5 == 0) {
                this.dM = (byte) ((this.dM + 1) % this.bj);
            }
            graphics.drawRegion(dhVarA2.a, 0, (dhVarA2.a.getHeight() / this.bj) * this.dM, dhVarA2.a.getWidth(), dhVarA2.a.getHeight() / this.bj, 0, s2 + cu[0][this.bk], s3 + cu[1][this.bk], 0);
        }
        if (this.bo != -1 && this.bn != -1 && this.bf == -1 && this.aY != null) {
            graphics.drawImage(this.aY, s2 + this.ba, s3 + this.bb, 0);
        }
        if (this.bf == -1 || (dhVarA = ko.a(this.bf)) == null || dhVarA.a == null) {
            return;
        }
        if (acv.l % 5 == 0) {
            this.dL = (byte) ((this.dL + 1) % this.bh);
        }
        graphics.drawRegion(dhVarA.a, 0, (dhVarA.a.getHeight() / this.bh) * this.dL, dhVarA.a.getWidth(), dhVarA.a.getHeight() / this.bh, 0, s2 + cs[0][this.be], s3 + cs[1][this.be], 0);
    }

    @Override // defpackage.vh
    public void a(short s2, short s3) {
        b(s2, s3);
    }

    public void a(ap apVar, zp zpVar, byte b, byte b2) {
        this.a = b;
        if (this.bL) {
            this.ag = qz.f(0, this.aP);
        } else {
            this.ag = qz.f(this.a, this.aP);
        }
        this.au[this.a] = qz.a(this.a, (int) aT[b]);
        this.ag.a(b2);
        this.ap = apVar;
        this.ar[this.a] = System.currentTimeMillis();
        this.cW = (byte) 2;
        this.aM = 0;
        this.ag.a();
        this.aM = zpVar.a;
        this.bB = zpVar.b;
        this.av = (short) 0;
    }

    public final void a(Vector vector) {
        this.aU = vector;
        this.bL = false;
        this.aH = (short) -1;
        this.aI = (short) -1;
        this.aJ = (short) -1;
        this.bn = -1;
        this.bo = -1;
        this.aL = (short) -1;
        for (int i = 0; i < vector.size(); i++) {
            yc ycVarB = yi.b((int) ((ql) vector.elementAt(i)).r);
            if (ycVarB.c == 0) {
                this.aH = ycVarB.d;
                this.cE[1] = ycVarB.d;
            }
            if (ycVarB.c == 1) {
                this.aI = ycVarB.d;
                this.cE[0] = ycVarB.d;
            }
            if (ycVarB.c == 2) {
                this.aJ = ycVarB.d;
                this.cE[3] = ycVarB.d;
            }
            if (ycVarB.c == 3 || ycVarB.c == 4 || ycVarB.c == 5 || ycVarB.c == 6 || ycVarB.c == 7) {
                this.bo = ycVarB.c;
                this.bn = ycVarB.d;
                this.bp = ycVarB.o;
                this.cE[5] = ycVarB.d;
            }
            if (ycVarB.c == 19) {
                this.aL = ycVarB.d;
                this.cE[4] = ycVarB.d;
            }
            if (ycVarB.c == 13) {
                this.bL = true;
            }
        }
        if (this.v <= 0) {
            this.cW = (byte) 3;
        }
    }

    public final void b(Vector vector) {
        this.aV = vector;
    }

    public final void a(long j2, int[] iArr, Vector vector, Vector vector2, int i) {
        if (i == 0) {
            this.br = iArr;
            this.bs = j2;
        }
        if (i == 1) {
            bv.removeAllElements();
            bv = vector;
        }
        if (i == 2) {
            bw.removeAllElements();
            bw = vector2;
        }
    }

    public final int H() {
        int i = this.K;
        int i2 = this.K;
        return i + (0 / 100);
    }

    public final void a(zs zsVar) {
        if (zsVar.b.equals("hp")) {
            int i = zsVar.a;
            this.v = i;
            this.t = i;
        }
        if (zsVar.b.equals("mp")) {
            this.bA = zsVar.a;
        }
        if (zsVar.b.equals("bp")) {
            this.aA = (short) zsVar.a;
        }
        if (zsVar.b.equals("sp")) {
            this.aB = (short) zsVar.a;
        }
    }

    public final void a(byte[] bArr, short[] sArr) {
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] <= 0) {
                if (!d(cA[i])) {
                    c(cA[i]);
                }
            } else if (!d(bArr[i])) {
                zx zxVar = new zx(this.cL, this.cM, bArr[i]);
                zxVar.a(sArr[i]);
                this.df.addElement(zxVar);
            }
        }
    }

    public final void I() {
        this.aw = this.cL;
        this.ax = this.cL;
        this.az = (short) d.g.a(this.an);
        this.t = this.v;
        this.aq = ce[this.aP];
        a(this.bD, this.bF);
        if (this.cR > 0) {
            this.cZ = true;
        }
        if (this.v <= 0) {
            this.cW = (byte) 3;
        }
    }

    public final boolean e(int i) {
        return false;
    }

    public final boolean f(int i) {
        return false;
    }

    public final int g(int i) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.aU.size(); i4++) {
            yc ycVarB = yi.b((int) ((ql) this.aU.elementAt(i4)).r);
            if (ycVarB.c == 3 || ycVarB.c == 4 || ycVarB.c == 5 || ycVarB.c == 6 || ycVarB.c == 7) {
                i3 += ycVarB.j / 10;
            } else {
                i2 += ycVarB.j / 10;
            }
        }
        return i == 0 ? i2 : i == 1 ? i3 : i2 + i3;
    }

    public final void J() {
        for (int i = 0; i < this.aU.size(); i++) {
            ql qlVar = (ql) this.aU.elementAt(i);
            yc ycVarB = yi.b((int) qlVar.r);
            if ((ycVarB.c == 3 || ycVarB.c == 4 || ycVarB.c == 5 || ycVarB.c == 6 || ycVarB.c == 7) && qlVar.v > 0) {
                qlVar.v = (short) (qlVar.v - 1);
                if (qlVar.v % 10 == 0) {
                    qlVar.u = (short) (qlVar.u - 1);
                }
            }
        }
    }

    public final void K() {
        for (int i = 0; i < this.aU.size(); i++) {
            ql qlVar = (ql) this.aU.elementAt(i);
            yc ycVarB = yi.b((int) qlVar.r);
            if ((ycVarB.c == 0 || ycVarB.c == 1 || ycVarB.c == 2) && qlVar.v > 0) {
                qlVar.v = (short) (qlVar.v - 1);
                if (qlVar.v % 10 == 0) {
                    qlVar.u = (short) (qlVar.u - 1);
                }
            }
        }
    }

    private void c(Graphics graphics, int i) {
        if (this.g == null || this.g.length <= 0) {
            return;
        }
        for (int i2 = 0; i2 < this.g.length; i2++) {
            gw gwVarB = b(this.g[i2]);
            if (gwVarB != null) {
                if (acv.l % this.h[i2] == 0 && gwVarB != null) {
                    int size = gwVarB.a.size();
                    int i3 = size;
                    if (size == 0) {
                        i3 = 1;
                    }
                    this.dN = (byte) ((this.dN + 1) % i3);
                }
                if (i == 0) {
                    gwVarB.b(graphics, this.cL, this.cM + (this.bc != -1 ? 0 : T()) + W(), this.dN, 0);
                } else {
                    gwVarB.a(graphics, this.cL, this.cM + (this.bc != -1 ? 0 : T()) + W(), this.dN, 0);
                }
            }
        }
    }

    @Override // defpackage.vh
    public final int L() {
        return this.v;
    }

    @Override // defpackage.vh
    public final void h(int i) {
        this.cW = (byte) 3;
    }

    @Override // defpackage.vh
    public final int M() {
        return this.t;
    }

    @Override // defpackage.vh
    public final boolean g_() {
        return this.Q != -1;
    }

    @Override // defpackage.vh
    public final boolean N() {
        return g_();
    }

    @Override // defpackage.vh
    public final boolean O() {
        return true;
    }

    @Override // defpackage.vh
    public final int g() {
        return g_() ? this.Q : super.g();
    }

    public final void b(int i, int i2) {
        this.bc = (short) i;
        this.c = (short) i2;
    }

    public final void a(int i, int i2, int i3) {
        this.i = (short) i;
        this.be = (short) i2;
        this.bf = (short) i3;
    }

    public final void a(short s2, short s3, short s4) {
        this.d = s2;
        this.e = s3;
        this.f = s4;
    }

    public final void a(short[] sArr, byte[] bArr) {
        this.g = sArr;
        this.h = bArr;
    }

    @Override // defpackage.vh
    public final short P() {
        return (this.cl != -1 || this.bc > -1) ? (short) 35 : (short) 0;
    }
}
