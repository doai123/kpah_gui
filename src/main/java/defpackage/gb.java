package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:gb.class */
public final class gb extends ba {
    @Override // defpackage.vh
    public final void a(Graphics graphics) {
        ko.a(graphics, (short) (sc.l[this.c].e + 5500), this.cL, this.cM - this.e);
    }

    @Override // defpackage.vh
    public final String a() {
        return (this.c < 7 || this.c >= 14) ? sc.l[this.c].g : (this.c <= 9 || this.c >= 14) ? yi.b : yi.a;
    }

    public final String e() {
        return (this.c < 7 || this.c >= 14) ? sc.l[this.c].h : (this.c <= 9 || this.c >= 14) ? yi.b : yi.c;
    }

    @Override // defpackage.ba, defpackage.vh
    public final boolean c() {
        return true;
    }
}
