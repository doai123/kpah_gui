package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:fh.class */
final class fh extends dy {
    private final bz a;
    private final Image b;
    private final int c;

    fh(abj abjVar, bz bzVar, Image image, int i) {
        this.a = bzVar;
        this.b = image;
        this.c = i;
    }

    @Override // defpackage.dy
    public final void a() {
        this.a.d();
    }

    @Override // defpackage.dy
    public final void a(Graphics graphics) {
        graphics.drawImage(this.b, this.c / 2, 30, 17);
        this.a.a(graphics);
    }

    @Override // defpackage.dy
    public final void a(int i) {
        this.a.a(i);
    }
}
