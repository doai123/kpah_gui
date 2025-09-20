package defpackage;

/* loaded from: KPAH_225.jar:gx.class */
public final class gx {
    private int j;
    private int k;
    private int l;
    private short m;
    public int a;
    public int b;
    public ap d;
    int e;
    public int g;
    public int h;
    private static short[] n = {1, 60, 8, 1, 1, 16, 60, 18, 60, 1, 1};
    public int c = 0;
    public boolean f = false;
    public boolean i = false;

    public final void a(int i) {
        this.j = i;
        this.k = (this.m * yg.b(i)) >> 10;
        this.l = (this.m * yg.a(i)) >> 10;
    }

    public final void a(int i, int i2, int i3, int i4, ap apVar) {
        this.a = i2;
        this.b = i3;
        this.d = apVar;
        switch (i4) {
            case 0:
                this.j = 90;
                break;
            case 1:
                this.j = 270;
                break;
            case 2:
                this.j = 180;
                break;
            case 3:
                this.j = 0;
                break;
        }
        if (i == 20) {
            i = 2;
        }
        this.m = (short) (256 * n[i]);
        this.e = 0;
        this.k = (this.m * yg.b(this.j)) >> 10;
        this.l = (this.m * yg.a(this.j)) >> 10;
    }

    public final void a() {
        if (this.d == null) {
            this.i = true;
            return;
        }
        int i = this.d.cL - this.a;
        int i2 = (this.d.cM - (this.d.cN >> 1)) - this.b;
        this.e++;
        if ((yg.d(i) < 16 && yg.d(i2) < 16) || this.e > 60) {
            this.i = true;
            return;
        }
        int iA = yg.a(i, i2);
        if (Math.abs(iA - this.j) < 90 || (i * i) + (i2 * i2) > 4096) {
            if (Math.abs(iA - this.j) < 15) {
                this.j = iA;
            } else if ((iA - this.j < 0 || iA - this.j >= 180) && iA - this.j >= -180) {
                this.j = yg.c(this.j - 15);
            } else {
                this.j = yg.c(this.j + 15);
            }
        }
        if (!this.f && this.m < 8192) {
            this.m = (short) (this.m + 1024);
        }
        this.k = (this.m * yg.b(this.j)) >> 10;
        this.l = (this.m * yg.a(this.j)) >> 10;
        int i3 = (i + this.k) >> 10;
        this.a += i3;
        int i4 = (i2 + this.l) >> 10;
        this.b += i4;
        this.c = vipp.b(yg.a(i3, -i4));
        this.g = vipp.d[this.c];
        this.h = vipp.c[this.c];
    }
}
