package com.example.sample1app;


// このクラスは「Javaのオブジェクト」と「データベースのテーブル」を繋ぐための設計図。
// Javaの中ではPersonというオブジェクト、データベースの中ではpeopleというテーブル。
// この2つを自動でリンクしてくれる。


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
// メールアドレスかどうかを自動チェックするアノテーションを使うための宣言
import jakarta.validation.constraints.Max;
// 最大値を制限するアノテーション
import jakarta.validation.constraints.Min;
// 最小限を制限するアノテーション
import jakarta.validation.constraints.NotBlank;
// 空文字（""）やスペースだけを禁止するアノテーション
import jakarta.validation.constraints.NotNull;
// null（値が入っていない状態）を禁止するアノテーション
import jakarta.persistence.NamedQuery;
import jakarta.persistence.NamedQueries;

import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;

@Entity
// 「このクラスがデータベースのテーブルと対応しているエンティティ（実態）です」とJPAに教えるアノテーション
@Table(name="people")
// 「テーブル名」を明示的に指定している
@NamedQueries({
    @NamedQuery(
    name="findWithName",
    query="from Person where name like :fname"
),
// 「findWithName」という名前の検索ルールを登録する
// この検索ルールは、Person テーブルの中から“name が :fname に似ている人” を探すクエリ（命令文）です。
// 「:fname」とは⇒クエリの パラメータ（値を後で入れる穴）。Java側で好きな値をセットして使える

@NamedQuery(
    name="findByAge", query="from Person where age >= :min and age < :max"
)
})



public class Person {

    @Id
    // 「主キー（Primary key）」を示すアノテーション
    // テーブルの中で1行を一意に識別するための番号（ID）
    @GeneratedValue(strategy = GenerationType.AUTO)
    // 「主キー（@Id）」をどのように自動生成するか」を指定する列挙型（enum）
    // つまり、@GeneratedValue(stragety = GenerationType.AUTO)の「GenerationType.AUTO」で使わている
    // IDを自動で採番するための設定
    // AUTOはデータベースに任せる（自動採番）という意味
    @Column
    // そのフィールドがテーブルの「列（カラム）」に対応するを示す
    // オプションで「length」「nullable」「name」の属性を設定できる
    @NotNull
    private long id;

    @Column(length = 50, nullable = false)
    @NotBlank
    private String name;

    @Column(length = 200, nullable = true)
    @Email
    private String mail;

    @Column(nullable = true)
    @Min(0)
    @Max(200)
    private Integer age;

    @Column(nullable = true)
    @Phone(onlyNumber=true)
    private String memo;

    @OneToMany(mappedBy="person")
    @Column(nullable = true)
    private List<Message> messages;

    public List<Message> getMessages() {
        return messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }

    // これは「カプセル化（encapsulation）」という考え方です。
    // フィールドを private にして外部から直接触れないようにし、代わりに安全にアクセスするためのメソッドを用意します。
    // getName() → 値を取り出す（読む）
    // setName() → 値を設定する（書く）
    
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }
}