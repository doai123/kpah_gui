package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:ju.class */
public final class ju extends aae {
    private int s;
    private int t;
    private boolean u;
    private int v;
    private int w;
    private bz z;
    public boolean d;
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    private s E;
    private s F;
    private s G;
    private s H;
    private static int I;
    private static int J;
    private static int K;
    private static int L;
    private static int M;
    public static boolean i;
    private String[] P;
    public byte o;
    public static int a = 50;
    public static int b = 50;
    public static int c = 1;
    private static String x = "";
    private int r = 0;
    private String[] N = {"Chế độ thường", "Đánh quái ", "Chọn NPC", "Chế độ chiếm thành", "Chế độ quốc chiến"};
    private String[] O = {"Chọn toàn bộ", "Chỉ chọn quái, người trong chế độ đồ sát và khác quốc gia ", "Chỉ chọn NPC", "Chỉ chọn người khác bang", "Chỉ người khác nước"};
    int[] p = {-1, -1, -1};
    int[] q = {-1, -1, -1};
    private bz y = new bz();

    @Override // defpackage.aae
    public final void a() {
        b();
        this.k.a = "Chọn";
        this.k = this.G;
        this.e = false;
        super.a();
    }

    @Override // defpackage.aae
    public final void b() {
        bz bzVar = this.z;
        bz bzVar2 = this.y;
        int i2 = acv.o;
        bzVar2.f = i2;
        bzVar.f = i2;
        this.y.g = acv.p - 50;
        this.z.g = acv.p - 25;
        this.r = 0;
        this.s = 0;
        this.y.a = false;
        this.z.a = false;
        this.u = true;
    }

    public ju() {
        this.y.h = 30;
        this.y.i = 20;
        this.y.a = false;
        this.y.c(1);
        this.y.a(String.valueOf(a));
        this.z = new bz();
        this.z.h = 30;
        this.z.i = 20;
        this.z.a = false;
        this.z.c(1);
        this.z.a(String.valueOf(b));
        this.G = new s("", new abh(this));
        this.k = this.G;
        this.E = new s("", new abc(this));
        this.F = new s("", new abe(this));
        this.H = new s("", new aax(this));
        this.j = new s("Đóng", new aaz(this));
        this.l = null;
    }

    public final void e() {
        try {
            a = Integer.parseInt(this.y.e());
            b = Integer.parseInt(this.z.e());
        } catch (Exception unused) {
        }
    }

    public final void b(int i2) {
        this.f = false;
        this.h = false;
        this.g = false;
        if (i2 == 0) {
            this.f = true;
            abj.az = true;
            abj.aB = false;
        } else if (i2 == 1) {
            this.g = true;
            abj.az = false;
            abj.aB = true;
        } else if (i2 == 2) {
            this.h = true;
            abj.az = true;
            abj.aB = true;
        } else {
            abj.az = false;
            abj.aB = false;
        }
        abj.aA = abj.az;
        a = Integer.parseInt(this.y.e());
        b = Integer.parseInt(this.z.e());
        c = ((int) (System.currentTimeMillis() / 100)) + 10;
        abj.aC = ((int) (System.currentTimeMillis() / 1000)) + 1;
        acv.s.a();
        if (abj.az) {
            acv.s.t.ah = acv.s.t.cL;
            acv.s.t.ai = acv.s.t.cM;
        }
    }

    @Override // defpackage.aae
    public final void d() throws NumberFormatException, IOException {
        acv.s.d();
        if (!this.e) {
            if (J != I) {
                L = (I - J) << 2;
                K += L;
                J += K >> 4;
                K &= 15;
            }
            if (Math.abs(I - J) < 15 && J < 0) {
                I = 0;
            }
            if (Math.abs(I - J) < 10 && J > M) {
                I = M;
            }
            this.y.d();
            this.z.d();
        }
        super.d();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        if (this.e) {
            boolean z = false;
            boolean z2 = false;
            if (acv.a((acv.m / 2) - 75, (acv.n / 2) - 80, 75, 30)) {
                z = true;
            } else if (acv.a(acv.m / 2, (acv.n / 2) - 80, 75, 30)) {
                z2 = true;
            }
            if (acv.g) {
                if (z) {
                    acv.c[4] = true;
                    acv.g = false;
                } else if (z2) {
                    acv.c[6] = true;
                    acv.g = false;
                }
            }
            if (acv.c[4]) {
                acv.c[4] = false;
                byte b2 = (byte) (abj.at - 1);
                abj.at = b2;
                if (b2 < 0) {
                    abj.at = (byte) (this.N.length - 1);
                }
                f();
                this.v = 5;
            } else if (acv.c[6]) {
                acv.c[6] = false;
                byte b3 = (byte) (abj.at + 1);
                abj.at = b3;
                if (b3 > this.N.length - 1) {
                    abj.at = (byte) 0;
                }
                f();
                this.w = 5;
            }
        } else {
            switch (this.s) {
                case 0:
                    x = "Trị";
                    if (acv.c[2]) {
                        this.r--;
                        if (this.r == 0) {
                            this.u = true;
                            this.y.a = false;
                            this.z.a = false;
                            this.k.a = "Chọn";
                            this.k = this.G;
                            this.l = null;
                        }
                        if (this.r < 0) {
                            this.r = 0;
                        }
                    } else if (acv.c[8]) {
                        this.u = false;
                        this.r++;
                        if (this.r > 4) {
                            this.r = 4;
                        }
                    }
                    if (this.r != 1) {
                        if (this.r != 2) {
                            if (this.r != 3) {
                                if (this.r == 4) {
                                    this.y.a = false;
                                    this.z.a = false;
                                    this.k.a = "Chọn";
                                    this.k = this.F;
                                    break;
                                }
                            } else {
                                this.y.a = false;
                                this.z.a = false;
                                this.k.a = "Chọn";
                                this.k = this.E;
                                break;
                            }
                        } else {
                            this.y.a = false;
                            this.z.a = true;
                            this.l = this.z.e;
                            this.k.a = "Chọn";
                            this.k = this.G;
                            break;
                        }
                    } else {
                        this.y.a = true;
                        this.z.a = false;
                        this.l = this.y.e;
                        break;
                    }
                    break;
                case 1:
                    x = "Đánh";
                    int iV = (acv.s.t.v() * 23) - 114;
                    M = iV;
                    if (iV < 0) {
                        M = 0;
                    }
                    if (acv.c[2]) {
                        this.r--;
                        if (this.r < 0) {
                            this.r = 0;
                        }
                        if (this.r == 0) {
                            this.u = true;
                            this.k = this.G;
                            this.k.a = "Chọn";
                            this.k = this.G;
                        }
                    } else if (acv.c[8]) {
                        this.r++;
                        this.u = false;
                        if (this.r > 1) {
                            this.r = 1;
                        }
                        if (this.r == 1) {
                            this.k = this.H;
                            this.k.a = "";
                        }
                    }
                    if (this.r == 1) {
                        if (!acv.c[4]) {
                            if (!acv.c[6]) {
                                if (acv.c[5]) {
                                    this.k.b.a();
                                    break;
                                }
                            } else {
                                this.t++;
                                if (this.t > acv.s.t.v() - 1) {
                                    this.t = acv.s.t.v() - 1;
                                    break;
                                }
                            }
                        } else {
                            this.t--;
                            if (this.t < 0) {
                                this.t = 0;
                                break;
                            }
                        }
                    }
                    break;
                case 2:
                    x = "Nhặt";
                    if (!acv.c[2]) {
                        if (acv.c[8]) {
                            this.u = false;
                            this.r++;
                            if (this.r == 1) {
                                this.k = this.E;
                                this.k.a = "Chọn";
                            }
                            if (this.r > 4) {
                                this.r = 4;
                                break;
                            }
                        }
                    } else {
                        this.r--;
                        if (this.r == 0) {
                            this.u = true;
                            if (abj.az || abj.aB) {
                                this.k.a = "Tắt";
                            } else {
                                this.k.a = "Bật";
                            }
                            this.k = this.G;
                        }
                        if (this.r < 0) {
                            this.r = 0;
                            break;
                        }
                    }
                    break;
            }
            if (this.r == 0) {
                if (acv.c[4]) {
                    this.s--;
                    this.v = 5;
                    if (this.s < 0) {
                        this.s = 1;
                    }
                } else if (acv.c[6]) {
                    this.s++;
                    this.w = 5;
                    if (this.s > 1) {
                        this.s = 0;
                    }
                }
            }
            if (this.s == 1 && this.r == 1) {
                int iV2 = ((this.t % acv.s.t.v()) * 23) - 57;
                I = iV2;
                if (iV2 < 0) {
                    I = 0;
                }
                if (I > M) {
                    I = M;
                }
            } else {
                I = 0;
                J = 0;
                this.t = 0;
            }
        }
        super.c();
    }

    @Override // defpackage.aae
    public final boolean a(int i2) {
        if (this.y.a) {
            if (this.y.a(i2)) {
                return true;
            }
        } else if (this.z.a && this.z.a(i2)) {
            return true;
        }
        return super.a(i2);
    }

    public final void f() {
        this.P = d.j[0].a(this.O[abj.at], 135);
        this.k = new s("Chọn", new acy(this));
        this.l = new s("Đóng", new acu(this));
        this.j = new s("", new acw(this));
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        acv.s.a(graphics);
        if (this.v > 0) {
            this.v--;
        }
        if (this.w > 0) {
            this.w--;
        }
        if (this.e) {
            yi.d(graphics, (acv.m / 2) - 80, (acv.n / 2) - 80, 160, 160);
            graphics.drawImage(yi.D, ((acv.m / 2) - 65) - this.v, (acv.n / 2) - 66, 3);
            graphics.drawRegion(yi.D, 0, 0, 11, 7, 2, (acv.m / 2) + 65 + this.w, (acv.n / 2) - 66, 3);
            d.j[0].a(graphics, this.N[abj.at], acv.m / 2, (acv.n / 2) - 73, 2);
            for (int i2 = 0; i2 < this.P.length; i2++) {
                d.j[0].a(graphics, this.P[i2], (acv.m / 2) - 72, ((acv.n / 2) - 50) + (i2 * aae.ao), 0);
            }
            super.a(graphics);
            return;
        }
        graphics.translate(acv.o - 70, acv.p - 80);
        yi.d(graphics, 2, 2, 140, 145);
        graphics.drawImage(yi.D, 13 - this.v, 16, 3);
        graphics.drawRegion(yi.D, 0, 0, 11, 7, 2, 127 + this.w, 17, 3);
        graphics.setColor(7961465);
        graphics.fillRect(27, 8, 88, 16);
        graphics.fillRect(26, 9, 90, 14);
        graphics.setColor(this.u ? 30611 : 2368548);
        graphics.fillRect(27, 9, 88, 14);
        d.j[0].a(graphics, x, 72, 9, 2);
        acv.a(graphics);
        switch (this.s) {
            case 0:
                d.j[0].a(graphics, "HP: ", acv.o - 60, acv.p - 45, 0);
                d.j[0].a(graphics, "MP: ", acv.o - 60, acv.p - 20, 0);
                d.j[0].a(graphics, "%", acv.o + 45, acv.p - 45, 1);
                d.j[0].a(graphics, "%", acv.o + 45, acv.p - 20, 1);
                graphics.setColor(16777215);
                graphics.fillRect(acv.o - 65, acv.p + 5, 135, 1);
                d.j[0].a(graphics, "Tự vào nhóm:", acv.o - 60, acv.p + 15, 0);
                yi.J.a(this.r == 3 ? 1 : 0, acv.o + 30, acv.p + 23, 0, 3, graphics);
                d.j[0].a(graphics, "Tự về làng:", acv.o - 60, acv.p + 35, 0);
                yi.J.a(this.r == 4 ? 1 : 0, acv.o + 30, acv.p + 43, 0, 3, graphics);
                if (this.d) {
                    yi.J.a(2, acv.o + 30, acv.p + 23, 0, 3, graphics);
                }
                if (i) {
                    yi.J.a(2, acv.o + 30, acv.p + 43, 0, 3, graphics);
                }
                this.y.a(graphics);
                acv.a(graphics);
                this.z.a(graphics);
                break;
            case 1:
                d.j[0].a(graphics, "Đánh:", acv.o - 15, acv.p - 50, 0);
                graphics.setColor(16777215);
                graphics.drawRect(acv.o - 50, acv.p - 35, 17, 17);
                graphics.drawRect(acv.o - 8, acv.p - 35, 17, 17);
                graphics.drawRect(acv.o + 35, acv.p - 35, 17, 17);
                d.j[0].a(graphics, "Hổ trợ:", acv.o - 15, acv.p - 8, 0);
                graphics.setColor(16777215);
                graphics.drawRect(acv.o - 50, acv.p + 7, 17, 17);
                graphics.drawRect(acv.o - 8, acv.p + 7, 17, 17);
                graphics.drawRect(acv.o + 35, acv.p + 7, 17, 17);
                graphics.fillRect(acv.o - 65, acv.p + 33, 135, 1);
                graphics.setClip(acv.o - 60, acv.p + 35, 125, 26);
                graphics.translate(-J, 0);
                for (int i3 = 0; i3 < acv.s.t.v(); i3++) {
                    ko.a.a(i3, (((i3 * 23) + 11) + acv.o) - 60, acv.p + 48, 0, 3, graphics);
                    graphics.drawImage(yi.N, (((i3 * 23) + 11) + acv.o) - 60, acv.p + 48, 3);
                    d.i[1].a(graphics, new StringBuffer(String.valueOf((int) hw.aT[i3])).toString(), ((((i3 * 23) + 23) - 4) + acv.o) - 60, acv.p + 48 + 5, 1);
                }
                if (this.r == 1 && acv.l % 10 > 3) {
                    graphics.setColor(16388369);
                    graphics.drawRect(((this.t * 23) + acv.o) - 60, acv.p + 38, 21, 21);
                }
                acv.a(graphics);
                int[] iArr = {acv.o - 51, acv.o - 9, acv.o + 34};
                if (this.q != null) {
                    for (int i4 = 0; i4 < this.q.length; i4++) {
                        if (this.q[i4] != -1) {
                            ko.a.a(this.q[i4], iArr[i4], acv.p - 36, 0, 0, graphics);
                        }
                    }
                }
                if (this.p != null) {
                    for (int i5 = 0; i5 < this.p.length; i5++) {
                        if (this.p[i5] != -1) {
                            ko.a.a(this.p[i5], iArr[i5], acv.p + 6, 0, 0, graphics);
                        }
                    }
                    break;
                }
                break;
            case 2:
                d.j[0].a(graphics, "HP + MP: ", acv.o - 60, acv.p - 45, 0);
                yi.J.a(this.r == 1 ? 1 : 0, acv.o + 30, acv.p - 38, 0, 3, graphics);
                if (this.A) {
                    yi.J.a(2, acv.o + 30, acv.p - 38, 0, 3, graphics);
                }
                d.j[0].a(graphics, "Trang bị: ", acv.o - 60, acv.p - 25, 0);
                yi.J.a(this.r == 2 ? 1 : 0, acv.o + 30, acv.p - 18, 0, 3, graphics);
                if (this.B) {
                    yi.J.a(2, acv.o + 30, acv.p - 18, 0, 3, graphics);
                }
                d.j[0].a(graphics, "Nguyên liệu: ", acv.o - 60, acv.p - 5, 0);
                yi.J.a(this.r == 3 ? 1 : 0, acv.o + 30, acv.p + 2, 0, 3, graphics);
                if (this.C) {
                    yi.J.a(2, acv.o + 30, acv.p + 2, 0, 3, graphics);
                }
                d.j[0].a(graphics, "Nhặt hết: ", acv.o - 60, acv.p + 15, 0);
                yi.J.a(this.r == 4 ? 1 : 0, acv.o + 30, acv.p + 22, 0, 3, graphics);
                if (this.D) {
                    yi.J.a(2, acv.o + 30, acv.p + 22, 0, 3, graphics);
                    break;
                }
                break;
        }
        super.a(graphics);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean g() {
        byte[] bArr = {new byte[]{4, 5}, new byte[]{4, 5}, new byte[]{4, 5, 6, 7}, new byte[]{4, 5}, new byte[]{4, 5}};
        for (int i2 = 0; i2 < bArr[acv.s.t.aP].length; i2++) {
            if (this.t == bArr[acv.s.t.aP][i2]) {
                return true;
            }
        }
        return false;
    }

    private void a(int i2, boolean z) {
        Vector vector = new Vector();
        for (int i3 = 0; i3 < 3; i3++) {
            vector.addElement(new s(new StringBuffer("Phím số ").append(1 + (i3 << 1)).toString(), new cj(this, z, i3, i2)));
        }
        acv.u.a(vector, 2);
    }

    static void a(ju juVar) {
        try {
            if (juVar.y.e().equals("") || juVar.z.e().equals("")) {
                acv.a("HP, Mp không được bỏ trống.");
                return;
            }
            if (Integer.parseInt(juVar.y.e()) > 100 || Integer.parseInt(juVar.z.e()) > 100) {
                acv.a("Giá trị không hợp lệ.");
                return;
            }
            Vector vector = new Vector();
            String[] strArr = {"Auto đánh", "Auto bơm máu", "Auto đánh, bơm máu"};
            if (abj.az || abj.aB) {
                strArr = new String[]{"Auto đánh", "Auto bơm máu", "Auto đánh, bơm máu", "Tắt auto"};
            }
            for (int i2 = 0; i2 < strArr.length; i2++) {
                vector.addElement(new s(strArr[i2], new acx(juVar, i2)));
            }
            acv.u.a(vector, 2);
        } catch (Exception unused) {
            acv.a("Vui lòng chỉ nhập số.");
        }
    }

    static void b(ju juVar) {
        if (juVar.s == 0) {
            juVar.d = !juVar.d;
            return;
        }
        if (juVar.s == 2) {
            switch (juVar.r) {
                case 1:
                    juVar.A = !juVar.A;
                    break;
                case 2:
                    juVar.B = !juVar.B;
                    break;
                case 3:
                    juVar.C = !juVar.C;
                    break;
                case 4:
                    juVar.D = !juVar.D;
                    if (!juVar.D) {
                        juVar.A = false;
                        juVar.B = false;
                        juVar.C = false;
                        break;
                    } else {
                        juVar.A = true;
                        juVar.B = true;
                        juVar.C = true;
                        break;
                    }
            }
            if (juVar.A && juVar.B && juVar.C) {
                juVar.D = true;
            } else {
                juVar.D = false;
            }
        }
    }

    static void c(ju juVar) {
        if (hw.aT[juVar.t] == -1) {
            acv.a("Xin gặp Lâm tướng quân để học kỹ năng này");
            return;
        }
        new Vector();
        boolean z = false;
        boolean zG = juVar.g();
        if (zG) {
            z = qz.d[acv.s.t.aP][juVar.t - 4] == -1;
        }
        if (z) {
            return;
        }
        if (hw.aT[juVar.t] <= 0) {
            acv.a("Chưa học kỹ năng này");
            return;
        }
        if (acv.s.t.aP != 2) {
            juVar.a(juVar.t, zG);
        } else if (juVar.t == 6) {
            acv.a("Không thể dùng skill này");
        } else {
            juVar.a(juVar.t, zG);
        }
    }
}
