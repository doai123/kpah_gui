package defpackage;

import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:ki.class */
public final class ki extends di {
    private static aab n;
    private static Image o;
    private int p = 120;
    private byte q = 0;
    private byte r = 5;
    private byte s = 10;
    private byte t;

    static {
        Image imageCreateImage;
        try {
            n = new aab(Image.createImage("/sword skill/kiem01.png"), 12, 39);
            imageCreateImage = Image.createImage("/sword skill/all1.png");
            o = imageCreateImage;
        } catch (IOException e) {
            imageCreateImage.printStackTrace();
        }
    }

    public ki(int i, int i2) {
        this.d = i;
        this.e = i2;
        di diVar = new di(i, i2, 34);
        diVar.k = (byte) 3;
        abm.a.addElement(diVar);
    }

    @Override // defpackage.di
    public final void a() {
        if (this.s > 0) {
            this.s = (byte) (this.s - 1);
        }
        if (this.s <= 0 && this.p > 0) {
            this.p -= this.r;
            this.r = (byte) (this.r + 5);
            if (this.p < 0) {
                this.p = 0;
                abm.b.removeElement(this);
                abm.a.addElement(this);
            }
        }
        if (this.p == 0 && acv.l % 2 == 1) {
            for (int i = 0; i < 10; i++) {
                int iB = (this.t * yg.b(i * 36)) >> 10;
                int i2 = (-(this.t * yg.a(i * 36))) >> 10;
                abm.b(this.d + iB, (this.e + (i2 + ((-(i2 / 3)) << 1))) - 10, 15);
            }
            this.t = (byte) (this.t + 10);
            if (this.t == 30) {
                abm.a.removeElement(this);
            }
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        if (this.p > 0) {
            n.a(this.q / 3, this.d, this.e - this.p, 0, 33, graphics);
        } else {
            graphics.drawImage(o, this.d, this.e, 33);
        }
        this.q = (byte) (this.q + 1);
        if (this.q >= 6) {
            this.q = (byte) 0;
        }
    }
}
