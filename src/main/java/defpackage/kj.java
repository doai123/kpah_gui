package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:kj.class */
public final class kj extends aae {
    private mm i;
    private mm o;
    private static short v;
    public int d;
    private int w;
    private int x;
    private int y;
    private int z;
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int J;
    private int K;
    private s N;
    private s O;
    public aae e;
    private boolean Q;
    public boolean g;
    private int T;
    private int U;
    private byte[] W;
    public static Vector a = new Vector();
    private static String[] p = {"Chợ", "Tìm", "Đang bán", "Hành trang", "Kho", "Bid"};
    public static short[] b = new short[6];
    public static short[] c = new short[6];
    private static String[][] q = {new String[]{"Loại:", "Level:", "Phẩm:", "Màu:", "Cộng:"}, new String[]{"N.vật"}, new String[0]};
    private static String[] r = {"áo", "Quần", "Nón", "Kiếm", "Đao", "Bút", "Búa", "Cung", "Nhẫn", "Dây chuyền", "Giày", "Găng tay", "Ngọc bội", "Giáp linh thú", "Hộ uyển", "Nón linh thú", "Bàn đạp", "Yên cương", "Phi phong"};
    private static byte[] s = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 14, 15, 16, 17, 18, 19};
    private static String[] t = {"Nhất phẩm", "Nhị phẩm", "Tam phẩm", "Tứ phẩm", "Khác"};
    private static String[] u = {"Trắng", "Xanh", "Đỏ", "Hoàn mỹ"};
    public static long h = 0;
    private int I = 1;
    private int L = 0;
    private boolean P = true;
    private byte R = 0;
    private String[] S = {""};
    public String f = "";
    private Image V = null;
    private s M = new s("", new dg(this));

    public final void e() {
        this.d = -1;
        this.w = 0;
        this.G = 1;
        this.P = true;
        this.Q = !acv.K;
        this.H = 0;
        this.J = 0;
        this.K = 0;
        this.I = 1;
        this.g = false;
        this.S = new String[]{""};
        this.i.a();
        this.o.a();
        l();
    }

    public kj() {
        a.addElement(new Vector());
        a.addElement(new Vector());
        a.addElement(new Vector());
        a.addElement(new Vector());
        a.addElement(new Vector());
        a.addElement(new Vector());
    }

    @Override // defpackage.aae
    public final void a() {
        b();
        super.a();
    }

    @Override // defpackage.aae
    public final void a(aae aaeVar) {
        this.e = aaeVar;
        b();
        super.a(aaeVar);
    }

    @Override // defpackage.aae
    public final void b() {
        if (acv.K) {
            q[1][0] = "Nhân vật";
        }
        if (this.V == null) {
            try {
                this.V = Image.createImage("/0.png");
            } catch (Exception e) {
            }
        }
        int i = acv.m - 6;
        int i2 = acv.n - 30;
        if (i > 320) {
            i = 320;
        }
        if (i2 > 240) {
            i2 = 240;
        }
        this.z = i;
        this.A = i2;
        this.x = (acv.m / 2) - (this.z / 2);
        this.y = ((acv.n / 2) - (this.A / 2)) - 10;
        if (this.y < 8) {
            this.y = 8;
        }
        this.D = acv.m - 40;
        if (this.D > 200) {
            this.D = 200;
        }
        this.E = acv.n - 80;
        if (this.E > 180) {
            this.E = 180;
        }
        this.B = (acv.m / 2) - (this.D / 2);
        this.C = (acv.n / 2) - (this.E / 2);
        if (this.C < 5) {
            this.C = 5;
        }
        for (int i3 = 0; i3 < q[0].length; i3++) {
            if (v < d.j[0].a(q[0][i3])) {
                v = (short) d.j[0].a(q[0][i3]);
            }
        }
        v = (short) (v + 5);
        this.d = -1;
        this.Q = !acv.K;
        this.g = false;
        this.H = 0;
        this.J = 0;
        this.K = 0;
        this.I = 1;
        this.k = new s(acv.K ? "" : "Chọn", new df(this));
        this.l = new s("Đóng", new dd(this));
        this.N = new s("Menu", new cx(this));
        this.O = new s("Thông tin ", new cw(this));
        this.i = new mm();
        this.i.a();
        this.o = new mm();
        this.o.a();
        l();
        super.b();
        if (acv.K) {
            l();
            this.A -= 10;
        }
    }

    public final void a(Vector vector) {
        if (this.Q) {
            return;
        }
        this.g = false;
        vector.addElement(new s("Bán", new cv(this)));
        vector.addElement(new s("Bán đấu giá", new cs(this)));
    }

    public final void a(int i, ql qlVar) {
        if (qlVar.e.equals(acv.s.t.an)) {
            acv.a("Không thể mua vật phẩm do mình đăng bán");
        } else {
            acv.b("Bạn có muốn mua vật phẩm này không ?", new kb(this, i));
        }
    }

    protected final void f() throws IOException {
        Vector vector = (Vector) a.elementAt(this.G);
        if ((!this.Q || acv.K) && vector.size() != 0) {
            this.w = 0;
            ql qlVar = null;
            if (this.d >= 0 && this.d < vector.size()) {
                ql qlVar2 = (ql) vector.elementAt(this.d);
                qlVar = qlVar2;
                if (!qlVar2.F) {
                    qlVar.F = true;
                    go.a().a(qlVar.i, acv.s.t.cH);
                }
            }
            String[] strArrA = {""};
            if (qlVar != null) {
                if (qlVar.J > 0) {
                    this.W = new byte[qlVar.J];
                    for (int i = 0; i < qlVar.J; i++) {
                        this.W[i] = -1;
                    }
                    byte b2 = 0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= qlVar.H.size()) {
                            break;
                        }
                        zu zuVar = (zu) qlVar.H.elementAt(i2);
                        if (zuVar.a(false) == 3) {
                            for (int i3 = 0; i3 < qlVar.I; i3++) {
                                byte b3 = b2;
                                b2 = (byte) (b3 + 1);
                                this.W[b3] = yi.ad[zuVar.c() - 10];
                            }
                        } else {
                            i2++;
                        }
                    }
                }
                strArrA = d.j[0].a(qlVar.a(false), this.D - 10);
            }
            this.S = new String[]{""};
            this.S = strArrA;
            this.g = true;
        }
    }

    protected final void g() {
        Vector vector = (Vector) a.elementAt(this.G);
        if (this.d < 0 || this.d >= vector.size()) {
            return;
        }
        ql qlVar = (ql) vector.elementAt(this.d);
        if (ql.a(qlVar.b().k[9]) || qlVar.w > 0) {
            acv.a("Không thể bán vật phẩm này");
            return;
        }
        bz bzVar = new bz(10, 40, 120, aae.an);
        bzVar.c(3);
        bzVar.a = true;
        bzVar.a("100000");
        px.e().l = bzVar.e;
        bz bzVar2 = new bz(10, 75, 120, aae.an);
        bzVar2.c(3);
        bzVar2.a("10000");
        px.e().a(acv.o - 70, (acv.n - aae.an) - 120, 140, 100, "NHẬP GIÁ BÁN", new s("Bán", new hv(bzVar, bzVar2, qlVar)));
        px.e().b = new hj(bzVar, bzVar2);
        px.e().a(acv.J);
    }

    private void a(Graphics graphics, int i, int i2) {
        graphics.setColor(9605778);
        graphics.fillRect(i, i2, this.z + 2, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        if (this.e != null) {
            this.e.a(graphics);
        }
        acv.a(graphics);
        yi.c(graphics, this.x, this.y, this.z, this.A);
        graphics.setColor(7961465);
        graphics.fillRect(acv.o - 51, this.y + 7, 102, 22);
        graphics.setColor(!this.Q ? 2368548 : 30611);
        graphics.fillRect(acv.o - 50, this.y + 8, 100, 20);
        d.j[0].a(graphics, p[this.G], acv.m / 2, this.y + 10, 2);
        graphics.drawImage(yi.D, (acv.o - 40) + this.T, this.y + 17, 3);
        graphics.drawRegion(yi.D, 0, 0, 11, 7, 2, acv.o + 40 + this.U, this.y + 17, 3);
        d.i[0].a(graphics, new StringBuffer(String.valueOf(h)).append("$").toString(), (this.x + this.z) - 4, (this.y + this.A) - 12, 1);
        if (this.G == 1) {
            int i = aae.ao + 10;
            int i2 = this.y + 40;
            if (this.P) {
                this.i.a(q[0].length, i, this.x + 6, this.y + 40, this.z, this.A - 40, true, 0);
                this.i.a(graphics, this.x + 6, this.y + 40, this.z - 12, this.A - 55);
                for (int i3 = 0; i3 < q[this.R].length; i3++) {
                    d.j[0].a(graphics, q[this.R][i3], this.x + 6, i2 + (i3 * i), 0);
                }
                String[] strArr = new String[2];
                strArr[0] = new String[]{r[this.H], new StringBuffer(String.valueOf(this.I)).toString(), t[this.J], u[this.K], new StringBuffer(String.valueOf(this.L)).toString()};
                String[] strArr2 = new String[1];
                strArr2[0] = this.f.equals("") ? "Nhập tên" : this.f;
                strArr[1] = strArr2;
                int i4 = this.K;
                if (this.K == 1) {
                    i4 = 3;
                } else if (this.K == 3) {
                    i4 = 1;
                }
                int i5 = 0;
                while (i5 < strArr[this.R].length) {
                    int i6 = (acv.m / 2) - 40 <= (this.x + 6) + v ? this.x + 6 + v : (acv.m / 2) - 40;
                    int i7 = i2 + (i5 * i);
                    String str = strArr[this.R][i5];
                    d dVar = d.j[i5 == 3 ? i4 : 0];
                    int i8 = i5;
                    int i9 = i6;
                    graphics.drawImage(yi.D, i9 + 100 + (this.d == i8 ? this.F : 0), i7 + 7, 3);
                    graphics.drawRegion(yi.D, 0, 0, 11, 7, 2, i9 - (this.d == i8 ? this.F : 0), i7 + 7, 3);
                    dVar.a(graphics, str, i9 + 50, i7, 2);
                    i5++;
                }
            } else {
                a(graphics, (Vector) a.elementAt(1), true);
            }
        } else {
            a(graphics, (Vector) a.elementAt(this.G), false);
        }
        if (this.g) {
            b(graphics);
        }
        super.a(graphics);
    }

    private void a(Graphics graphics, Vector vector, boolean z) {
        int i = (aae.ao * 3) + 10;
        this.i.a(vector.size(), i, this.x + 6, this.y + 40, this.z, this.A - 40, true, 0);
        this.i.a(graphics, this.x + 6, this.y + 40, this.z - 12, this.A - 55);
        boolean z2 = false;
        for (int i2 = 0; i2 < vector.size(); i2++) {
            ql qlVar = (ql) vector.elementAt(i2);
            int i3 = this.y + 40 + (i2 * i);
            yc ycVarB = yi.b((int) qlVar.r);
            if ((i3 + i) - this.i.b >= this.y + 30 && i3 - this.i.b <= this.y + this.A) {
                if (this.d == i2) {
                    graphics.setColor(34949);
                    graphics.fillRect(this.x - 1, i3 - 5, this.z - 2, i);
                    z2 = true;
                }
                if (qlVar.N > 0) {
                    graphics.drawImage(this.V, this.x + 12, i3 + 20, 0);
                }
                a(graphics, this.x, i3 - 5);
                graphics.drawImage(yi.t, this.x + 6, i3, 0);
                String[] strArrC = qlVar.c();
                for (int i4 = 0; i4 < strArrC.length; i4++) {
                    byte bCharAt = (byte) (strArrC[i4].charAt(0) - '0');
                    int i5 = 1;
                    if (!nu.a(strArrC[i4].charAt(0))) {
                        bCharAt = 0;
                        i5 = 0;
                    }
                    d.j[bCharAt >= 5 ? (byte) 0 : bCharAt].a(graphics, strArrC[i4].substring(i5), 30 + this.x, i3 + (i4 * aae.ao) + 2, 0);
                }
                ko.a(graphics, ycVarB.h, 16 + this.x, i3 + 8);
            }
        }
        a(graphics, this.x, ((this.y + 40) + (vector.size() * i)) - 5);
        if (z2) {
            if (this.d == 0 || this.d == 1) {
                acv.a(graphics);
                vector.elementAt(this.d);
            }
        }
    }

    private void b(Graphics graphics) {
        acv.a(graphics);
        graphics.setColor(16774720);
        graphics.fillRect(this.B - 1, this.C - 1, this.D + 2, this.E + 2);
        graphics.setColor(25695);
        graphics.fillRect(this.B, this.C, this.D, this.E);
        this.o.a(this.S.length, aae.ao + 2, this.B, this.C, this.D, this.E, true, 0);
        this.o.a(graphics, this.B, this.C, this.D, this.E);
        int i = 0;
        for (int i2 = 0; i2 < this.S.length; i2++) {
            if (i2 == 1 && this.W != null && this.W.length > 0) {
                for (int i3 = 0; i3 < this.W.length; i3++) {
                    graphics.drawImage(yi.M, this.B + 12 + (i3 * 20), this.C + 12 + i, 3);
                    if (this.W[i3] != -1) {
                        yi.a(graphics, this.W[i3], this.B + 12 + (i3 * 20), this.C + 12 + i);
                    }
                }
                i += 18;
            }
            if (!this.S[i2].equals("")) {
                byte bCharAt = (byte) (this.S[i2].charAt(0) - '0');
                int i4 = 1;
                if (!nu.a(this.S[i2].charAt(0))) {
                    bCharAt = 0;
                    i4 = 0;
                }
                d.j[bCharAt >= 5 ? (byte) 0 : bCharAt].a(graphics, this.S[i2].substring(i4), this.B + 4, this.C + 4 + (i2 * (aae.ao + 2)) + i, 0);
            }
        }
    }

    @Override // defpackage.aae
    public final void d() {
        if (this.e != null) {
            this.e.d();
        }
        if (this.F > 0) {
            this.F--;
        }
        if (this.F <= 0) {
            this.F = 5;
        }
        if (this.T < 0) {
            this.T++;
        }
        if (this.U > 0) {
            this.U--;
        }
        if (acv.w == null && !acv.u.a) {
            if (this.g) {
                aca acaVarB = this.o.b();
                if (acaVarB.a || acaVarB.c) {
                    this.w = acaVarB.b;
                }
                this.o.c();
            } else {
                aca acaVarB2 = this.i.b();
                if (acaVarB2.a || acaVarB2.c) {
                    this.d = acaVarB2.b;
                }
                if (acv.a(this.x, this.y + 30, this.z, this.A - 30) && acv.g) {
                    acv.g = false;
                    if (acaVarB2.b != -1 && this.k != null) {
                        this.k.b.a();
                    }
                }
                this.i.c();
            }
        }
        super.d();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        if (this.Q) {
            if (acv.c[4]) {
                acv.c[4] = false;
                this.G--;
                if (this.G < 0) {
                    this.G = p.length - 1;
                }
                this.T = -5;
                this.i.a();
                this.d = -1;
                l();
            } else if (acv.c[6]) {
                acv.c[6] = false;
                this.G++;
                if (this.G > p.length - 1) {
                    this.G = 0;
                }
                this.U = 5;
                this.i.a();
                this.d = -1;
                l();
            }
            if (acv.c[8]) {
                acv.c[8] = false;
                this.d = 0;
                this.Q = false;
                l();
            }
        } else {
            int size = ((Vector) a.elementAt(this.G)).size();
            if (this.P && this.G == 1) {
                if (acv.c[2]) {
                    acv.c[2] = false;
                    this.d--;
                    if (this.d <= -1) {
                        this.d = -1;
                        this.Q = true;
                        l();
                    }
                    this.i.a(this.d * this.i.e);
                } else if (acv.c[8]) {
                    acv.c[8] = false;
                    this.d++;
                    if (this.d > q[this.R].length - 1) {
                        this.d = 0;
                    }
                    this.i.a(this.d * this.i.e);
                }
            } else if (!this.Q) {
                if (acv.c[2]) {
                    acv.c[2] = false;
                    if (this.g) {
                        this.w--;
                        if (this.w < 0) {
                            this.w = this.S.length - 1;
                        }
                        this.o.a(this.w * this.o.e);
                    } else {
                        this.d--;
                        if (this.d <= -1) {
                            this.d = -1;
                            this.Q = true;
                        }
                        l();
                        this.i.a(this.d * this.i.e);
                    }
                } else if (acv.c[8]) {
                    acv.c[8] = false;
                    if (this.g) {
                        this.w++;
                        if (this.w > this.S.length - 1) {
                            this.w = 0;
                        }
                        this.o.a(this.w * this.o.e);
                    } else {
                        this.d++;
                        if (this.d > size - 1) {
                            this.d = 0;
                        }
                        l();
                        this.i.a(this.d * this.i.e);
                    }
                }
            }
        }
        super.c();
        if (acv.w != null || acv.u.a || this.g) {
            return;
        }
        switch (this.G) {
            case 0:
                if (acv.g) {
                    if (acv.a((acv.m / 2) - 40 <= (this.x + 6) + v ? this.x + 6 + v : (acv.m / 2) - 40, this.y + 30, 100, 4 * (aae.ao + 10))) {
                        int i = (acv.k - (this.y + 30)) / (aae.ao + 10);
                        acv.g = false;
                        l();
                        if (i >= 0 && i <= 3) {
                            this.d = i;
                            if (this.k != null) {
                                this.k.b.a();
                                break;
                            }
                        }
                    }
                }
                break;
        }
        if (acv.g) {
            this.Q = false;
            acv.g = false;
            if (acv.k >= this.y && acv.k <= this.y + 25) {
                if (acv.j > this.x && acv.j < acv.m / 2) {
                    this.G--;
                    if (this.G < 0) {
                        this.G = p.length - 1;
                    }
                    this.T = -5;
                    this.i.a();
                    this.d = -1;
                    l();
                } else if (acv.j < (acv.m / 2) + (this.z / 2) && acv.j > acv.m / 2) {
                    this.G++;
                    if (this.G > p.length - 1) {
                        this.G = 0;
                    }
                    this.U = 5;
                    this.i.a();
                    this.d = -1;
                    l();
                }
            }
            if (((Vector) a.elementAt(this.G)).size() > 0 && this.d == -1) {
                this.d = 0;
            }
            l();
        }
    }

    public final void h() throws IOException {
        this.P = false;
        this.d = -1;
        if (this.R == 0) {
            go.a().b(this.I, s[this.H], this.K, this.J + 1, this.L);
        } else if (this.R == 1) {
            go.a().g(this.f);
        }
    }

    public final void i() throws IOException {
        if (acv.q == px.e()) {
        }
        if (this.G != 1) {
            if (!acv.K) {
                f();
                return;
            }
            Vector vector = new Vector();
            vector.addElement(this.O);
            acv.u.a(vector, 2);
            return;
        }
        if (!this.P) {
            if (!acv.K) {
                f();
                return;
            }
            Vector vector2 = new Vector();
            vector2.addElement(this.O);
            acv.u.a(vector2, 2);
            return;
        }
        Vector vector3 = new Vector();
        if (this.R != 0) {
            if (this.R != 1 || this.d <= -1) {
                return;
            }
            acv.y.a("Nhập tên", new jy(this), 0, 25, true);
            acv.w = acv.y;
            return;
        }
        switch (this.d) {
            case 0:
                for (int i = 0; i < r.length; i++) {
                    vector3.addElement(new s(r[i], new ke(this)));
                }
                acv.u.a(vector3, 2);
                break;
            case 1:
                acv.y.a("Nhập số", new kd(this), 3, 3, true);
                acv.w = acv.y;
                break;
            case 2:
                for (int i2 = 0; i2 < t.length; i2++) {
                    vector3.addElement(new s(t[i2], new jx(this)));
                }
                acv.u.a(vector3, 2);
                break;
            case 3:
                for (int i3 = 0; i3 < u.length; i3++) {
                    vector3.addElement(new s(u[i3], new jv(this)));
                }
                acv.u.a(vector3, 2);
                break;
            case 4:
                for (int i4 = 0; i4 < 16; i4++) {
                    vector3.addElement(new s(new StringBuffer("Cộng ").append(i4).toString(), new jz(this)));
                }
                acv.u.a(vector3, 2);
                break;
        }
    }

    public static void j() {
        a.setElementAt(ql.f(), 3);
    }

    public final boolean k() {
        return this.G == 0 ? ((Vector) a.elementAt(this.G)).size() > 0 && !this.Q && this.d < ((Vector) a.elementAt(this.G)).size() && this.d >= 0 && ((ql) ((Vector) a.elementAt(this.G)).elementAt(this.d)).N > 0 : this.G == 1 && !this.P && ((Vector) a.elementAt(this.G)).size() > 0 && !this.Q && this.d < ((Vector) a.elementAt(this.G)).size() && this.d >= 0 && ((ql) ((Vector) a.elementAt(this.G)).elementAt(this.d)).N > 0;
    }

    public final void l() {
        if (this.G == 3) {
            j();
        }
        if (this.G == 0) {
            if (k()) {
                this.j = new s("Menu", new jn(this));
                return;
            } else if (this.Q) {
                this.j = new s("", new ka(this));
                return;
            } else {
                if (((Vector) a.elementAt(this.G)).size() > 0) {
                    this.j = new s("Mua", new jo(this));
                    return;
                }
                return;
            }
        }
        if (this.G == 1) {
            this.j = new s("Menu", new jg(this));
            return;
        }
        if (this.G == 2) {
            this.j = this.M;
            return;
        }
        if (this.G == 3) {
            this.j = this.N;
            return;
        }
        if (this.G == 4) {
            Vector vector = (Vector) a.elementAt(this.G);
            if (vector.size() > 0 || h > 0) {
                this.j = new s("Menu", new in(this, vector));
                return;
            } else {
                this.j = new s("", new ia(this));
                return;
            }
        }
        if (this.G == 5) {
            if (((Vector) a.elementAt(this.G)).size() == 0 || this.Q) {
                this.j = new s("", new ie(this));
            } else {
                this.j = new s("Menu", new id(this));
            }
        }
    }

    public final void m() {
        if (this.g) {
            f();
        }
    }

    static int a(kj kjVar) {
        return kjVar.G;
    }

    static void a(kj kjVar, int i) {
        kjVar.H = i;
    }

    static void b(kj kjVar, int i) {
        kjVar.I = i;
    }

    static int b(kj kjVar) {
        return kjVar.I;
    }

    static void c(kj kjVar, int i) {
        kjVar.J = i;
    }

    static void d(kj kjVar, int i) {
        kjVar.K = i;
    }

    static void e(kj kjVar, int i) {
        kjVar.L = i;
    }

    static boolean c(kj kjVar) {
        return kjVar.Q;
    }

    static boolean d(kj kjVar) {
        return kjVar.P;
    }

    static byte e(kj kjVar) {
        return kjVar.R;
    }

    static void a(kj kjVar, byte b2) {
        kjVar.R = b2;
    }

    static void a(kj kjVar, boolean z) {
        kjVar.P = false;
    }
}
