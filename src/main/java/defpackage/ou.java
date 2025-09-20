package defpackage;

import java.io.IOException;
import java.util.Vector;

/* loaded from: KPAH_225.jar:ou.class */
final class ou implements gj {
    final hr a;

    ou(hr hrVar) {
        this.a = hrVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v35, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v50, types: [java.io.DataOutputStream] */
    @Override // defpackage.gj
    public final void a() throws IOException {
        this.a.y = (byte) -1;
        if (hr.a.size() <= 0) {
            acv.a("Không có nguyên liệu.", new ot(this));
            return;
        }
        if (hr.r == null) {
            acv.a("Chưa đặt vật phẩm.", new fl(this));
            return;
        }
        if (this.a.i != 0 && this.a.i != 2 && this.a.i != 3 && this.a.i != 4) {
            if (hr.s == null) {
                acv.a("Bạn chưa chọn luyện kim dược", new fn(this));
                return;
            }
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            vector.addElement(new StringBuffer(String.valueOf((int) hr.s.a)).toString());
            vector2.addElement(new StringBuffer(String.valueOf(hr.s.d ? 1 : 0)).toString());
            hr.B = hr.s.d;
            hr.F = hr.s.a;
            if (hr.t != null) {
                vector.addElement(new StringBuffer(String.valueOf((int) hr.t.a)).toString());
                vector2.addElement(new StringBuffer(String.valueOf(hr.t.d ? 1 : 0)).toString());
                hr.D = hr.t.d;
                hr.H = hr.t.a;
            } else {
                vector.addElement("-1");
                vector2.addElement("0");
                hr.D = false;
                hr.H = (short) -1;
            }
            if (hr.u != null) {
                vector.addElement(new StringBuffer(String.valueOf((int) hr.u.a)).toString());
                vector2.addElement(new StringBuffer(String.valueOf(hr.u.d ? 1 : 0)).toString());
                hr.C = hr.u.d;
                hr.G = hr.u.a;
            } else {
                vector.addElement("-1");
                vector2.addElement("0");
                hr.C = false;
                hr.G = (short) -1;
            }
            hr.I = hr.r.i;
            Vector vector3 = new Vector();
            for (int i = 1; i <= 15; i++) {
                vector3.addElement(new s(new StringBuffer("Cộng ").append(i).toString(), new fj(this, vector, i, vector2)));
            }
            acv.u.a(vector3, 3);
            acv.w = null;
            return;
        }
        if (hr.s == null) {
            acv.a(this.a.i == 4 ? "Bạn chưa chọn bột" : "Bạn chưa chọn đá thuộc tính.", new fm(this));
            return;
        }
        if (this.a.i == 0) {
            go.a().a(hr.r.i, 1, (int) hr.s.a, hr.s.d ? 1 : 0);
            this.a.j = this.a.q;
            this.a.g();
            return;
        }
        if (this.a.i == 2) {
            go.a().a(hr.r.i, 2, (int) hr.s.a, hr.s.d ? 1 : 0);
            this.a.j = this.a.q;
            acv.a("Xin chờ");
            return;
        }
        if (this.a.i != 4) {
            go.a().a(hr.r.i, 3, (int) hr.s.a, hr.s.d ? 1 : 0);
            this.a.j = this.a.q;
            acv.a("Xin chờ");
            return;
        }
        if (hr.t == null) {
            acv.a("Chưa đặt đá.", new kv(this));
            return;
        }
        go goVarA = go.a();
        short s = hr.r.i;
        short s2 = hr.s.a;
        int i2 = hr.s.d ? 1 : 0;
        short s3 = hr.t.a;
        int i3 = hr.t.d ? 1 : 0;
        int i4 = i2;
        Object absVar = new abs((byte) -68);
        try {
            absVar.c().writeByte(5);
            absVar.c().writeShort(s);
            absVar.c().writeShort(s2);
            absVar.c().writeByte(i4);
            absVar.c().writeShort(s3);
            absVar = absVar.c();
            absVar.writeByte(i3);
        } catch (Exception e) {
            absVar.printStackTrace();
        }
        goVarA.a.a(absVar);
        this.a.j = this.a.q;
        acv.a("Xin chờ");
    }
}
