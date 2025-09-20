package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:p.class */
public final class p {
    private long b;
    private int c = 60;
    public boolean a;
    private String d;
    private int e;
    private int f;

    public p(long j, String str) {
        this.d = "";
        this.d = str;
        this.b = j;
        this.e = (int) (this.b - System.currentTimeMillis());
    }

    public final void a(Graphics graphics, int i, int i2) {
        int iCurrentTimeMillis = (int) (60 - (((this.b - System.currentTimeMillis()) * this.c) / this.e));
        graphics.drawRegion(abj.aj[1], 0, 9, 62, 9, 0, i, i2, 0);
        graphics.drawRegion(abj.aj[0], 0, 7, iCurrentTimeMillis, 7, 0, i, i2 + 1, 0);
        d.e.a(graphics, this.d, i + (this.c / 2) + 1, ((i2 - 10) + 1) - 3, 2);
        d.h.a(graphics, this.d, i + (this.c / 2), (i2 - 10) - 3, 2);
        d.h.a(graphics, new StringBuffer(String.valueOf(this.f)).append("%").toString(), i + (this.c / 2), i2, 2);
    }

    public final void a() {
        this.f = (int) (100 - (((this.b - System.currentTimeMillis()) * 100) / this.e));
        if (this.b - System.currentTimeMillis() <= 0) {
            this.a = true;
        }
    }
}
