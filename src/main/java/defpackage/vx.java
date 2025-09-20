package defpackage;

/* loaded from: KPAH_225.jar:vx.class */
final class vx implements gj {
    private nu a;

    vx(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (nu.R.bW != null) {
            nu.a(this.a, new StringBuffer(String.valueOf(ql.a(nu.R.bW.s, "0"))).append(ql.a(new StringBuffer("Còn lại: ").append(nu.R.bW.p - ((System.currentTimeMillis() - nu.R.bW.r) / 60000)).append(" phút").toString(), "0")).toString(), 80, 120);
        }
    }
}
