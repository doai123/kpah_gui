package defpackage;

/* loaded from: KPAH_225.jar:tn.class */
final class tn implements gj {
    tn(wc wcVar) {
    }

    @Override // defpackage.gj
    public final void a() {
        String strE = acv.y.a.e();
        if (strE.equals("")) {
            return;
        }
        try {
            go.a().o(Integer.parseInt(strE));
            acv.a("Đã chuyển tiền thành công");
            acv.s.a();
        } catch (Exception unused) {
            acv.a("Bạn phải nhập số");
        }
    }
}
