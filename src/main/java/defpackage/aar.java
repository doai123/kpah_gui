package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:aar.class */
final class aar extends dy {
    private final bz a;
    private final bz b;

    aar(abj abjVar, bz bzVar, bz bzVar2) {
        this.a = bzVar;
        this.b = bzVar2;
    }

    @Override // defpackage.dy
    public final void a() {
        if (acv.b(2) || acv.b(8)) {
            if (this.a.a) {
                this.a.a = false;
                this.b.a = true;
                px.e().l = this.b.e;
            } else {
                this.a.a = true;
                this.b.a = false;
                px.e().l = this.a.e;
            }
        }
        this.a.d();
        this.b.d();
    }

    @Override // defpackage.dy
    public final void a(int i) {
        this.a.a(i);
        this.b.a(i);
    }

    @Override // defpackage.dy
    public final void a(Graphics graphics) {
        d.b.a(graphics, "Seri", 10, 26, 0);
        d.b.a(graphics, "Mã thẻ", 10, 61, 0);
        this.a.a(graphics);
        graphics.setClip(0, 0, 140, 100);
        this.b.a(graphics);
    }
}
