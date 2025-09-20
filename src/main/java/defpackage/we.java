package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:we.class */
public final class we {
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private String[] q;
    private String[] r;
    private String[] s;
    private String[] t;
    private String[] u;
    private byte[] v;
    private int w = -1;
    public static boolean a = false;
    private static boolean x = false;
    private long y;
    public static aab b;

    public we() {
        if (acv.G) {
            acv.F = false;
            this.f = (acv.n / 6) << 1;
            acv.n -= this.f;
            this.c = 0;
            this.d = acv.n;
            this.e = acv.m;
            this.g = this.e / 4;
            this.h = this.f / 2;
            this.i = 0;
            this.j = this.d;
            this.k = this.f / 3;
            this.l = this.e / 4;
            this.m = 4;
            this.n = 2;
            this.o = 4;
            this.p = 3;
            this.q = new String[]{"-", "Top", "ABC", "-", "Left", "Down", "Right", "OK"};
            this.r = new String[]{".,?!1", "abc2", "def3", "Xóa", "ghi4", "jkl5", "mno6", "Xong", "pqrs7", "tuv8", "wxyz9", "0"};
            this.s = new String[]{".,?!1", "ABC2", "DEF3", "Xóa", "GHI4", "JKL5", "MNO6", "Xong", "PQRS7", "TUV8", "WXYZ9", "0"};
            this.t = new String[]{"1", "2", "3", "Xóa", "4", "5", "6", "Xong", "7", "8", "9", "0"};
            this.v = new byte[]{-6, -1, 0, -7, -3, -2, -4, -5};
            this.y = -1L;
            b();
        }
    }

    public final void a() {
        if (!a) {
            if (x && acv.g) {
                x = false;
                if ((System.currentTimeMillis() / 10) - this.y > 40) {
                    bz.c();
                    b();
                } else {
                    this.w = -1;
                    a = true;
                }
            }
            if (acv.a(0, this.d, this.e, this.f)) {
                if (acv.f) {
                    this.w = (((acv.k - this.d) / this.h) * this.m) + (acv.j / this.g);
                    int i = this.w;
                    if (i == 2) {
                        this.y = System.currentTimeMillis() / 10;
                        x = true;
                    } else {
                        acv.a.keyPressed(this.v[i]);
                    }
                    acv.f = false;
                    acv.g = false;
                }
                if (!acv.g || this.w == -1) {
                    return;
                }
                int i2 = this.w;
                if (i2 != 2 && i2 < this.v.length) {
                    acv.a.keyReleased(this.v[i2]);
                }
                this.w = -1;
                acv.g = false;
                return;
            }
            return;
        }
        if (acv.a(this.i, this.j, this.e, this.f)) {
            if (acv.f) {
                this.w = (((acv.k - this.j) / this.k) * this.o) + ((acv.j - this.i) / this.l);
                int i3 = this.w;
                if (i3 % 4 == 3) {
                    switch (i3) {
                        case 3:
                            if (!acv.s.I) {
                                if (acv.q.l != null && acv.q.l.a.equals("Xóa")) {
                                    acv.q.l.b.a();
                                    break;
                                }
                            } else {
                                acv.s.J.a();
                                break;
                            }
                            break;
                        case 7:
                        case 9:
                            a = false;
                            break;
                        case 10:
                            acv.a.keyPressed(48);
                            break;
                        case 11:
                            acv.a.keyPressed(48);
                            break;
                    }
                } else if (acv.q != acv.s || acv.w != null || acv.u.a || acv.s.I) {
                    acv.a.keyPressed((i3 + 49) - (i3 / 4));
                } else {
                    acv.s.I = true;
                    acv.s.J.a("");
                }
                acv.f = false;
                acv.g = false;
            }
            if (!acv.g || this.w == -1) {
                return;
            }
            this.w = -1;
            acv.g = false;
        }
    }

    private void b() {
        switch (bz.c) {
            case 0:
            case 1:
                this.u = this.r;
                break;
            case 2:
                this.u = this.s;
                break;
            case 3:
                this.u = this.t;
                break;
        }
    }

    public final void a(Graphics graphics) {
        graphics.translate(-graphics.getTranslateX(), -graphics.getTranslateY());
        if (a) {
            graphics.setClip(this.i, this.j, this.e, this.f);
            graphics.setColor(15070459);
            graphics.fillRect(this.i, this.j, this.e, this.f);
            graphics.setColor(1);
            graphics.drawRect(this.i, this.j, this.e - 1, this.f - 1);
            for (int i = 1; i < this.o; i++) {
                graphics.fillRect(this.i + (i * this.l), this.j, 1, this.f);
            }
            for (int i2 = 1; i2 < this.p; i2++) {
                graphics.fillRect(this.i, this.j + (i2 * this.k), this.e, 1);
            }
            for (int i3 = 0; i3 < this.s.length; i3++) {
                graphics.setClip(this.i + ((i3 % this.o) * this.l), (this.j + ((i3 / this.o) * this.k)) - 5, this.l, this.k + 5);
                if (this.w == i3) {
                    graphics.setColor(16514186);
                    graphics.fillRect(this.i + ((i3 % this.o) * this.l) + 1, this.j + ((i3 / this.o) * this.k) + 1, this.l - 2, this.k - 2);
                }
                d.b.a(graphics, this.u[i3], this.i + ((i3 % this.o) * this.l) + (this.l / 2), ((this.j + ((i3 / this.o) * this.k)) - 5) + (this.k / 2), 2);
            }
            return;
        }
        graphics.setClip(0, this.d, this.e, this.f);
        graphics.setColor(15070459);
        graphics.fillRect(0, this.d, this.e, this.f);
        graphics.setColor(1);
        graphics.drawRect(0, this.d, this.e - 1, this.f - 1);
        for (int i4 = 1; i4 < this.m; i4++) {
            graphics.fillRect(0 + (i4 * this.g), this.d, 1, this.f);
        }
        for (int i5 = 1; i5 < this.n; i5++) {
            graphics.fillRect(0, this.d + (i5 * this.h), this.e, 1);
        }
        for (int i6 = 0; i6 < this.q.length; i6++) {
            if (this.w == i6) {
                graphics.setColor(16514186);
                graphics.fillRect(0 + ((i6 % this.m) * this.g) + 1, this.d + ((i6 / this.m) * this.h) + 1, this.g - 2, this.h - 2);
            }
            if (this.q[i6].equals("ABC")) {
                d.b.a(graphics, bz.d[bz.c], 0 + ((i6 % this.m) * this.g) + (this.g / 2), ((this.d + ((i6 / this.m) * this.h)) - 5) + (this.h / 2), 2);
            } else if (this.q[i6].equals("Top")) {
                b.a(0, 0 + ((i6 % this.m) * this.g) + (this.g / 2), this.d + ((i6 / this.m) * this.h) + (this.h / 2), 4, 3, graphics);
            } else if (this.q[i6].equals("Down")) {
                b.a(0, 0 + ((i6 % this.m) * this.g) + (this.g / 2), this.d + ((i6 / this.m) * this.h) + (this.h / 2), 7, 3, graphics);
            } else if (this.q[i6].equals("Left")) {
                b.a(0, 0 + ((i6 % this.m) * this.g) + (this.g / 2), this.d + ((i6 / this.m) * this.h) + (this.h / 2), 0, 3, graphics);
            } else if (this.q[i6].equals("Right")) {
                b.a(0, 0 + ((i6 % this.m) * this.g) + (this.g / 2), this.d + ((i6 / this.m) * this.h) + (this.h / 2), 2, 3, graphics);
            } else {
                d.b.a(graphics, this.q[i6], 0 + ((i6 % this.m) * this.g) + (this.g / 2), ((this.d + ((i6 / this.m) * this.h)) - 5) + (this.h / 2), 2);
            }
        }
    }
}
