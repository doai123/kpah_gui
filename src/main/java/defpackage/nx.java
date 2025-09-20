package defpackage;

/* loaded from: KPAH_225.jar:nx.class */
public final class nx extends di {
    private int[] n;
    private int[] o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private ap u;

    public nx(int i, int i2, int i3, int i4, ap apVar) {
        this.u = null;
        this.u = apVar;
        this.d = i;
        this.e = i2;
        this.s = i3;
        this.t = i4;
        this.p = this.s - this.d;
        this.q = this.t - this.e;
        yg.a(this.p, this.q);
        int iAbs = (Math.abs(this.p) + Math.abs(this.q)) / 30;
        int i5 = iAbs < 2 ? 2 : iAbs;
        this.n = new int[i5];
        this.o = new int[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            this.n[i6] = this.d + ((i6 * this.p) / i5);
            this.o[i6] = this.e + ((i6 * this.q) / i5);
        }
    }

    private static void a(int i, int i2, int i3) {
        abm.b(new di(i, i2, i3));
    }

    @Override // defpackage.di
    public final void a() {
        if (this.r >= 1) {
            a(this.n[this.r] + 3, this.o[this.r] + 15, 52);
            a(this.n[this.r], this.o[this.r], 51);
        }
        if (this.r < this.n.length) {
            this.r++;
        }
        if (this.r >= this.n.length) {
            this.r = this.n.length - 1;
            this.n[this.r] = this.s;
            this.o[this.r] = this.t;
            a(this.n[this.r] + 3, this.o[this.r] + 15, 52);
            a(this.n[this.r], this.o[this.r], 51);
            this.i = true;
            if (this.u == null || this.u.J == 0 || this.u.J == 2000000) {
                return;
            }
            acv.s.a(new StringBuffer("-").append(this.u.J).toString(), 0, this.u.cL, (this.u.cM + this.u.H) - 15, 1, -2);
        }
    }
}
