package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:aaa.class */
public final class aaa extends aae {
    public Vector a = new Vector();
    byte b;
    private int c;
    private int d;
    private static aaa e;

    public static aaa e() {
        if (e != null) {
            return e;
        }
        aaa aaaVar = new aaa();
        e = aaaVar;
        return aaaVar;
    }

    public final void a(abs absVar) {
        try {
            this.a = new Vector();
            int i = absVar.b().readByte();
            for (int i2 = 0; i2 < i; i2++) {
                byte b = absVar.b().readByte();
                this.a.addElement(new StringBuffer(String.valueOf(b < 10 ? "0" : "")).append((int) b).toString());
            }
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        acv.s.a(graphics);
        acv.a(graphics);
        int i = this.c;
        int i2 = this.d;
        yi.c(graphics, i - 5, i2 - 5, 171, 171);
        graphics.setColor(16777215);
        graphics.fillRect(i + ((this.b % 10) << 4), i2 + ((this.b / 10) << 4), 16, 16);
        for (int i3 = 0; i3 < 100; i3++) {
            graphics.drawImage(yi.t, i + ((i3 % 10) << 4), i2 + ((i3 / 10) << 4), 0);
        }
        for (int i4 = 0; i4 < this.a.size(); i4++) {
            d.j[1].a(graphics, (String) this.a.elementAt(i4), i + 3 + ((i4 % 10) << 4), i2 + 2 + ((i4 / 10) << 4), 0);
        }
        super.a(graphics);
    }

    @Override // defpackage.aae
    public final void d() throws NumberFormatException, IOException {
        acv.s.d();
        super.d();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        if (acv.c[8]) {
            acv.c[8] = false;
            this.b = (byte) (this.b + 10);
            if (this.b > 99) {
                this.b = (byte) 0;
            }
        } else if (acv.c[4]) {
            acv.c[4] = false;
            this.b = (byte) (this.b - 1);
            if (this.b < 0) {
                this.b = (byte) 99;
            }
        } else if (acv.c[6]) {
            acv.c[6] = false;
            this.b = (byte) (this.b + 1);
            if (this.b > 99) {
                this.b = (byte) 0;
            }
        } else if (acv.c[2]) {
            acv.c[2] = false;
            this.b = (byte) (this.b - 10);
            if (this.b < 0) {
                this.b = (byte) 99;
            }
        }
        if (acv.a(this.c, this.d, 160, 160) && acv.g) {
            this.b = (byte) ((((acv.D - this.d) / 16) * 10) + ((acv.E - this.c) / 16));
            if (this.b <= 0) {
                this.b = (byte) 0;
            }
            if (this.b > 99) {
                this.b = (byte) 99;
            }
            acv.g = false;
            if (this.k != null) {
                this.k.b.a();
            }
        }
        super.c();
    }

    @Override // defpackage.aae
    public final void a() {
        super.a();
        b();
    }

    @Override // defpackage.aae
    public final void b() {
        super.b();
        this.k = new s("Chọn", new aac(this));
        this.l = new s("Đóng", new zw(this));
        this.c = acv.o - 80;
        this.d = ((acv.n - 35) / 2) - 80;
        if (this.d < 10) {
            this.d = 10;
        }
    }
}
