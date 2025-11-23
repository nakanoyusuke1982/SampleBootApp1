package com.example.sample1app;

// このコードはJavaで「データアクセスのための共通的なインタフェース」を定義している構文。
// 一言で言うと、「Personデータ（人の情報など）をデータベースから取得・操作する仕組みの設計図」

import java.io.Serializable;
import java.util.List;

public interface PersonDAO <T> extends Serializable {
    // 「PersonDAO（Data Access Object）」というインターフェースを定義している
    // interface⇒クラスのように見えるが、中身は"設計書"実際の処理は書かず、「どんなメソッドを持つべきか」だけを決める
    // <T>⇒ジェネリクス（Generics）⇒どんな型でも使える汎用的なインターフェースにするという意味
    // extends Serializable⇒「このインターフェースの実装したクラスは、シリアライズ可能（データとして保存・送受信可能）でなければならない」という指定

    public List<T> getAll();
    // 「すべてのデータを取得する」というメソッドを定義している
    // ここでは実装ではなく、名前と戻り値の型だけを決めている
    // List<T>戻り値は「T型のリスト」　例）T：がPerson なら⇒List<Person>を返す
    // getAll()⇒データベースなどから全件取得する想定のメソッド名
    public T findById(long id);
    // 引数として「id（番号）」を受け取り、そのIDに一致する1件のデータを返すメソッド。
    public List<T> findByName(String name);
    // 名前を指定して、その名前に一致するすべてのデータをリストで返すメソッド。

    public List<T> find(String fstr);

    public List<T> findByAge(int min, int max);

    public List<T> getPage(int page, int limit);
}


