package defpackage;

/* loaded from: KPAH_225.jar:zu.class */
public final class zu {
    private short a;
    private short b;

    public zu(short s, short s2) {
        this.a = s;
        this.b = s2;
    }

    public final byte a(boolean z) {
        byte b = ((it) yc.p.get(new StringBuffer(String.valueOf((int) this.a)).toString())).b;
        byte b2 = b;
        if (b == 1 && z) {
            b2 = 2;
        }
        return b2;
    }

    public final String a(int i) {
        String str = ((it) yc.p.get(new StringBuffer(String.valueOf((int) this.a)).toString())).c;
        if (this.a >= 43 && this.a <= 57) {
            str = qz.k[i][this.a - 43];
        }
        return new StringBuffer(String.valueOf(str)).append(": ").toString();
    }

    public final boolean a() {
        byte b = ((it) yc.p.get(new StringBuffer(String.valueOf((int) this.a)).toString())).a;
        return b == 1 || b == 2;
    }

    public final String b() {
        String string = new StringBuffer(String.valueOf((int) this.b)).toString();
        if (((it) yc.p.get(new StringBuffer(String.valueOf((int) this.a)).toString())).a == 2) {
            string = new StringBuffer(String.valueOf(this.b / 10)).append(".").append(this.b % 10).toString();
        }
        return string;
    }

    public final short c() {
        return this.a;
    }
}
