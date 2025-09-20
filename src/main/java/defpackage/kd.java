package defpackage;

/* loaded from: KPAH_225.jar:kd.class */
final class kd implements gj {
    private kj a;

    kd(kj kjVar) {
        this.a = kjVar;
    }

    @Override // defpackage.gj
    public final void a() {
        try {
            kj.b(this.a, Integer.parseInt(acv.y.a.e()));
            acv.g();
            if (kj.b(this.a) < 0) {
                acv.a("Nhập sai,vui lòng chỉ nhập số lớn hơn 0 ");
                kj.b(this.a, 0);
            }
        } catch (Exception unused) {
            acv.g();
            acv.a("Nhập sai,vui lòng chỉ nhập số");
        }
    }
}
