package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:ql.class */
public final class ql {
    public String e;
    public String f;
    public short i;
    public short j;
    public short k;
    public byte l;
    public byte m;
    public short r;
    public short s;
    public short u;
    public short v;
    public int w;
    public long x;
    public short[] G;
    public byte I;
    public byte J;
    public byte K;
    public byte L;
    private static boolean[][] U;
    private static String[] V;
    private static String[] W;
    private static String[] X;
    private static String[] Y;
    public static byte M;
    public int N;
    public long O;
    private static int[] aa;
    private static String[][] Q = {new String[]{"Quần", "Nhẫn dưới"}, new String[]{"Ngọc", "Găng"}, new String[]{"áo", "Dây chuyền"}, new String[]{"áo", "Dây chuyền"}, new String[]{"áo", "Dây chuyền"}, new String[]{"áo", "Dây chuyền"}, new String[]{"áo", "Dây chuyền"}, new String[]{"áo", "Dây chuyền"}, new String[]{"Nón", "Vũ khí", "Ngọc bội", "Găng"}, new String[]{"Nhẫn dưới", "Quần"}, new String[]{"Nón", "Vũ khí"}, new String[]{"Giày", "Nhẫn trên"}, new String[]{"Giày", "Nhẫn trên"}};
    private static String[][] R = {new String[]{"Kim"}, new String[]{"Thủy"}, new String[]{"Mộc"}, new String[]{"Hỏa"}, new String[]{"Thổ"}};
    private static String[][] S = {new String[]{"Nón"}, new String[]{"Bàn đạp"}, new String[]{"Hộ uyển"}, new String[]{"Yên cương"}, new String[]{"Giáp"}};
    private static String[] T = {"Tấn công", "Thủ vật", "Né tránh", "Chính xác", "Chí mạng", "Sức khoẻ", "Thủ ma", "Chỉ số 7", "Chỉ số 8", "Chỉ số 9"};
    public byte[] a = new byte[10];
    public byte[] b = new byte[15];
    public byte[] c = new byte[3];
    public String d = "";
    public byte g = 3;
    public byte h = 0;
    public byte n = -1;
    public byte o = 0;
    public byte p = -1;
    public byte q = 2;
    public short[] t = new short[10];
    public short y = -1;
    public boolean z = false;
    public boolean A = false;
    public int B = 0;
    public int C = 0;
    public byte D = -1;
    public short[] E = null;
    public boolean F = false;
    public Vector H = new Vector();
    private int Z = yi.m(68);
    public String P = "";

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String[], java.lang.String[][]] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String[], java.lang.String[][]] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.String[], java.lang.String[][]] */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean[], boolean[][]] */
    static {
        boolean[] zArr = new boolean[10];
        zArr[1] = true;
        zArr[2] = true;
        zArr[3] = true;
        zArr[6] = true;
        boolean[] zArr2 = new boolean[10];
        zArr2[1] = true;
        zArr2[2] = true;
        zArr2[3] = true;
        zArr2[6] = true;
        boolean[] zArr3 = new boolean[10];
        zArr3[1] = true;
        zArr3[2] = true;
        zArr3[3] = true;
        zArr3[6] = true;
        boolean[] zArr4 = new boolean[10];
        zArr4[0] = true;
        zArr4[3] = true;
        zArr4[4] = true;
        boolean[] zArr5 = new boolean[10];
        zArr5[0] = true;
        zArr5[3] = true;
        zArr5[4] = true;
        boolean[] zArr6 = new boolean[10];
        zArr6[0] = true;
        zArr6[3] = true;
        zArr6[4] = true;
        boolean[] zArr7 = new boolean[10];
        zArr7[0] = true;
        zArr7[3] = true;
        zArr7[4] = true;
        boolean[] zArr8 = new boolean[10];
        zArr8[0] = true;
        zArr8[3] = true;
        zArr8[4] = true;
        boolean[] zArr9 = new boolean[10];
        zArr9[0] = true;
        zArr9[3] = true;
        boolean[] zArr10 = new boolean[10];
        zArr10[0] = true;
        zArr10[4] = true;
        boolean[] zArr11 = new boolean[10];
        zArr11[1] = true;
        zArr11[2] = true;
        zArr11[6] = true;
        boolean[] zArr12 = new boolean[10];
        zArr12[1] = true;
        zArr12[3] = true;
        zArr12[4] = true;
        zArr12[6] = true;
        boolean[] zArr13 = new boolean[10];
        zArr13[3] = true;
        zArr13[4] = true;
        zArr13[5] = true;
        boolean[] zArr14 = new boolean[10];
        zArr14[0] = true;
        boolean[] zArr15 = new boolean[10];
        zArr15[1] = true;
        zArr15[6] = true;
        boolean[] zArr16 = new boolean[10];
        zArr16[0] = true;
        zArr16[3] = true;
        boolean[] zArr17 = new boolean[10];
        zArr17[1] = true;
        zArr17[6] = true;
        boolean[] zArr18 = new boolean[10];
        zArr18[0] = true;
        zArr18[4] = true;
        boolean[] zArr19 = new boolean[10];
        zArr19[1] = true;
        zArr19[6] = true;
        boolean[] zArr20 = new boolean[10];
        zArr20[1] = true;
        zArr20[6] = true;
        U = new boolean[]{zArr, zArr2, zArr3, zArr4, zArr5, zArr6, zArr7, zArr8, zArr9, zArr10, zArr11, zArr12, zArr13, zArr14, zArr15, zArr16, zArr17, zArr18, zArr19, zArr20};
        V = new String[]{"Giáp nhẹ", "Giáp nặng", "Giáp vải", "Giáp nặng", "Giáp nhẹ", ""};
        String[] strArr = {"Giảm st vật: ", "Giảm st ma: ", "Tăng tc: ", "Bỏ qua pt: ", "Phản st: ", "Bỏ qua tc ma", "Bỏ qua tc vật"};
        W = new String[]{"", "nhất phẩm", "nhị phẩm", "tam phẩm", "tứ phẩm", "ngũ phẩm"};
        X = new String[]{"hệ thuỷ", "hệ mộc", "hệ hoả", "hệ thổ", "hệ kim"};
        Y = new String[]{"ma pháp", "vật lý", ""};
        M = (byte) 2;
        aa = new int[]{7667443, 3334656, 16705024};
    }

    public static boolean a(int i) {
        return i == 1;
    }

    public final boolean a() {
        return this.e.equals(acv.s.t.an);
    }

    public static boolean b(int i) {
        return i >= 14 && i <= 18;
    }

    private static boolean e(int i) {
        return i < 13;
    }

    public final yc b() {
        return yi.b((int) this.r);
    }

    public final String[] c() {
        String str;
        String[] strArr = {"", "", ""};
        if (this.g == 3) {
            yc ycVarB = yi.b((int) this.r);
            str = "";
            new StringBuffer(String.valueOf(this.s > 0 ? new StringBuffer(String.valueOf(str)).append(" +").append((int) this.s).toString() : "")).append(" ").append(Y[this.q]).toString();
            strArr[0] = new StringBuffer(String.valueOf((int) this.K)).append(ycVarB.a).append(this.s > 0 ? new StringBuffer(" +").append((int) this.s).toString() : "").toString();
            strArr[1] = new StringBuffer("Giá bán: ").append(this.B).append(" xu").toString();
            strArr[2] = new StringBuffer("Giá bid: ").append(this.N).append(" xu").toString();
        }
        return strArr;
    }

    /* JADX WARN: Type inference failed for: r0v56, types: [java.lang.StringBuffer, long] */
    public final String a(boolean z) {
        String str;
        String string = "";
        if (this.g == 3) {
            str = "";
            yc ycVarB = yi.b((int) this.r);
            if (a(ycVarB.k[9])) {
                string = new StringBuffer(String.valueOf(string)).append(ycVarB.a).toString();
                if (!this.d.equals("")) {
                    string = new StringBuffer(String.valueOf(string)).append("\n0").append(this.d.toLowerCase()).append(this.d.indexOf("-") > -1 ? "" : " tạo").toString();
                }
                byte b = 0;
                while (true) {
                    byte b2 = b;
                    if (b2 >= this.H.size()) {
                        break;
                    }
                    zu zuVar = (zu) this.H.elementAt(b2);
                    string = new StringBuffer(String.valueOf(string)).append(a(new StringBuffer(String.valueOf(zuVar.a(this.D))).append(zuVar.b()).append(zuVar.a() ? "%" : "").toString(), new StringBuffer(String.valueOf((int) zuVar.a(this.o == 1))).toString())).toString();
                    b = (byte) (b2 + 1);
                }
            } else {
                String string2 = new StringBuffer(String.valueOf(this.s > 0 ? new StringBuffer(String.valueOf(str)).append(" +").append((int) this.s).toString() : "")).append(" ").append(Y[this.q]).toString();
                if (this.p > -1) {
                    string2 = new StringBuffer(String.valueOf(string2)).append(" ").append(W[this.p]).toString();
                }
                if (this.n > -1) {
                    string2 = new StringBuffer(String.valueOf(string2)).append(" ").append(X[this.n]).toString();
                }
                String string3 = new StringBuffer(String.valueOf(string)).append(a(new StringBuffer(String.valueOf(ycVarB.a)).append(string2).toString(), new StringBuffer().append((int) this.K).toString())).toString();
                if (!this.d.equals("")) {
                    string3 = new StringBuffer(String.valueOf(string3)).append("\n0").append(this.d.toLowerCase()).append(this.d.indexOf("-") > -1 ? "" : " tạo").toString();
                }
                if (this.C == 1) {
                    string3 = new StringBuffer(String.valueOf(string3)).append("\nĐã khoá").toString();
                }
                if ((ycVarB.c < 3) && ycVarB.c != 13 && !b(ycVarB.c)) {
                    string3 = new StringBuffer(String.valueOf(string3)).append("\n").append(V[this.D]).toString();
                }
                if (this.D != -1 && ycVarB.c != 13 && ycVarB.c != 19 && !b(ycVarB.c)) {
                    string3 = new StringBuffer(String.valueOf(string3)).append("\n").append(yi.af[this.D]).toString();
                }
                if (this.z) {
                    string3 = new StringBuffer(String.valueOf(string3)).append("\nGiá bán: ").append(acv.a(this.B)).append("~").toString();
                } else if (z) {
                    string3 = new StringBuffer(String.valueOf(string3)).append("\nGiá bán lại: ").append(acv.a((ycVarB.j / 5) + (this.s * 1000))).append("~").toString();
                }
                if (ycVarB.f != -1) {
                    string3 = new StringBuffer(String.valueOf(string3)).append("\nYêu cầu lv: ").append((int) this.y).toString();
                }
                string = new StringBuffer(String.valueOf(string3)).append("\nĐộ bền: ").append((int) this.u).toString();
                byte b3 = 0;
                while (true) {
                    byte b4 = b3;
                    if (b4 >= this.H.size()) {
                        try {
                            break;
                        } catch (Exception e) {
                        }
                    } else {
                        zu zuVar2 = (zu) this.H.elementAt(b4);
                        string = new StringBuffer(String.valueOf(string)).append(a(new StringBuffer(String.valueOf(zuVar2.a(this.D))).append(zuVar2.b()).append(zuVar2.a() ? "%" : "").toString(), new StringBuffer(String.valueOf((int) zuVar2.a(this.o == 1))).toString())).toString();
                        b3 = (byte) (b4 + 1);
                    }
                }
                if (this.p > 0 && this.p < 5 && ycVarB.c != 13 && ycVarB.c < 13) {
                    string = ycVarB.c != 8 ? new StringBuffer(String.valueOf(string)).append(a(new StringBuffer("cần ").append(Q[ycVarB.c][0]).append(" hoặc ").append(Q[ycVarB.c][1]).append(" hệ ").append(R[this.n][0]).append(" để kích ngũ hành").toString(), "0")).toString() : this.L == 1 ? new StringBuffer(String.valueOf(string)).append(a(new StringBuffer("Nhẫn trên cần ").append(Q[ycVarB.c][0]).append(" hoặc ").append(Q[ycVarB.c][1]).append(" hệ ").append(R[this.n][0]).append(" để kích ngũ hành").toString(), "0")).toString() : new StringBuffer(String.valueOf(string)).append(a(new StringBuffer("Nhẫn dưới cần ").append(Q[ycVarB.c][2]).append(" hoặc ").append(Q[ycVarB.c][3]).append(" hệ ").append(R[this.n][0]).append(" để kích ngũ hành").toString(), "0")).toString();
                }
                if (this.p > 0 && this.p < 5 && b(ycVarB.c)) {
                    string = new StringBuffer(String.valueOf(string)).append(a(new StringBuffer("cần ").append(S[ycVarB.c - 14][0]).append(" hệ ").append(R[this.n][0]).append(" để kích ngũ hành").toString(), "0")).toString();
                }
            }
            if (this.w != 0) {
                long jCurrentTimeMillis = this.w - ((System.currentTimeMillis() - this.x) / 60000);
                long j = jCurrentTimeMillis;
                if (jCurrentTimeMillis < 0) {
                    j = 1;
                }
                string = new StringBuffer(String.valueOf(string)).append(a(new StringBuffer("\nThời gian còn lại: ").append(j / 60 > 0 ? new StringBuffer(String.valueOf(j / 60)).append("h ").toString() : "").append(j % 60 > 0 ? new StringBuffer(String.valueOf(j % 60)).append("p").toString() : "").toString(), "0")).toString();
            }
            if (this.O > 0) {
                ?? stringBuffer = new StringBuffer(String.valueOf(new StringBuffer(String.valueOf(new StringBuffer(String.valueOf(new StringBuffer(String.valueOf(new StringBuffer(String.valueOf(string)).append(a(this.e, "0")).toString())).append(a(this.P, "0")).toString())).append(a(new StringBuffer("Bid: ").append(this.N).append(" xu").toString(), "0")).toString())).append(a(this.f.equals("") ? "----" : new StringBuffer(String.valueOf(this.f)).append(" bid").toString(), "0")).toString()));
                string = stringBuffer.append(a(this.O - System.currentTimeMillis() <= 0 ? "Hết giờ" : (stringBuffer <= 0 || stringBuffer / 60000 != 0) ? stringBuffer > 0 ? new StringBuffer("Còn lại: ").append(stringBuffer / 60000).append(" phút").toString() : "" : stringBuffer > 0 ? new StringBuffer("Còn lại: ").append(stringBuffer / 1000).append(" giây").toString() : "", "0")).toString();
            }
        }
        return string;
    }

    public static String a(String str, String str2) {
        String string = "";
        for (String str3 : d.b.a(str, 95)) {
            string = new StringBuffer(String.valueOf(string)).append("\n").append(str2).append(str3).toString();
        }
        return string;
    }

    public final String d() {
        String str;
        String string = "";
        try {
            String[] strArr = {"Giáp nhẹ", "Giáp nặng", "Giáp vải", "Giáp nặng", "Giáp nhẹ"};
            if (this.g == 3) {
                str = "";
                yc ycVarB = yi.b((int) this.r);
                if (this.r < 264 || this.r > 267) {
                    String string2 = new StringBuffer(String.valueOf(new StringBuffer(String.valueOf(string)).append("\n").append(ycVarB.a).toString())).append(" ").append(this.s > 0 ? new StringBuffer(String.valueOf(str)).append("+").append((int) this.s).toString() : "").toString();
                    if ((ycVarB.m < 79 || ycVarB.m > 137) && ycVarB.c != 13 && b(ycVarB.c)) {
                        string2 = new StringBuffer(String.valueOf(string2)).append("\n").append(strArr[this.D]).toString();
                    }
                    if (ycVarB.m > 113 && ycVarB.m <= 137 && ycVarB.c != 13) {
                        string2 = new StringBuffer(String.valueOf(string2)).append("\n").append(yi.af[this.D]).toString();
                    }
                    String string3 = ycVarB.i == 0 ? new StringBuffer(String.valueOf(string2)).append("\nGiá: ").append(acv.a(ycVarB.j + (this.s * 1000))).append(" ").append("xu").toString() : new StringBuffer(String.valueOf(string2)).append("\nGiá: ").append(acv.a(ycVarB.j + this.s)).append(" Lượng").toString();
                    if (this.y != -1) {
                        string3 = new StringBuffer(String.valueOf(string3)).append("\nYêu cầu lv: ").append((int) this.y).toString();
                    }
                    string = new StringBuffer(String.valueOf(string3)).append("\nĐộ bền: ").append((int) this.u).toString();
                    if (ycVarB.l != -1 && ycVarB.c != 13) {
                        string = new StringBuffer(String.valueOf(string)).append("\nDành cho: ").append(g.b[this.D][g.c].a).toString();
                    }
                    int[] iArrA = yi.a(this.m, this.r, ycVarB.c);
                    if (ycVarB.c < 2 || ycVarB.c == 10 || ycVarB.c == 11 || b(ycVarB.c)) {
                        if (M == 0) {
                            iArrA[6] = iArrA[1];
                            iArrA[1] = iArrA[1] / 10;
                        } else {
                            iArrA[6] = iArrA[1] / 10;
                        }
                    }
                    for (int i = 0; i < 10; i++) {
                        if (U[ycVarB.c][i]) {
                            string = new StringBuffer(String.valueOf(string)).append("\n").append(T[i]).append(": ").append(iArrA[i]).toString();
                        }
                    }
                } else {
                    string = new StringBuffer(String.valueOf(new StringBuffer(String.valueOf(new StringBuffer(String.valueOf(new StringBuffer(String.valueOf(new StringBuffer(String.valueOf(string)).append(ycVarB.a).toString())).append("\nTấn công tăng: ").append((int) ycVarB.k[0]).append("%").toString())).append("\nThủ tăng: ").append((int) ycVarB.k[1]).append("%").toString())).append("\nHP tăng: ").append((int) ycVarB.k[2]).toString())).append("\nMP tăng: ").append((int) ycVarB.k[3]).toString();
                }
                if (ycVarB.i > 0) {
                    string = new StringBuffer(String.valueOf(string)).append(a(new StringBuffer("\nThời hạn: ").append((int) ycVarB.i).append(" Phút.").toString(), "0")).toString();
                }
            }
            if (this.g == 4 && this.A) {
                String string4 = new StringBuffer(String.valueOf(new StringBuffer().append(sc.l[this.l].g).toString())).append("\nGiá: ").append(acv.a(yi.V[this.l].a)).append("$").toString();
                if (yi.V[this.l].b >= 80) {
                    string4 = new StringBuffer(String.valueOf(string4)).append("\nTăng ").append((int) yi.V[this.l].b).append(" ").append(sc.l[this.l].h).toString();
                } else if (yi.V[this.l].b == 0) {
                    string4 = new StringBuffer(String.valueOf(string4)).append("\nKhăn đeo dùng khi đánh nhau.").toString();
                } else if (yi.V[this.l].b == -1) {
                    string4 = new StringBuffer(String.valueOf(string4)).append("\nDịch chuyển tức thời về làng.").toString();
                }
                int i2 = acv.s.t.br[this.l];
                short s = 0;
                for (int i3 = 0; i3 < nu.e().r.size(); i3++) {
                    ql qlVar = (ql) nu.e().r.elementAt(i3);
                    if (qlVar.l == this.l) {
                        s = qlVar.j;
                    }
                }
                string = s == 0 ? new StringBuffer(String.valueOf(string4)).append("\nĐang có: ").append(i2).append(" cái.").toString() : new StringBuffer(String.valueOf(string4)).append("\nĐang có: ").append(i2).append("+").append((int) s).append(" cái.").toString();
                if (i2 + s >= 999) {
                    string = new StringBuffer(String.valueOf(string)).append("\n(tối đa)").toString();
                }
            }
        } catch (Exception unused) {
        }
        return string;
    }

    public final String e() {
        String str;
        str = "";
        yc ycVarB = yi.b((int) this.r);
        String string = new StringBuffer(String.valueOf(this.s > 0 ? new StringBuffer(String.valueOf(str)).append(" +").append((int) this.s).toString() : "")).append(" ").append(Y[this.q]).toString();
        if (this.p > -1) {
            string = new StringBuffer(String.valueOf(string)).append(" ").append(W[this.p]).toString();
        }
        if (this.n > -1) {
            string = new StringBuffer(String.valueOf(string)).append(" ").append(X[this.n]).toString();
        }
        String string2 = new StringBuffer(String.valueOf("")).append(a(new StringBuffer(String.valueOf(ycVarB.a)).append(string).toString(), new StringBuffer().append((int) this.K).toString())).toString();
        if (!this.d.equals("")) {
            string2 = new StringBuffer(String.valueOf(string2)).append("\n0").append(this.d.toUpperCase()).append(" tạo").toString();
        }
        if (this.y != -1) {
            string2 = new StringBuffer(String.valueOf(string2)).append("\nYêu cầu lv: ").append((int) this.y).toString();
        }
        String string3 = new StringBuffer(String.valueOf(string2)).append("\nĐộ bền: ").append((int) this.u).toString();
        if (this.D != -1) {
            string3 = new StringBuffer(String.valueOf(string3)).append("\nDòng: ").append(g.b[this.D][g.c].a).toString();
        }
        byte b = 0;
        while (true) {
            byte b2 = b;
            if (b2 >= this.H.size()) {
                break;
            }
            zu zuVar = (zu) this.H.elementAt(b2);
            string3 = new StringBuffer(String.valueOf(string3)).append(a(new StringBuffer(String.valueOf(zuVar.a(this.D))).append(zuVar.b()).append(zuVar.a() ? "%" : "").toString(), new StringBuffer(String.valueOf((int) zuVar.a(false))).toString())).toString();
            b = (byte) (b2 + 1);
        }
        if (this.B > 0) {
            string3 = new StringBuffer(String.valueOf(string3)).append("\nGiá bán:\n0").append(acv.a(this.B)).toString();
            new StringBuffer(String.valueOf(this.B)).append(" GIA BAN ").append(acv.a(this.B)).toString();
        }
        return string3;
    }

    public static Vector c(int i) {
        Vector vector = new Vector();
        for (int i2 = 0; i2 < hw.bv.size(); i2++) {
            ql qlVar = (ql) hw.bv.elementAt(i2);
            if (qlVar.K == i) {
                vector.addElement(qlVar);
            }
        }
        return vector;
    }

    public static Vector d(int i) {
        Vector vector = new Vector();
        for (int i2 = 0; i2 < hw.bv.size(); i2++) {
            ql qlVar = (ql) hw.bv.elementAt(i2);
            if (qlVar.K != i && e(yi.b((int) qlVar.r).c)) {
                vector.addElement(qlVar);
            }
        }
        return vector;
    }

    public static Vector a(int i, int i2) {
        Vector vector = new Vector();
        for (int i3 = 0; i3 < hw.bv.size(); i3++) {
            ql qlVar = (ql) hw.bv.elementAt(i3);
            if (qlVar.K == i && qlVar.p == 1 && b(yi.b((int) qlVar.r).c)) {
                vector.addElement(qlVar);
            }
        }
        return vector;
    }

    public static Vector f() {
        Vector vector = new Vector();
        for (int i = 0; i < hw.bv.size(); i++) {
            ql qlVar = (ql) hw.bv.elementAt(i);
            if (!a(yi.b((int) qlVar.r).k[9]) && qlVar.C == 0 && qlVar.w == 0) {
                vector.addElement(qlVar);
            }
        }
        return vector;
    }

    public static Vector g() {
        Vector vector = new Vector();
        for (int i = 0; i < hw.bv.size(); i++) {
            ql qlVar = (ql) hw.bv.elementAt(i);
            if (e(yi.b((int) qlVar.r).c) && qlVar.w == 0 && (qlVar.h == 1 || qlVar.K != 0)) {
                vector.addElement(qlVar);
            }
        }
        return vector;
    }

    public static Vector h() {
        Vector vector = new Vector();
        for (int i = 0; i < hw.bv.size(); i++) {
            ql qlVar = (ql) hw.bv.elementAt(i);
            if (!a(yi.b((int) qlVar.r).k[9])) {
                vector.addElement(qlVar);
            }
        }
        return vector;
    }

    public final void a(Graphics graphics, int i, int i2) {
        ko.a(graphics, yi.b((int) this.r).h, i, i2);
        if (this.s > 12) {
            yi.a(graphics, i - 9, i2 - 9, 17, 17, this.Z, aa[this.s - 13], 16516369);
            this.Z += 3;
            if (this.Z > 68) {
                this.Z = 0;
            }
        }
    }
}
