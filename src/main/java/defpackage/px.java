package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:px.class */
public final class px extends aae {
    public static px a;
    public dy b;
    private aae d;
    private int e;
    private int f;
    private int g;
    private int h;
    public int c;
    private String i;

    public static px e() {
        if (a != null) {
            return a;
        }
        px pxVar = new px();
        a = pxVar;
        return pxVar;
    }

    @Override // defpackage.aae
    public final void a() {
        if (acv.q != this) {
            this.d = acv.q;
        }
        super.a();
    }

    public final void a(int i, int i2, int i3, int i4, String str, s sVar) {
        this.c = 0;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = str;
        this.k = sVar;
        this.j = new s("Đóng", new gu(this));
    }

    @Override // defpackage.aae
    public final void d() {
        if (this.d != acv.J) {
            this.d.d();
        }
        if (this.b != null) {
            this.b.a();
        }
    }

    @Override // defpackage.aae
    public final boolean a(int i) {
        this.b.a(i);
        return false;
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        this.d.a(graphics);
        acv.a(graphics);
        graphics.translate(this.e, this.f);
        yi.d(graphics, 0, 0, this.g, this.h);
        if (this.c == 0) {
            d.c.a(graphics, this.i, this.g / 2, 3, 2);
        } else {
            d.j[0].a(graphics, this.i, this.g / 2, 6, 2);
        }
        if (this.b != null) {
            this.b.a(graphics);
        }
        super.a(graphics);
    }

    @Override // defpackage.aae
    public final void a(aae aaeVar) {
        this.d = aaeVar;
        super.a(aaeVar);
    }

    static aae a(px pxVar) {
        return pxVar.d;
    }
}
