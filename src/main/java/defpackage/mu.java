package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:mu.class */
public final class mu extends acd {
    private int a;
    private int b;
    private int c;
    private int d;
    private int f;
    private int g;
    private int h;
    private boolean i;

    public mu(ap apVar, ap apVar2, int i) {
        this.a = apVar.cL;
        this.b = apVar.cM;
        this.g = i;
        int iA = acv.a(acv.t.nextInt(2));
        this.h = acv.a(acv.t.nextInt(3)) + 1;
        this.i = iA == 0;
        int i2 = this.i ? 0 : 360;
        this.c = i2;
        this.d = i2;
        if (apVar2 != null) {
            int i3 = apVar2.J;
            apVar2.a_();
            abm.a(apVar2.cL, (apVar2.cM + apVar2.H) - 10, 11);
            acv.s.a(new StringBuffer("-").append(i3).toString(), 0, apVar2.cL, (apVar2.cM + apVar2.H) - 15, 1, -2);
        }
    }

    @Override // defpackage.acd
    public final void a(Graphics graphics) {
    }

    @Override // defpackage.acd
    public final void a(int i, int i2, int i3, int i4, byte b, ap apVar, ap apVar2) {
    }

    @Override // defpackage.acd
    public final void a(int i) {
    }

    @Override // defpackage.acd
    public final void a() {
        if (this.i) {
            this.c += 30;
            if (this.c > 360) {
                this.c -= 360;
            }
            if (this.d != this.c) {
                this.d += this.g;
                if (this.d > 360) {
                    this.d -= 360;
                    this.f++;
                }
            }
        } else {
            this.c -= 30;
            if (this.c < 0) {
                this.c += 360;
            }
            if (this.d != this.c) {
                this.d -= this.g;
                if (this.d < 0) {
                    this.d += 360;
                    this.f++;
                }
            }
        }
        if (this.f >= this.h) {
            if (abj.q.contains(this)) {
                abj.q.removeElement(this);
            }
            this.f = 0;
        }
        if (this.d % 30 == 0) {
            acv.s.a(this.d, 10, (ap) null, (ap) null, 1, false, 0, 0, this.a, this.b, true);
        }
    }
}
