package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:aag.class */
public final class aag {
    public byte a;
    public byte b = 1;
    public int c;
    public String d;
    public String[] e;

    public final void a(Graphics graphics, int i, int i2) {
        try {
            switch (this.a) {
                case 3:
                    ko.a(graphics, yi.b(this.c).h, i, i2);
                    break;
                case 4:
                    yi.e(graphics, sc.l[this.c].e, i, i2, 3);
                    break;
                case 6:
                    yi.b(graphics, yi.a((short) this.c).l, i, i2);
                    break;
                case 12:
                    ko.a(graphics, (short) (this.c + 7500), i, i2);
                    break;
            }
        } catch (Exception unused) {
            new StringBuffer(String.valueOf((int) this.a)).append(" ::::ASD ").append(this.c).toString();
        }
    }
}
