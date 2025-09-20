package defpackage;

import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:acc.class */
public final class acc extends vh {
    private static Hashtable f = new Hashtable();
    public short a;
    public long b = -1;
    private byte g = 0;
    public int c = 0;
    public byte d = 0;
    public int e = 2000000000;

    public acc(int i) {
        this.a = (short) i;
    }

    public final void b(Graphics graphics, int i, int i2) {
        dh dhVarA;
        il ilVar = (il) f.get(new StringBuffer(String.valueOf((int) this.a)).toString());
        if (ilVar == null || (dhVarA = ko.a((short) (this.a + 8700))) == null || dhVarA.a == null) {
            return;
        }
        ilVar.a(graphics, a((int) this.a)[this.g], i, i2, 0, dhVarA.a);
    }

    public static void a(byte[][] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            f.put(new StringBuffer(String.valueOf(i)).toString(), new il(bArr[i]));
        }
    }

    private static byte[] a(int i) {
        il ilVar = (il) f.get(new StringBuffer(String.valueOf(i)).toString());
        if (ilVar != null) {
            return ilVar.a;
        }
        return null;
    }

    public final boolean i() {
        return this.b != -1 && System.currentTimeMillis() - this.b >= 0 && this.g == 0;
    }

    @Override // defpackage.vh
    public final void b() {
        try {
            byte[] bArrA = a((int) this.a);
            if (bArrA != null) {
                this.g = (byte) ((this.g + 1) % bArrA.length);
                if (this.g >= bArrA.length / 2 && this.c > 0) {
                    acv.s.a(new StringBuffer("-").append(this.c).toString(), 0, this.cL, this.cM - 15, 1, -2);
                    this.c = 0;
                }
            }
        } catch (Exception unused) {
        }
        if (i()) {
            this.cF = true;
        }
    }

    @Override // defpackage.vh
    public final void a(Graphics graphics) {
        dh dhVarA;
        il ilVar = (il) f.get(new StringBuffer(String.valueOf((int) this.a)).toString());
        if (ilVar == null || (dhVarA = ko.a((short) (this.a + 8700))) == null || dhVarA.a == null) {
            return;
        }
        ilVar.a(graphics, a((int) this.a)[this.g], this.cL, this.cM, 0, dhVarA.a);
    }

    @Override // defpackage.vh
    public final void a(short s, short s2) {
    }
}
