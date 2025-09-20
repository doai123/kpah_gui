package defpackage;

import java.io.IOException;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:g.class */
public final class g extends aae {
    public static g a;
    public static final uh[][] b = {new uh[]{new uh((byte) 0, "Kiếm Khách", "Nam", "Kiếm", "Mien Bac", "Kim", 3, 0), new uh((byte) 0, "Kiếm Khách", "Nữ", "Kiếm", "Mien Bac", "Kim", 3, 0)}, new uh[]{new uh((byte) 1, "Chiến Binh", "Nam", "Đại Đao", "Mien Bac", "Hỏa", 4, 0), new uh((byte) 1, "Chiến Binh", "Nữ", "Đại Đao", "Mien Bac", "Hỏa", 4, 0)}, new uh[]{new uh((byte) 2, "Pháp Sư", "Nam", "Đũa thần", "Mien Nam", "Thủy", 5, 0), new uh((byte) 2, "Pháp Sư", "Nữ", "Đũa thần", "Mien Nam", "Thủy", 5, 0)}, new uh[]{new uh((byte) 3, "Đấu sĩ", "Nam", "Rìu", "Mien Nam", "Thổ", 6, 0), new uh((byte) 3, "Đấu sĩ", "Nữ", "Rìu", "Mien Nam", "Thổ", 6, 0)}, new uh[]{new uh((byte) 4, "Cung Thủ", "Nam", "Cung", "Mien Bac", "Mộc", 7, 0), new uh((byte) 4, "Cung Thủ", "Nữ", "Cung", "Mien Bac", "Mộc", 7, 0)}};
    private static String[] h = {"Đầu đinh", "Tóc búi", "Tóc cột cao", "Tóc chéo", "Tóc xù", "Tóc ngang vai"};
    private static String[] i = {"Nam", "Nữ"};
    public static int c = 0;
    public static int d = 0;
    int g;
    private int o;
    public sc f = new sc();
    public bz e = new bz(this);

    public static g e() {
        if (a != null) {
            return a;
        }
        g gVar = new g();
        a = gVar;
        return gVar;
    }

    @Override // defpackage.aae
    public final void a() throws IOException {
        g();
        super.a();
    }

    @Override // defpackage.aae
    public final void b() {
        this.e.f = acv.o - 28;
        this.e.g = acv.p - 24;
    }

    public g() {
        this.e.h = 80;
        this.e.i = aae.ao + 2;
        this.e.a = true;
        this.e.c(3);
        this.f.cW = (byte) 0;
        this.g = 0;
        this.f.aJ = (short) -1;
        this.f.aK = b[this.g][c].e;
        this.f.aH = b[this.g][c].c;
        this.f.aI = b[this.g][c].d;
        this.f.bo = b[this.g][c].f;
        this.f.bn = b[this.g][c].g;
        this.j = new s("Đóng", new ar(this));
        new s("Xóa", new as(this));
        this.k = new s("Tạo", new an(this));
        b();
    }

    private void f() {
        this.f.aK = b[this.g][c].e;
        this.f.aH = b[this.g][c].c;
        this.f.aI = b[this.g][c].d;
        this.f.bo = b[this.g][c].f;
        this.f.bn = b[this.g][c].g;
    }

    private void g() throws IOException {
        go.a().a(0, this.f.bo, this.f.bn, this.f.bp);
    }

    @Override // defpackage.aae
    public final boolean a(int i2) throws IOException {
        boolean z = false;
        if (this.o == 0) {
            this.e.a(i2);
        }
        if (i2 == -2) {
            this.o++;
            if (this.o > 4) {
                this.o = 0;
            }
            if (this.o == 0) {
                this.e.a = true;
            } else {
                this.e.a = false;
            }
        }
        if (i2 == -1) {
            this.o--;
            if (this.o < 0) {
                this.o = 4;
            }
            if (this.o == 0) {
                this.e.a = true;
            } else {
                this.e.a = false;
            }
        }
        if (i2 == -3) {
            if (this.o == 1) {
                this.g++;
                if (this.g >= 5) {
                    this.g = 0;
                }
                z = true;
            }
            if (this.o == 2) {
                c = c == 1 ? 0 : 1;
                f();
            }
            if (this.o == 3) {
                uh uhVar = b[this.g][c];
                uhVar.e = (short) (uhVar.e - 2);
                if (b[this.g][c].e < 0) {
                    b[this.g][c].e = (byte) (4 + b[this.g][c].e);
                }
                z = true;
            }
            if (this.o == 4) {
                int i3 = d - 1;
                d = i3;
                if (i3 < 0) {
                    d = 1;
                }
            }
        }
        if (i2 == -4) {
            if (this.o == 1) {
                this.g--;
                if (this.g < 0) {
                    this.g = 4;
                }
                z = true;
            }
            if (this.o == 2) {
                c = c == 0 ? 1 : 0;
                f();
            }
            if (this.o == 3) {
                uh uhVar2 = b[this.g][c];
                uhVar2.e = (short) (uhVar2.e + 2);
                if (b[this.g][c].e > 5) {
                    b[this.g][c].e = (byte) (b[this.g][c].e % 2);
                }
                z = true;
            }
            if (this.o == 4) {
                int i4 = d + 1;
                d = i4;
                if (i4 > 1) {
                    d = 0;
                }
            }
        }
        if (z) {
            this.f.aH = b[this.g][c].c;
            this.f.aI = b[this.g][c].d;
            this.f.aK = b[this.g][c].e;
            this.f.bo = b[this.g][c].f;
            this.f.bn = b[this.g][c].g;
            g();
        }
        return super.a(i2);
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        yv.e();
        yv.b(graphics);
        acv.a(graphics);
        int i2 = acv.o - 53;
        int i3 = acv.p - 20;
        yi.a(graphics, acv.o - 75, acv.p - 60);
        if (acv.l % 20 > 4) {
            d.j[0].a(graphics, "*", acv.o - 60, (i3 + (this.o * 17)) - 1, 0);
            d.j[0].a(graphics, "*", acv.o + 57, (i3 + (this.o * 17)) - 1, 0);
        }
        d.j[0].a(graphics, "Tên:", i2, i3, 0);
        int i4 = i3 + 17;
        d.j[0].a(graphics, new StringBuffer("Dòng: ").append(b[this.g][c].a).toString(), i2, i4, 0);
        int i5 = i4 + 17;
        d.j[0].a(graphics, new StringBuffer("Giới tính: ").append(i[c]).toString(), i2, i5, 0);
        int i6 = i5 + 17;
        d.j[0].a(graphics, new StringBuffer("Tóc: ").append(h[b[this.g][c].e]).toString(), i2, i6, 0);
        int i7 = i6 + 17;
        d.j[0].a(graphics, new StringBuffer("L.thổ: ").append(abj.as[d]).toString(), i2, i7, 0);
        d.j[0].a(graphics, new StringBuffer("Ngũ hành: ").append(b[this.g][c].b).toString(), i2, i7 + 17, 0);
        this.f.a(graphics, (short) acv.o, (short) (acv.p - 30));
        if (this.f.bo != -1 && this.f.bn != -1 && this.f.aY != null) {
            graphics.drawImage(this.f.aY, acv.o + this.f.ba, (acv.p - 30) + this.f.bb + (this.f.O == 1 ? 1 : 0), 0);
        }
        this.e.a(graphics);
        graphics.setClip(0, 0, acv.m, acv.n);
        super.a(graphics);
    }

    @Override // defpackage.aae
    public final void d() throws NumberFormatException, IOException {
        this.e.d();
        this.f.b();
        super.d();
    }
}
