package defpackage;

/* loaded from: KPAH_225.jar:va.class */
final class va implements gj {
    private im a;

    va(im imVar) {
        this.a = imVar;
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
                go.a().k(this.a.c, i);
                acv.h();
            }
        } catch (Exception unused) {
            acv.a("Có lỗi xảy ra. Vui lòng chỉ nhập số.");
        }
    }
}
