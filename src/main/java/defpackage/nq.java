package defpackage;

/* loaded from: KPAH_225.jar:nq.class */
final class nq implements gj {
    private nu a;
    private final xv b;
    private final int c;

    nq(nu nuVar, xv xvVar, int i) {
        this.a = nuVar;
        this.b = xvVar;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() {
        xv xvVarB = yi.b(this.b.o);
        nu.a(this.a, new StringBuffer(String.valueOf(new StringBuffer(String.valueOf(ql.a(xvVarB.j, "0"))).append(ql.a(xvVarB.k, "0")).toString())).append(ql.a(new StringBuffer("Giá mua: ").append(xvVarB.r).append(" ").append(xvVarB.p == 0 ? "lượng" : "xu").toString(), "0")).toString(), (this.c % this.a.e) * 18, (this.c / this.a.e) * 18);
    }
}
