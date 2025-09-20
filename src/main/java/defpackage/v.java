package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:v.class */
public final class v extends ba {
    @Override // defpackage.vh
    public final void a(Graphics graphics) {
        if (this.cG == 6) {
            yi.a(graphics, yi.a(this.c).l, this.cL, this.cM - this.e);
        } else {
            ko.a(graphics, (short) (yi.b((short) ((byte) this.c)).l + 5500), this.cL, this.cM - this.e);
        }
    }

    @Override // defpackage.vh
    public final String a() {
        return this.cG == 6 ? yi.a(this.c).j : yi.b(this.c).j;
    }

    @Override // defpackage.ba, defpackage.vh
    public final boolean c() {
        return true;
    }
}
