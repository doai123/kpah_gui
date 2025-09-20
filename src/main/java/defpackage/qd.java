package defpackage;

/* loaded from: KPAH_225.jar:qd.class */
final class qd implements gj {
    private nu a;
    private final ql b;
    private final short c;

    qd(nu nuVar, ql qlVar, short s) {
        this.a = nuVar;
        this.b = qlVar;
        this.c = s;
    }

    @Override // defpackage.gj
    public final void a() {
        int i;
        try {
            String strE = acv.y.a.e();
            if (!strE.equals("") && (i = Integer.parseInt(strE)) >= 0) {
                this.a.a(this.b, this.c, i, true);
            }
        } catch (Exception unused) {
            acv.a("Vui lòng chỉ nhập số.");
        }
    }
}
