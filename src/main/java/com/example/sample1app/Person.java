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

@Entity
// 「このクラスがデータベースのテーブルと対応しているエンティティ（実態）です」とJPAに教えるアノテーション
@Table(name="people")
// 「テーブル名」を明示的に指定している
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
    private long id;

    @Column(length = 50, nullable = false)
    private String name;

    @Column(length = 200, nullable = true)
    private String mail;

    @Column(nullable = true)
    private Integer age;

    @Column(nullable = true)
    private String memo;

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