package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:ht.class */
public final class ht {
    private long e;
    public String a;
    public boolean b;
    public short c;
    public short d;
    private byte f;

    public ht(short s, short s2, long j, String str, byte b) {
        this.e = System.currentTimeMillis() + (j * 1000);
        this.a = str;
        this.c = s;
        this.d = s2;
        this.f = b;
        if (this.f == 0) {
            this.e = j;
        }
    }

    public final void a(Graphics graphics, int i, int i2) {
        if (this.d == -1) {
            if (this.f != 1) {
                d.e.a(graphics, this.a, i + 1, i2 + 1, 1);
                d.h.a(graphics, this.a, i, i2, 1);
                return;
            }
            int iCurrentTimeMillis = (int) ((this.e - System.currentTimeMillis()) / 1000);
            if (iCurrentTimeMillis > 0) {
                d.e.a(graphics, new StringBuffer(String.valueOf(this.a)).append(" : ").append(a(iCurrentTimeMillis)).toString(), i - 5, i2 + 1, 1);
                d.h.a(graphics, new StringBuffer(String.valueOf(this.a)).append(" : ").append(a(iCurrentTimeMillis)).toString(), i - 4, i2, 1);
                return;
            }
            return;
        }
        dh dhVarA = ko.a(this.d);
        if (dhVarA == null || dhVarA.a == null) {
            return;
        }
        if (this.f == 0) {
            int iA = d.e.a(new StringBuffer(String.valueOf(this.a)).append(" : ").toString());
            graphics.drawImage(dhVarA.a, (i - iA) - (dhVarA.a.getWidth() << 1), i2 + (dhVarA.a.getHeight() / 4), 0);
            d.e.a(graphics, this.a, ((i - iA) - (dhVarA.a.getWidth() << 1)) + 1 + dhVarA.a.getWidth(), i2 + 1 + (dhVarA.a.getHeight() / 4), 0);
            d.h.a(graphics, this.a, ((i - iA) - (dhVarA.a.getWidth() << 1)) + dhVarA.a.getWidth(), i2 + (dhVarA.a.getHeight() / 4), 0);
            return;
        }
        if (this.f == 1) {
            int iCurrentTimeMillis2 = (int) ((this.e - System.currentTimeMillis()) / 1000);
            int iA2 = d.e.a(new StringBuffer(String.valueOf(a(iCurrentTimeMillis2))).append(":").toString());
            graphics.drawImage(dhVarA.a, (i - iA2) - (dhVarA.a.getWidth() << 1), i2 + (dhVarA.a.getHeight() / 4), 0);
            d.e.a(graphics, new StringBuffer(" : ").append(a(iCurrentTimeMillis2)).toString(), ((i - iA2) - (dhVarA.a.getWidth() << 1)) + 1 + dhVarA.a.getWidth(), i2 + 1 + (dhVarA.a.getHeight() / 4), 0);
            d.h.a(graphics, new StringBuffer(" : ").append(a(iCurrentTimeMillis2)).toString(), ((i - iA2) - (dhVarA.a.getWidth() << 1)) + dhVarA.a.getWidth(), i2 + (dhVarA.a.getHeight() / 4), 0);
        }
    }

    public final void a(long j) {
        this.e = System.currentTimeMillis() + (j * 1000);
    }

    public final void a() {
        if (this.f != 1 || System.currentTimeMillis() - this.e < 0) {
            return;
        }
        this.b = true;
    }

    private static String a(int i) {
        int i2 = i % 60;
        int i3 = i / 60;
        int i4 = i3 % 60;
        int i5 = i3 / 60;
        return i5 > 0 ? new StringBuffer(String.valueOf(i5)).append(":").append(i4).toString() : i4 > 0 ? new StringBuffer(String.valueOf(i4)).append(":").append(i2).toString() : i2 < 0 ? new StringBuffer("0:").append(i2).toString() : new StringBuffer(String.valueOf(i2)).toString();
    }
}
