package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:ck.class */
public final class ck {
    public String a;
    public String[] b;
    private int c;
    private int d;
    private long e = -1;

    public ck(String str) {
        this.a = str;
        this.b = d.h.a(str, acv.m - 8);
        this.d = d.h.a(this.b[0]);
        this.c = acv.m + (this.d / 2);
    }

    public final void a(Graphics graphics) {
        for (int i = 0; i < this.b.length; i++) {
            d.h.a(graphics, this.b[i], this.c, 1 + (i * 13) + (acv.s.aH == null ? 0 : 18), 2);
        }
    }

    public final void a() {
        if (this.c != acv.m / 2) {
            if ((((acv.m / 2) - this.c) >> 1) == 0) {
                this.c = acv.m / 2;
            } else {
                this.c += ((acv.m / 2) - this.c) >> 1;
            }
        }
        if (this.c == acv.m / 2) {
            if (this.e == -1) {
                this.e = (System.currentTimeMillis() / 1000) + 6;
            }
            if (this.e - (System.currentTimeMillis() / 1000) <= 0) {
                abj.aq.removeElement(this);
            }
        }
    }
}
