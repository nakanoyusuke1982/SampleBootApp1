package com.example.sample1app;

// この PersonDAOMessageImpl は Message テーブル専用の DAO（データアクセスクラス） で、Message データを DB から検索・取得するためのクラスです。
// Spring Data JPA の Repository を使う代わりに、Criteria API や HQL を使って「自分で SQL を組み立てて DB に問い合わせる」方式です。

// 全体像（まずは何をしているクラスか？）
// Message の一覧取得
// Message のページング取得
// Message のID検索
// Message の名前検索
// Message の内容検索
// などを Hibernate/JPA の低レベルAPI（EntityManager）を使って行っている。
// Repository を使う方法よりも“昔ながら”で“低レベル”な書き方。

import java.util.List;

import javax.swing.Spring;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import org.hibernate.annotations.processing.HQL;
import org.hibernate.annotations.processing.SQL;
import org.springframework.stereotype.Repository;
import com.example.sample1app.Message;

@Repository
public class PersonDAOMessageImpl implements PersonDAO<Message> {
//➀ アノテーション・クラス宣言
// このクラスは DAO です（@Repository）
// Spring に「DBアクセス用のクラスです。DI対象です」と知らせる。
// PersonDAO<Message> を実装
// PersonDAO インターフェースの規約通りにMessage データを操作するクラス、という意味。
    private static final long serialVersionUID = 1L;

    @PersistenceContext
    private EntityManager entityManager;
//➁EntityManager の注入
// EntityManager は DB に直接アクセスできる唯一の JPA API
// これで以下ができる：
// SQL / HQL の実行
// Criteria API の実行
// Entity（Message）を管理
    public PersonDAOMessageImpl(){
        super();
// ➂コンストラクタ
// 特に何もしてない。Spring がこのクラスを new するときに実行されるだけ。
    }

    @Override
    public List<Message> getAll(){
        List<Message> list = null;
        CriteriaBuilder builder =
                entityManager.getCriteriaBuilder();
        CriteriaQuery<Message> query =
                builder.createQuery(Message.class);
        Root<Message> root =
                query.from(Message.class);
        query.select(root)
             .orderBy(builder.desc(root.get("datetime")));
        list = (List<Message>)entityManager
                .createQuery(query)
                .getResultList();
        return list;
        // ➃getAll()：Message の全件取得
        // CriteriaBuilder を取得　→ DB クエリを組み立てるための工場
        // CriteriaQuery<Message> 作成　→ Message エンティティ向け SELECT
        // Root<Message> root　→ Message テーブルを SELECT FROM する起点
        // SELECT root　→ Message の全件
        // ORDER BY datetime DESC（最新順）
        // クエリ実行 → List<Message> を返す
    }

    @Override
    public List<Message> getPage(int page, int limit){
        int offset = page * limit; // 取り出す位置の指定
        CriteriaBuilder builder =
                entityManager.getCriteriaBuilder();
        CriteriaQuery<Message> query =
                builder.createQuery(Message.class);
        Root<Message> root =
                query.from(Message.class);
        query.select(root);
        return (List<Message>)entityManager
                .createQuery(query)
                .setFirstResult(offset)
                .setMaxResults(limit)
                .getResultList();
        // ➄getPage()：ページング取得（ex: 2件ずつ等）
        // offset = 取り出し開始位置
        // limit = 何件取得するか
    }

    @Override
    public Message findById(long id){
        return (Message)entityManager.createQuery("from Message where id = "
                + id).getSingleResult();
        //➅ findById()：IDで検索
        // HQL（Hibernate Query Language）で検索
        // SQL に近いが、テーブル名ではなく エンティティ名 を使う。
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<Message> findByName(String name){
        return (List<Message>)entityManager.createQuery("from Message where name = '"
                + name + "'").getResultList();
                // ➆findByName()：Message の name で検索
                // Message に name プロパティがない場合はエラー。
    }

    @Override
    public List<Message> find(String fstr){
        CriteriaBuilder builder =
                entityManager.getCriteriaBuilder();
        CriteriaQuery<Message> query =
                builder.createQuery(Message.class);
        Root<Message> root =
                query.from(Message.class);
        query.select(root)
             .where(builder.equal(root.get("content"), fstr));
        // ➇ find()：content で検索
        // WHERE content = fstr になる。
        List<Message> list = null;
        list = (List<Message>) entityManager
                .createQuery(query)
                .getResultList();
        return list;
    }

    @Override // 使わない
    public List<Message> findByAge(int min, int max){
        return null;
    }
}


