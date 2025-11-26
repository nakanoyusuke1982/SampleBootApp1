package com.example.sample1app;

import java.util.Date;

import org.springframework.context.annotation.Primary;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// persistence⇒JavaクラスをDBテーブルと繋ぐための仕組み
// validation⇒ユーザーが入力フォームに値を入れたとき、それが間違っていないかチェックする
// 役割	イメージ
// persistence	倉庫の管理（保存・出し入れ）
// validation	品質チェック（不良品を弾く）
// 倉庫に入れる前に、不良品かどうかチェックする感じ

@Entity
// ➀ @Entity「このクラスはデータベースの1テーブルと対応するエンティティです」という宣言
// JPAに「このクラスは保存対象だよ」と教えるための必須アノテーション
@Table(name = "msgdata")
// ➁ @Table(name = "msgdata")
// このクラスが紐づくテーブル名を指定
// このクラス → msgdata テーブル に対応する、という意味。
// もし @Table を省略すると、クラス名（Message）がそのままテーブル名とみなされる。
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column
    @NotNull
    private long id;
    // ➂ 主キー（ID）の設定
    // @Id 主キー（Primary Key）であることを示す。
    // @GeneratedValue IDを自動採番する設定。 AUTO → DBや実行環境に合った方法で自動選択
    // @NotNull　idは「必ず値が必要」という制約（主キーなので当然Null不可）

    @Column(nullable = false)
    // DBのカラム「null不可」
    @NotBlank
    // Java側でのバリデーション
    // 空文字 ""、空白 " "は NG
    // フォーム入力チェックとDB制約の両方が効く。
    private String content;

    @Column
    private Date datetime;
    // Date型 の投稿日時
    // @Column は省略しても良いが、明示的につけている。
    // ※null OK のカラムになる。

    @ManyToOne
    private Person person;
    // Person（投稿者情報）ここが 非常に重要ポイント！
    // Message（メッセージ）は、Person（投稿者）に属する　＝ 「多対一（Many to One）」の関係
    // メッセージは複数 → 投稿者（Person）は一人
    // つまり：1人のPerson は 複数のMessage を持てる。Message 1件は、必ず1人のPersonに属する  
    // JPAはこれを見て…自動で外部キー（person_idなど）を作成。Personデータと紐づけ、JOINを使って検索可能

    public long getId() {
    return id;
}

public void setId(long id) {
    this.id = id;
}

public Date getDatetime() {
    return datetime;
}

public void setDatetime(Date datetime) {
    this.datetime = datetime;
}

public String getContent() {
    return content;
}

public void setContent(String content) {
    this.content = content;
}

public Person getPerson() {
    return person;
}

public void setPerson(Person Person) {
    this.person = Person;
}
}