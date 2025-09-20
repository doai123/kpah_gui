package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:kl.class */
public final class kl extends di {
    private byte o;
    private int p;
    private int q;
    public boolean n;
    private static int u;
    private short w;
    private static int t = 5;
    private static int v = yi.d(1, -1);
    private Vector s = new Vector();
    private int r = (int) (System.currentTimeMillis() / 1000);

    public kl(byte b, boolean z, int i, int i2) {
        this.o = (byte) 0;
        this.p = 0;
        this.q = i2;
        this.o = b;
        this.p = i;
        switch (b) {
            case 1:
                this.w = (short) 801;
                break;
            case 2:
                this.w = (short) 805;
                break;
            case 3:
                this.w = (short) 802;
                this.o = (byte) 3;
                break;
            case 4:
                this.w = (short) 803;
                this.o = (byte) 3;
                break;
            case 5:
                this.w = (short) 804;
                this.o = (byte) 3;
                break;
        }
        for (int i3 = 0; i3 < i; i3++) {
            ec ecVar = new ec(((abj.h - acv.o) + yi.m(acv.m << 1)) * 10, ((abj.i - (acv.n << 1)) + yi.m(acv.n << 1)) * 10);
            if (b == 2 || this.o == 3) {
                ecVar.e = yi.m(3);
            } else {
                ecVar.e = yi.m(4);
            }
            ecVar.g = 16 + (yi.m(3) << 2);
            ecVar.d = yi.d(-1, 1);
            ecVar.f = yi.m(ecVar.g);
            ecVar.h = (byte) yi.m(20);
            this.s.addElement(ecVar);
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        acv.a(graphics);
        graphics.translate(-abj.h, -abj.i);
        switch (this.o) {
            case 0:
                graphics.setColor(14540253);
                for (int i = 0; i < this.p; i++) {
                    ec ecVar = (ec) this.s.elementAt(i);
                    if (ecVar.a / 10 > abj.h && ecVar.a / 10 < abj.h + acv.m && ecVar.b / 10 > abj.i) {
                        graphics.fillRect(ecVar.a / 10, ecVar.b / 10, 1, ecVar.e + 2);
                    }
                }
                break;
            case 1:
                Image image = ko.a(this.w) != null ? ko.a(this.w).a : null;
                if (image != null) {
                    for (int i2 = 0; i2 < this.p; i2++) {
                        ec ecVar2 = (ec) this.s.elementAt(i2);
                        if (ecVar2.a / 10 > abj.h && ecVar2.a / 10 < abj.h + acv.m && ecVar2.b / 10 > abj.i) {
                            graphics.drawRegion(image, 0, (ecVar2.f / (ecVar2.g / 4)) * 10, 16, 10, 0, ecVar2.a / 10, ecVar2.b / 10, 3);
                        }
                    }
                    break;
                }
                break;
            case 2:
                Image image2 = ko.a(this.w) != null ? ko.a(this.w).a : null;
                if (image2 != null) {
                    for (int i3 = 0; i3 < this.p; i3++) {
                        ec ecVar3 = (ec) this.s.elementAt(i3);
                        if (ecVar3.a / 10 > abj.h && ecVar3.a / 10 < abj.h + acv.m && ecVar3.b / 10 > abj.i && ko.a(this.w) != null) {
                            graphics.drawRegion(image2, 0, (2 - ecVar3.e) * 5, 5, 5, 0, ecVar3.a / 10, ecVar3.b / 10, 3);
                        }
                    }
                    break;
                }
                break;
            case 3:
                Image image3 = ko.a(this.w) != null ? ko.a(this.w).a : null;
                if (image3 != null) {
                    for (int i4 = 0; i4 < this.p; i4++) {
                        ec ecVar4 = (ec) this.s.elementAt(i4);
                        if (ecVar4.a / 10 > abj.h && ecVar4.a / 10 < abj.h + acv.m && ecVar4.b / 10 > abj.i) {
                            int i5 = (2 - ecVar4.e) + 1;
                            int i6 = i5;
                            if (i5 < 2) {
                                i6 = ecVar4.h / 10;
                            }
                            graphics.drawRegion(image3, 0, i6 * 10, 10, 10, 0, ecVar4.a / 10, ecVar4.b / 10, 3);
                            ecVar4.h = (byte) (ecVar4.h + 1);
                            if (ecVar4.h >= 20) {
                                ecVar4.h = (byte) 0;
                            }
                        }
                    }
                    break;
                }
                break;
        }
    }

    public static void b() {
        int iM = 1;
        if (acv.l % 6 == 3) {
            iM = yi.m(15);
        }
        if (iM == 0 && t == 5) {
            t = 5 + yi.m(20);
            u = 50 + yi.m(100);
        }
        if (u > 0) {
            u--;
        }
        if (u == 0 && t > 5 && acv.l % 4 == 2) {
            t--;
        }
    }

    @Override // defpackage.di
    public final void a() {
        if (this.q > 0 && (System.currentTimeMillis() / 1000) - this.r > this.q) {
            this.n = true;
        }
        switch (this.o) {
            case 0:
                for (int i = 0; i < this.p; i++) {
                    ec ecVar = (ec) this.s.elementAt(i);
                    ecVar.b += ((ecVar.e + 1) * 15) + ((3 - ecVar.e) * 3);
                    ecVar.c++;
                    ecVar.a += (((3 - ecVar.e) + 1) << 1) + (t * v);
                    if (ecVar.b / 10 < abj.i - acv.o || ecVar.b / 10 > (abj.i + (acv.n + acv.p)) - ((4 - ecVar.e) * 50) || ecVar.a / 10 < abj.h - acv.o || ecVar.a / 10 > abj.h + acv.m + acv.o) {
                        a(ecVar);
                    }
                }
                break;
            case 1:
                for (int i2 = 0; i2 < this.p; i2++) {
                    ec ecVar2 = (ec) this.s.elementAt(i2);
                    ecVar2.b += 10;
                    ecVar2.a += (ecVar2.d * 10) + (t * v);
                    ecVar2.f++;
                    if (ecVar2.f >= ecVar2.g) {
                        ecVar2.f = 0;
                    }
                    if (ecVar2.b / 10 < abj.i - acv.o || ecVar2.b / 10 > (abj.i + (acv.n + acv.p)) - ((4 - ecVar2.e) * 50) || ecVar2.a / 10 < abj.h - acv.o || ecVar2.a / 10 > abj.h + acv.m + acv.o) {
                        a(ecVar2);
                    }
                }
                break;
            case 2:
                for (int i3 = 0; i3 < this.p; i3++) {
                    ec ecVar3 = (ec) this.s.elementAt(i3);
                    ecVar3.b += (ecVar3.e + 4) * 3;
                    ecVar3.a += ((ecVar3.e + 1) << 1) + (t * v);
                    if (ecVar3.b / 10 < abj.i - acv.o || ecVar3.b / 10 > (abj.i + (acv.n + acv.p)) - ((4 - ecVar3.e) * 50) || ecVar3.a / 10 < abj.h - acv.o || ecVar3.a / 10 > abj.h + acv.m + acv.o) {
                        a(ecVar3);
                    }
                }
                break;
            case 3:
                for (int i4 = 0; i4 < this.p; i4++) {
                    ec ecVar4 = (ec) this.s.elementAt(i4);
                    ecVar4.b += (ecVar4.e + 2) * 5;
                    ecVar4.a += ((ecVar4.e + 1) << 1) + (t * v);
                    if (ecVar4.b / 10 < abj.i - acv.o || ecVar4.b / 10 > (abj.i + (acv.n + acv.p)) - ((4 - ecVar4.e) * 50) || ecVar4.a / 10 < abj.h - acv.o || ecVar4.a / 10 > abj.h + acv.m + acv.o) {
                        a(ecVar4);
                    }
                }
                break;
        }
    }

    private void a(ec ecVar) {
        if (this.n) {
            this.s.removeElement(ecVar);
            this.p = this.s.size();
            if (this.s.size() == 0) {
                abj.am.removeElement(this);
                return;
            }
            return;
        }
        ecVar.b = ((abj.i - acv.p) + yi.m(acv.n << 1)) * 10;
        ecVar.a = ((abj.h - acv.o) + yi.m(acv.m << 1)) * 10;
        if (this.o == 2 || this.o == 3) {
            ecVar.e = yi.m(3);
        } else {
            ecVar.e = yi.m(4);
        }
    }
}
