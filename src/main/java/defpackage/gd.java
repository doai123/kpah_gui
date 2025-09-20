package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:gd.class */
public final class gd {
    private byte c;
    private int d;
    private static Image e = null;
    public int a = -1;
    public boolean b = false;

    static {
        byte[] bArr = {0, 1, 2, 3, 4, 0, 1, 2, 3, 4};
    }

    public static void a() {
        e = acf.a("cooldown");
    }

    public final void a(int i, boolean z) {
        this.a = 1;
        this.c = (byte) i;
        this.b = z;
    }

    public final void a(Graphics graphics, int i, int i2) {
        int i3;
        try {
            if (this.a == -1) {
                return;
            }
            if (this.a == 1) {
                if (ko.a != null) {
                    i3 = i2 - 1;
                    ko.a.a(this.c, i - 2, i3, 0, 0, graphics);
                }
                if (System.currentTimeMillis() - acv.s.t.ar[this.c] < acv.s.t.au[this.c]) {
                    int i4 = (int) ((i3 * 20) / acv.s.t.au[this.c]);
                    graphics.drawRegion(e, 0, i4, 20, 20 - i4, 0, i - 2, (i2 - 2) + i4, 20);
                    return;
                }
                return;
            }
            yi.e(graphics, sc.l[this.d].e, i, i2, 0);
            int i5 = i + 16;
            d.i[3].a(graphics, new StringBuffer(String.valueOf(acv.s.t.br[this.d])).toString(), i5, i2 + 9, 1);
            if (System.currentTimeMillis() - acv.s.t.bt[this.d] < sc.l[this.d].c) {
                int i6 = (int) ((i5 * 20) / sc.l[this.d].c);
                graphics.drawRegion(e, 0, i6, 20, 20 - i6, 0, i - 2, (i2 - 2) + i6, 20);
            }
        } catch (Exception e2) {
            new StringBuffer("ERROR QUICKSLOT ").append(e2.toString()).toString();
        }
    }

    public final byte b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    public final void a(int i) {
        this.a = 2;
        this.d = i;
    }

    public final void d() {
        this.a = -1;
    }
}
