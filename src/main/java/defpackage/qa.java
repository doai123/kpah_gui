package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:qa.class */
final class qa implements gj {
    private nu a;
    private final int b;
    private final int c;

    qa(nu nuVar, int i, int i2) {
        this.a = nuVar;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        if (this.b == 4) {
            if (this.c < hw.bv.size()) {
                ql qlVar = (ql) hw.bv.elementAt(this.c);
                if (qlVar.w > 0) {
                    acv.a("Không được đập đồ thuê.");
                    return;
                }
                if (acv.s.t.bM == null && !qlVar.z) {
                    acv.s.t.bM = qlVar;
                    yc ycVarB = yi.b((int) qlVar.r);
                    if (ycVarB.c < 3 || ycVarB.c > 7) {
                        this.a.am = ko.a(ycVarB.h).a;
                    } else if (ycVarB.c >= 3 && ycVarB.c < 8) {
                        go.a().a(2, (int) ycVarB.c, (int) ycVarB.d, (byte) 0);
                        acv.h();
                    }
                }
                nu.a(this.a, this.c);
                go.a().a(qlVar.i);
            } else {
                if (sc.f.size() >= 8) {
                    acv.a("Không thể thêm");
                    return;
                }
                int size = this.c - hw.bv.size();
                if (size < this.a.F.size()) {
                    gz gzVar = (gz) this.a.F.elementAt(size);
                    dq dqVar = new dq(gzVar.b);
                    dqVar.b = gzVar.a;
                    boolean z = false;
                    if (nu.A[nu.z] == 21 && sc.f.size() == 0 && (dqVar.b <= 7 || dqVar.b == 155 || dqVar.b == 156)) {
                        z = true;
                    }
                    if (z) {
                        acv.a("Phải đặt luyện kim dược trước.");
                    } else {
                        if (hw.A() >= 1 && gzVar.a < 5) {
                            acv.a("Chỉ có thể sử dụng 1 loại bảo hiểm cho 1 lần luyện.");
                            return;
                        }
                        if (hw.z() >= 1 && gzVar.a >= 8 && gzVar.a != 155 && gzVar.a != 156) {
                            acv.a("Không thể sử dụng 2 loại ngọc cho 1 lần luyện.");
                            return;
                        }
                        sc.f.addElement(dqVar);
                        gzVar.c--;
                        if (gzVar.c == 0) {
                            this.a.F.removeElement(gzVar);
                        }
                        go.a().a(dqVar.a, (byte) 0);
                    }
                }
            }
        } else if (this.c != 1) {
            int i = (this.b << 1) + (this.c / 2);
            if (i < sc.f.size()) {
                dq dqVar2 = (dq) sc.f.elementAt(i);
                sc.f.removeElement(dqVar2);
                boolean z2 = false;
                int size2 = this.a.F.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    gz gzVar2 = (gz) this.a.F.elementAt(i2);
                    if (gzVar2.a == dqVar2.b) {
                        gzVar2.c++;
                        z2 = true;
                        break;
                    }
                    i2++;
                }
                if (!z2) {
                    gz gzVar3 = new gz(dqVar2.b);
                    gzVar3.b = dqVar2.a;
                    this.a.F.addElement(gzVar3);
                }
                go.a().a(dqVar2.a, (byte) 1);
            }
        } else if (nu.e(this.a) != -1) {
            go.a().a(((ql) hw.bv.elementAt(nu.e(this.a))).i);
            nu.a(this.a, -1);
            acv.s.t.bM = null;
            this.a.am = null;
        }
        int i3 = this.a.d % this.a.e;
        int i4 = this.a.d / this.a.e;
        this.a.e = hw.bv.size() + this.a.F.size();
        if (this.a.e < 6) {
            this.a.e = 6;
        }
        if (i3 >= this.a.e) {
            i3 = this.a.e - 1;
        }
        this.a.d = (i4 * this.a.e) + i3;
        int i5 = ((this.a.e * this.a.g) - this.a.b) + 6;
        nu.y = i5;
        if (i5 < 0) {
            nu.y = 0;
        }
        if (nu.x > nu.y) {
            int i6 = nu.y;
            nu.w = i6;
            nu.x = i6;
        }
    }
}
