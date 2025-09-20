package defpackage;

/* loaded from: KPAH_225.jar:wt.class */
final class wt implements gj {
    private nu a;
    private final xv b;
    private final int c;

    wt(nu nuVar, xv xvVar, int i) {
        this.a = nuVar;
        this.b = xvVar;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() {
        nu.a(this.a, new StringBuffer(String.valueOf(ql.a(this.b.j, "0"))).append(ql.a(this.b.k, "0")).append(ql.a(new StringBuffer("Giá: ").append(this.b.r).append(this.b.p == 0 ? " xu" : " lượng").toString(), "0")).toString(), (this.c % this.a.e) * 18, (this.c / this.a.e) * 18);
    }
}
