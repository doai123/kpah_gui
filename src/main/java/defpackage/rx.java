package defpackage;

import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:rx.class */
public final class rx {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    String[] g;
    public static Image h;
    public static Image i;

    public rx() {
    }

    public rx(int i2, String str, int i3) {
        a(i2, str);
        this.f = i3;
    }

    public final void a(int i2, int i3) {
        this.b = i2;
        this.c = i3;
    }

    private void a(int i2, String str) {
        this.g = d.d.a(str, 100);
        abj.aE = this.g.length << 3;
        this.d = (14 * this.g.length) + 4 + 4;
        this.e = 30;
        for (int i3 = 0; i3 < this.g.length; i3++) {
            int iA = d.d.a(this.g[i3]) + 5;
            if (iA > this.e) {
                this.e = iA;
            }
        }
        this.a = i2;
    }
}
