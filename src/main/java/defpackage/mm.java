package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:mm.class */
public final class mm {
    private int g;
    public int a;
    private int h;
    public int b;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    public int c;
    private int r;
    private int s;
    public boolean d;
    private boolean u;
    private int v;
    private int w;
    public int e;
    private int x;
    public boolean f;
    private int[] t = new int[3];
    private boolean y = true;

    public final void a() {
        this.g = 0;
        this.a = 0;
        this.h = 0;
        this.b = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.q = 0;
        this.c = 0;
        this.o = 0;
        this.p = 0;
    }

    public final void a(Graphics graphics, int i, int i2, int i3, int i4) {
        graphics.setClip(i, i2, i3, i4 - 1);
        graphics.translate(-graphics.getTranslateX(), -graphics.getTranslateY());
        graphics.translate(-this.h, -this.b);
    }

    public final aca b() {
        if (!this.y) {
            int i = this.m;
            int i2 = this.n;
            int i3 = this.o;
            int i4 = this.p;
            if (acv.h) {
                if (!this.d && acv.b(i, i2, i3, i4)) {
                    for (int i5 = 0; i5 < this.t.length; i5++) {
                        this.t[0] = acv.j;
                    }
                    this.s = acv.j;
                    this.d = true;
                    this.w = -1;
                    this.u = this.v != 0;
                    this.v = 0;
                } else if (this.d) {
                    this.r++;
                    if (this.r > 5 && this.s == acv.j && !this.u) {
                        this.s = -1000;
                        this.w = ((this.g + acv.j) - i) / this.e;
                    }
                    int i6 = acv.j - this.t[0];
                    int i7 = i6;
                    if (i6 != 0 && this.w != -1) {
                        this.w = -1;
                    }
                    for (int length = this.t.length - 1; length > 0; length--) {
                        this.t[length] = this.t[length - 1];
                    }
                    this.t[0] = acv.j;
                    this.g -= i7;
                    if (this.g < 0) {
                        this.g = 0;
                    }
                    if (this.g > this.q) {
                        this.g = this.q;
                    }
                    if (this.h < 0 || this.h > this.q) {
                        i7 /= 2;
                    }
                    this.h -= i7;
                }
            }
            boolean z = false;
            if (acv.i && this.d) {
                int i8 = acv.j - this.t[0];
                acv.i = false;
                if (Math.abs(i8) < 20 && Math.abs(acv.j - this.s) < 20 && !this.u) {
                    this.v = 0;
                    this.g = this.h;
                    this.s = -1000;
                    this.w = ((this.g + acv.j) - i) / this.e;
                    this.r = 0;
                    z = true;
                } else if (this.w != -1 && this.r > 5) {
                    this.r = 0;
                    z = true;
                } else if (this.w == -1 && !this.u) {
                    if (this.h < 0) {
                        this.g = 0;
                    } else if (this.h > this.q) {
                        this.g = this.q;
                    } else {
                        int i9 = (acv.j - this.t[0]) + (this.t[0] - this.t[1]) + (this.t[1] - this.t[2]);
                        this.v = (-(i9 > 10 ? 10 : i9 < -10 ? -10 : 0)) * 100;
                    }
                }
                this.d = false;
                this.r = 0;
                acv.i = false;
            }
            aca acaVar = new aca();
            acaVar.b = this.w;
            acaVar.c = z;
            acaVar.a = this.d;
            return acaVar;
        }
        int i10 = this.m;
        int i11 = this.n;
        int i12 = this.o;
        int i13 = this.p;
        if (acv.h) {
            if (!this.d && acv.b(i10, i11, i12, i13)) {
                for (int i14 = 0; i14 < this.t.length; i14++) {
                    this.t[0] = acv.k;
                }
                this.s = acv.k;
                this.d = true;
                this.w = -1;
                this.u = this.v != 0;
                this.v = 0;
            } else if (this.d) {
                this.r++;
                if (this.r > 5 && this.s == acv.k && !this.u) {
                    this.s = -1000;
                    if (this.x > 1) {
                        this.w = ((((this.a + acv.k) - i11) / this.e) * this.x) + (((this.g + acv.j) - i10) / this.e);
                    } else {
                        this.w = ((this.a + acv.k) - i11) / this.e;
                    }
                }
                int i15 = acv.k - this.t[0];
                int i16 = i15;
                if (i15 != 0 && this.w != -1) {
                    this.w = -1;
                }
                for (int length2 = this.t.length - 1; length2 > 0; length2--) {
                    this.t[length2] = this.t[length2 - 1];
                }
                this.t[0] = acv.k;
                this.a -= i16;
                if (this.a < 0) {
                    this.a = 0;
                }
                if (this.a > this.c) {
                    this.a = this.c;
                }
                if (this.b < 0 || this.b > this.c) {
                    i16 /= 2;
                }
                this.b -= i16;
            }
        }
        boolean z2 = false;
        if (acv.i && this.d) {
            int i17 = acv.k - this.t[0];
            acv.i = false;
            if (Math.abs(i17) < 20 && Math.abs(acv.k - this.s) < 20 && !this.u) {
                this.v = 0;
                this.a = this.b;
                this.s = -1000;
                if (this.x > 1) {
                    this.w = ((((this.a + acv.k) - i11) / this.e) * this.x) + (((this.g + acv.j) - i10) / this.e);
                } else {
                    this.w = ((this.a + acv.k) - i11) / this.e;
                }
                this.r = 0;
                z2 = true;
            } else if (this.w != -1 && this.r > 5) {
                this.r = 0;
                z2 = true;
            } else if (this.w == -1 && !this.u) {
                if (this.b < 0) {
                    this.a = 0;
                } else if (this.b > this.c) {
                    this.a = this.c;
                } else {
                    int i18 = (acv.k - this.t[0]) + (this.t[0] - this.t[1]) + (this.t[1] - this.t[2]);
                    this.v = (-(i18 > 10 ? 10 : i18 < -10 ? -10 : 0)) * 100;
                }
            }
            this.d = false;
            this.r = 0;
            acv.i = false;
        }
        aca acaVar2 = new aca();
        acaVar2.b = this.w;
        acaVar2.c = z2;
        acaVar2.a = this.d;
        return acaVar2;
    }

    public final void c() {
        if (acv.b(this.m, this.n, this.o, this.p) && acv.j() && !this.f) {
            this.f = true;
        }
        if (this.v != 0 && !this.d) {
            if (this.y) {
                this.a += this.v / 100;
                if (this.a < 0) {
                    this.a = 0;
                } else if (this.a > this.c) {
                    this.a = this.c;
                } else {
                    this.b = this.a;
                }
            } else {
                this.g += this.v / 100;
                if (this.g < 0) {
                    this.g = 0;
                } else if (this.g > this.q) {
                    this.g = this.q;
                } else {
                    this.h = this.g;
                }
            }
            this.v = (this.v * 9) / 10;
            if (this.v < 100 && this.v > -100) {
                this.v = 0;
            }
        }
        if (this.h != this.g && !this.d) {
            this.i = (this.g - this.h) << 2;
            this.k += this.i;
            this.h += this.k >> 4;
            this.k &= 15;
        }
        if (this.b == this.a || this.d) {
            return;
        }
        this.j = (this.a - this.b) << 2;
        this.l += this.j;
        this.b += this.l >> 4;
        this.l &= 15;
    }

    public final void a(int i, int i2, int i3, int i4, int i5, int i6, boolean z, int i7) {
        this.m = i3;
        this.n = i4;
        this.e = i2;
        this.o = i5;
        this.p = i6;
        this.y = z;
        this.x = i7;
        if (z) {
            this.c = (i * i2) - i6;
        } else {
            this.q = (i * i2) - i5;
        }
        if (this.c < 0) {
            this.c = 0;
        }
        if (this.q < 0) {
            this.q = 0;
        }
    }

    public final void a(int i) {
        if (this.y) {
            this.a = i - ((this.p - this.e) / 2);
            if (this.a < 0) {
                this.a = 0;
            }
            if (this.a > this.c) {
                this.a = this.c;
                return;
            }
            return;
        }
        this.g = i - ((this.o - this.e) / 2);
        if (this.g < 0) {
            this.g = 0;
        }
        if (this.g > this.q) {
            this.g = this.q;
        }
    }
}
