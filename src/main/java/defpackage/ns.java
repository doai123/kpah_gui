package defpackage;

import java.io.IOException;
import java.util.Vector;

/* loaded from: KPAH_225.jar:ns.class */
final class ns implements gj {
    private nu a;

    ns(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.a.a(true) < 5) {
            acv.a("Bạn phải sử dụng đủ 5 vật phẩm.");
            return;
        }
        if (this.a.a(false) < nu.M) {
            acv.a(new StringBuffer("Nguyên liệu không đủ. Cần ").append((int) nu.M).append(" nguyên liệu.").toString());
            return;
        }
        Vector vector = new Vector();
        if (nu.j(this.a)[2] != null) {
            vector.addElement(nu.j(this.a)[2]);
        }
        for (int i = 0; i < nu.j(this.a).length; i++) {
            if (i != 2 && nu.j(this.a)[i] != null) {
                vector.addElement(nu.j(this.a)[i]);
            }
        }
        byte[] bArr = new byte[6];
        int size = this.a.G.size();
        for (int i2 = 0; i2 < size; i2++) {
            gz gzVar = (gz) this.a.G.elementAt(i2);
            xv xvVarA = yi.a(gzVar.a);
            bArr[Integer.parseInt(xvVarA.j.substring(xvVarA.j.length() - 1)) - 1] = (byte) gzVar.c;
        }
        go.a().a(vector, bArr);
        acv.b("Đang hợp..", false);
        for (int i3 = 0; i3 < nu.j(this.a).length; i3++) {
            nu.j(this.a)[i3] = null;
        }
        if (this.a.G != null) {
            this.a.G.removeAllElements();
        }
        this.a.l.b.a();
    }
}
