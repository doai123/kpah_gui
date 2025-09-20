package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:xn.class */
public final class xn extends gn {
    public short e;
    public byte f;
    private byte g;

    public xn() {
        this.d = (byte) 1;
        this.cG = (byte) 2;
    }

    @Override // defpackage.gn, defpackage.vh
    public final void a(Graphics graphics) {
        dh dhVarA = ko.a((short) (this.e + 4200));
        if (dhVarA != null && !dhVarA.c) {
            graphics.drawRegion(ko.a((short) (this.e + 4200)).a, 0, this.cN * this.g, this.cO, this.cN, 0, this.cL, this.cM, 33);
        }
        Image imageE = abj.e(this.a);
        if (imageE.equals(yi.l)) {
            return;
        }
        graphics.drawImage(imageE, this.cL, (this.cM - this.cN) - 5, 33);
    }

    @Override // defpackage.gn, defpackage.vh
    public final void a(Graphics graphics, int i, int i2) {
        graphics.setClip(i - 10, 32 - this.cN, 20, 22);
        dh dhVarA = ko.a((short) (this.e + 4200));
        if (dhVarA == null || dhVarA.c) {
            return;
        }
        graphics.drawRegion(ko.a((short) (this.e + 4200)).a, 0, 0, this.cO, this.cN, 0, i, 32 - this.cN, 17);
    }

    @Override // defpackage.gn, defpackage.vh
    public final void b() {
        if (this.cV != 1) {
            super.b();
            return;
        }
        if (acv.l % 4 == 0) {
            this.g = (byte) (this.g + 1);
        }
        if (this.g >= this.f) {
            this.g = (byte) 0;
        }
    }

    @Override // defpackage.gn, defpackage.vh
    public final void a(short s, short s2) {
    }

    @Override // defpackage.gn, defpackage.vh
    public final boolean g_() {
        return true;
    }

    @Override // defpackage.gn, defpackage.vh
    public final int f() {
        return this.d;
    }
}
