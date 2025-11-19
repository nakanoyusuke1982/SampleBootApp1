package com.example.sample1app;

// このコードは「独自バリデーションアノテーション（@Phone）を定義する」ためのクラスです。
// 一言で言うと@Phone という自作アノテーションを作り、入力された文字列が「電話番号の形式として正しいか」をチェックできるようにする構文です。

import java.lang.annotation.Documented;
// Javadocに表示可能にする
import java.lang.annotation.ElementType;
// アノテーションを どこに付けられるか を指定するときに使う列挙型。
import java.lang.annotation.Retention;
// アノテーションがどのタイミングまで有効か（保持されるか）をきめるためにつかう
import java.lang.annotation.RetentionPolicy;
// @Retention に渡す「保持ポリシー」を定義している列挙型。
import java.lang.annotation.Target;
// アノテーションをどの場所に付けられるか指定

import jakarta.validation.Constraint;
// 「このアノテーションは バリデーション（制約） を表します」という宣言
import jakarta.validation.Payload;
// バリデーション違反が起きた時に、追加のメタ情報（重みづけやグループなど） を持たせるための型
import jakarta.validation.ReportAsSingleViolation;
// 複数のバリデーションルールを1つにまとめているときに、1つの違反（single violation）として扱うための指定。
@Documented
// Javadocに表示可能にする
@Constraint(validatedBy = PhoneValidator.class)
// このアノテーションをバリデーションとして定義
@Target({ ElementType.METHOD, ElementType.FIELD })
// アノテーションをどの場所に付けられるか指定
// メソッドやフィールドに付けるということになる

@Retention(RetentionPolicy.RUNTIME)
// アノテーションがどのタイミングまで有効か（保持されるか）をきめるためにつかう
@ReportAsSingleViolation
// 複数違反を1として扱う
public @interface Phone {

    String message() default "電話番号を入力してください。";
    // エラーメッセージの設定

    Class<?>[] groups() default {};
    // groups()⇒バリデーションをグループ分けするための設定

    Class<? extends Payload>[] payload() default {};
    // payload()⇒エラーにメタ情報（重要度など）を付けるための設定
    // Class<?>[] groups() default {};　⇒　「このアノテーションがどのバリデーショングループに属するか」を指定
    // バリデーションを複数段階（段階的）で行いたい時に使う

    boolean onlyNumber() default false;
}
