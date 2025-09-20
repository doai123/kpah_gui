package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:cu.class */
final class cu implements gj {
    private cv a;

    cu(cv cvVar) {
        this.a = cvVar;
    }

    @Override // defpackage.gj
    public final void a() throws NumberFormatException {
        try {
            int i = Integer.parseInt(acv.y.a.e());
            acv.g();
            if (i < 0) {
                acv.a("Không thể bán với giá này");
                return;
            }
            ql qlVar = (ql) ((Vector) kj.a.elementAt(kj.a(this.a.a))).elementAt(this.a.a.d);
            if (ql.a(qlVar.b().k[9]) || qlVar.w > 0) {
                acv.a("Không thể bán vật phẩm này");
            } else {
                acv.b(new StringBuffer("Bạn có muốn đặt bán vật phẩm này với giá ").append(i).append("  không?").toString(), new ct(this, qlVar, i));
            }
        } catch (Exception unused) {
            acv.g();
            acv.a("Nhập sai,vui lòng chỉ nhập số");
        }
    }
}
