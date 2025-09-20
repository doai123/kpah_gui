package defpackage;

/* loaded from: KPAH_225.jar:xg.class */
final class xg implements gj {
    private im a;
    private final xv b;
    private final int c;

    xg(im imVar, xv xvVar, int i) {
        this.a = imVar;
        this.b = xvVar;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() {
        im.a(this.a, new StringBuffer(String.valueOf(ql.a(this.b.j, "0"))).append(ql.a(this.b.k, "0")).append(ql.a(new StringBuffer("Giá: ").append(this.b.r).append(this.b.p == 0 ? " xu" : " lượng").toString(), "0")).toString(), (this.c % this.a.d) * 18, (this.c / this.a.d) * 18);
    }
}
