package defpackage;

/* loaded from: KPAH_225.jar:wa.class */
final class wa implements gj {
    private nu a;

    wa(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() throws NumberFormatException {
        String strE = acv.y.a.e();
        if (strE.equals("")) {
            return;
        }
        try {
            int i = Integer.parseInt(strE);
            if (i > acv.s.t.aA) {
                acv.a(new StringBuffer("Bạn chỉ còn ").append((int) acv.s.t.aA).append(" điểm tiềm năng").toString());
            } else {
                go.a().k(this.a.d, i);
                acv.h();
            }
        } catch (Exception unused) {
            acv.a("Có lỗi xảy ra. Vui lòng chỉ nhập số.");
        }
    }
}
