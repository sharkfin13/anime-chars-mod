package com.sharkfin.hirechars;

public enum Chara {
    CHAISU("chaisu", "チョコ", "課金デザイナー", 0xFF8AD8, new String[]{"パレット一筆", "切り取り", "コピー&ペースト", "奥義:虹色ガチャ"}, new int[]{4, 14, 12, 60}),
    HAM("ham", "ハム", "段ボールの力持ち", 0xFF5040, new String[]{"猛ダッシュタックル", "ぶん投げ", "爆裂ジャンプ", "奥義:赤オーラ全開"}, new int[]{6, 12, 8, 70}),
    HAIME("haime", "ヒレ", "おふざけ発明家", 0xFFA030, new String[]{"ギアソー", "ジェットブースター", "ドローン部隊", "奥義:機神ギアタイタン"}, new int[]{5, 9, 15, 60}),
    GIN("gin", "ギン", "残像のトリックスター", 0x60D8FF, new String[]{"残光一閃", "鏡像の舞", "光牢", "奥義:白夜・千の残像"}, new int[]{5, 18, 12, 65}),
    HAISE("haise", "ハイセ", "読書ゲーマー", 0xC070FF, new String[]{"コマンド", "バグ", "ハック", "奥義:完全攻略"}, new int[]{3, 12, 18, 70});

    public final String id;
    public final String label;
    public final String title;
    public final int color;
    public final String[] skills;
    public final int[] cooldownSeconds;

    Chara(String id, String label, String title, int color, String[] skills, int[] cooldownSeconds) {
        this.id = id;
        this.label = label;
        this.title = title;
        this.color = color;
        this.skills = skills;
        this.cooldownSeconds = cooldownSeconds;
    }

    public String tag() {
        return "hirechars_" + id;
    }
}
