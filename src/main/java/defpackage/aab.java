package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:aab.class */
public final class aab {
    private short a;
    private short b;
    private Image c;

    public aab(Image image, int i, int i2) {
        this.c = image;
        this.a = (short) i;
        this.b = (short) i2;
        image.getHeight();
    }

    public static aab a(String str, int i, int i2) {
        return new aab(acf.a(str), i, i2);
    }

    public final void a(int i, int i2, int i3, int i4, int i5, Graphics graphics) {
        if (this.c != null) {
            graphics.drawRegion(this.c, 0, i * this.b, this.a, this.b, i4, i2, i3, i5);
        }
    }
}
