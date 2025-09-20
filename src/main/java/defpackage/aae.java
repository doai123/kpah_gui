package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:aae.class */
public abstract class aae extends bg {
    public static short an = 17;
    public static final int ao = d.j[0].b() + 6;

    public void b() {
    }

    public void a() {
        acv.q = this;
        acv.a.setFullScreenMode(true);
    }

    public void a(aae aaeVar) {
        acv.q = this;
        acv.a.setFullScreenMode(true);
    }

    public boolean a(int i) {
        return false;
    }

    @Override // defpackage.bg
    public void a(Graphics graphics) {
        acv.a(graphics);
        graphics.drawImage(yi.E, 0, acv.n + 3, 36);
        if (acv.q == this && acv.w == null && !acv.u.a) {
            super.a(graphics);
        }
    }

    public void d() {
    }

    @Override // defpackage.bg
    public void c() {
        if (acv.q == this) {
            super.c();
        }
    }

    public void a_(int i, int i2, int i3) {
    }
}
