package defpackage;

import game.GameMidlet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:xw.class */
public final class xw extends aae {
    public bz b;
    int c;
    private int e;
    private int f;
    private boolean g;
    private s h;
    private s i;
    public static String d = "19006610";
    private int o;
    private int p;
    private int q = 160;
    private int r = 160;
    private int s = 128;
    private int t = 0;
    private int u = 0;
    private int v = 0;
    public bz a = new bz();

    @Override // defpackage.aae
    public final void b() {
        this.f = 110;
        this.e = acv.o - (this.f / 2);
        this.a.h = this.f;
        this.a.g = acv.p - 13;
        this.b.g = acv.p + 23;
        this.b.h = this.f;
        this.a.f = this.e;
        this.b.f = this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.io.DataInputStream] */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.io.DataInputStream] */
    public xw() {
        this.a.i = aae.ao + 2;
        this.a.a = true;
        this.a.c(3);
        this.a.a("");
        this.b = new bz();
        this.b.i = aae.ao + 2;
        this.b.a = false;
        this.b.c(2);
        this.b.a("");
        byte[] bArrA = aai.a("nqshlogin");
        if (bArrA != null) {
            Object dataInputStream = new DataInputStream(new ByteArrayInputStream(bArrA));
            try {
                this.g = dataInputStream.readBoolean();
                if (this.g) {
                    this.a.a(dataInputStream.readUTF());
                    this.a.b();
                    this.b.a(dataInputStream.readUTF());
                    this.b.b();
                }
                dataInputStream = dataInputStream;
                dataInputStream.close();
            } catch (Exception e) {
                dataInputStream.printStackTrace();
            }
        }
        b();
        this.i = new s(acv.m > 200 ? "Đăng nhập" : "Đ.Nhập", new jm(this));
        this.k = this.i;
        this.h = new s("Nhớ", new jj(this));
        s sVar = new s(acv.m > 200 ? "Đăng ký" : "Đ.Ký", new jk(this));
        if (acv.A) {
            if (aai.c("wifi") == 1) {
                acv.B = true;
            }
            this.j = new s("Menu", new jb(this, sVar));
        } else {
            this.j = new s("Menu", new jd(this, sVar));
        }
        this.l = this.a.e;
        String strB = aai.b("numbersupport");
        d = strB == null ? d : strB;
    }

    protected final void e() {
        String strTrim = this.a.e().toLowerCase().trim();
        String strE = this.b.e();
        if (strTrim.equals("showagentpro")) {
            acv.a(new StringBuffer("Agent: ").append(GameMidlet.e).append(" Pro: ").append(GameMidlet.d).append(" ClinenPro: ").append(GameMidlet.c).append(" Ban thuong ").append(GameMidlet.h).toString());
            return;
        }
        if (strTrim.equals("")) {
            return;
        }
        if (!strE.equals("")) {
            new Thread(new cz(this, strTrim, strE)).start();
            acv.b("Đang kết nối", true);
        } else {
            this.c = 1;
            this.a.a = false;
            this.b.a = true;
            this.l = this.b.e;
        }
    }

    protected final void f() {
        String strTrim = this.a.e().toLowerCase().trim();
        String strE = this.b.e();
        if (strTrim.equals("")) {
            acv.a("Vui lòng nhập Game ID muốn đăng ký vào ô trên.");
            return;
        }
        if (strE.equals("")) {
            acv.x.a("Bạn phải nhập password đăng ký.", (s) null, new s("OK", new db(this)), (s) null);
            acv.w = acv.x;
        } else {
            acv.x.a = false;
            acv.x.a(new StringBuffer("Bạn có muốn đăng ký tài khoản: ").append(strTrim).append(" không?").toString(), new s("Có", new da(this)), (s) null, new s("Không", new dc(this)));
            acv.w = acv.x;
        }
    }

    protected final void g() throws IOException {
        if (aco.a().c) {
            acv.b("Đang đăng ký", true);
        } else {
            acv.b("Đang kết nối", true);
            acv.b();
        }
        go.a().a(this.a.e().toLowerCase(), this.b.e());
    }

    @Override // defpackage.aae
    public final boolean a(int i) {
        if (this.a.a) {
            if (this.a.a(i)) {
                return true;
            }
        } else if (this.b.a && this.b.a(i)) {
            return true;
        }
        return super.a(i);
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        yv.e();
        yv.b(graphics);
        acv.a(graphics);
        graphics.drawImage(acv.C, acv.o, acv.p - 70, 3);
        yi.c(graphics, acv.o - 70, (acv.p - 50) + 15, 140, 100);
        d.j[0].a(graphics, "Game ID:", this.e + 5, acv.p - 26, 0);
        d.j[0].a(graphics, "Password:", this.e + 5, acv.p + 10, 0);
        this.a.a(graphics);
        graphics.setClip(0, 0, acv.m, acv.n);
        this.b.a(graphics);
        graphics.setClip(0, 0, acv.m, acv.n);
        yi.J.a(this.c == 2 ? 1 : 0, this.e + 12, acv.p + 54, 0, 3, graphics);
        if (this.g) {
            yi.J.a(2, this.e + 12, acv.p + 54, 0, 3, graphics);
        }
        d.j[0].a(graphics, "Nhớ mật khẩu", this.e + 23, acv.p + 47, 0);
        d.b.a(graphics, new StringBuffer("Hotline: ").append(d).toString(), this.e + 5, acv.p + 70, 0);
        super.a(graphics);
    }

    @Override // defpackage.aae
    public final void a() {
        super.a();
        b();
    }

    @Override // defpackage.aae
    public final void d() {
        this.a.d();
        this.b.d();
        if (this.v < 20) {
            this.v++;
            if (this.v == 20) {
                acv.s.J.f = 2;
                acv.s.J.g = acv.n - 40;
            }
        }
        if (acv.c[2]) {
            this.u++;
            if (this.u >= 52) {
                this.u = 0;
            }
        }
        boolean z = false;
        if (acv.b(2)) {
            this.c--;
            if (this.c < 0) {
                this.c = 2;
            }
            z = true;
        } else if (acv.b(8)) {
            this.c++;
            if (this.c > 2) {
                this.c = 0;
            }
            z = true;
        }
        if (z) {
            if (this.c == 1) {
                this.a.a = false;
                this.b.a = true;
                this.k = this.i;
            } else if (this.c == 0) {
                this.a.a = true;
                this.b.a = false;
                this.k = this.i;
            } else {
                this.a.a = false;
                this.b.a = false;
                this.l = null;
                this.k = this.h;
            }
        }
        if (this.a.a) {
            this.l = this.a.e;
        } else if (this.b.a) {
            this.l = this.b.e;
        }
        h();
        super.d();
    }

    public final void h() {
        this.t++;
        if (this.t > 360) {
            this.t = 0;
        }
        this.o = (yg.b(this.t) * this.s) >> 10;
        this.p = (yg.a(this.t) * this.s) >> 10;
        abj.f = this.o + this.q;
        abj.g = this.p + this.r;
        acv.s.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.DataOutputStream] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.DataOutputStream] */
    public final void i() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Object dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeBoolean(this.g);
            if (this.g) {
                dataOutputStream.writeUTF(this.a.e());
                dataOutputStream.writeUTF(this.b.e());
            }
            aai.a("nqshlogin", byteArrayOutputStream.toByteArray());
            dataOutputStream = dataOutputStream;
            dataOutputStream.close();
        } catch (Exception e) {
            dataOutputStream.printStackTrace();
        }
    }

    static boolean a(xw xwVar) {
        return xwVar.g;
    }

    static void a(xw xwVar, boolean z) {
        xwVar.g = z;
    }
}
