package defpackage;

/* loaded from: KPAH_225.jar:us.class */
final class us implements gj {
    private im a;

    us(im imVar) {
        this.a = imVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (im.A.bW != null) {
            im.a(this.a, new StringBuffer(String.valueOf(ql.a(im.A.bW.s, "0"))).append(ql.a(new StringBuffer("Còn lại: ").append(im.A.bW.p - ((System.currentTimeMillis() - im.A.bW.r) / 60000)).append(" phút").toString(), "0")).toString(), 80, 120);
        }
    }
}
