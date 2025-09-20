package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:am.class */
public final class am extends aae {
    private static am o;
    private int p;
    private boolean q;
    private boolean r;
    private boolean s;
    private s u;
    long d;
    public String[] e;
    public String[] f;
    public int g;
    public int h;
    public int i;
    Vector a = new Vector();
    s c = new s("", new ac(this));
    s b = new s("Bắt đầu", new x(this));
    private s t = new s("Chọn", new z(this));

    public static am e() {
        if (o != null) {
            return o;
        }
        am amVar = new am();
        o = amVar;
        return amVar;
    }

    @Override // defpackage.aae
    public final void a() {
        super.a();
        b();
    }

    public final void f() {
        this.p = 0;
        this.q = false;
        this.s = false;
        this.r = false;
        this.k = this.b;
        this.l = this.c;
        this.g = 0;
        this.i = 0;
        this.h = 0;
        if (this.f != null) {
            byte b = 0;
            while (true) {
                byte b2 = b;
                if (b2 >= this.f.length) {
                    break;
                }
                this.f[b2] = "";
                b = (byte) (b2 + 1);
            }
        }
        this.a.removeAllElements();
        if (this.e == null) {
            return;
        }
        byte b3 = 0;
        while (true) {
            byte b4 = b3;
            if (b4 >= this.e.length) {
                return;
            }
            this.e[b4] = "";
            b3 = (byte) (b4 + 1);
        }
    }

    public final void a(byte b, String str, String[] strArr) {
        this.e = strArr;
        String[] strArrA = d.h.a(str, 100);
        for (int i = 0; i < this.a.size(); i++) {
            tz tzVar = (tz) this.a.elementAt(i);
            if (tzVar.e == b) {
                tzVar.h = 1;
                int i2 = tzVar.a;
                int i3 = tzVar.b;
                this.f = strArrA;
                this.g = i2;
                this.h = i3;
                this.i = i3 - 20;
                return;
            }
        }
    }

    public final void a(abs absVar) {
        try {
            int i = absVar.b().readByte();
            this.e = new String[absVar.b().readByte()];
            for (byte b = 0; b < this.e.length; b = (byte) (b + 1)) {
                this.e[b] = absVar.b().readUTF();
            }
            this.a.removeAllElements();
            for (int i2 = 0; i2 < i; i2++) {
                tz tzVar = new tz();
                tzVar.e = i2;
                this.a.addElement(tzVar);
            }
            b();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.aae
    public final void b() {
        if (this.a != null && this.a.size() > 0) {
            int i = acv.m / 2;
            int i2 = acv.n / 2;
            int[] iArr = {new int[]{(acv.m / 2) - (acv.m / 5), (acv.m / 2) + (acv.m / 5), acv.m / 2, (acv.m / 2) - (acv.m / 5), (acv.m / 2) + (acv.m / 5)}, new int[]{(acv.m / 2) - (acv.m / 5), acv.m / 2, (acv.m / 2) + (acv.m / 5), acv.m / 2, (acv.m / 2) - (acv.m / 5), acv.m / 2, (acv.m / 2) + (acv.m / 5)}, new int[]{(acv.m / 2) - (acv.m / 5), acv.m / 2, (acv.m / 2) + (acv.m / 5), (acv.m / 2) - (acv.m / 5), acv.m / 2, (acv.m / 2) + (acv.m / 5), (acv.m / 2) - (acv.m / 5), acv.m / 2, (acv.m / 2) + (acv.m / 5)}};
            int[] iArr2 = {new int[]{(acv.n / 2) - (acv.n / 5), (acv.n / 2) - (acv.n / 5), acv.n / 2, (acv.n / 2) + (acv.n / 5), (acv.n / 2) + (acv.n / 5)}, new int[]{(acv.n / 2) - (acv.n / 5), (acv.n / 2) - (acv.n / 5), (acv.n / 2) - (acv.n / 5), acv.n / 2, (acv.n / 2) + (acv.n / 5), (acv.n / 2) + (acv.n / 5), (acv.n / 2) + (acv.n / 5)}, new int[]{(acv.n / 2) - (acv.n / 5), (acv.n / 2) - (acv.n / 5), (acv.n / 2) - (acv.n / 5), acv.n / 2, acv.n / 2, acv.n / 2, (acv.n / 2) + (acv.n / 5), (acv.n / 2) + (acv.n / 5), (acv.n / 2) + (acv.n / 5)}};
            boolean z = this.a.size() == 7;
            if (this.a.size() == 9) {
                z = 2;
            }
            for (int i3 = 0; i3 < this.a.size(); i3++) {
                tz tzVar = (tz) this.a.elementAt(i3);
                tzVar.a = i;
                tzVar.b = i2;
                tzVar.c = iArr[z ? 1 : 0][i3];
                tzVar.d = iArr2[z ? 1 : 0][i3];
                tzVar.f = tzVar.c;
                tzVar.g = tzVar.d;
            }
        }
        super.b();
    }

    public am() {
        this.k = this.b;
        this.u = new s("Mở hết", new l(this));
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        acv.s.a(graphics);
        yi.d(graphics, 10, 20, acv.m - 20, acv.n - 60);
        d.b.a(graphics, "Hộp may mắn", acv.o, 25, 2);
        for (int i = 0; i < this.a.size(); i++) {
            tz tzVar = (tz) this.a.elementAt(i);
            if (tzVar != null) {
                graphics.setColor(15852810);
                graphics.fillRect(tzVar.a - 16, tzVar.b - 16, 32, 32);
                graphics.setColor(34949);
                graphics.fillRect(tzVar.a - 14, tzVar.b - 14, 28, 28);
                graphics.drawImage(yi.F[tzVar.h], tzVar.a, tzVar.b, 3);
                if (acv.l % 4 == 0 && this.p == i && !this.q) {
                    graphics.setColor(16777215);
                    graphics.drawRect(tzVar.a - 17, tzVar.b - 17, 34, 34);
                }
            }
        }
        if (this.h != this.i) {
            byte b = 0;
            while (true) {
                byte b2 = b;
                if (b2 >= this.f.length) {
                    break;
                }
                d.j[0].a(graphics, this.f[b2], this.g, this.h + (b2 * 14), 2);
                b = (byte) (b2 + 1);
            }
        }
        super.a(graphics);
    }

    @Override // defpackage.aae
    public final void d() {
        for (int i = 0; i < this.a.size(); i++) {
            tz tzVar = (tz) this.a.elementAt(i);
            if (tzVar != null) {
                if (tzVar.a != tzVar.c) {
                    if (((tzVar.c - tzVar.a) >> 1) == 0) {
                        tzVar.a = tzVar.c;
                    } else {
                        tzVar.a += (tzVar.c - tzVar.a) >> 1;
                    }
                }
                if (tzVar.b != tzVar.d) {
                    if (((tzVar.d - tzVar.b) >> 1) == 0) {
                        tzVar.b = tzVar.d;
                    } else {
                        tzVar.b += (tzVar.d - tzVar.b) >> 1;
                    }
                }
            }
        }
        if (this.q && this.d - (System.currentTimeMillis() / 1000) <= 0 && this.r) {
            this.r = false;
            g();
            this.k = this.t;
            this.l = this.u;
            this.s = true;
        }
        if (this.h != this.i) {
            this.h--;
        } else {
            this.h = this.i;
            if (this.f != null) {
                byte b = 0;
                while (true) {
                    byte b2 = b;
                    if (b2 >= this.f.length) {
                        break;
                    }
                    this.f[b2] = "";
                    b = (byte) (b2 + 1);
                }
            }
        }
        super.d();
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        if (acv.c[4]) {
            acv.c[4] = false;
            if (!this.q) {
                this.p--;
                if (this.p < 0) {
                    this.p = 0;
                }
            }
        } else if (acv.c[6]) {
            acv.c[6] = false;
            if (!this.q) {
                this.p++;
                if (this.p > this.a.size() - 1) {
                    this.p = this.a.size() - 1;
                }
            }
        }
        if (acv.g && this.a.size() > 0) {
            int i = 0;
            while (true) {
                if (i >= this.a.size()) {
                    break;
                }
                tz tzVar = (tz) this.a.elementAt(i);
                if (tzVar != null && acv.j >= tzVar.a - 16 && acv.j <= tzVar.a + 16 && acv.k >= tzVar.b - 16 && acv.k <= tzVar.b + 16) {
                    acv.g = false;
                    if (this.s) {
                        this.p = tzVar.e;
                        this.k.b.a();
                        break;
                    }
                }
                i++;
            }
        }
        super.c();
    }

    public final void g() {
        this.q = !this.q;
        for (int i = 0; i < this.a.size(); i++) {
            tz tzVar = (tz) this.a.elementAt(i);
            if (this.q) {
                tzVar.c = acv.m / 2;
                tzVar.d = acv.n / 2;
            } else {
                tzVar.c = tzVar.f;
                tzVar.d = tzVar.g;
            }
        }
    }

    static void a(am amVar, boolean z) {
        amVar.r = z;
    }

    static int a(am amVar) {
        return amVar.p;
    }

    static void a(am amVar, int i) {
        amVar.p = 0;
    }

    static void b(am amVar, boolean z) {
        amVar.q = false;
    }

    static void c(am amVar, boolean z) {
        amVar.s = false;
    }
}
