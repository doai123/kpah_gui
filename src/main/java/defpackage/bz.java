package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:bz.class */
public final class bz extends abb {
    public boolean a;
    private String r;
    public static boolean b;
    private static int D;
    public s e;
    private aae F;
    private boolean G;
    private static int l = 2;
    private static final int[] m = {18, 14, 11, 9, 6, 4, 2};
    private static int n = 0;
    private static String[] o = {" 0", ".,@?!_1\"/$-():*+<=>;%&~#%^&*{}[];'/1", "abc2áàảãạâấầẩẫậăắằẳẵặ2", "def3đéèẻẽẹêếềểễệ3", "ghi4íìỉĩị4", "jkl5", "mno6óòỏõọôốồổỗộơớờởỡợ6", "pqrs7", "tuv8úùủũụưứừửữự8", "wxyz9ýỳỷỹỵ9", "*", "#"};
    private static String[] p = {"0", "1", "abc2", "def3", "ghi4", "jkl5", "mno6", "pqrs7", "tuv8", "wxyz9", "0", "0"};
    private static String[] q = {" 0", "er1", "ty2", "ui3", "df4", "gh5", "jk6", "cv7", "bn8", "m9", "0", "0", "qw!", "as?", "zx", "op.", "l,"};
    private static int y = -1984;
    public static int c = 0;
    public static final String[] d = {"abc", "Abc", "ABC", "123"};
    private static int E = 11;
    private static int[][] H = {new int[]{32, 48}, new int[]{49, 69}, new int[]{50, 84}, new int[]{51, 85}, new int[]{52, 68}, new int[]{53, 71}, new int[]{54, 74}, new int[]{55, 67}, new int[]{56, 66}, new int[]{57, 77}, new int[]{42, 128}, new int[]{35, 137}, new int[]{33, 113}, new int[]{63, 97}, new int[]{64, 121, 122}, new int[]{46, 111}, new int[]{44, 108}};
    private boolean j = false;
    private boolean k = true;
    private String s = "";
    private String t = "";
    private int u = 0;
    private int v = 0;
    private int w = 500;
    private int x = 0;
    private int z = 0;
    private int A = 0;
    private int B = 10;
    private int C = 0;

    private void f() {
        n = d.j[0].b() + 1;
        this.e = new s("Xóa", new aj(this));
        if (this.F != null) {
            this.F.l = this.e;
        }
    }

    public bz(aae aaeVar) {
        this.r = "";
        this.r = "";
        this.F = aaeVar;
        f();
    }

    public bz() {
        this.r = "";
        this.r = "";
        f();
    }

    public bz(int i, int i2, int i3, int i4) {
        this.r = "";
        this.r = "";
        f();
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = i4;
    }

    public final void a() {
        if (this.u <= 0 || this.r.length() <= 0) {
            return;
        }
        this.r = new StringBuffer(String.valueOf(this.r.substring(0, this.u - 1))).append(this.r.substring(this.u, this.r.length())).toString();
        this.u--;
        b();
        g();
    }

    public final void b() {
        if (this.C == 2) {
            this.t = this.s;
        } else {
            this.t = this.r;
        }
        if (this.x < 0 && d.e.a(this.t) + this.x < (this.h - 4) - 13) {
            this.x = (this.h - 10) - d.e.a(this.t);
        }
        if (this.x + d.e.a(this.t.substring(0, this.u)) <= 0) {
            this.x = -d.e.a(this.t.substring(0, this.u));
            this.x += 40;
        } else if (this.x + d.e.a(this.t.substring(0, this.u)) >= this.h - 12) {
            this.x = ((this.h - 10) - d.e.a(this.t.substring(0, this.u))) - 8;
        }
        if (this.x > 0) {
            this.x = 0;
        }
    }

    private void d(int i) {
        int i2;
        String[] strArr = acv.A ? q : (this.C == 2 || this.C == 3) ? p : o;
        if (acv.A) {
            int i3 = 0;
            loop0: while (true) {
                if (i3 >= H.length) {
                    i2 = -1;
                    break;
                }
                for (int i4 = 0; i4 < H[i3].length; i4++) {
                    if (H[i3][i4] == i) {
                        i2 = i3 + 48;
                        break loop0;
                    }
                }
                i3++;
            }
            i = i2;
            if (i2 == -1) {
                return;
            }
        }
        if (i == y) {
            this.A = (this.A + 1) % strArr[i - 48].length();
            char cCharAt = strArr[i - 48].charAt(this.A);
            char upperCase = c == 0 ? Character.toLowerCase(cCharAt) : (c == 1 || c == 2) ? Character.toUpperCase(cCharAt) : strArr[i - 48].charAt(strArr[i - 48].length() - 1);
            String string = new StringBuffer(String.valueOf(this.r.substring(0, this.u - 1))).append(upperCase).toString();
            if (this.u < this.r.length()) {
                string = new StringBuffer(String.valueOf(string)).append(this.r.substring(this.u, this.r.length())).toString();
            }
            this.r = string;
            this.z = m[l];
            g();
        } else if (this.r.length() < this.w) {
            if (c == 1 && y != -1984) {
                c = 0;
            }
            this.A = 0;
            char cCharAt2 = strArr[i - 48].charAt(this.A);
            char upperCase2 = c == 0 ? Character.toLowerCase(cCharAt2) : (c == 1 || c == 2) ? Character.toUpperCase(cCharAt2) : strArr[i - 48].charAt(strArr[i - 48].length() - 1);
            String string2 = new StringBuffer(String.valueOf(this.r.substring(0, this.u))).append(upperCase2).toString();
            if (this.u < this.r.length()) {
                string2 = new StringBuffer(String.valueOf(string2)).append(this.r.substring(this.u, this.r.length())).toString();
            }
            this.r = string2;
            this.z = m[l];
            this.u++;
            g();
            b();
        }
        y = i;
    }

    private void e(int i) {
        if (((this.C == 2 || this.C == 3) && ((i < 48 || i > 57) && ((i < 65 || i > 90) && (i < 97 || i > 122)))) || this.r.length() >= this.w) {
            return;
        }
        String string = new StringBuffer(String.valueOf(this.r.substring(0, this.u))).append((char) i).toString();
        if (this.u < this.r.length()) {
            string = new StringBuffer(String.valueOf(string)).append(this.r.substring(this.u, this.r.length())).toString();
        }
        this.r = string;
        this.u++;
        g();
        b();
    }

    public static void c() {
        int i = c + 1;
        c = i;
        if (i > 3) {
            c = 0;
        }
        y = E;
        System.currentTimeMillis();
    }

    public final boolean a(int i) {
        if (!this.a) {
            return true;
        }
        if (acv.A) {
            if (i == 8 || i == 127) {
                a();
            }
        } else if (i == 8 || i == -8 || i == 204) {
            a();
            return true;
        }
        if (!acv.A && i >= 65 && i <= 122) {
            b = true;
            D = 0;
        }
        if (i >= 65 && i <= 122) {
            b = true;
            D = 0;
        }
        if (b && !acv.A) {
            if (i == 45) {
                if (i == y && this.z < m[l]) {
                    this.r = new StringBuffer(String.valueOf(this.r.substring(0, this.u - 1))).append('_').toString();
                    this.t = this.r;
                    g();
                    b();
                    y = -1984;
                    return false;
                }
                y = 45;
            }
            if (i >= 32) {
                e(i);
                return true;
            }
        }
        if (i == E) {
            int i2 = c + 1;
            c = i2;
            if (i2 > 3) {
                c = 0;
            }
            this.z = 1;
            y = i;
            return true;
        }
        if (i == 42) {
            i = 58;
        }
        if (i == 35) {
            i = 59;
        }
        if (acv.A && i >= 48) {
            if (b) {
                e(i);
                this.z = 1;
                return false;
            }
            if (this.C == 0 || this.C == 2 || this.C == 3) {
                d(i);
                return false;
            }
            if (this.C != 1) {
                return false;
            }
            e(i);
            this.z = 1;
            return false;
        }
        if (i >= 48 && i <= 59) {
            if (this.C == 0 || this.C == 2 || this.C == 3) {
                d(i);
                return true;
            }
            if (this.C != 1) {
                return true;
            }
            e(i);
            this.z = 1;
            return true;
        }
        this.A = 0;
        y = -1984;
        if (i == -3) {
            if (this.u <= 0) {
                return false;
            }
            this.u--;
            b();
            this.B = 10;
            return true;
        }
        if (i != -4) {
            if (i == -8) {
                a();
                return true;
            }
            y = i;
            return false;
        }
        if (this.u >= this.r.length()) {
            return false;
        }
        this.u++;
        b();
        this.B = 10;
        return true;
    }

    public final void a(Graphics graphics) {
        boolean z = this.a;
        if (this.C == 2) {
            this.t = this.s;
        } else {
            this.t = this.r;
        }
        if (!z) {
            graphics.setColor(11768142);
            graphics.fillRect(this.f + 1, this.g + 1, this.h - 1, this.i - 1);
            graphics.setColor(5979911);
        } else if (this.k) {
            graphics.setColor(16767892);
            graphics.fillRect(this.f + 1, this.g + 1, this.h - 1, this.i - 1);
            graphics.setColor(7950336);
        }
        graphics.drawRect(this.f + 1, this.g + 1, this.h - 2, this.i - 2);
        graphics.setClip(this.f + 3, this.g + 1, this.h - 8, this.i - 4);
        graphics.setColor(0);
        d.e.a(graphics, this.t, 4 + this.x + this.f, this.g + ((this.i - d.e.b()) / 2), 0);
        if (this.a && this.z == 0) {
            if (this.B > 0 || (this.v / 5) % 2 == 0) {
                graphics.setColor(0);
                graphics.fillRect((((5 + this.x) + this.f) + d.e.a(this.t.substring(0, this.u))) - 1, this.g + ((this.i - n) / 2) + 1, 1, n);
            }
        }
    }

    private void g() {
        if (this.C == 2) {
            this.s = "";
            for (int i = 0; i < this.r.length(); i++) {
                this.s = new StringBuffer(String.valueOf(this.s)).append("*").toString();
            }
            if (this.z <= 0 || this.u <= 0) {
                return;
            }
            this.s = new StringBuffer(String.valueOf(this.s.substring(0, this.u - 1))).append(this.r.charAt(this.u - 1)).append(this.s.substring(this.u, this.s.length())).toString();
        }
    }

    public final void d() {
        this.v++;
        if (this.z > 0) {
            this.z--;
            if (this.z == 0) {
                this.A = 0;
                if (c == 1 && y != E) {
                    c = 0;
                }
                y = -1984;
                g();
            }
        }
        if (this.B > 0) {
            this.B--;
        }
        if (acv.g) {
            if ((acv.w == null || acv.w == acv.y) && !acv.u.a && acv.a(0, 0, acv.m, acv.n)) {
                if (!acv.a(this.f, this.g, this.h, this.i)) {
                    if (this.G) {
                        acv.g = false;
                        acv.G = false;
                        acv.a.sizeChanged(0, 0);
                        this.G = false;
                    }
                    this.a = false;
                    return;
                }
                if (!this.a) {
                    this.a = true;
                    return;
                }
                acv.g = false;
                if (!acv.G) {
                    this.G = true;
                    acv.G = true;
                    acv.a.sizeChanged(0, 0);
                }
                we.a = true;
            }
        }
    }

    public final String e() {
        return this.r;
    }

    public final void a(String str) {
        if (str == null) {
            return;
        }
        y = -1984;
        this.z = 0;
        this.A = 0;
        this.r = str;
        this.t = str;
        g();
        this.u = str.length();
        b();
    }

    public final void b(int i) {
        this.w = i;
    }

    public final void c(int i) {
        this.C = i;
    }
}
