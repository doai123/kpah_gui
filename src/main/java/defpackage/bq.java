package defpackage;

import java.io.IOException;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:bq.class */
public final class bq extends aae {
    public static bq a;
    public sc[] b;
    sc[] c;
    public int d = 0;
    private s f;
    private s g;
    public s e;
    private s h;

    public static bq e() {
        if (a != null) {
            return a;
        }
        bq bqVar = new bq();
        a = bqVar;
        return bqVar;
    }

    public final void a(sc[] scVarArr) {
        if (aco.a().c) {
            acv.v.i();
            if (!acv.s.aM) {
                acv.g();
            }
            this.b = scVarArr;
            this.c = new sc[scVarArr.length];
            this.c = scVarArr;
            this.f = new s("Chọn", new aao(this));
            this.g = new s("Tạo mới", new aan(this));
            this.e = new s("Xóa", new aak(this));
            this.h = new s("Thoát", new aal(this));
            if (this.d < this.c.length) {
                this.k = this.f;
                this.j = this.e;
            } else {
                this.k = this.g;
                this.j = null;
            }
            this.l = this.h;
            if (scVarArr.length > 0) {
                if (scVarArr[this.d].ac == 1) {
                    this.e.a = "Xóa";
                } else {
                    this.e.a = "Khôi phục";
                }
            }
        }
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        yv.e();
        yv.b(graphics);
        acv.a(graphics);
        d.b.a(graphics, "Chọn nhân vật:", acv.o, acv.p - 65, 2);
        int i = acv.o - 60;
        int i2 = acv.p - 30;
        int i3 = 0;
        int i4 = i;
        while (i3 < 3) {
            if (i3 == this.d) {
                graphics.setColor(15769344);
                if (i3 < this.b.length) {
                    graphics.setColor((this.b.length <= 0 || this.b[i3].ac == 1) ? 15769344 : 2205861);
                }
            } else {
                graphics.setColor(10644224);
                if (i3 < this.b.length) {
                    graphics.setColor((this.b.length <= 0 || this.b[i3].ac == 1) ? 10644224 : 34949);
                }
            }
            graphics.fillRect(i4 + 3, i2 - 10, 34, 84);
            graphics.setColor(1379840);
            graphics.drawRect(i4 + 3, i2 - 10, 34, 84);
            if (i3 < this.c.length) {
                this.c[i3].cL = (short) (i4 + 20);
                this.c[i3].cM = (short) (i2 + 64);
                this.c[i3].a(graphics, this.c[i3].cL, this.c[i3].cM);
            }
            i3++;
            i4 += 40;
        }
        if (this.d < this.c.length) {
            d.b.a(graphics, new StringBuffer(String.valueOf(this.b[this.d].an)).append(" lv: ").append((int) (this.b[this.d].o > 0 ? this.b[this.d].o : (short) 1)).toString(), acv.o, acv.p + 45, 2);
            if (this.b[this.d].ac == 0) {
                d.b.a(graphics, new StringBuffer("Còn lại: ").append((int) this.b[this.d].Y).append(" ngày").toString(), acv.o, acv.p + 58, 2);
            }
            if (this.b[this.d].cT != -1) {
                graphics.drawRegion(yi.O, 0, this.b[this.d].cT * 11, 11, 11, 0, (acv.o - (d.b.a(new StringBuffer(String.valueOf(this.b[this.d].an)).append(" lv: ").append((int) (this.b[this.d].o > 0 ? this.b[this.d].o : (short) 1)).toString()) / 2)) - 15, acv.p + 48, 20);
            }
        }
        super.a(graphics);
    }

    @Override // defpackage.aae
    public final void d() throws NumberFormatException, IOException {
        acv.v.h();
        for (int i = 0; i < this.c.length; i++) {
            this.c[i].b();
        }
        boolean z = false;
        if (acv.b(4)) {
            this.d--;
            z = true;
            if (this.d < 0) {
                this.d = 2;
            }
            if (this.b.length > 0) {
                if (this.d >= this.b.length) {
                    this.e.a = "";
                } else if (this.b[this.d].ac == 1) {
                    this.e.a = "Xóa";
                } else {
                    this.e.a = "Khôi phục";
                }
            }
        } else if (acv.b(6)) {
            this.d++;
            z = true;
            if (this.d > 2) {
                this.d = 0;
            }
            if (this.b.length > 0) {
                if (this.d >= this.b.length) {
                    this.e.a = "";
                } else if (this.b[this.d].ac == 1) {
                    this.e.a = "Xóa";
                } else {
                    this.e.a = "Khôi phục";
                }
            }
        }
        int i2 = -1;
        if (acv.g && acv.a(acv.o - 58, acv.p - 40, 115, 84)) {
            i2 = (acv.j - (acv.o - 58)) / 38;
            z = true;
        }
        if (z) {
            if (this.d < this.c.length) {
                this.k = this.f;
                this.j = this.e;
            } else {
                this.k = this.g;
                this.j = null;
            }
            if (i2 == this.d) {
                this.k.b.a();
            }
            if (i2 < 3 && i2 >= 0) {
                this.d = i2;
            }
        }
        super.d();
    }
}
