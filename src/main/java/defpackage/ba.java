package defpackage;

/* loaded from: KPAH_225.jar:ba.class */
public abstract class ba extends vh {
    public short c;
    public boolean d = false;
    private int a;
    private short b;
    private short f;
    short e;
    private short g;
    private static short h = 6;
    private long i;

    @Override // defpackage.vh
    public final void a(short s) {
        this.c = s;
        this.i = System.currentTimeMillis();
    }

    public final void b(short s, short s2) {
        this.b = s;
        this.f = s2;
        this.a = 2;
        this.e = (short) 0;
        this.g = h;
    }

    public final void a(short s, short s2, short s3, short s4) {
        this.cL = s;
        this.cM = s2;
        this.b = s3;
        this.f = s4;
        this.a = 1;
        this.e = (short) 0;
        this.g = h;
        this.i = System.currentTimeMillis();
    }

    @Override // defpackage.vh
    public final void a(short s, short s2) {
        this.cL = s;
        this.cM = (short) ((s2 - 4) + (acv.t.nextInt() % 8));
    }

    @Override // defpackage.vh
    public final void b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.cG == 3 || this.cG == 6) {
            if (jCurrentTimeMillis - this.i > 25000) {
                this.cF = true;
            }
        } else if (this.cG == 4) {
            if (jCurrentTimeMillis - this.i > (this.c >= 10 ? 60000 : 15000)) {
                this.cF = true;
            }
        }
        if (this.a == 1 || this.a == 2) {
            this.cL = (short) (this.cL + ((short) ((this.b - this.cL) >> 2)));
            this.cM = (short) (this.cM + ((short) ((this.f - this.cM) >> 2)));
            if (this.g >= (-h)) {
                this.e = (short) (this.e + this.g);
                this.g = (short) (this.g - 1);
            }
            if ((abj.c(this.cL - this.b) < 4 || abj.c(this.cM - this.f) < 4) && this.e <= 1) {
                this.cL = this.b;
                this.cM = this.f;
                this.e = (short) 0;
                this.g = (short) 0;
                if (this.a == 2) {
                    this.cF = true;
                }
                this.a = 0;
            }
        }
    }

    @Override // defpackage.vh
    public boolean c() {
        return true;
    }

    @Override // defpackage.vh
    public final boolean d() {
        return true;
    }
}
