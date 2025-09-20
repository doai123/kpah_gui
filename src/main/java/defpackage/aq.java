package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:aq.class */
public final class aq extends ba {
    public static String[] a = {""};
    public static byte[] b = new byte[1];

    @Override // defpackage.vh
    public final void a(Graphics graphics) {
        ko.a(graphics, (short) (b[this.c] + 8000), this.cL, this.cM - this.e);
    }

    @Override // defpackage.vh
    public final String a() {
        return a[this.c];
    }

    @Override // defpackage.ba, defpackage.vh
    public final boolean c() {
        return true;
    }
}
