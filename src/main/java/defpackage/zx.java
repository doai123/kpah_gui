package defpackage;

/* loaded from: KPAH_225.jar:zx.class */
public final class zx extends di {
    private int o;
    public long n;

    public zx(int i, int i2, int i3) {
        super(i, i2, i3);
        this.o = -1;
        this.n = 0L;
        this.n = 0L;
    }

    public final void a(int i) {
        this.o = i;
        this.n = System.currentTimeMillis() + (this.o * 1000);
        if (this.o <= 0) {
            this.i = true;
        }
    }

    public final boolean b() {
        return this.g == 20 || this.g == 22 || this.g == 23 || this.g == 24 || this.g == 25 || this.g == 27;
    }

    @Override // defpackage.di
    public final void a() {
        if (acv.l % 2 == 0) {
            this.h = (this.h + 1) % di.a[this.g].length;
        }
        if (System.currentTimeMillis() > this.n) {
            this.i = true;
        }
    }

    public final void a(int i, int i2) {
        this.d = i;
        this.e = i2;
    }
}
