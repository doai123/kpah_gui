package defpackage;

/* loaded from: KPAH_225.jar:jy.class */
final class jy implements gj {
    private kj a;

    jy(kj kjVar) {
        this.a = kjVar;
    }

    @Override // defpackage.gj
    public final void a() {
        try {
            this.a.f = acv.y.a.e();
            acv.g();
            if (this.a.f.equals("")) {
                acv.a("Tên không hợp lệ");
            }
        } catch (Exception unused) {
        }
    }
}
