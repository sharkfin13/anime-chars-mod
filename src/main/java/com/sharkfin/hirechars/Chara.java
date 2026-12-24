package com.sharkfin.hirechars;

public enum Chara {
    CHAISU("chaisu", "茶椅子", "課金デザイナー", 0xFF8AD8, new String[]{"パレット一筆", "切り取り", "コピー&ペースト", "奥義:虹色ガチャ"}, new int[]{4, 14, 12, 60}),
    HAM("ham", "ハム", "段ボールの力持ち", 0xFF5040, new String[]{"猛ダッシュタックル", "段ボールガード", "話をきかない", "奥義:赤オーラ全開"}, new int[]{6, 16, 18, 70}),
    HAIME("haime", "ハイメ", "おふざけ発明家", 0xFFA030, new String[]{"おもしろ爆弾", "爆発ジャンプ", "ヘンテコ発明", "奥義:大失敗大爆発"}, new int[]{4, 9, 15, 60}),
    GIN("gin", "ギン", "残像のトリックスター", 0x60D8FF, new String[]{"残像ステップ", "分身かく乱", "浸食", "奥義:千の残像"}, new int[]{5, 18, 12, 65}),
    HAISE("haise", "はいせ", "読書ゲーマー", 0xC070FF, new String[]{"ルーン弾", "ページめくり", "コントローラーハック", "奥義:ポーズ"}, new int[]{3, 15, 18, 70});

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
