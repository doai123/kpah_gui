package defpackage;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:gn.class */
public class gn extends vh {
    public int a;
    public int b;
    private Image[] e;
    public String c;
    private static String[] f = {"Dì út HP", "Bà tám tạp hóa", "Hắc ngưu", "Thiết bì", "Lính gác", "Trưởng làng", "Phú ông", "Xa phu", "ông nội", "Anh bảy", "Hoa tiêu", "Nhất giáp", "Nhị giáp", "Tam giáp", "Tứ giáp", "Ngũ giáp", "Nhất ngưu", "Nhị ngưu", "Tam ngưu", "Tứ ngưu", "Ngũ ngưu", "Lâm tướng quân", "Nhật thương nhân", "Hỏa xích", "Bảo ngọc", "Trần thống lĩnh", "Kim hoa", "Giáp Sư", "Kiếm Sư", "Bội Châu", "An Tâm", "Lộc Phát"};
    private static byte[] g = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 14, 13, 15, 16, 17, 1, 3, 2, 6, 9, 13};
    private static byte[] j;
    private static byte[] k;
    public byte d = 0;
    private int h = 0;
    private int i = 0;

    static {
        byte[] bArr = new byte[18];
        bArr[2] = 2;
        bArr[4] = 1;
        bArr[7] = 2;
        j = bArr;
        k = new byte[]{-7, -4, -5, -5, -5, -9, -9, -10, -7, 0, -11, -10, -9, -10, 0, -5, -9, -5};
    }

    public gn() {
    }

    public gn(int i, int i2, int i3, acf acfVar) {
        this.cG = (byte) 2;
        this.cL = (short) ((i << 4) + 8);
        this.cM = (short) ((i2 << 4) + 8);
        this.cN = (short) 30;
        this.cO = (short) 40;
        this.a = i3;
        this.e = new Image[2];
        this.e[0] = acfVar.d(new StringBuffer("npc").append((int) g[i3]).append("0").append(".png").toString());
        this.e[1] = acfVar.d(new StringBuffer("npc").append((int) g[i3]).append("1").append(".png").toString());
        if (i3 == 4) {
            ls.l++;
            this.b = ls.l;
        }
    }

    @Override // defpackage.vh
    public final String a() {
        return this.c != null ? this.c : f[this.a];
    }

    @Override // defpackage.vh
    public void a(Graphics graphics) {
        graphics.drawImage(this.e[1], this.cL, this.cM, 33);
        if (this.e[0] != null) {
            graphics.drawImage(this.e[0], this.cL + j[g[this.a]], this.cM + k[g[this.a]] + (this.i / 5), 33);
        }
        Image imageE = abj.e(this.a);
        if (imageE.equals(yi.l)) {
            return;
        }
        graphics.drawImage(imageE, this.cL, (this.cM - this.cN) - 5, 33);
    }

    @Override // defpackage.vh
    public void a(Graphics graphics, int i, int i2) {
        graphics.setClip(i - 10, 32 - this.cN, 20, 22);
        if (this.e[0] != null) {
            graphics.drawImage(this.e[0], i, 32 - this.cN, 17);
        } else if (this.e[1] != null) {
            graphics.drawImage(this.e[1], i, 32 - this.cN, 17);
        }
    }

    @Override // defpackage.vh
    public void a(short s, short s2) {
        this.cL = s;
        this.cM = s2;
    }

    @Override // defpackage.vh
    public void b() {
        super.b();
        if (this.db != null && this != acv.s.u) {
            this.db = null;
        }
        if (this.e[0] != null) {
            this.i++;
            if (this.i > 9) {
                this.i = 0;
            }
        }
        if (acv.s.W == null || yg.d((this.cL / 16) - (acv.s.W.a / 16)) > 1 || yg.d((this.cM / 16) - (acv.s.W.b / 16)) > 1) {
            return;
        }
        if (this.h > -2) {
            this.h--;
        } else {
            this.h = 0;
        }
    }

    @Override // defpackage.vh
    public boolean g_() {
        return true;
    }

    @Override // defpackage.vh
    public int f() {
        return this.d;
    }

    @Override // defpackage.vh
    public final int g() {
        return this.a;
    }
}
