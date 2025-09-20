package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:yi.class */
public final class yi {
    public static aaq[] g;
    public static Image[] i;
    public static Image j;
    public static Image k;
    public static Image l;
    public static Image m;
    public static Image n;
    public static Image o;
    public static Image p;
    public static Image q;
    public static Image r;
    public static Image s;
    public static Image t;
    public static Image u;
    public static Image v;
    public static Image w;
    public static Image[] y;
    public static Image z;
    public static Image A;
    public static Image[] B;
    public static Image[] C;
    public static Image D;
    public static Image E;
    public static Image G;
    public static aab H;
    public static aab I;
    public static aab J;
    public static aab K;
    public static Image L;
    private static Image ak;
    public static Image M;
    private static Image al;
    public static Image N;
    public static Image O;
    public static int P;
    public static ga[][] Q;
    public static byte[] R;
    public static jl S;
    public static ace[] T;
    public static Vector U;
    private static br am;
    private static br an;
    private static br ao;
    private static Hashtable ap;
    public static aw[] V;
    public static int[] W;
    private static int aq;
    private static int ar;
    public static String X;
    private static Random as;
    public static short[][] Y;
    public static String[][] Z;
    public static String[][][] aa;
    public static short[][][] ab;
    public static String[] ac;
    public static byte[] ad;
    public static final String[] ae;
    public static final String[] af;
    public static String a = "";
    public static String b = "";
    public static String c = "";
    public static Vector d = new Vector();
    public static Vector e = new Vector();
    public static Vector f = new Vector();
    private static String[][] ag = {new String[]{"Vào trong đi cậu. Đủ loại HP từ lớn đến bé!"}, new String[]{"Hò ơ… mua gì cũng có, hỏi gì cũng biết", "Gánh hàng nhỏ nhưng món gì cũng có đây", "Mua gì đây, nói ta nghe"}, new String[]{"Vũ khí ở đây rất lợi hại, vào trong tôi cho cậu xem!", "Ngươi muốn sửa chữa đồ?", "Ngươi muốn luyện đồ?"}, new String[]{"Mua giáp hộ thân nào …", "Mua giáp của ta, ngươi sẽ luôn được bảo vệ an toàn", "Đến với ta, ta sẽ nói cho ngươi biết tại sao người ta gọi ta là Thiết Bì"}, new String[]{"Trách nhiệm của ta là bảo vệ ngôi làng này."}, new String[]{"Cố gắng lên con, hãy hoàn thành các nhiệm vụ đi nhé", "Anh hùng xuất thiếu niên..anh hùng xuất thiếu niên", "Con là thành viên của làng Nghĩa Sĩ này ! Hãy nhớ lấy điều đó"}, new String[]{"Chào chàng trai trẻ", "Muốn mua ngọc thì vào nhà", "Ngươi muốn mua vật phẩm để luyện đồ?"}, new String[]{"Đường xa vạn lý, không làm nản lòng xa phu ta đây", "Đi lâu thành lối, lối thành đường đi.", "Nói ta nghe ngươi muốn đi đâu?"}, new String[]{""}, new String[]{"Gửi đồ chỗ ta là an toàn nhất đó", "Ngươi muốn nhờ ta giữ đồ?", "Ngươi có nhiều đồ muốn gửi àh?"}, new String[]{"Bạn phải có vé mới được lên tàu."}, new String[]{"Muốn nhờ ta bán gì nào"}, new String[]{"Muốn nhờ ta bán gì nào"}, new String[]{"Muốn nhờ ta bán gì nào"}, new String[]{"Muốn nhờ ta bán gì nào"}, new String[]{"Muốn nhờ ta bán gì nào"}, new String[]{"Muốn nhờ ta bán gì nào"}, new String[]{"Muốn nhờ ta bán gì nào"}, new String[]{"Muốn nhờ ta bán gì nào"}, new String[]{"Muốn nhờ ta bán gì nào"}, new String[]{"Muốn nhờ ta bán gì nào"}, new String[]{"Tập luyện nào, tập luyện nào ..", "Sức khỏe trước đã, tập luyện nào …", "Cho ta xem khả năng của các ngươi nào !!"}, new String[]{"Giao tiền ta giữ nào, yên tâm nhé", "Ngươi muốn đổi tiền à, nói ta nghe", "Ta lấy chữ Tín làm đầu, yên tâm nào"}, new String[]{"Chà, lâu rồi mới có người đi qua."}, new String[]{"Ngươi muốn thuê gì?"}, new String[]{"Hãy quản lý bang của ngươi thật tốt vào."}, new String[]{"Hò ơ… mua gì cũng có, hỏi gì cũng biết", "Gánh hàng nhỏ nhưng món gì cũng có đây", "Mua gì đây, nói ta nghe"}, new String[]{"Mua giáp hộ thân nào …", "Mua giáp của ta, ngươi sẽ luôn được bảo vệ an toàn", "Đến với ta, ta sẽ nói cho ngươi biết tại sao người ta gọi ta là Giáp Sư"}, new String[]{"Vũ khí ở đây rất lợi hại, vào trong tôi cho cậu xem!", "Ngươi muốn sửa chữa đồ?", "Ngươi muốn luyện đồ?"}, new String[]{"Chào chàng trai trẻ", "Muốn mua ngọc thì vào nhà", "Ngươi muốn mua vật phẩm để luyện đồ?"}, new String[]{"Gửi đồ chỗ ta là an toàn nhất đó", "Ngươi muốn nhờ ta giữ đồ?", "Ngươi có nhiều đồ muốn gửi àh?"}, new String[]{"Giao tiền ta giữ nào, yên tâm nhé", "Ngươi muốn đổi tiền à, nói ta nghe", "Ta lấy chữ Tín làm đầu, yên tâm nào"}};
    private static Random ah = new Random(System.currentTimeMillis());
    public static final String[] h = {"bất kỳ", "nam", "nữ"};
    private static Image[] ai = new Image[66];
    public static Image[] x = new Image[3];
    private static Image[] aj = new Image[18];
    public static Image[] F = new Image[2];

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.String[], java.lang.String[][]] */
    static {
        String[] strArr = {"Tăng Hp ", "Tăng Mp ", "Sức mạnh +", "Nhanh nhẹn +", "Tinh thần +", "Sức khoẻ +", "", "Chí mạng tăng ", "Tăng st chí mạng "};
        String[] strArr2 = {"Tăng công ", "Tăng thủ ma ", "Tăng thủ vật "};
        acf.b("/main.sh");
        K = new aab(acf.a("no"), 10, 10);
        M = acf.a("kham");
        G = acf.a("msg0");
        z = acf.a("wicon");
        D = acf.a("bar");
        al = acf.a("kc");
        pw.c = aab.a("arF", 11, 9);
        a();
        C = new Image[3];
        for (int i2 = 0; i2 < 3; i2++) {
            C[i2] = acf.a(new StringBuffer("inv").append(i2).toString());
        }
        if (acv.a.hasPointerEvents()) {
            o = acf.a("panel150x36");
            P = 30;
        } else {
            o = acf.a("panel");
            P = 20;
        }
        N = acf.a("sk31");
        u = acf.a("die");
        v = acf.a("eye");
        acf.a("plus");
        j = acf.a("shadow");
        t = acf.a("grid");
        y = new Image[2];
        for (int i3 = 0; i3 < y.length; i3++) {
            y[i3] = acf.a(new StringBuffer("inv_").append(i3).toString());
        }
        rx.h = acf.a("c");
        rx.i = acf.a("ar");
        gd.a();
        H = new aab(acf.a("smoke"), 14, 15);
        J = new aab(acf.a("check"), 10, 10);
        d.a();
        acf.a();
        acf.b("/eff.sh");
        s = acf.a("explosion");
        acf.a();
        acf.b("/g.sh");
        x[0] = acf.a("g0");
        x[1] = acf.a("g1");
        x[2] = acf.a("g2");
        acf.a();
        acf.b("/nation");
        O = acf.a("icon");
        acf.a();
        acf.b("/box.sh");
        F[0] = acf.a("b0");
        F[1] = acf.a("b1");
        acf.a();
        try {
            if (r == null) {
                r = Image.createImage("/m/coat.png");
            }
            if (p == null) {
                p = Image.createImage("/m/imgshadow.png");
            }
            q = Image.createImage("/m/notice.png");
        } catch (Exception e2) {
            new StringBuffer("loi load hinh res  ++  ").append(e2.toString()).toString();
        }
        try {
            w = Image.createImage("/sword skill/h0.png");
            abj.U = Image.createImage("/plus12.png");
            abj.V = Image.createImage("/shadow.png");
            Image[] imageArr = new Image[2];
            abj.aj = imageArr;
            imageArr[0] = Image.createImage("/m1.png");
            abj.aj[1] = Image.createImage("/m2.png");
        } catch (Exception unused) {
        }
        Q = new ga[5][3];
        R = new byte[]{20, 50, 10, 70, 20};
        S = new jl();
        new Hashtable();
        T = new ace[115];
        Vector vector = new Vector();
        U = vector;
        vector.addElement(new Hashtable());
        U.addElement(new Hashtable());
        U.addElement(new Hashtable());
        U.addElement(new Hashtable());
        U.addElement(new Hashtable());
        ap = new Hashtable();
        V = new aw[hw.Z];
        W = new int[]{8346120, 15852810, 14527502, 14595691, 11241794, 4858880, 2181450};
        aq = 6;
        X = "xu";
        as = new Random();
        ae = new String[]{"Làng Sơn Nam", "Dao Châu", "Tiên Du", "Phù Liệt", "Kỳ Bố", "Hàm Tử", "Thạch Giang", "Đông Sơn", "Tử Quan", "Trường Giang", "Lộc Trĩ", "Sơn Lâm", "Hang động", "Hang mãng xà", "Hang thằn lằn", "Đấu trường", "Khu vực 1"};
        af = new String[]{"Kiếm khách", "Chiến binh", "Pháp sư", "Đấu sĩ", "Cung thủ", ""};
    }

    public static String a(int i2) {
        String str = "";
        try {
            str = ag[i2][abj.c(ah.nextInt(ag[i2].length))];
        } catch (Exception unused) {
        }
        return str;
    }

    public static void a() {
        int i2 = (acv.m / 2) + 1;
        Image imageCreateImage = Image.createImage(acv.m, al.getHeight());
        E = imageCreateImage;
        Graphics graphics = imageCreateImage.getGraphics();
        for (int i3 = 0; i3 < i2; i3++) {
            graphics.drawImage(al, i3 << 1, 0, 0);
        }
    }

    public static void a(byte[] bArr) {
        acf.a(bArr);
        s = acf.a("explosion");
        acf.a();
    }

    public static void b() {
        if (l == null) {
            acf.b("/main.sh");
            l = acf.a("select");
            m = acf.a("select1");
            n = acf.a("select3");
            abj.T = new Image[2];
            for (int i2 = 0; i2 < 2; i2++) {
                abj.T[i2] = acf.a(new StringBuffer("cong").append(i2 + 1).toString());
            }
            if (abj.R == null) {
                abj.R = acf.a("info");
            }
            if (abj.S == null) {
                abj.S = acf.a("mauquai");
            }
            de.a = acf.a("fire");
            hw.aa = acf.a("flg");
            hw.ab = acf.a("light");
            i = new Image[2];
            for (int i3 = 0; i3 < 2; i3++) {
                i[i3] = acf.a(new StringBuffer("soft").append(i3).toString());
            }
            A = acf.a("nguhanh");
            if (B == null) {
                B = new Image[2];
            }
            for (int i4 = 0; i4 < 2; i4++) {
                B[i4] = acf.a(new StringBuffer("ch").append(i4).toString());
            }
            acf.a();
        }
    }

    public static xv a(short s2) {
        for (int i2 = 0; i2 < e.size(); i2++) {
            xv xvVar = (xv) e.elementAt(i2);
            if (xvVar.o == s2) {
                return xvVar;
            }
        }
        return null;
    }

    public static int a(int i2, int i3) {
        return i2 + as.nextInt(i3 - i2);
    }

    public static boolean a(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        return i2 <= i5 && i3 >= i4 && i6 <= i9 && i7 >= i8;
    }

    public static int[] a(int i2, int i3, int i4) {
        int[] iArr = new int[10];
        yc ycVar = ((yc[]) d.elementAt(0))[i3];
        iArr[0] = ycVar.k[0];
        for (int i5 = 1; i5 < 4; i5++) {
            iArr[i5] = (short) (ycVar.k[i5] + (ql.b(i4) ? 0 : (ycVar.k[i5] * R[i2]) / 100));
        }
        for (int i6 = 4; i6 < 10; i6++) {
            iArr[i6] = ycVar.k[i6];
        }
        return iArr;
    }

    public static yc b(int i2) {
        yc[] ycVarArr = (yc[]) d.elementAt(0);
        for (int i3 = 0; i3 < ycVarArr.length; i3++) {
            if (ycVarArr[i3] != null && ycVarArr[i3].m == i2) {
                return ycVarArr[i3];
            }
        }
        return null;
    }

    public static xv b(short s2) {
        for (int i2 = 0; i2 < f.size(); i2++) {
            xv xvVar = (xv) f.elementAt(i2);
            if (xvVar.o == s2) {
                return xvVar;
            }
        }
        return null;
    }

    public static aaq c() {
        if (ls.k >= 0) {
            return g[ls.k];
        }
        return null;
    }

    public static Image a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return Image.createImage(bArr3, 0, bArr3.length);
    }

    public static void d() {
        for (int i2 = 0; i2 < hw.cp.length; i2++) {
            for (int i3 = 0; i3 < hw.cp[i2].length; i3++) {
                for (int i4 = 0; i4 < hw.cp[i2][i3].length; i4++) {
                    hw.cp[i2][i3][i4] = null;
                }
            }
        }
        for (int i5 = 0; i5 < 5; i5++) {
            for (int i6 = 0; i6 < 3; i6++) {
                Q[i5][i6] = null;
            }
        }
    }

    public static iz b(int i2, int i3, int i4) {
        if (hw.cp[i2][i3][i4] == null) {
            jl jlVar = S;
            if (jlVar.a == -1 && jlVar.b == -1) {
                jlVar.a = i2;
                jlVar.b = i3;
                jlVar.c = i4;
            }
        }
        return hw.cp[i2][i3][i4];
    }

    public static Image c(int i2) {
        if (i2 < aj.length - 1) {
            if (aj[i2] == null && aj[i2] == null && S.e == -1) {
                S.e = i2;
            }
            Image image = aj[i2];
            if (image != null) {
                return image;
            }
        }
        dh dhVarA = ko.a((short) (i2 + 10000));
        if (dhVarA == null || dhVarA.a == null) {
            return null;
        }
        return dhVarA.a;
    }

    public static Image d(int i2) {
        if (i2 <= ai.length - 1) {
            if (ai[i2] == null) {
                jl jlVar = S;
                if (jlVar.d == -1) {
                    jlVar.d = i2;
                }
            }
            Image image = ai[i2];
            if (image != null) {
                return image;
            }
        }
        dh dhVarA = ko.a((short) (i2 + 9000));
        if (dhVarA == null || dhVarA.a == null) {
            return null;
        }
        return dhVarA.a;
    }

    public static void e(int i2) {
        acf.b("/arrow.sh");
        if (i2 == 7) {
            aj[i2] = Image.createImage("/sword skill/kiem.png");
        } else if (i2 == 8) {
            aj[i2] = Image.createImage("/sword skill/skillboss.png");
        } else if (i2 == 9) {
            aj[i2] = Image.createImage("/sword skill/nut.png");
        } else if (i2 == 10) {
            aj[10] = Image.createImage("/newEf/46.png");
        } else if (i2 == 11) {
            aj[11] = Image.createImage("/newEf/47.png");
        } else if (i2 == 12) {
            aj[12] = Image.createImage("/newEf/48.png");
        } else {
            if (i2 != 13) {
                if (i2 == 14) {
                    aj[i2] = Image.createImage("/newEf/56.png");
                }
                acf.a();
            }
            aj[i2] = Image.createImage("/newEf/54.png");
        }
        acf.a();
    }

    public static void a(Graphics graphics, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        try {
            Image imageD = d(i2);
            if (imageD != null) {
                graphics.drawRegion(imageD, 0, i4, i5, i6, 0, i7, i8, i9);
            }
        } catch (Exception unused) {
        }
    }

    public static Image f(int i2) {
        dh dhVarA = ko.a((short) (i2 + 9000));
        if (dhVarA == null || dhVarA.a == null) {
            return null;
        }
        if (i2 == 32) {
            I = new aab(dhVarA.a, 12, 13);
        }
        return dhVarA.a;
    }

    public static void g(int i2) {
        acf.b("/eff.sh");
        if (i2 < 25 || i2 > 33) {
            try {
                ai[i2] = acf.a(new StringBuffer("g").append(i2).toString());
            } catch (Exception unused) {
            }
        }
        if (ai[26] == null) {
            ai[25] = acf.a("g25");
            ai[26] = acf.a("g26");
            ai[27] = Image.createImage(ai[25]);
            ai[28] = acf.a("g27");
            ai[29] = acf.a("g28");
            ai[30] = acf.a("g29");
            ai[31] = acf.a("g30");
            ai[32] = acf.a("g31");
            ai[33] = acf.a("g32");
            ai[41] = Image.createImage("/newEf/42.png");
            ai[42] = Image.createImage("/newEf/43.png");
            ai[43] = Image.createImage("/newEf/44.png");
            ai[44] = Image.createImage("/newEf/45.png");
            ai[45] = Image.createImage("/newEf/49.png");
            ai[46] = Image.createImage("/newEf/50.png");
            ai[47] = Image.createImage("/newEf/51.png");
            ai[48] = Image.createImage("/newEf/52.png");
            ai[49] = Image.createImage("/newEf/53.png");
            ai[50] = Image.createImage("/newEf/55.png");
            ai[51] = Image.createImage("/newEf/57.png");
            ai[52] = Image.createImage("/newEf/58.png");
            ai[53] = Image.createImage("/newEf/59.png");
            ai[54] = Image.createImage("/newEf/60.png");
            ai[55] = Image.createImage("/newEf/61.png");
            ai[63] = Image.createImage("/newEf/63.png");
            ai[64] = Image.createImage("/newEf/64.png");
            ai[65] = Image.createImage("/newEf/65.png");
            I = new aab(ai[32], 12, 13);
        }
        acf.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v15, types: [iz[][][]] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18, types: [iz] */
    /* JADX WARN: Type inference failed for: r0v7, types: [iz[][][]] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static void c(int i2, int i3, int i4) {
        acf.b(new StringBuffer("/wpsplash/").append(new String[]{"kiem", "daidao", "phapsu", "bua", "cung"}[i2]).append("/").append(i3).toString());
        Object r0 = hw.cp[i2][i3];
        r0[i4] = new iz();
        try {
            byte[] bArrC = acf.a.c(new StringBuffer(String.valueOf(i4)).append("_h").toString());
            byte[] bArrC2 = acf.a.c("data");
            r0 = hw.cp[i2][i3][i4];
            r0.a = a(bArrC, bArrC2);
        } catch (Exception e2) {
            r0.printStackTrace();
        }
        acf.a();
    }

    public static ga b(int i2, int i3) {
        try {
            Q[i2][i3] = new ga();
            int i4 = i3;
            if (i2 == 3 || i2 == 4 || (i2 == 2 && i4 == 1)) {
                i4 = 0;
            } else if ((i2 == 0 || i2 == 1) && i4 == 2) {
                i4 = 1;
            }
            acf acfVar = new acf(new StringBuffer("/wpsplash/").append(i2).append(".wp").toString(), null);
            Q[i2][i3].g = acfVar.d(new StringBuffer().append(i4).append(".png").toString());
            InputStream inputStreamE = acfVar.e(new StringBuffer(String.valueOf(i4)).append(".d").toString());
            if (inputStreamE != null) {
                for (int i5 = 0; i5 < 4; i5++) {
                    for (int i6 = 0; i6 < 8; i6++) {
                        Q[i2][i3].a[i5][i6] = inputStreamE.read();
                        Q[i2][i3].b[i5][i6] = inputStreamE.read();
                        Q[i2][i3].c[i5][i6] = a(inputStreamE);
                        Q[i2][i3].d[i5][i6] = a(inputStreamE);
                        Q[i2][i3].e[i5][i6] = inputStreamE.read();
                        Q[i2][i3].f[i5][i6] = inputStreamE.read();
                    }
                }
            }
            acf.a();
        } catch (IOException unused) {
            Q[i2][i3] = null;
        }
        return Q[i2][i3];
    }

    public static void e() {
        ak = null;
    }

    public static void a(int i2, byte[] bArr) {
        ace aceVar = T[i2];
        new StringBuffer("m").append(i2).toString();
        aceVar.a(i2, "", bArr[0], bArr[1], bArr[2], bArr[3], bArr[4], bArr[5], bArr[6], bArr[7], bArr[8]);
    }

    public static void f() {
        if (T != null) {
            for (int i2 = 0; i2 < T.length; i2++) {
                if (T[i2] != null) {
                    T[i2].a = null;
                    T[i2].p = null;
                }
            }
        }
    }

    public static void g() {
        f();
        ap.clear();
    }

    public static br c(int i2, int i3) throws IOException {
        Hashtable hashtable = (Hashtable) U.elementAt(i2);
        br brVar = (br) hashtable.get(new StringBuffer(String.valueOf(i3)).toString());
        br brVar2 = brVar;
        if (brVar == null) {
            br brVar3 = new br(i2, i3);
            brVar2 = brVar3;
            brVar3.c = (int) (System.currentTimeMillis() / 1000);
            if (brVar2.b == null) {
                go.a().d(-1, i2, i3);
            }
            hashtable.put(new StringBuffer(String.valueOf(i3)).toString(), brVar2);
        }
        if (brVar2.b == null && (System.currentTimeMillis() / 1000) - brVar2.c == 15) {
            go.a().d(-1, i2, i3);
            brVar2.c = (int) (System.currentTimeMillis() / 1000);
        }
        brVar2.a = (int) (System.currentTimeMillis() / 1000);
        return brVar2;
    }

    public static void a(Graphics graphics, int i2, int i3, int i4, int i5) {
        if (i5 == 1 && am != null) {
            am.a(graphics, i2, i5, i3, i4);
        }
        if (i5 == 0 && an != null) {
            an.a(graphics, i2, i5, i3, i4);
        }
        if (i5 != 2 || ao == null) {
            return;
        }
        ao.a(graphics, i2, i5, i3, i4);
    }

    public static void h() {
        if (am == null) {
            am = c(1, 54);
        }
        if (an == null) {
            an = c(0, 54);
        }
        if (ao == null) {
            ao = c(2, 27);
        }
    }

    public static vp h(int i2) {
        vp vpVar = (vp) ap.get(new StringBuffer().append(i2).toString());
        vp vpVar2 = vpVar;
        if (vpVar == null) {
            vp vpVar3 = new vp();
            vpVar2 = vpVar3;
            vpVar3.f = (short) i2;
            ap.put(new StringBuffer().append(i2).toString(), vpVar2);
        }
        return vpVar2;
    }

    public static int i(int i2) {
        vp vpVarH = h(i2);
        if (vpVarH == null || vpVarH.e == null) {
            return 0;
        }
        return vpVarH.e.getHeight();
    }

    public static int j(int i2) {
        vp vpVarH = h(i2);
        if (vpVarH == null || vpVarH.e == null) {
            return 0;
        }
        return vpVarH.e.getWidth();
    }

    public static int k(int i2) {
        vp vpVarH = h(i2);
        if (vpVarH != null) {
            return vpVarH.b;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.InputStream] */
    public static int a(InputStream inputStream) throws IOException {
        Object r0 = new byte[1];
        try {
            r0 = inputStream.read(r0, 0, 1);
        } catch (IOException e2) {
            r0.printStackTrace();
        }
        return r0[0] == true ? 1 : 0;
    }

    public static final void l(int i2) {
        InputStream resourceAsStream;
        if (k == null) {
            try {
                if (i2 > 200) {
                    try {
                        k = Image.createImage("/t_thanh.png");
                    } catch (Exception e2) {
                        byte[] bArrA = aai.a(acv.M[1]);
                        k = Image.createImage(bArrA, 0, bArrA.length);
                    }
                    resourceAsStream = "".getClass().getResourceAsStream("/t_thanh.type");
                    L = Image.createImage("/t_thanh_s.png");
                } else if (i2 < 110) {
                    k = Image.createImage("/t.png");
                    resourceAsStream = "".getClass().getResourceAsStream("/t.type");
                    L = Image.createImage("/t_small.png");
                } else {
                    try {
                        k = Image.createImage("/t_hang.png");
                    } catch (Exception e3) {
                        byte[] bArrA2 = aai.a(acv.M[0]);
                        k = Image.createImage(bArrA2, 0, bArrA2.length);
                    }
                    resourceAsStream = "".getClass().getResourceAsStream("/t_hang.type");
                    L = Image.createImage("/t_hang_s.png");
                }
                try {
                    ls.h = null;
                    ls.h = new int[resourceAsStream.available()];
                    for (int i3 = 0; i3 < ls.h.length; i3++) {
                        ls.h[i3] = resourceAsStream.read();
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
        }
    }

    public static void a(Graphics graphics, int i2, int i3) {
        int i4 = i2 - 10;
        int i5 = i3 + 14;
        graphics.drawImage(C[2], i4 + 15, i5, 20);
        graphics.drawImage(C[2], i4 + 85, i5, 20);
        graphics.drawImage(C[2], i4 + 15, i5 + 46, 20);
        graphics.drawImage(C[2], i4 + 85, i5 + 46, 20);
        if (acv.q == g.e()) {
            graphics.drawImage(C[2], i4 + 15, (i5 + 92) - 10, 20);
            graphics.drawImage(C[2], i4 + 85, (i5 + 92) - 10, 20);
        } else {
            graphics.drawImage(C[2], i4 + 15, i5 + 92, 20);
            graphics.drawImage(C[2], i4 + 85, i5 + 92, 20);
            graphics.drawImage(C[2], i4 + 15, i5 + 92 + 5, 20);
            graphics.drawImage(C[2], i4 + 85, i5 + 92 + 5, 20);
        }
        int i6 = i4 + 12;
        int i7 = i3 + 11;
        int i8 = acv.q == g.e() ? 129 : 144;
        for (int i9 = 0; i9 < 3; i9++) {
            graphics.setColor(W[i9]);
            graphics.drawRect(i6 + i9, i7 + i9, 144 - (i9 << 1), (i8 - (i9 << 1)) + 5);
        }
        graphics.drawImage(C[0], i4 + 10, i3 + 9, 20);
        graphics.drawRegion(C[0], 0, 0, 18, 19, 2, i4 + 159, i3 + 9, 24);
        if (acv.q == g.e()) {
            graphics.drawRegion(C[0], 0, 0, 18, 19, 6, i4 + 10, i3 + 148, 36);
            graphics.drawRegion(C[0], 0, 0, 18, 19, 3, i4 + 159, i3 + 148, 40);
        } else {
            graphics.drawRegion(C[0], 0, 0, 18, 19, 6, i4 + 10, i3 + 163, 36);
            graphics.drawRegion(C[0], 0, 0, 18, 19, 3, i4 + 159, i3 + 163, 40);
        }
    }

    public static void b(Graphics graphics, int i2, int i3, int i4, int i5) {
        graphics.setColor(34949);
        graphics.fillRect(i2, i3, i4, i5);
        graphics.setColor(11908790);
        graphics.drawRect(i2, i3, i4, i5);
    }

    public static void c(Graphics graphics, int i2, int i3, int i4, int i5) {
        int i6 = (i4 / 70) + 1;
        int i7 = (i5 / 47) + 1;
        graphics.setClip(i2, i3, i4, i5);
        for (int i8 = 0; i8 < i6; i8++) {
            for (int i9 = 0; i9 < i7; i9++) {
                graphics.drawImage(C[2], i2 + (i8 * 70), i3 + (i9 * 47), 0);
            }
        }
        graphics.setClip(0, 0, acv.m, acv.n);
        for (int i10 = 0; i10 < 3; i10++) {
            graphics.setColor(W[i10]);
            graphics.drawRect(i2 + i10, i3 + i10, i4 - (i10 << 1), i5 - (i10 << 1));
        }
        graphics.drawImage(C[0], i2 - 2, i3 - 2, 0);
        graphics.drawRegion(C[0], 0, 0, 18, 19, 2, (i2 + i4) - 15, i3 - 2, 0);
        graphics.drawRegion(C[0], 0, 0, 18, 19, 6, i2 - 2, (i3 + i5) - 15, 0);
        graphics.drawRegion(C[0], 0, 0, 18, 19, 3, (i2 + i4) - 15, (i3 + i5) - 16, 0);
        graphics.drawImage(C[1], i2 + (i4 / 2), i3 - 4, 3);
    }

    public static void a(Graphics graphics, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        graphics.setColor(i7);
        graphics.drawRect(i2, i3, i4, i5);
        graphics.setColor(i8);
        if (i6 < i4) {
            int i9 = aq;
            int i10 = i9;
            if (i9 + i6 >= i4) {
                i10 = i4 - i6;
            }
            graphics.fillRect(i2 + i6, i3, i10, 1);
        } else if (i6 < i4 + i5) {
            int i11 = aq;
            int i12 = i11;
            if (i11 + (i6 - i4) >= i5) {
                i12 = i5 - (i6 - i4);
            }
            graphics.fillRect(i2 + i4, i3 + (i6 - i4), 1, i12);
        } else if (i6 < (i4 << 1) + i5) {
            int i13 = aq;
            int i14 = i13;
            if (i13 + ((i6 - i4) - i5) >= i4) {
                i14 = i4 - ((i6 - i4) - i5);
            }
            graphics.fillRect((i2 + (i4 - ((i6 - i4) - i5))) - i14, i3 + i5, i14, 1);
        } else if (i6 < ((i4 * i5) << 1)) {
            int i15 = aq;
            int i16 = i15;
            if (i15 + ((i6 - (i4 << 1)) - i5) >= i5) {
                i16 = i5 - ((i6 - (i4 << 1)) - i5);
            }
            graphics.fillRect(i2, (i3 + (i5 - ((i6 - (i4 << 1)) - i5))) - i16, 1, i16);
        }
        int i17 = ar + 1;
        ar = i17;
        if (i17 >= 4) {
            ar = 0;
        }
    }

    public static void d(Graphics graphics, int i2, int i3, int i4, int i5) {
        int i6 = (i4 / 70) + 1;
        graphics.setClip(i2, i3, i4, i5);
        for (int i7 = 0; i7 < i6; i7++) {
            graphics.drawImage(C[2], i2 + (i7 * 70), i3, 0);
        }
        graphics.setColor(277044);
        graphics.fillRect(i2, i3 + 25, i4, i5);
        graphics.setClip(0, 0, acv.m, acv.n);
        for (int i8 = 0; i8 < 3; i8++) {
            graphics.setColor(W[i8]);
            graphics.drawRect(i2 + i8, i3 + i8, (i4 - (i8 << 1)) - 1, (i5 - (i8 << 1)) - 1);
            graphics.fillRect(i2 + 3, i3 + 25, i4 - 6, 1);
        }
        graphics.drawImage(C[0], i2 - 2, i3 - 2, 0);
        graphics.drawRegion(C[0], 0, 0, 18, 19, 2, i2 + i4 + 2, i3 - 2, 24);
        graphics.drawRegion(C[0], 0, 0, 18, 19, 6, i2 - 2, i3 + i5 + 2, 36);
        graphics.drawRegion(C[0], 0, 0, 18, 19, 3, i2 + i4 + 2, i3 + i5 + 2, 40);
    }

    public static void a(Graphics graphics, int i2, int i3, int i4, int i5, int i6, String str, boolean z2, int i7) {
        int i8 = (i4 / 70) + 1;
        graphics.setClip(i2, i3, i4, i5);
        for (int i9 = 0; i9 < i8; i9++) {
            graphics.drawImage(C[2], i2 + (i9 * 70), i3, 0);
        }
        graphics.setColor(277044);
        graphics.fillRect(i2, i3 + 25, i4, i5);
        graphics.setClip(0, 0, acv.m, acv.n);
        for (int i10 = 0; i10 < 3; i10++) {
            graphics.setColor(W[i10]);
            graphics.drawRect(i2 + i10, i3 + i10, (i4 - (i10 << 1)) - 1, (i5 - (i10 << 1)) - 1);
        }
        graphics.fillRect(i2 + 3, i3 + 25, i4 - 6, 1);
        if (z2) {
            graphics.fillRect(i2 + 3, i3 + 25 + i6 + i7, i4 - 6, 1);
            graphics.fillRect(i2 + 3, ((i3 + i6) + i7) - 2, i4 - 6, 1);
        } else {
            graphics.fillRect(i2 + 3, i3 + 25 + i6 + i7, i4 - 6, 1);
        }
        d.j[0].a(graphics, str, i2 + (i4 / 2), i3 + 8, 2);
        graphics.drawImage(C[0], i2 - 2, i3 - 2, 0);
        graphics.drawRegion(C[0], 0, 0, 18, 19, 2, i2 + i4 + 2, i3 - 2, 24);
        graphics.drawRegion(C[0], 0, 0, 18, 19, 6, i2 - 2, i3 + i5 + 2, 36);
        graphics.drawRegion(C[0], 0, 0, 18, 19, 3, i2 + i4 + 2, i3 + i5 + 2, 40);
    }

    public static void e(Graphics graphics, int i2, int i3, int i4, int i5) {
        ko.a(graphics, (short) (i2 + 5500), i3, i4, i5);
    }

    public static void a(Graphics graphics, int i2, int i3, int i4) {
        ko.a(graphics, (short) (i2 + 6500), i3, i4, 3);
    }

    public static void b(Graphics graphics, int i2, int i3, int i4) {
        ko.a(graphics, (short) (i2 + 6500), i3, i4, 3);
    }

    public static Image b(byte[] bArr) {
        return Image.createImage(bArr, 0, bArr.length);
    }

    public static int m(int i2) {
        return as.nextInt(i2);
    }

    public static int d(int i2, int i3) {
        return as.nextInt(2) == 0 ? i2 : i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String[], java.lang.Throwable] */
    public static String[] e(int i2, int i3) {
        Object r0;
        try {
            r0 = aa[i2][i3];
            return r0;
        } catch (Exception e2) {
            r0.printStackTrace();
            return null;
        }
    }

    public static short[] f(int i2, int i3) {
        try {
            return ab[i2][i3];
        } catch (Exception unused) {
            return null;
        }
    }

    public static Image i() {
        if (ak == null) {
            acf.b("/main.sh");
            ak = acf.a("waypoint");
            acf.a();
        }
        return ak;
    }

    public static Image a(Image image) {
        int width = image.getWidth();
        int height = image.getHeight();
        int[] iArr = new int[width * height];
        image.getRGB(iArr, 0, width, 0, 0, width, height);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (iArr[i2] == -65315) {
                iArr[i2] = 16777215;
            }
        }
        return Image.createRGBImage(iArr, width, height, true);
    }

    public static int n(int i2) {
        return as.nextInt(i2);
    }

    public static int a(int i2, int i3, int i4, int i5) {
        int i6;
        int i7 = i2 - i4;
        int i8 = i3 - i5;
        int i9 = (i7 * i7) + (i8 * i8);
        if (i9 <= 0) {
            return 0;
        }
        int i10 = (i9 + 1) / 2;
        do {
            i6 = i10;
            i10 = (i10 / 2) + (i9 / (i10 * 2));
        } while (Math.abs(i6 - i10) > 1);
        return i10;
    }

    public static int o(int i2) {
        int iNextInt = 0;
        while (true) {
            int i3 = iNextInt;
            if (i3 != 0) {
                return i3;
            }
            iNextInt = as.nextInt() % 3;
        }
    }

    public static int b(int i2, int i3, int i4, int i5) {
        return Math.abs(i2 - i3) + Math.abs(i4 - i5);
    }
}
