package com.example.sample1app;

//このコードは、**Spring Bootのバリデーション機能（jakarta.validation）を使って、電話番号の形式をチェックするための「カスタムバリデータ」**を作っているものです。

import jakarta.validation.ConstraintValidator;
// ConstraintValidator は「独自のバリデーションルール」を作るためのインターフェース
import jakarta.validation.ConstraintValidatorContext;
// ConstraintValidatorContext は「検証時の追加情報」を受け取るためのオブジェクト


public class PhoneValidator implements ConstraintValidator<Phone, String>{
    private boolean onlyNumber = false;

    @Override
    public void initialize(Phone phone) {        
        onlyNumber = phone.onlyNumber();
    }

    @Override
    public boolean isValid(String input, ConstraintValidatorContext cxt){
        // バリテーションの本体。
        // inputに実際にチェック対象の文字列が渡される
        // 戻り値がtrueなら「OK」、falseなら「NG（エラー）」
        if (input == null){
            return false;
        }
        if (onlyNumber){
            return input.matches("[0-9()-]*");
        } else {
        return input.matches("[0-9()-]*");
        }// 正規表現（tegex）を使って文字列をチェックしている。[0-9()-]*の意味は
        // [...]⇒許可する文字の一覧
        // 0-9　数字
        // ()　カッコ
        // -　ハイフン
        // *　0文字以上（何文字でもＯＫ）
        // つまり「0~9・()・-」のいずれかだけで構成されているかチェックする
    }
    
}
