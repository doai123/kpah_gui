package defpackage;

import java.util.Hashtable;

/* loaded from: KPAH_225.jar:qz.class */
public final class qz extends Hashtable {
    public static String[][] a;
    public static byte[][] b;
    public static final byte[][] c;
    public static final byte[][] d;
    public static byte[][] e;
    private static byte[][][] l;
    public static short[][][] f;
    public static short[][] g;
    public static int[][][] h;
    public static short[][][] i;
    public static short[][] j;
    public static final String[][] k;
    private static mo[][] m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.String[], java.lang.String[][]] */
    /* JADX WARN: Type inference failed for: r0v12, types: [mo[], mo[][]] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String[], java.lang.String[][]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [byte[], byte[][]] */
    /* JADX WARN: Type inference failed for: r0v8, types: [byte[][], byte[][][]] */
    static {
        new qz();
        a = new String[]{new String[]{"Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "Phòng thủ tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: "}, new String[]{"Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "Phòng thủ tăng: ", "Tăng sức công: ", "Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: "}, new String[]{"Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "HP+MP tăng: ", "MP tăng: ", "Hồi sinh: ", "Chia sẻ thiệt hại: ", "Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: "}, new String[]{"Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "Tốc độ tăng: ", "Phòng thủ tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: "}, new String[]{"Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "Tốc độ tăng: ", "HP tăng: ", "Tấn công tăng: ", "Tấn công tăng: ", "Tấn công tăng: "}};
        c = new byte[]{new byte[]{20, 24}, new byte[]{20, 21}, new byte[]{25, 30, 27, 23}, new byte[]{19, 20}, new byte[]{22, 19}};
        d = new byte[]{new byte[]{-1, 0}, new byte[]{0, -1}, new byte[]{0, -1, 1, 0}, new byte[]{0, -1}, new byte[]{0, -1}};
        l = new byte[][]{new byte[]{new byte[]{0, 64, 64, 80, 80, 96, 96, 102, 118, 124, 124}, new byte[]{0, 64, 64, 80, 80, 96, 96, 102, 118, 124, 124}, new byte[]{0, 64, 64, 80, 80, 96, 96, 102, 118, 124, 124}}};
        k = new String[]{new String[]{"Chém", "Kim tinh pháp", "Lôi điện pháp", "Kinh lôi bát thủ", "Hộ sát tiến", "Dĩ lực đáo công", "Thiên lôi điện trảm", "Sấm động dương gian", "Kiếm phi kinh thiên"}, new String[]{"Chém", "Hỏa kinh thiên", "Nhất hỏa long", "Bát đại hỏa long", "Cường thân giáp", "Hộ công tiến", "Thiên long bạo kích", "Liệt hỏa bạo kích", "Sao băng giáng thế"}, new String[]{"Đánh", "Thủy giáng minh", "Thần long thủy", "Bát đại hải long", "Hồi công lực đan", "Hồi lực tiến", "Hồi sinh", "Song hộ công thủ", "Hải long xuất thế", "Song long thị uy", "Hàn băng vũ"}, new String[]{"Đập", "Thổ Tú", "Kim sơn thủy", "Khổng kình bát vĩ", "Bất di biến", "Hộ thủ tiến", "Kinh thiên động địa", "Sơn Tinh bộ thiên", "Thạch nhũ công tâm", "Bua 8x"}, new String[]{"Bắn", "Nhất hồn tiễn", "Phi thiên tiễn", "Bát kim tễn đáo", "Độc lưu tiễn", "Hộ độc tiễn", "Thập diện tâm tiễn", "Thăng thiên loạn tiễn", "Vạn tiễn quy tâm"}};
        mo[] moVarArr = new mo[9];
        moVarArr[0] = new gg();
        moVarArr[1] = new gf();
        moVarArr[2] = new gi();
        moVarArr[3] = new gh(0);
        moVarArr[6] = new ks(4);
        moVarArr[7] = new ks(5);
        moVarArr[8] = new ge();
        mo[] moVarArr2 = new mo[9];
        moVarArr2[0] = new gg();
        moVarArr2[1] = new xq();
        moVarArr2[2] = new xu();
        moVarArr2[3] = new xt(0);
        moVarArr2[6] = new bv(false);
        moVarArr2[7] = new bv(true);
        moVarArr2[8] = new xs();
        mo[] moVarArr3 = new mo[11];
        moVarArr3[0] = new gg();
        moVarArr3[1] = new tm();
        moVarArr3[2] = new tp();
        moVarArr3[3] = new ts(0);
        moVarArr3[8] = new abl(false);
        moVarArr3[9] = new abl(true);
        moVarArr3[10] = new td(0);
        mo[] moVarArr4 = new mo[9];
        moVarArr4[0] = new gg();
        moVarArr4[1] = new bh();
        moVarArr4[2] = new bf();
        moVarArr4[3] = new be(0);
        moVarArr4[6] = new xo(false);
        moVarArr4[7] = new xo(true);
        moVarArr4[8] = new bd(0);
        mo[] moVarArr5 = new mo[10];
        moVarArr5[0] = new at();
        moVarArr5[1] = new au();
        moVarArr5[2] = new av();
        moVarArr5[3] = new ax(0);
        moVarArr5[6] = new fa((byte) 4, false, (byte) 2);
        moVarArr5[7] = new fa((byte) 5, true, (byte) 2);
        moVarArr5[8] = new ay(0);
        moVarArr5[9] = new fa((byte) 4, false, (byte) 5);
        m = new mo[]{moVarArr, moVarArr2, moVarArr3, moVarArr4, moVarArr5};
    }

    public static int a(int i2, int i3) {
        if (i3 > -1) {
            return f[0][i2][i3];
        }
        return 0;
    }

    public static int b(int i2, int i3) {
        if (i3 > -1) {
            return i[0][i2][i3];
        }
        return 0;
    }

    public static long a(byte b2, int i2) {
        return i2 > -1 ? h[0][b2][i2] : 0;
    }

    public static int a(byte b2) {
        return j[0][b2];
    }

    public static short c(int i2, int i3) {
        if (i3 > -1) {
            return b[i2][i3];
        }
        return (short) 0;
    }

    public static mo a() {
        return new mn(false);
    }

    public static boolean d(int i2, int i3) {
        for (int i4 = 0; i4 < e[i2].length; i4++) {
            if (i3 == e[i2][i4]) {
                return true;
            }
        }
        return false;
    }

    public static int e(int i2, int i3) {
        byte b2 = hw.aT[i3];
        if (b2 <= -1) {
            return 1984;
        }
        for (int i4 = 0; i4 < e[i2].length; i4++) {
            if (i3 == e[i2][i4]) {
                return l[0][i4][b2];
            }
        }
        return 1984;
    }

    public static mo f(int i2, int i3) {
        return m[i3][i2];
    }
}
