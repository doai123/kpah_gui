package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:gl.class */
public final class gl extends vh {
    public int a;
    public byte b;
    public short c;

    public gl(int i, int i2, int i3, int i4) {
        this.a = 1;
        this.b = (byte) 0;
        this.c = (short) 0;
        this.c = (short) i;
        this.cL = (short) i2;
        this.cM = (short) i3;
        this.b = (byte) i4;
        this.cG = (byte) 11;
        this.a = 1;
    }

    @Override // defpackage.vh
    public final void a(Graphics graphics) {
        dh dhVarA;
        if (this.c <= -1 || (dhVarA = ko.a((short) (this.b + 3200))) == null || dhVarA.c) {
            return;
        }
        if (this.a == 1) {
            this.a = dhVarA.a.getHeight();
        }
        graphics.drawImage(dhVarA.a, this.cL, this.cM, 33);
    }

    @Override // defpackage.vh
    public final void a(short s, short s2) {
    }
}
