package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:hj.class */
final class hj extends dy {
    private final bz a;
    private final bz b;

    hj(bz bzVar, bz bzVar2) {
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
        d.b.a(graphics, "Giá bán", 10, 26, 0);
        d.b.a(graphics, "Giá bid", 10, 61, 0);
        this.a.a(graphics);
        graphics.setClip(0, 0, 140, 100);
        this.b.a(graphics);
    }
}
