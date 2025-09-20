package defpackage;

/* loaded from: KPAH_225.jar:mc.class */
final class mc implements gj {
    private nu a;
    private final abz b;
    private final int c;

    mc(nu nuVar, abz abzVar, int i) {
        this.a = nuVar;
        this.b = abzVar;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.b.a.equals("")) {
            return;
        }
        if (this.b.d == 0) {
            nu.a(this.a, new StringBuffer(String.valueOf(ql.a(new StringBuffer(String.valueOf(this.b.b)).append(" lv").append((int) this.b.c).toString(), "0"))).append(ql.a(this.b.a, "0")).toString(), (this.c % this.a.e) * 18, (this.c / this.a.e) * 18);
        } else {
            nu.a(this.a, new StringBuffer(String.valueOf(ql.a(this.b.b, "0"))).append(ql.a(this.b.a, "0")).append(ql.a(new StringBuffer("Còn lại: ").append(this.b.g - ((System.currentTimeMillis() - this.b.f) / 60000)).append(" phút").toString(), "0")).toString(), (this.c % this.a.e) * 18, (this.c / this.a.e) * 18);
        }
    }
}
