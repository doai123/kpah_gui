package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:dn.class */
public final class dn extends di {
    private static int[] o = {16579837, 11188220};
    private Vector[] p;
    private kt q;
    public Vector n = new Vector();
    private long r = 0;
    private long s = 0;
    private boolean t = false;
    private boolean u = true;
    private int v = 0;
    private int w = 0;
    private int x = 7;

    public final void b() {
        this.r = System.currentTimeMillis() / 10;
        this.s = System.currentTimeMillis() / 10;
        this.n.removeAllElements();
    }

    public final void a(Vector vector, kt ktVar, boolean z) {
        int i;
        if (vector.size() == 0) {
            return;
        }
        this.t = z;
        if (!z) {
            int size = vector.size();
            for (int i2 = 0; i2 < size - 1; i2++) {
                kt ktVar2 = (kt) vector.elementAt(i2);
                for (int i3 = i2 + 1; i3 < size; i3++) {
                    kt ktVar3 = (kt) vector.elementAt(i3);
                    if (ktVar2.a > ktVar3.a) {
                        vector.setElementAt(ktVar2, i3);
                        vector.setElementAt(ktVar3, i2);
                        ktVar2 = ktVar3;
                    }
                }
            }
        }
        this.n = vector;
        this.q = ktVar;
        this.p = new Vector[vector.size()];
        for (int i4 = 0; i4 < this.p.length; i4++) {
            this.p[i4] = new Vector();
        }
        ktVar.c = (byte) -1;
        this.p[0].addElement(ktVar);
        int iB = -1;
        for (int i5 = 0; i5 < vector.size(); i5++) {
            int i6 = ktVar.a;
            int i7 = ktVar.b;
            if (z && iB != -1) {
                kt ktVar4 = (kt) vector.elementAt(iB);
                i6 = ktVar4.a;
                i7 = ktVar4.b;
            }
            iB = !z ? b(vector) : iB + 1;
            a(vector);
            int size2 = this.p[iB].size() - 1;
            kt ktVar5 = (kt) vector.elementAt(iB);
            int iA = yg.a(ktVar5.a - i6, -(ktVar5.b - i7));
            int iM = yi.m(15) + 10;
            while (true) {
                int iC = yg.c(i != 0 ? (iA - 5) + yi.m(10) : 0);
                int iB2 = ((iM * i) * yg.b(iC)) >> 10;
                int i8 = (-((iM * i) * yg.a(iC))) >> 10;
                int i9 = size2;
                size2++;
                this.p[iB].addElement(new kt(i6 + iB2, i7 + i8, i9));
                i = yg.a(i6, i7, i6 + iB2, i7 + i8) < yg.a(i6, i7, ktVar5.a, ktVar5.b) - 20 ? i + 1 : 0;
            }
        }
        for (int i10 = 0; i10 < this.p.length; i10++) {
            int size3 = this.p[i10].size();
            kt ktVar6 = (kt) vector.elementAt(i10);
            ktVar6.c = (byte) (this.p[i10].size() - 1);
            ktVar6.f = (short) -1;
            kt ktVar7 = new kt(ktVar6.a, ktVar6.b, ktVar6.c);
            ktVar7.f = (short) -1;
            this.p[i10].addElement(ktVar7);
            for (int i11 = 1; i11 < size3; i11++) {
                kt ktVar8 = (kt) this.p[i10].elementAt(i11);
                int iM2 = yi.m(2);
                for (int i12 = 0; i12 < iM2; i12++) {
                    int iM3 = 180 + yi.m(180);
                    int iM4 = 5 + yi.m(10);
                    kt ktVar9 = new kt(ktVar8.a + ((iM4 * yg.b(yg.c(iM3))) >> 10), ktVar8.b + ((-(iM4 * yg.a(yg.c(iM3)))) >> 10), i11);
                    ktVar9.f = (short) 0;
                    this.p[i10].addElement(ktVar9);
                }
            }
        }
    }

    private static int a(Vector vector) {
        int i = 0;
        for (int i2 = 0; i2 < vector.size(); i2++) {
            if (((kt) vector.elementAt(i2)).f != -1) {
                i++;
            }
        }
        if (i == 0) {
            return -1;
        }
        int iM = yi.m(i);
        int i3 = 0;
        for (int i4 = 0; i4 < vector.size(); i4++) {
            if (((kt) vector.elementAt(i4)).f != -1) {
                i3++;
                if (iM == i3) {
                    return i4;
                }
            }
        }
        return -1;
    }

    private static int b(Vector vector) {
        int i = 0;
        for (int i2 = 0; i2 < vector.size(); i2++) {
            if (((kt) vector.elementAt(i2)).f == -1) {
                i++;
            }
        }
        if (i == 0) {
            return -1;
        }
        int iM = yi.m(i);
        int i3 = 0;
        for (int i4 = 0; i4 < vector.size(); i4++) {
            kt ktVar = (kt) vector.elementAt(i4);
            if (ktVar.f == -1) {
                if (iM == i3) {
                    ktVar.f = (short) 0;
                    return i4;
                }
                i3++;
            }
        }
        return -1;
    }

    @Override // defpackage.di
    public final void a() {
        if (acv.l % 2 == 1) {
            this.q.c = (byte) -1;
            this.q.f = (short) -1;
            for (int i = 0; i < this.n.size(); i++) {
                kt ktVar = (kt) this.n.elementAt(i);
                ktVar.f = (short) -1;
                ktVar.c = (byte) -1;
            }
            if (this.t && this.u && this.n.size() > 1 && (System.currentTimeMillis() / 10) - this.s > 30) {
                this.s = System.currentTimeMillis() / 10;
                this.q = (kt) this.n.elementAt(0);
                this.n.removeElementAt(0);
            }
            a(this.n, this.q, this.t);
            if ((System.currentTimeMillis() / 10) - this.r > 60 + (this.t ? 20 : 0)) {
                this.x = 7;
                abm.b.removeElement(this);
            }
            this.r++;
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        this.w = 0;
        yi.H.a(this.v / 3, this.q.a, this.q.b, 0, 3, graphics);
        this.v++;
        if (this.v >= 12) {
            this.v = 0;
        }
        if (this.p != null) {
            for (int i = 0; i < this.p.length; i++) {
                for (int i2 = 0; i2 < this.p[i].size(); i2++) {
                    kt ktVar = (kt) this.p[i].elementAt(i2);
                    if (ktVar.c >= 0 && ktVar.c < this.p[i].size()) {
                        kt ktVar2 = (kt) this.p[i].elementAt(ktVar.c);
                        graphics.setColor(o[0]);
                        graphics.drawLine(ktVar.a, ktVar.b, ktVar2.a, ktVar2.b);
                        if (ktVar.f == -1) {
                            graphics.setColor(o[1]);
                            graphics.drawLine(ktVar.a - 1, ktVar.b, ktVar2.a - 1, ktVar2.b);
                            if (this.t && this.u) {
                                graphics.drawLine(ktVar.a + 1, ktVar.b, ktVar2.a + 1, ktVar2.b);
                            }
                        }
                        if (this.t && this.u) {
                            this.w++;
                            if (this.w >= this.x) {
                                this.x += 7;
                                return;
                            }
                        }
                    }
                }
                kt ktVar3 = (kt) this.n.elementAt(i);
                yi.f(32);
                if (yi.I != null) {
                    yi.I.a(1 + (ktVar3.d / 4), ktVar3.a, ktVar3.b, 0, 3, graphics);
                }
                ktVar3.d = (byte) (ktVar3.d + 1);
                if (ktVar3.d >= 12) {
                    ktVar3.d = (byte) 0;
                }
            }
        }
    }
}
