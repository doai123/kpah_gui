package defpackage;

import game.GameMidlet;
import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:wc.class */
public final class wc extends aae {
    public static wc a;
    int d;
    public int e;
    private int o;
    private int p;
    private int q;
    public int f;
    private int r;
    private int s;
    private int t;
    public int g;
    public int h;
    private String[][] i = {new String[]{"Cửa hàng"}, new String[]{"Cài đặt", "Cấu hình", "Bản đồ lớn", "Bật/tắt giao diện", "Hướng dẫn", "âm thanh", "Bật/tắt lời mời", "Bật/tắt auto đánh", "Chế độ focus"}, new String[]{"Bản thân", "Hành trang", "Kỹ năng", "Tiềm năng", "Trang bị", "Thông tin", "Trang bị thú", "Cây thần", "Cổ vật", "Khác"}, new String[]{"Nap Xu"}, new String[]{"Nhiệm vụ"}, new String[]{"Đồ sát"}, new String[]{"Khác", "Tin nhắn", "Nhóm", "Bạn bè", "Top cao thủ", "Top đại gia", "Bảng Top", "Kênh thế giới", "Diễn đàn", "Rời bang"}, new String[]{""}, new String[]{"Thoát"}};
    int b = 0;
    int c = -1;
    private boolean u = false;
    private int v = 0;

    public static wc e() {
        if (a != null) {
            return a;
        }
        wc wcVar = new wc();
        a = wcVar;
        return wcVar;
    }

    public final void f() {
        if (acv.s.t.cI == -1) {
            this.i[7] = new String[]{"Bang hội", "Top bang hội", "Đăng ký bang hội"};
            return;
        }
        if (acv.s.t.af != 0) {
            this.i[7] = new String[]{"Bang hội", "Top bang hội", "Nhiệm vụ", "Thành viên bang hội", "Thông tin bang hội", "Tin nhắn bang hội", "Kỹ năng", "Chat toàn bang", "Quyên góp", "Rời bang"};
            return;
        }
        this.i[7] = new String[]{"Bang hội", "Top bang hội", "Nhiệm vụ", "Thành viên bang hội", "Thông tin bang hội", "Tin nhắn bang hội", "Kỹ năng", "Chat toàn bang", "Quyên góp", "Giải tán bang hội"};
        if (hw.ae) {
            this.i[7][9] = "Phục hồi bang hội";
        }
    }

    @Override // defpackage.aae
    public final void b() {
        this.t = 128;
        this.g = 83;
        this.h = 18;
        if (acv.a.hasPointerEvents()) {
            this.t = 170;
            this.g = 130;
            this.h = 24;
        }
        this.r = (acv.m - this.t) / 2;
        this.s = (acv.n - this.g) / 2;
        this.o = 0;
        this.f = (this.i.length * this.h) - this.g;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String[], java.lang.String[][]] */
    private wc() {
        b();
        this.k = new s("Chọn", new ti(this));
        this.l = new s("Đóng", new tk(this));
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        acv.s.a(graphics);
        acv.s.b(graphics);
        yi.c(graphics, this.r - 5, this.s - 10, this.t + 10, this.g + 20);
        graphics.setClip(this.r, this.s - 2, this.t + 2, this.g + 4);
        int i = this.s;
        graphics.translate(0, -this.o);
        for (int i2 = 0; i2 < this.d; i2++) {
            if (i2 == this.b) {
                yi.b(graphics, this.r, i, this.t, this.h);
                d.j[0].a(graphics, this.c == -1 ? this.i[i2][0] : this.i[this.c][i2 + 1], acv.o, (i + (this.h / 2)) - (d.j[0].b() / 2), 2);
            } else {
                d.h.a(graphics, this.c == -1 ? this.i[i2][0] : this.i[this.c][i2 + 1], acv.o, (i + (this.h / 2)) - (d.j[0].b() / 2), 2);
            }
            i += this.h;
        }
        super.a(graphics);
    }

    @Override // defpackage.aae
    public final void d() throws NumberFormatException, IOException {
        acv.s.d();
        if (this.o != this.e) {
            this.q = (this.e - this.o) << 2;
            this.p += this.q;
            this.o += this.p >> 4;
            this.p &= 15;
        }
        if (Math.abs(this.e - this.o) < 15 && this.o < 0) {
            this.e = 0;
        }
        if (Math.abs(this.e - this.o) >= 10 || this.o <= this.f) {
            return;
        }
        this.e = this.f;
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() throws IOException {
        if (acv.a(this.r, this.s, this.t, this.g)) {
            int i = acv.D - acv.k;
            if (acv.f) {
                if (!this.u) {
                    this.v = this.o;
                    this.u = true;
                    int i2 = ((this.e + acv.k) - this.s) / this.h;
                    if (i2 == this.b) {
                        g();
                    }
                    this.b = i2;
                    if (this.b < 0) {
                        this.b = 0;
                    }
                    if (this.b >= this.i.length) {
                        this.b = this.i.length - 1;
                    }
                    this.e = (this.b * this.h) - (this.g / 2);
                    if (this.e < 0) {
                        this.e = 0;
                    }
                }
                this.e = this.v + (acv.D - acv.k);
                if (this.e < -10) {
                    this.e = -10;
                }
                if (this.e > this.f + 10) {
                    this.e = this.f + 10;
                }
            }
            if (acv.g) {
                acv.g = false;
                this.u = false;
                if (Math.abs(i) < 5 && (this.e + this.s) / this.h == this.b) {
                    g();
                }
            }
        }
        if (acv.b(8)) {
            this.b++;
            if (this.b >= this.d) {
                this.b = 0;
            }
            this.e = (this.b * this.h) - (this.g / 2);
            if (this.e < 0) {
                this.e = 0;
            }
            if (this.e > this.f) {
                this.e = this.f;
            }
        }
        if (acv.b(2)) {
            this.b--;
            if (this.b < 0) {
                this.b = this.d - 1;
            }
            this.e = (this.b * this.h) - (this.g / 2);
            if (this.e < 0) {
                this.e = 0;
            }
            if (this.e > this.f) {
                this.e = this.f;
            }
        }
        super.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v160, types: [short[], short[][]] */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v26, types: [boolean] */
    private void g() throws IOException {
        b bVar;
        if (this.c == -1) {
            if (this.i[this.b].length == 1) {
                switch (this.b) {
                    case 0:
                        int i = 0;
                        for (int i2 = 0; i2 < yi.f.size(); i2++) {
                            xv xvVar = (xv) yi.f.elementAt(i2);
                            if (xvVar.g + 1 > i) {
                                i = xvVar.g + 1;
                            }
                        }
                        byte[] bArr = new byte[i];
                        for (int i3 = 0; i3 < bArr.length; i3++) {
                            bArr[i3] = 20;
                        }
                        nu.e().a(0, true, bArr);
                        nu.e().a();
                    case 3:
                        acv.s.i();
                        this.l.b.a();
                        break;
                    case 4:
                        b(6);
                        return;
                    case 5:
                        acv.s.a();
                        acv.s.G.c();
                        return;
                    case 8:
                        GameMidlet.a.notifyDestroyed();
                        return;
                }
            }
            this.c = this.b;
            this.d = this.i[this.b].length - 1;
            this.f = (this.i[this.b].length * this.h) - this.g;
            if (this.f < 0) {
                this.f = 0;
            }
            this.b = 0;
            this.e = 0;
            this.o = 0;
            return;
        }
        switch (this.b) {
            case 0:
                if (this.c == 1) {
                    acv.s.u();
                    acv.s.a();
                    break;
                } else if (this.c == 2) {
                    b(0);
                    break;
                } else if (this.c == 6) {
                    acv.s.a();
                    act.e().a();
                    break;
                } else if (this.c == 7) {
                    acv.s.a();
                    go.a().l(5, 0);
                    break;
                }
                break;
            case 1:
                if (this.c == 1) {
                    acv.s.a();
                    Object r0 = {new short[]{28, 105}, new short[]{55, 100}, new short[]{24, 138}, new short[]{61, 148}, new short[]{105, 76}, new short[]{80, 128}, new short[]{112, 132}, new short[]{136, 111}, new short[]{76, 60}, new short[]{129, 158}, new short[]{173, 155}, new short[]{153, 160}, new short[]{145, 60}, new short[]{127, 87}, new short[]{126, 62}, new short[]{35, 60}, new short[]{35, 60}};
                    short[] sArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 110, 111, 112, 202, 104};
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i5 < sArr.length) {
                            if (acv.s.aL == sArr[i5]) {
                                i4 = i5;
                            } else {
                                i5++;
                            }
                        }
                    }
                    int i6 = i4;
                    px.e().a(acv.o - 94, (acv.p - 84) - aae.an, 197, 168, yi.ae[i6], null);
                    px.e().c = 1;
                    px.e().j = new s("Trở lại", new sn(this));
                    px.e().b = new sp(this, r0, i6);
                    px.e().a();
                    break;
                } else if (this.c == 2) {
                    b(3);
                    break;
                } else if (this.c == 6) {
                    b(5);
                    break;
                } else if (this.c == 7) {
                    acv.s.a();
                    acv.h();
                    if (acv.s.t.cI == -1) {
                        go.a().k();
                        break;
                    } else {
                        go.a().t(0);
                        abj.a(0, false, new byte[]{27});
                        acv.h();
                        break;
                    }
                }
                break;
            case 2:
                if (this.c == 1) {
                    acv.s.a();
                    acv.s.s++;
                    if (acv.s.s > 2) {
                        acv.s.s = 0;
                        break;
                    }
                } else if (this.c == 2) {
                    b(2);
                    break;
                } else if (this.c == 6) {
                    acv.s.a();
                    if (na.e().b != null && na.e().b.size() != 0) {
                        Vector vector = new Vector();
                        for (int i7 = 0; i7 < na.e().b.size(); i7++) {
                            vector.addElement((hw) na.e().b.elementAt(i7));
                        }
                        na.e().a(vector, 0, "BẠN BÈ");
                        na.e().a();
                        break;
                    } else {
                        acv.a("Chưa có bạn");
                        break;
                    }
                } else if (this.c == 7) {
                    acv.h();
                    go.a().b((int) acv.s.t.cI, (byte) 0);
                    break;
                }
                break;
            case 3:
                if (this.c == 1) {
                    acv.s.a();
                    bs.e().a();
                    break;
                } else if (this.c == 2) {
                    b(1);
                    break;
                } else if (this.c == 6) {
                    go.a().l(4, 0);
                    break;
                } else if (this.c == 7) {
                    acv.h();
                    go.a().n(acv.s.t.cI);
                    break;
                }
                break;
            case 4:
                if (this.c == 1) {
                    if (cy.a != null) {
                        if (cy.a.b != 0) {
                            cy.a.b = 0;
                            acv.s.a();
                            break;
                        } else {
                            cy.a.b = 1;
                            acv.s.a();
                            break;
                        }
                    }
                } else if (this.c == 2) {
                    b(4);
                    break;
                } else if (this.c == 6) {
                    acv.s.a();
                    go.a().l(3, 0);
                    break;
                } else if (this.c == 7) {
                    acv.s.a();
                    go.a().a((String) null, (byte) 1, 0);
                    break;
                }
                break;
            case 5:
                if (this.c == 7) {
                    abj.a(0, true, new byte[]{29, 30});
                    break;
                } else if (this.c == 2) {
                    b(7);
                    break;
                } else if (this.c == 6) {
                    go.a().l(7, 0);
                    break;
                } else if (this.c == 1) {
                    acv.s.w = !acv.s.w;
                    go.a().a(!acv.s.w ? 4 : 5);
                    acv.s.a();
                    acv.a(!acv.s.w ? "Đã bật chức năng nhận lời mời." : "Đã tắt chức năng nhận lời mời.");
                    break;
                }
                break;
            case 6:
                if (this.c == 7) {
                    acv.s.a();
                    act.e().a("", "Bang hội");
                    act.e().a("Bang hội");
                    act.e().a();
                    break;
                } else if (this.c == 1) {
                    acv.I.a();
                    break;
                } else if (this.c == 6) {
                    if (b.a == null) {
                        bVar = new b();
                        b.a = bVar;
                    } else {
                        bVar = b.a;
                    }
                    bVar.a();
                    break;
                } else if (this.c == 2) {
                    gv.e().a(acv.s);
                    break;
                }
                break;
            case 7:
                if (this.c == 7) {
                    acv.y.a("Số lượng", new tn(this), 1, 100, false);
                    acv.w = acv.y;
                    break;
                } else {
                    Object PlatformRequest = this.c;
                    if (PlatformRequest == 6) {
                        try {
                            if (GameMidlet.f != "") {
                                PlatformRequest = GameMidlet.a.platformRequest(GameMidlet.f);
                                break;
                            }
                        } catch (Exception e) {
                            PlatformRequest.printStackTrace();
                            return;
                        }
                    } else if (this.c == 2) {
                        hx.e().a(acv.s);
                        break;
                    } else if (this.c == 1) {
                        acv.I.a();
                        acv.I.e = true;
                        acv.I.o = abj.at;
                        acv.I.f();
                        break;
                    }
                }
                break;
            case 8:
                if (this.c == 2) {
                    go.a().h();
                    break;
                } else if (acv.s.t.cI == -1) {
                    acv.a("Bạn chưa có bang");
                    break;
                } else if (acv.s.t.af == 0) {
                    acv.b(hw.ae ? "Bạn có chắc muốn phục hồi lại bang hội không ?" : "Bạn có chắc muốn giải tán bang hội không ?", new tq(this));
                    break;
                } else {
                    acv.b("Bạn có chắc muốn rời bang không ?", new tt(this));
                    break;
                }
        }
    }

    public static void b(int i) {
        nu.e().a();
        nu.e().a(i, nu.e().t, nu.e().t ? nu.e().aa : new byte[]{0, 1, 2, 3, 4, 5, 6, 31});
        nu.R = acv.s.t;
        nu.e().j();
    }

    @Override // defpackage.aae
    public final void a() {
        this.d = this.i.length;
        this.b = 0;
        this.c = -1;
        this.f = (this.d * 18) - this.g;
        this.o = 0;
        this.e = 0;
        if (cy.a != null) {
            if (cy.a.b == 1) {
                this.i[1][5] = "Tất âm thanh";
            } else {
                this.i[1][5] = "Bật âm thanh";
            }
        }
        super.a();
        b();
    }

    static void a(wc wcVar) throws IOException {
        wcVar.g();
    }

    static String[][] b(wc wcVar) {
        return wcVar.i;
    }
}
